package com.kdhpack.backend.content;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kdhpack.backend.content.article.Article;
import com.kdhpack.backend.content.article.ArticleRepository;
import com.kdhpack.backend.content.article.ArticleTagValue;
import com.kdhpack.backend.content.category.ArticleCategory;
import com.kdhpack.backend.content.category.ArticleCategoryRepository;
import com.kdhpack.backend.content.article.dto.ArticleTagRequest;
import com.kdhpack.backend.content.article.dto.ArticleUpsertRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class ArticleControllerTest {
    @Autowired MockMvc mockMvc;
    @Autowired ArticleCategoryRepository categoryRepository;
    @Autowired ArticleRepository articleRepository;
    @Autowired ObjectMapper objectMapper;

    private ArticleCategory category;

    @BeforeEach
    void setUp() {
        articleRepository.deleteAll();
        categoryRepository.deleteAll();
        category = categoryRepository.save(new ArticleCategory("Kiến thức", "Packaging Insights",
                "kien-thuc", "Nội dung về đóng gói", "Packaging information", 1, true));
    }

    @Test
    void adminRoutesRequireAdminRole() throws Exception {
        mockMvc.perform(get("/api/v1/admin/articles")).andExpect(status().isUnauthorized());
        mockMvc.perform(get("/api/v1/admin/article-categories").with(user("editor").roles("EDITOR")))
                .andExpect(status().isForbidden());
    }

    @Test
    void publicArticleRoutesOnlyExposePublishedArticlesInActiveCategories() throws Exception {
        Article published = articleRepository.save(article("chon-khay-epe", category, true, "Chọn khay EPE", "Choosing an EPE tray"));
        articleRepository.save(article("ban-nhap", category, false, "Bản nháp", "Draft"));
        ArticleCategory inactiveCategory = categoryRepository.save(new ArticleCategory("Tạm ẩn", "Inactive",
                "inactive", null, null, 2, false));
        articleRepository.save(article("bai-viet-an", inactiveCategory, true, "Bài ẩn", "Hidden article"));

        mockMvc.perform(get("/api/v1/public/articles?search=cho&category=kien-thuc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.items[0].slug").value("chon-khay-epe"))
                .andExpect(jsonPath("$.data.items[0].tags[0].en").value("Custom Foam Trays"));
        mockMvc.perform(get("/api/v1/public/articles/{slug}", published.getSlug()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.contentEn").value("Overview\n\nSelection guidance"));
        mockMvc.perform(get("/api/v1/public/articles/ban-nhap")).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/v1/public/articles/bai-viet-an")).andExpect(status().isNotFound());
    }

    @Test
    void adminCanCreateUpdatePublishAndDeleteArticle() throws Exception {
        MvcResult created = mockMvc.perform(post("/api/v1/admin/articles")
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(articleRequest("epe-tray-guide", false, "EPE 안내"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.published").value(false))
                .andExpect(jsonPath("$.data.tags[0].vi").value("Khay xốp định hình"))
                .andReturn();
        String id = objectMapper.readTree(created.getResponse().getContentAsString()).path("data").path("id").asText();

        mockMvc.perform(patch("/api/v1/admin/articles/{id}/publication", id)
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON).content("{\"published\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.published").value(true))
                .andExpect(jsonPath("$.data.publishedAt").isNotEmpty());
        mockMvc.perform(get("/api/v1/public/articles/epe-tray-guide")).andExpect(status().isOk());

        mockMvc.perform(put("/api/v1/admin/articles/{id}", id)
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(articleRequest("epe-tray-guide", true, "Updated guide"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.titleEn").value("Updated guide"));

        mockMvc.perform(delete("/api/v1/admin/articles/{id}", id)
                        .with(user("admin").roles("ADMIN")).with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    void categoryManagementValidatesSlugsAndPreventsDeletingCategoriesWithArticles() throws Exception {
        articleRepository.save(article("has-article", category, false, "Bản nháp", "Draft"));
        mockMvc.perform(delete("/api/v1/admin/article-categories/{id}", category.getId())
                        .with(user("admin").roles("ADMIN")).with(csrf()))
                .andExpect(status().isConflict());

        mockMvc.perform(post("/api/v1/admin/article-categories")
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nameVi\":\"Sai slug\",\"nameEn\":\"Bad slug\",\"slug\":\"BAD SLUG\",\"displayOrder\":0,\"active\":true}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"));
    }

    @Test
    void articleCategoryCanBeCreatedUpdatedAndDeletedAndAdminCanFilterDrafts() throws Exception {
        ArticleCategory inactive = categoryRepository.save(new ArticleCategory("Ẩn", "Hidden", "hidden", null, null, 2, false));
        mockMvc.perform(get("/api/v1/public/article-categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(1));

        String categoryJson = "{\"nameVi\":\"Hướng dẫn\",\"nameEn\":\"Guides\",\"slug\":\"guides\",\"displayOrder\":3,\"active\":true}";
        MvcResult created = mockMvc.perform(post("/api/v1/admin/article-categories")
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON).content(categoryJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.slug").value("guides"))
                .andReturn();
        String id = objectMapper.readTree(created.getResponse().getContentAsString()).path("data").path("id").asText();
        mockMvc.perform(put("/api/v1/admin/article-categories/{id}", id)
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(categoryJson.replace("Guides", "Packaging Guides")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.nameEn").value("Packaging Guides"));
        mockMvc.perform(delete("/api/v1/admin/article-categories/{id}", id)
                        .with(user("admin").roles("ADMIN")).with(csrf()))
                .andExpect(status().isNoContent());

        articleRepository.save(article("draft-guide", category, false, "Bản nháp", "Draft guide"));
        mockMvc.perform(get("/api/v1/admin/articles?search=draft&published=false")
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.items[0].slug").value("draft-guide"));
        mockMvc.perform(get("/api/v1/admin/article-categories/{id}", inactive.getId())
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.active").value(false));
    }

    private Article article(String slug, ArticleCategory articleCategory, boolean published, String titleVi, String titleEn) {
        return new Article(articleCategory, slug, titleVi, titleEn, "Tóm tắt bài viết", "Article summary",
                "Giới thiệu\n\nHướng dẫn lựa chọn", "Overview\n\nSelection guidance", "/images/article.svg",
                "KDH Pack", null, null, null, null, published, null,
                List.of(new ArticleTagValue("Khay xốp định hình", "Custom Foam Trays")));
    }

    private ArticleUpsertRequest articleRequest(String slug, boolean published, String titleEn) {
        return new ArticleUpsertRequest(slug, "Hướng dẫn khay EPE", titleEn, "Tóm tắt tiếng Việt", "English summary",
                "Nội dung tiếng Việt", "English content", category.getId(), "/images/article.svg", "KDH Pack",
                null, null, null, null,
                List.of(new ArticleTagRequest("Khay xốp định hình", "Custom Foam Trays")), published, null);
    }
}

package com.kdhpack.backend.catalog;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kdhpack.backend.catalog.category.ProductCategory;
import com.kdhpack.backend.catalog.category.ProductCategoryRepository;
import com.kdhpack.backend.catalog.product.Product;
import com.kdhpack.backend.catalog.product.ProductRepository;
import com.kdhpack.backend.catalog.product.dto.LocalizedTextRequest;
import com.kdhpack.backend.catalog.product.dto.ProductApplicationRequest;
import com.kdhpack.backend.catalog.product.dto.ProductImageRequest;
import com.kdhpack.backend.catalog.product.dto.ProductUpsertRequest;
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
class ProductControllerTest {
    @Autowired MockMvc mockMvc;
    @Autowired ProductCategoryRepository categoryRepository;
    @Autowired ProductRepository productRepository;
    @Autowired ObjectMapper objectMapper;

    private ProductCategory category;

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
        categoryRepository.deleteAll();
        category = categoryRepository.save(new ProductCategory("Khay xốp định hình", "Custom Foam Trays",
                "foam-trays", "Mô tả danh mục", "Category description", 1, true));
    }

    @Test
    void productAdminRoutesRequireAdminRole() throws Exception {
        mockMvc.perform(get("/api/v1/admin/products"))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(get("/api/v1/admin/products").with(user("editor").roles("EDITOR")))
                .andExpect(status().isForbidden());
    }

    @Test
    void publicCategoriesOnlyReturnActiveCategoriesAndAdminCanManageThem() throws Exception {
        categoryRepository.save(new ProductCategory("Vật tư đóng gói", "Packaging Supplies", "packaging",
                null, null, 2, false));

        mockMvc.perform(get("/api/v1/public/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(1))
                .andExpect(jsonPath("$.data[0].slug").value("foam-trays"));

        mockMvc.perform(put("/api/v1/admin/categories/{id}", category.getId())
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(categoryJson("Khay cập nhật", "Updated trays", "foam-trays", true)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.nameVi").value("Khay cập nhật"));

        mockMvc.perform(post("/api/v1/admin/categories")
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(categoryJson("Khay xốp", "Foam trays", "foam-trays", true)))
                .andExpect(status().isConflict());
    }

    @Test
    void adminCanCreateUpdatePublishAndDeleteProductWhilePublicReadsOnlyPublishedProducts() throws Exception {
        ProductUpsertRequest request = productRequest("khay-epe", category, false,
                "Khay xốp EPE", "EPE foam tray");
        MvcResult created = mockMvc.perform(post("/api/v1/admin/products")
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.slug").value("khay-epe"))
                .andExpect(jsonPath("$.data.features[0].en").value("Fits the supplied product sample."))
                .andExpect(jsonPath("$.data.images[0].imageUrl").value("/images/epe-tray.jpg"))
                .andReturn();
        String id = objectMapper.readTree(created.getResponse().getContentAsString()).path("data").path("id").asText();

        mockMvc.perform(get("/api/v1/public/products?search=EPE&category=foam-trays"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(0));

        mockMvc.perform(patch("/api/v1/admin/products/{id}/publication", id)
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"published\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.published").value(true));

        mockMvc.perform(get("/api/v1/public/products?search=EPE&category=foam-trays"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.items[0].slug").value("khay-epe"));
        mockMvc.perform(get("/api/v1/public/products/khay-epe"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.nameEn").value("EPE foam tray"));

        ProductUpsertRequest updated = productRequest("khay-epe", category, true,
                "Khay EPE cập nhật", "Updated EPE tray");
        mockMvc.perform(put("/api/v1/admin/products/{id}", id)
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.nameVi").value("Khay EPE cập nhật"));

        mockMvc.perform(patch("/api/v1/admin/products/{id}/publication", id)
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"published\":false}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.published").value(false));
        mockMvc.perform(get("/api/v1/public/products/khay-epe"))
                .andExpect(status().isNotFound());

        mockMvc.perform(delete("/api/v1/admin/products/{id}", id)
                        .with(user("admin").roles("ADMIN")).with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    void productCategoryCannotBeDeletedWhileProductsReferenceItAndInvalidProductIsRejected() throws Exception {
        ProductUpsertRequest request = productRequest("delete-guard", category, false, "Tên", "Name");
        Product product = new Product(category, request.slug(), request.nameVi(), request.nameEn(),
                request.shortDescriptionVi(), request.shortDescriptionEn(), request.fullDescriptionVi(),
                request.fullDescriptionEn(), request.featuredImageUrl(), request.seoTitleVi(), request.seoTitleEn(),
                request.seoDescriptionVi(), request.seoDescriptionEn(), request.published(), List.of(), List.of(), List.of());
        productRepository.save(product);

        mockMvc.perform(delete("/api/v1/admin/categories/{id}", category.getId())
                        .with(user("admin").roles("ADMIN")).with(csrf()))
                .andExpect(status().isConflict());

        ProductUpsertRequest invalid = new ProductUpsertRequest(
                "INVALID SLUG", "Name", "Name", "Short VI", "Short EN", null, null,
                category.getId(), null, null, null, null, null, null, null, null, false);
        mockMvc.perform(post("/api/v1/admin/products")
                        .with(user("admin").roles("ADMIN")).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"));
    }

    private ProductUpsertRequest productRequest(String slug, ProductCategory productCategory, boolean published,
                                                String nameVi, String nameEn) {
        return new ProductUpsertRequest(slug, nameVi, nameEn, "Mô tả ngắn", "Short description",
                "Mô tả chi tiết", "Full description", productCategory.getId(), "/images/epe-tray.jpg",
                List.of(new ProductImageRequest("/images/epe-tray.jpg", "Khay EPE", "EPE tray")),
                List.of(new LocalizedTextRequest("Thiết kế theo mẫu khách hàng.", "Fits the supplied product sample.")),
                List.of(new ProductApplicationRequest("Linh kiện", "Components", "Mô tả", "Description", null)),
                "SEO VI", "SEO EN", "Mô tả SEO", "SEO description", published);
    }

    private String categoryJson(String nameVi, String nameEn, String slug, boolean active) {
        return """
                {"nameVi":"%s","nameEn":"%s","slug":"%s","descriptionVi":"Mô tả","descriptionEn":"Description","displayOrder":1,"active":%s}
                """.formatted(nameVi, nameEn, slug, active);
    }
}

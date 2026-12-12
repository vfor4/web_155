import i18n from 'i18next'
import { initReactI18next } from 'react-i18next'
import commonVi from './locales/vi/common.json'
import homeVi from './locales/vi/home.json'
import productVi from './locales/vi/product.json'
import blogVi from './locales/vi/blog.json'
import contactVi from './locales/vi/contact.json'
import commonEn from './locales/en/common.json'
import homeEn from './locales/en/home.json'
import productEn from './locales/en/product.json'
import blogEn from './locales/en/blog.json'
import contactEn from './locales/en/contact.json'

const resources = {
  vi: { common: commonVi, home: homeVi, product: productVi, blog: blogVi, contact: contactVi },
  en: { common: commonEn, home: homeEn, product: productEn, blog: blogEn, contact: contactEn },
} as const

const LANGUAGE_STORAGE_KEY = 'kdh-pack-language'

function updateDocumentLanguage(language: string) {
  if (typeof document === 'undefined') return
  document.documentElement.lang = language
  document.title = i18n.t('documentTitle')
  document.querySelector('meta[name="description"]')?.setAttribute('content', i18n.t('metaDescription'))
}

function detectInitialLanguage(): 'vi' | 'en' {
  try {
    const savedLanguage = localStorage.getItem(LANGUAGE_STORAGE_KEY)
    if (savedLanguage === 'vi' || savedLanguage === 'en') return savedLanguage
  } catch {
    // Storage may be unavailable in a restricted browser context.
  }

  return 'vi'
}

const initialLanguage = detectInitialLanguage()

void i18n.use(initReactI18next).init({
  resources,
  lng: initialLanguage,
  fallbackLng: 'vi',
  supportedLngs: ['vi', 'en'],
  ns: ['common', 'home', 'product', 'blog', 'contact'],
  defaultNS: 'common',
  interpolation: { escapeValue: false },
  returnNull: false,
}).then(() => {
  updateDocumentLanguage(i18n.resolvedLanguage ?? initialLanguage)
})

i18n.on('languageChanged', language => {
  if (language !== 'vi' && language !== 'en') return
  updateDocumentLanguage(language)
  try {
    localStorage.setItem(LANGUAGE_STORAGE_KEY, language)
  } catch {
    // Language switching still works for this session if storage is unavailable.
  }
})

export default i18n

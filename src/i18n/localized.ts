export interface LocalizedText {
  vi: string
  en: string
}

export function localized(value: LocalizedText, language: string): string {
  return value[language.toLowerCase().startsWith('en') ? 'en' : 'vi']
}

export function localizedList(values: LocalizedText[], language: string): string[] {
  return values.map(value => localized(value, language))
}

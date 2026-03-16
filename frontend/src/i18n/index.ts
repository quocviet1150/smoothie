import i18n from "i18next";
import { initReactI18next } from "react-i18next";
import vi from "./locales/vi/translation.json";
import en from "./locales/en/translation.json";
import { LANG_KEY, cookieUtil } from "@/utils/cookie";

const savedLanguage = cookieUtil.get(LANG_KEY) || import.meta.env.VITE_DEFAULT_LANG || "vi";

i18n.use(initReactI18next).init({
  resources: {
    vi: { translation: vi },
    en: { translation: en }
  },
  lng: savedLanguage,
  fallbackLng: "vi",
  interpolation: {
    escapeValue: false
  }
});

export default i18n;

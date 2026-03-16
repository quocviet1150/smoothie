import { Button, ButtonGroup } from "react-bootstrap";
import { useTranslation } from "react-i18next";
import { LANG_KEY, cookieUtil } from "@/utils/cookie";

export default function LanguageSwitcher() {
  const { i18n, t } = useTranslation();

  const changeLanguage = async (lang: "vi" | "en") => {
    await i18n.changeLanguage(lang);
    cookieUtil.set(LANG_KEY, lang);
  };

  return (
    <div>
      <div className="small text-muted mb-2">{t("changeLanguage")}</div>
      <ButtonGroup>
        <Button variant={i18n.language === "vi" ? "primary" : "outline-primary"} onClick={() => void changeLanguage("vi")}>
          VI
        </Button>
        <Button variant={i18n.language === "en" ? "primary" : "outline-primary"} onClick={() => void changeLanguage("en")}>
          EN
        </Button>
      </ButtonGroup>
    </div>
  );
}

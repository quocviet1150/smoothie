import Spinner from "react-bootstrap/Spinner";
import { useTranslation } from "react-i18next";

export default function PageLoading() {
    const { t } = useTranslation();

    return (
        <div className="app-page d-flex flex-column align-items-center justify-content-center gap-3">
            <Spinner animation="border" style={{ color: "#6bc26f" }} />
            <span style={{ color: "#6bc26f", fontWeight: 500 }}>
        {t("loading")}
      </span>
        </div>
    );
}
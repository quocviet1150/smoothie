import Card from "react-bootstrap/Card";
import Stack from "react-bootstrap/Stack";
import { Link } from "react-router-dom";
import { useTranslation } from "react-i18next";

export default function HomePage() {
  const { t } = useTranslation();

  return (
    <Card>
      <Card.Body>
        <Stack gap={3}>
          <div>
            <h3>{t("welcome")}</h3>
            <p className="mb-0">{t("description")}</p>
          </div>

          <Stack direction="horizontal" gap={2}>
            <Link className="btn btn-primary" to="/login">
              {t("login")}
            </Link>
            <Link className="btn btn-outline-secondary" to="/dashboard">
              {t("dashboard")}
            </Link>
          </Stack>
        </Stack>
      </Card.Body>
    </Card>
  );
}

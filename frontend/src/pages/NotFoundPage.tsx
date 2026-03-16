import Card from "react-bootstrap/Card";
import { Link } from "react-router-dom";
import { useTranslation } from "react-i18next";

export default function NotFoundPage() {
  const { t } = useTranslation();

  return (
    <Card>
      <Card.Body>
        <h3>404</h3>
        <p>Page not found.</p>
        <Link className="btn btn-primary" to="/">
          {t("backHome")}
        </Link>
      </Card.Body>
    </Card>
  );
}

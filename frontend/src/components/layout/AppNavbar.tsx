import Container from "react-bootstrap/Container";
import Nav from "react-bootstrap/Nav";
import Navbar from "react-bootstrap/Navbar";
import { FaReact } from "react-icons/fa";
import { Link, NavLink, useNavigate } from "react-router-dom";
import { useTranslation } from "react-i18next";
import LanguageSwitcher from "@/components/common/LanguageSwitcher";
import { useAuth } from "@/hooks/useAuth";
import { toastInfo } from "@/utils/toast";

export default function AppNavbar() {
  const { t } = useTranslation();
  const { isAuthenticated, logout } = useAuth();
  const navigate = useNavigate();

  return (
    <Navbar bg="dark" expand="lg" variant="dark">
      <Container>
        <Navbar.Brand as={Link} to="/" className="d-flex align-items-center gap-2">
          <FaReact />
          {import.meta.env.VITE_APP_NAME}
        </Navbar.Brand>

        <Navbar.Toggle aria-controls="app-navbar" />
        <Navbar.Collapse id="app-navbar">
          <Nav className="me-auto">
            <Nav.Link as={NavLink} to="/">
              Home
            </Nav.Link>
            {isAuthenticated ? (
              <Nav.Link as={NavLink} to="/dashboard">
                {t("dashboard")}
              </Nav.Link>
            ) : null}
          </Nav>

          <div className="d-flex align-items-center gap-3">
            <LanguageSwitcher />
            {isAuthenticated ? (
              <button
                type="button"
                className="btn btn-outline-light btn-sm"
                onClick={() => {
                  logout();
                  toastInfo(t("logoutSuccess"));
                  navigate("/login");
                }}
              >
                {t("logout")}
              </button>
            ) : null}
          </div>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
}

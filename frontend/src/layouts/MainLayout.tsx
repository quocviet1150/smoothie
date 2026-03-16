import type { PropsWithChildren } from "react";
import Container from "react-bootstrap/Container";
import { useLocation } from "react-router-dom";
import AppNavbar from "@/components/layout/AppNavbar";

export default function MainLayout({ children }: PropsWithChildren) {
  const location = useLocation();
  const isLoginPage = location.pathname === "/login";

  if (isLoginPage) {
    return <>{children}</>;
  }

  return (
    <>
      <AppNavbar />
      <Container className="py-4">{children}</Container>
    </>
  );
}

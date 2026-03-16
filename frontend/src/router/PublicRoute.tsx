import { Navigate, Outlet } from "react-router-dom";
import PageLoading from "@/components/common/PageLoading";
import { useAuth } from "@/hooks/useAuth";

export default function PublicRoute() {
  const { isAuthenticated, isBootstrapping } = useAuth();

  if (isBootstrapping) {
    return <PageLoading />;
  }

  if (isAuthenticated) {
    return <Navigate to="/dashboard" replace />;
  }

  return <Outlet />;
}

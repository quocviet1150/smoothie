import { useAuthStore } from "@/store/authStore";

export const useAuth = () => {
  const { user, accessToken, refreshToken, isBootstrapping, login, logout, setUser, setBootstrapping } =
    useAuthStore();

  return {
    user,
    accessToken,
    refreshToken,
    isBootstrapping,
    login,
    logout,
    setUser,
    setBootstrapping,
    isAuthenticated: Boolean(accessToken)
  };
};

import { useEffect } from "react";
import { authApi } from "@/api/authApi";
import { useAuthStore } from "@/store/authStore";

export const useBootstrapAuth = () => {
  useEffect(() => {
    const bootstrap = async () => {
      const { accessToken, setUser, logout, setBootstrapping } = useAuthStore.getState();

      if (!accessToken) {
        setBootstrapping(false);
        return;
      }

      try {
        const user = await authApi.getProfile();
        setUser(user);
      } catch {
        logout();
      } finally {
        setBootstrapping(false);
      }
    };

    void bootstrap();
  }, []);
};

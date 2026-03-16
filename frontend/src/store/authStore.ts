import { create } from "zustand";
import { authApi } from "@/api/authApi";
import type { LoginRequest } from "@/types/auth";
import { ACCESS_TOKEN_KEY, REFRESH_TOKEN_KEY, cookieUtil } from "@/utils/cookie";

interface AuthState {
  accessToken: string | null;
  refreshToken: string | null;
  isBootstrapping: boolean;
  setBootstrapping: (value: boolean) => void;
  setTokens: (accessToken: string, refreshToken?: string) => void;
  login: (payload: LoginRequest) => Promise<void>;
  logout: () => void;
}

export const useAuthStore = create<AuthState>((set) => ({
  accessToken: cookieUtil.get(ACCESS_TOKEN_KEY) || null,
  refreshToken: cookieUtil.get(REFRESH_TOKEN_KEY) || null,
  isBootstrapping: true,

  setBootstrapping: (value) => set({ isBootstrapping: value }),

  setTokens: (accessToken, refreshToken) => {
    cookieUtil.set(ACCESS_TOKEN_KEY, accessToken);

    if (refreshToken) {
      cookieUtil.set(REFRESH_TOKEN_KEY, refreshToken);
    }

    set((state) => ({
      accessToken,
      refreshToken: refreshToken ?? state.refreshToken
    }));
  },

  login: async (payload) => {
    const response = await authApi.login(payload);

    cookieUtil.set(ACCESS_TOKEN_KEY, response.accessToken);

    if (response.refreshToken) {
      cookieUtil.set(REFRESH_TOKEN_KEY, response.refreshToken);
    }

    set({
      accessToken: response.accessToken,
      refreshToken: response.refreshToken
    });
  },

  logout: () => {
    cookieUtil.clearAuth();
    set({ accessToken: null, refreshToken: null });
  }
}));
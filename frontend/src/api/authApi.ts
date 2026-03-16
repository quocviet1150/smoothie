import axiosClient from "@/api/axiosClient";
import type {
  LoginRequest,
  LoginResponse,
  RefreshTokenRequest,
  RefreshTokenResponse,
  LoginApiResponse,
  RefreshApiResponse
} from "@/types/auth";

const getErrorCode = (messages?: { code: string }[]) => {
  return messages?.[0]?.code || "E0001";
};

export const authApi = {
  login: async (payload: LoginRequest): Promise<LoginResponse> => {
    const response = await axiosClient.post<LoginApiResponse>("/auth/login", payload);

    if (!response.result) {
      throw new Error(getErrorCode(response.messages));
    }

    return response.outputInfo.login;
  },

  refresh: async (payload: RefreshTokenRequest): Promise<RefreshTokenResponse> => {
    const response = await axiosClient.post<RefreshApiResponse>("/auth/refresh", payload);

    if (!response.result) {
      throw new Error(getErrorCode(response.messages));
    }

    return response.outputInfo.refresh;
  }
};
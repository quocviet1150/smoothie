import {AppResponse} from "@/types/common";

export interface LoginRequest {
  usernameOrEmail: string;
  password: string;
}

export interface RefreshTokenRequest {
  refreshToken: string;
}

export interface User {
  id: number;
  name: string;
  email: string;
}

export interface LoginResponse {
  accessToken: string;
  refreshToken: string;
}

export interface RefreshTokenResponse {
  accessToken: string;
  refreshToken?: string;
}

export type LoginApiResponse = AppResponse<{
  login: LoginResponse;
}>;

export type RefreshApiResponse = AppResponse<{
  refresh: RefreshTokenResponse;
}>;
import Cookies from "js-cookie";

export const ACCESS_TOKEN_KEY = "access_token";
export const REFRESH_TOKEN_KEY = "refresh_token";
export const LANG_KEY = "lang";

export const cookieUtil = {
  set(key: string, value: string, days = 7) {
    Cookies.set(key, value, { expires: days, sameSite: "lax" });
  },
  get(key: string) {
    return Cookies.get(key);
  },
  remove(key: string) {
    Cookies.remove(key);
  },
  clearAuth() {
    Cookies.remove(ACCESS_TOKEN_KEY);
    Cookies.remove(REFRESH_TOKEN_KEY);
  }
};

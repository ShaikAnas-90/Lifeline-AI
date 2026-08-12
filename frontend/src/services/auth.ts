import AsyncStorage from '@react-native-async-storage/async-storage';
import { API_BASE_URL, AUTH_ENDPOINTS } from '../config/api';

const ACCESS_TOKEN_KEY = 'accessToken';
const REFRESH_TOKEN_KEY = 'refreshToken';
const USER_KEY = 'authUser';

export type AuthUser = {
  fullName?: string;
  email?: string;
  roles?: string[];
};

type AuthResponse = {
  accessToken: string;
  refreshToken: string;
  tokenType?: string;
  expiresIn?: number;
  fullName?: string;
  email?: string;
  roles?: string[];
};

export async function signIn(email: string, password: string): Promise<AuthUser> {
  const res = await fetch(`${API_BASE_URL}${AUTH_ENDPOINTS.LOGIN}`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email, password }),
  });

  if (!res.ok) {
    const content = await res.text();
    try {
      const parsed = content ? JSON.parse(content) : null;
      const message = parsed?.message || JSON.stringify(parsed) || content;
      throw { status: res.status, body: message };
    } catch (e) {
      throw { status: res.status, body: content };
    }
  }

  const auth = (await res.json()) as AuthResponse;
  await AsyncStorage.setItem(ACCESS_TOKEN_KEY, auth.accessToken);
  await AsyncStorage.setItem(REFRESH_TOKEN_KEY, auth.refreshToken);
  const user = { fullName: auth.fullName, email: auth.email, roles: auth.roles };
  await AsyncStorage.setItem(USER_KEY, JSON.stringify(user));
  return user;
}

export async function signUp(fullName: string, email: string, password: string, phoneNumber?: string): Promise<AuthUser> {
  const res = await fetch(`${API_BASE_URL}${AUTH_ENDPOINTS.REGISTER}`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ fullName, email, phoneNumber, password }),
  });

  if (!res.ok) {
    const content = await res.text();
    try {
      const parsed = content ? JSON.parse(content) : null;
      const message = parsed?.message || JSON.stringify(parsed) || content;
      throw { status: res.status, body: message };
    } catch (e) {
      throw { status: res.status, body: content };
    }
  }

  const auth = (await res.json()) as AuthResponse;
  await AsyncStorage.setItem(ACCESS_TOKEN_KEY, auth.accessToken);
  await AsyncStorage.setItem(REFRESH_TOKEN_KEY, auth.refreshToken);
  const user = { fullName: auth.fullName, email: auth.email, roles: auth.roles };
  await AsyncStorage.setItem(USER_KEY, JSON.stringify(user));
  return user;
}

export async function refreshTokens(): Promise<boolean> {
  const refreshToken = await AsyncStorage.getItem(REFRESH_TOKEN_KEY);
  if (!refreshToken) return false;

  try {
    const res = await fetch(`${API_BASE_URL}${AUTH_ENDPOINTS.REFRESH}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ refreshToken }),
    });

    if (!res.ok) return false;

    const auth = (await res.json()) as AuthResponse;
    await AsyncStorage.setItem(ACCESS_TOKEN_KEY, auth.accessToken);
    await AsyncStorage.setItem(REFRESH_TOKEN_KEY, auth.refreshToken);
    const user = { fullName: auth.fullName, email: auth.email, roles: auth.roles };
    await AsyncStorage.setItem(USER_KEY, JSON.stringify(user));
    return true;
  } catch (e) {
    return false;
  }
}

export async function signOut(): Promise<void> {
  await AsyncStorage.removeItem(ACCESS_TOKEN_KEY);
  await AsyncStorage.removeItem(REFRESH_TOKEN_KEY);
  await AsyncStorage.removeItem(USER_KEY);
}

export async function getStoredUser(): Promise<AuthUser | null> {
  const txt = await AsyncStorage.getItem(USER_KEY);
  if (!txt) return null;
  try {
    return JSON.parse(txt) as AuthUser;
  } catch (e) {
    return null;
  }
}

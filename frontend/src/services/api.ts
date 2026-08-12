import { API_BASE_URL } from '../config/api';
import AsyncStorage from '@react-native-async-storage/async-storage';
import { refreshTokens } from './auth';

type RequestOptions = RequestInit & { skipAuth?: boolean };

const ACCESS_TOKEN_KEY = 'accessToken';

async function getAccessToken(): Promise<string | null> {
  return AsyncStorage.getItem(ACCESS_TOKEN_KEY);
}

export async function apiFetch(input: string, init?: RequestOptions): Promise<Response> {
  const url = input.startsWith('http') ? input : `${API_BASE_URL}${input}`;
  const opts: RequestOptions = { ...(init || {}) };

  if (!opts.headers) opts.headers = {};

  if (!opts.skipAuth) {
    const token = await getAccessToken();
    if (token) {
      (opts.headers as any)['Authorization'] = `Bearer ${token}`;
    }
  }

  let res = await fetch(url, opts);

  if (res.status === 401 && !opts.skipAuth) {
    // try refresh
    const refreshed = await refreshTokens();
    if (refreshed) {
      const token = await getAccessToken();
      if (token) (opts.headers as any)['Authorization'] = `Bearer ${token}`;
      res = await fetch(url, opts);
    }
  }

  return res;
}

export async function apiJson<T = any>(input: string, init?: RequestOptions): Promise<T> {
  const res = await apiFetch(input, init);
  const text = await res.text();
  try {
    const json = text ? JSON.parse(text) : {};
    if (!res.ok) throw { status: res.status, body: json };
    return json as T;
  } catch (err) {
    // rethrow for callers
    throw err;
  }
}

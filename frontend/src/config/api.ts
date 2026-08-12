export const API_BASE_URL = ((): string => {
  // Default backend URL. Adjust when running on a device/emulator if needed.
  return 'http://localhost:8080';
})();

export const AUTH_ENDPOINTS = {
  LOGIN: '/api/v1/auth/login',
  REGISTER: '/api/v1/auth/register',
  REFRESH: '/api/v1/auth/refresh',
};

import React, { createContext, useContext, useEffect, useMemo, useState } from 'react';
import { AuthUser, getStoredUser, refreshTokens, signIn, signOut, signUp } from '../services/auth';

type AuthContextType = {
  user: AuthUser | null;
  loading: boolean;
  signIn: (email: string, password: string) => Promise<void>;
  signUp: (fullName: string, email: string, password: string, phoneNumber?: string) => Promise<void>;
  signOut: () => Promise<void>;
};

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export const AuthProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const [user, setUser] = useState<AuthUser | null>(null);
  const [loading, setLoading] = useState<boolean>(true);

  useEffect(() => {
    (async () => {
      setLoading(true);
      const stored = await getStoredUser();
      if (stored) {
        // try to refresh token if possible
        const refreshed = await refreshTokens();
        if (refreshed) setUser(stored);
        else await signOut();
      }
      setLoading(false);
    })();
  }, []);

  const value = useMemo(
    () => ({
      user,
      loading,
      signIn: async (email: string, password: string) => {
        setLoading(true);
        const u = await signIn(email, password);
        setUser(u);
        setLoading(false);
      },
      signUp: async (fullName: string, email: string, password: string, phoneNumber?: string) => {
        setLoading(true);
        const u = await signUp(fullName, email, password, phoneNumber);
        setUser(u);
        setLoading(false);
      },
      signOut: async () => {
        setLoading(true);
        await signOut();
        setUser(null);
        setLoading(false);
      },
    }),
    [user, loading]
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth must be used within AuthProvider');
  return ctx;
}

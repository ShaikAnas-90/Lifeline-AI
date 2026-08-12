import React, { useState } from 'react';
import { View, Text, StyleSheet, TextInput } from 'react-native';
import { PrimaryButton } from '../components/PrimaryButton';
import { colors } from '../theme/colors';
import { useAuth } from '../contexts/AuthContext';

export const RegisterScreen: React.FC = () => {
  const { signUp } = useAuth();
  const [fullName, setFullName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [phoneNumber, setPhoneNumber] = useState('');
  const [error, setError] = useState<string | null>(null);
  const [loading, setLoading] = useState(false);

  async function onSubmit() {
    setError(null);
    if (!fullName || !email || password.length < 8) {
      setError('Please fill required fields; password min 8 chars');
      return;
    }
    setLoading(true);
    try {
      await signUp(fullName, email, password, phoneNumber || undefined);
    } catch (e: any) {
      setError(e?.body || e?.message || 'Registration failed');
    } finally {
      setLoading(false);
    }
  }

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Create account</Text>
      <TextInput value={fullName} onChangeText={setFullName} placeholder="Full name" style={styles.input} />
      <TextInput value={email} onChangeText={setEmail} placeholder="Email" autoCapitalize="none" keyboardType="email-address" style={styles.input} />
      <TextInput value={phoneNumber} onChangeText={setPhoneNumber} placeholder="Phone (optional)" style={styles.input} keyboardType="phone-pad" />
      <TextInput value={password} onChangeText={setPassword} placeholder="Password" secureTextEntry style={styles.input} />
      {error ? <Text style={styles.error}>{String(error)}</Text> : null}
      <PrimaryButton label="Create account" onPress={onSubmit} loading={loading} />
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: 20,
    backgroundColor: colors.background,
    justifyContent: 'center',
  },
  title: {
    fontSize: 24,
    color: colors.text,
    marginBottom: 12,
    fontWeight: '800',
  },
  input: {
    backgroundColor: colors.surface,
    padding: 12,
    borderRadius: 12,
    borderWidth: 1,
    borderColor: colors.border,
    color: colors.text,
    marginBottom: 12,
  },
  error: {
    color: colors.primary,
    marginBottom: 8,
  },
});

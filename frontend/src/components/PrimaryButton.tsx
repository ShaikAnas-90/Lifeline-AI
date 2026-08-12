import React from 'react';
import { ActivityIndicator, Pressable, StyleSheet, Text, ViewStyle } from 'react-native';
import { colors } from '../theme/colors';

type PrimaryButtonProps = {
  label: string;
  onPress?: () => void;
  loading?: boolean;
  variant?: 'primary' | 'secondary' | 'ghost';
  style?: ViewStyle;
};

export function PrimaryButton({ label, onPress, loading = false, variant = 'primary', style }: PrimaryButtonProps) {
  const backgroundColor =
    variant === 'secondary' ? colors.surfaceAlt : variant === 'ghost' ? 'transparent' : colors.primary;

  return (
    <Pressable
      accessibilityRole="button"
      style={({ pressed }) => [styles.button, { backgroundColor, opacity: pressed ? 0.88 : 1 }, style]}
      onPress={onPress}
      disabled={loading}
    >
      {loading ? (
        <ActivityIndicator color={colors.text} />
      ) : (
        <Text style={[styles.label, variant === 'ghost' && styles.labelGhost]}>{label}</Text>
      )}
    </Pressable>
  );
}

const styles = StyleSheet.create({
  button: {
    paddingVertical: 14,
    paddingHorizontal: 20,
    borderRadius: 14,
    alignItems: 'center',
    justifyContent: 'center',
    minHeight: 48,
    borderWidth: 1,
    borderColor: colors.borderStrong,
  },
  label: {
    color: colors.text,
    fontSize: 16,
    fontWeight: '700',
  },
  labelGhost: {
    color: colors.primarySoft,
  },
});

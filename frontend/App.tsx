import 'react-native-gesture-handler';

import React from 'react';
import { NavigationContainer, DarkTheme } from '@react-navigation/native';
import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { SafeAreaProvider } from 'react-native-safe-area-context';
import { StatusBar } from 'expo-status-bar';
import { ScrollView, StyleSheet, Text, View, ActivityIndicator } from 'react-native';

import { PrimaryButton } from './src/components/PrimaryButton';
import { colors } from './src/theme/colors';
import { AuthProvider, useAuth } from './src/contexts/AuthContext';
import { LoginScreen } from './src/screens/LoginScreen';
import { RegisterScreen } from './src/screens/RegisterScreen';
import { EmergencyScreen as EmergencyScreenComponent } from './src/screens/EmergencyScreen';
import { ProtocolsScreen } from './src/screens/ProtocolsScreen';
import { ContactsScreen } from './src/screens/ContactsScreen';
import AIChatScreen from './src/screens/AIChatScreen';
import { HospitalsScreen } from './src/screens/HospitalsScreen';

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();

function StatCard({ label, value, detail }: { label: string; value: string; detail: string }) {
  return (
    <View style={styles.statCard}>
      <Text style={styles.statLabel}>{label}</Text>
      <Text style={styles.statValue}>{value}</Text>
      <Text style={styles.statDetail}>{detail}</Text>
    </View>
  );
}

function SectionCard({ title, subtitle, children }: { title: string; subtitle?: string; children: React.ReactNode }) {
  return (
    <View style={styles.sectionCard}>
      <Text style={styles.sectionTitle}>{title}</Text>
      {subtitle ? <Text style={styles.sectionSubtitle}>{subtitle}</Text> : null}
      <View style={styles.sectionBody}>{children}</View>
    </View>
  );
}

function Pill({ label, tone = 'default' }: { label: string; tone?: 'default' | 'danger' | 'success' | 'warning' }) {
  return <Text style={[styles.pill, tone === 'danger' && styles.pillDanger, tone === 'success' && styles.pillSuccess, tone === 'warning' && styles.pillWarning]}>{label}</Text>;
}

function ScreenShell({ title, subtitle, children }: { title: string; subtitle: string; children?: React.ReactNode }) {
  return (
    <ScrollView contentContainerStyle={styles.screen} showsVerticalScrollIndicator={false}>
      <View style={styles.heroCard}>
        <Text style={styles.kicker}>LifeLine AI</Text>
        <Text style={styles.title}>{title}</Text>
        <Text style={styles.subtitle}>{subtitle}</Text>
        {children}
      </View>
    </ScrollView>
  );
}

function HomeScreen() {
  return (
    <ScreenShell
      title="Emergency readiness at a glance"
      subtitle="A polished demo shell for first response, AI guidance, contacts, and rapid escalation."
    >
      <View style={styles.heroActions}>
        <PrimaryButton label="Trigger SOS" style={styles.heroButton} />
        <PrimaryButton label="Open AI Assistant" variant="secondary" style={styles.heroButton} />
      </View>

      <View style={styles.statsGrid}>
        <StatCard label="Readiness" value="92%" detail="Profile, contacts, and protocols are complete." />
        <StatCard label="SOS" value="1 tap" detail="Call, SMS, and route guidance ready." />
        <StatCard label="Protocols" value="12" detail="Verified emergency playbooks available offline." />
      </View>

      <SectionCard title="Today’s priority" subtitle="What judges should see in a live demo">
        <View style={styles.chipRow}>
          <Pill label="Login" tone="success" />
          <Pill label="Profile" />
          <Pill label="SOS" tone="danger" />
          <Pill label="AI Chat" tone="warning" />
        </View>
      </SectionCard>
    </ScreenShell>
  );
}

function EmergencyScreen() {
  return (
    <ScreenShell
      title="Emergency control room"
      subtitle="Fast actions for SOS, location sharing, nearby response, and protocol guidance."
    >
      <SectionCard title="Instant actions">
        <View style={styles.actionStack}>
          <PrimaryButton label="Share live location" />
          <PrimaryButton label="Call ambulance" variant="secondary" />
          <PrimaryButton label="Notify emergency contacts" variant="ghost" />
        </View>
      </SectionCard>

      <SectionCard title="Nearby support" subtitle="Placeholder integration points for maps and dispatch services.">
        <View style={styles.supportList}>
          <View style={styles.supportItem}>
            <Text style={styles.supportTitle}>Hospitals</Text>
            <Text style={styles.supportValue}>4 nearby</Text>
          </View>
          <View style={styles.supportItem}>
            <Text style={styles.supportTitle}>Ambulances</Text>
            <Text style={styles.supportValue}>2 available</Text>
          </View>
          <View style={styles.supportItem}>
            <Text style={styles.supportTitle}>Police / Fire</Text>
            <Text style={styles.supportValue}>Direct dial</Text>
          </View>
        </View>
      </SectionCard>
    </ScreenShell>
  );
}

function ProtocolScreen() {
  return (
    <ScreenShell
      title="Emergency protocols"
      subtitle="Verified guidance for CPR, burns, fractures, bleeding, poison, snake bite, heart attack, and stroke."
    >
      <SectionCard title="Protocol library">
        <Text style={styles.bodyText}>CPR - Adult / Child</Text>
        <Text style={styles.bodyText}>Severe bleeding - pressure, elevation, escalation</Text>
        <Text style={styles.bodyText}>Stroke - FAST checks and time-critical response</Text>
      </SectionCard>
    </ScreenShell>
  );
}

function ChatScreen() {
  return (
    <ScreenShell
      title="AI Emergency Assistant"
      subtitle="Protocol-driven guidance with safety validation and provider-swappable AI interfaces."
    >
      <SectionCard title="Suggested prompts">
        <View style={styles.promptList}>
          <Text style={styles.prompt}>• CPR guidance for an unresponsive adult</Text>
          <Text style={styles.prompt}>• What to do for a severe burn</Text>
          <Text style={styles.prompt}>• Analyze symptoms and estimate urgency</Text>
        </View>
      </SectionCard>

      <SectionCard title="AI response policy">
        <Text style={styles.bodyText}>
          The assistant should explain first-aid steps, flag red-flag symptoms, and escalate to emergency services when confidence is low or danger is high.
        </Text>
      </SectionCard>
    </ScreenShell>
  );
}

function HospitalScreen() {
  return (
    <ScreenShell
      title="Nearby care network"
      subtitle="Hospitals, ambulances, blood banks, and protocol-linked destinations in one map-ready view."
    >
      <SectionCard title="Nearby hospitals">
        <Text style={styles.bodyText}>Apollo Care Center - 1.2 km</Text>
        <Text style={styles.bodyText}>Metro Emergency Hospital - 2.4 km</Text>
        <Text style={styles.bodyText}>City Trauma Clinic - 3.1 km</Text>
      </SectionCard>

      <SectionCard title="Live services">
        <View style={styles.chipRow}>
          <Pill label="Navigation ready" tone="success" />
          <Pill label="Maps placeholder" tone="warning" />
          <Pill label="Offline fallback" />
        </View>
      </SectionCard>
    </ScreenShell>
  );
}

function ProfileScreen() {
  return (
    <ScreenShell
      title="Your medical profile"
      subtitle="Manage identity, emergency contacts, allergies, medications, and readiness score."
    >
      <SectionCard title="Profile summary">
        <View style={styles.summaryRow}>
          <Text style={styles.summaryLabel}>Name</Text>
          <Text style={styles.summaryValue}>Demo User</Text>
        </View>
        <View style={styles.summaryRow}>
          <Text style={styles.summaryLabel}>Blood Group</Text>
          <Text style={styles.summaryValue}>O+</Text>
        </View>
        <View style={styles.summaryRow}>
          <Text style={styles.summaryLabel}>Allergies</Text>
          <Text style={styles.summaryValue}>Penicillin</Text>
        </View>
        <View style={styles.summaryRow}>
          <Text style={styles.summaryLabel}>Contacts</Text>
          <Text style={styles.summaryValue}>3 saved</Text>
        </View>
      </SectionCard>

      <SectionCard title="Emergency contacts">
        <Text style={styles.bodyText}>Primary: Anas - +91 90000 00001</Text>
        <Text style={styles.bodyText}>Secondary: Fatima - +91 90000 00002</Text>
      </SectionCard>
    </ScreenShell>
  );
}

function SettingsScreen() {
  return (
    <ScreenShell
      title="Settings"
      subtitle="Theme, notifications, privacy, and emergency behavior controls."
    >
      <SectionCard title="Preferences">
        <Text style={styles.bodyText}>Dark mode enabled</Text>
        <Text style={styles.bodyText}>Emergency alerts: On</Text>
        <Text style={styles.bodyText}>Offline guide cache: Ready</Text>
      </SectionCard>
    </ScreenShell>
  );
}

function MainTabs() {
  return (
    <Tab.Navigator
      screenOptions={{
        headerShown: false,
        tabBarActiveTintColor: colors.secondary,
        tabBarInactiveTintColor: colors.textMuted,
        tabBarStyle: styles.tabBar,
        tabBarLabelStyle: styles.tabLabel,
        tabBarItemStyle: styles.tabItem,
      }}
    >
      <Tab.Screen name="Home" component={HomeScreen} />
      <Tab.Screen name="Emergency" component={EmergencyScreenComponent} />
      <Tab.Screen name="Protocols" component={ProtocolsScreen} />
      <Tab.Screen name="Chat" component={AIChatScreen} />
      <Tab.Screen name="Hospitals" component={HospitalsScreen} />
      <Tab.Screen name="Profile" component={ContactsScreen} />
      <Tab.Screen name="Settings" component={SettingsScreen} />
    </Tab.Navigator>
  );
}

function RootNavigator() {
  const { user, loading } = useAuth();

  if (loading) {
    return (
      <View style={{ flex: 1, justifyContent: 'center', alignItems: 'center', backgroundColor: colors.background }}>
        <ActivityIndicator color={colors.primary} size="large" />
      </View>
    );
  }

  return (
    <Stack.Navigator screenOptions={{ headerShown: false }}>
      {user ? (
        <Stack.Screen name="App" component={MainTabs} />
      ) : (
        <>
          <Stack.Screen name="Login" component={LoginScreen} />
          <Stack.Screen name="Register" component={RegisterScreen} />
        </>
      )}
    </Stack.Navigator>
  );
}

export default function App() {
  return (
    <SafeAreaProvider>
      <AuthProvider>
        <NavigationContainer
        theme={{
          ...DarkTheme,
          colors: {
            ...DarkTheme.colors,
            background: colors.background,
            card: colors.surface,
            text: colors.text,
            border: colors.border,
            primary: colors.secondary,
            notification: colors.primary,
          },
        }}
      >
          <StatusBar style="light" />
          <RootNavigator />
        </NavigationContainer>
      </AuthProvider>
    </SafeAreaProvider>
  );
}

const styles = StyleSheet.create({
  screen: {
    flexGrow: 1,
    padding: 20,
    gap: 16,
    backgroundColor: colors.background,
  },
  heroCard: {
    backgroundColor: colors.surface,
    borderRadius: 28,
    padding: 22,
    borderWidth: 1,
    borderColor: colors.borderStrong,
    gap: 16,
    shadowColor: '#000000',
    shadowOpacity: 0.24,
    shadowRadius: 24,
    shadowOffset: { width: 0, height: 12 },
    elevation: 6,
  },
  kicker: {
    color: colors.secondary,
    textTransform: 'uppercase',
    letterSpacing: 2,
    fontSize: 12,
    fontWeight: '700',
  },
  title: {
    fontSize: 30,
    lineHeight: 36,
    fontWeight: '800',
    color: colors.text,
  },
  subtitle: {
    fontSize: 16,
    color: colors.textMuted,
    lineHeight: 24,
  },
  heroActions: {
    flexDirection: 'row',
    gap: 12,
    flexWrap: 'wrap',
  },
  heroButton: {
    flexGrow: 1,
  },
  statsGrid: {
    flexDirection: 'row',
    gap: 12,
    flexWrap: 'wrap',
  },
  statCard: {
    flexBasis: '31%',
    minWidth: 100,
    flexGrow: 1,
    backgroundColor: colors.surfaceAlt,
    borderRadius: 20,
    padding: 16,
    borderWidth: 1,
    borderColor: colors.border,
  },
  statLabel: {
    color: colors.textMuted,
    fontSize: 12,
    textTransform: 'uppercase',
    letterSpacing: 1,
  },
  statValue: {
    color: colors.text,
    fontSize: 28,
    fontWeight: '800',
    marginTop: 6,
  },
  statDetail: {
    color: colors.textMuted,
    marginTop: 6,
    lineHeight: 20,
  },
  sectionCard: {
    backgroundColor: colors.surfaceAlt,
    borderRadius: 22,
    padding: 18,
    borderWidth: 1,
    borderColor: colors.border,
    gap: 10,
  },
  sectionTitle: {
    color: colors.text,
    fontSize: 18,
    fontWeight: '800',
  },
  sectionSubtitle: {
    color: colors.textMuted,
    lineHeight: 20,
  },
  sectionBody: {
    gap: 10,
  },
  chipRow: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    gap: 10,
  },
  pill: {
    color: colors.text,
    backgroundColor: 'rgba(79, 209, 197, 0.12)',
    borderColor: colors.borderStrong,
    borderWidth: 1,
    borderRadius: 999,
    paddingHorizontal: 12,
    paddingVertical: 8,
    overflow: 'hidden',
  },
  pillDanger: {
    backgroundColor: 'rgba(251, 113, 133, 0.16)',
  },
  pillSuccess: {
    backgroundColor: 'rgba(45, 212, 191, 0.16)',
  },
  pillWarning: {
    backgroundColor: 'rgba(251, 191, 36, 0.16)',
  },
  actionStack: {
    gap: 12,
  },
  supportList: {
    gap: 12,
  },
  supportItem: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingVertical: 6,
    borderBottomWidth: 1,
    borderBottomColor: colors.border,
  },
  supportTitle: {
    color: colors.text,
    fontWeight: '700',
  },
  supportValue: {
    color: colors.textMuted,
  },
  promptList: {
    gap: 8,
  },
  prompt: {
    color: colors.textMuted,
    lineHeight: 22,
  },
  bodyText: {
    color: colors.textMuted,
    lineHeight: 22,
  },
  summaryRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    gap: 16,
    paddingVertical: 6,
    borderBottomWidth: 1,
    borderBottomColor: colors.border,
  },
  summaryLabel: {
    color: colors.textMuted,
  },
  summaryValue: {
    color: colors.text,
    fontWeight: '700',
    textAlign: 'right',
    flexShrink: 1,
  },
  tabBar: {
    backgroundColor: colors.surface,
    borderTopColor: colors.border,
    borderTopWidth: 1,
    paddingTop: 6,
    paddingBottom: 10,
    height: 70,
  },
  tabLabel: {
    fontSize: 11,
    fontWeight: '700',
  },
  tabItem: {
    paddingVertical: 2,
  },
});

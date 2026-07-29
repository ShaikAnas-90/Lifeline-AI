import 'react-native-gesture-handler';

import React from 'react';
import { NavigationContainer, DarkTheme, DefaultTheme } from '@react-navigation/native';
import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { SafeAreaProvider } from 'react-native-safe-area-context';
import { StatusBar } from 'expo-status-bar';
import { Text, View, StyleSheet } from 'react-native';

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();

function ScreenShell({ title, subtitle }: { title: string; subtitle: string }) {
  return (
    <View style={styles.screen}>
      <Text style={styles.title}>{title}</Text>
      <Text style={styles.subtitle}>{subtitle}</Text>
    </View>
  );
}

function HomeScreen() {
  return <ScreenShell title="LifeLine AI" subtitle="Emergency support, AI guidance, and hospital access in one place." />;
}

function EmergencyScreen() {
  return <ScreenShell title="Emergency" subtitle="Quick access actions for urgent situations." />;
}

function ChatScreen() {
  return <ScreenShell title="AI Chat" subtitle="Ask for first-aid guidance and health support." />;
}

function ProfileScreen() {
  return <ScreenShell title="Profile" subtitle="User details, settings, and saved information." />;
}

function HospitalScreen() {
  return <ScreenShell title="Hospitals" subtitle="Nearby hospital discovery and navigation support." />;
}

function MainTabs() {
  return (
    <Tab.Navigator screenOptions={{ headerShown: false }}>
      <Tab.Screen name="Home" component={HomeScreen} />
      <Tab.Screen name="Emergency" component={EmergencyScreen} />
      <Tab.Screen name="Chat" component={ChatScreen} />
      <Tab.Screen name="Hospitals" component={HospitalScreen} />
      <Tab.Screen name="Profile" component={ProfileScreen} />
    </Tab.Navigator>
  );
}

export default function App() {
  return (
    <SafeAreaProvider>
      <NavigationContainer theme={DefaultTheme}>
        <StatusBar style="auto" />
        <Stack.Navigator>
          <Stack.Screen name="LifeLine AI" component={MainTabs} options={{ headerShown: false }} />
        </Stack.Navigator>
      </NavigationContainer>
    </SafeAreaProvider>
  );
}

const styles = StyleSheet.create({
  screen: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    padding: 24,
    backgroundColor: '#0B1320',
  },
  title: {
    fontSize: 32,
    fontWeight: '700',
    color: '#FFFFFF',
    marginBottom: 12,
    textAlign: 'center',
  },
  subtitle: {
    fontSize: 16,
    color: '#C7D2FE',
    textAlign: 'center',
    lineHeight: 24,
  },
});

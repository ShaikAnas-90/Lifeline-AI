import React, { useState, useRef, useEffect } from 'react';
import { View, Text, StyleSheet, FlatList, TextInput, ActivityIndicator, Alert } from 'react-native';
import { colors } from '../theme/colors';
import AsyncStorage from '@react-native-async-storage/async-storage';
import { PrimaryButton } from '../components/PrimaryButton';
import { sendChat, ChatRequest, ChatResponse } from '../services/ai';
import { createEmergency } from '../services/emergency';
import { useNavigation } from '@react-navigation/native';

type Message = { id: string; sender: 'user' | 'ai'; text: string; structured?: any; fallback?: boolean };

export default function AIChatScreen() {
  const [messages, setMessages] = useState<Message[]>([]);
  const [input, setInput] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const nav = useNavigation();
  const convRef = useRef<string | undefined>(undefined);
  const STORAGE_KEY = 'ai_chat_history_v1';

  useEffect(() => {
    (async () => {
      try {
        const raw = await AsyncStorage.getItem(STORAGE_KEY);
        if (raw) {
          const parsed: Message[] = JSON.parse(raw);
          setMessages(parsed);
        }
      } catch (e) {
        // ignore
      }
    })();
  }, []);

  function pushMessage(m: Message) {
    setMessages((s) => {
      const next = [...s, m];
      AsyncStorage.setItem(STORAGE_KEY, JSON.stringify(next)).catch(() => {});
      return next;
    });
  }

  async function handleSend() {
    if (!input.trim()) return;
    const userId = `${Date.now()}`;
    pushMessage({ id: `u-${userId}`, sender: 'user', text: input });
    const req: ChatRequest = { conversationId: convRef.current, message: input };
    setInput('');
    setLoading(true);
    setError(null);
    try {
      const resp = await sendChat(req);
      convRef.current = resp.conversationId || convRef.current || `${Date.now()}`;
      const aiId = `a-${Date.now()}`;
      let structured = null;
      try {
        structured = JSON.parse(resp.reply);
      } catch (e) {
        structured = null;
      }
      pushMessage({ id: aiId, sender: 'ai', text: resp.reply, structured, fallback: resp.fallback });
    } catch (err: any) {
      setError(err?.body || err?.message || 'Failed to send message');
    } finally {
      setLoading(false);
    }
  }

  async function handleRetry() {
    setError(null);
    // resend last user message
    const lastUser = [...messages].reverse().find((m) => m.sender === 'user');
    if (lastUser) {
      setInput(lastUser.text);
      await handleSend();
    }
  }

  async function handleEscalate(structured: any) {
    // quick heuristic: if structured indicates high severity, create emergency
    try {
      const lat = 0;
      const lon = 0;
      const req = { emergencyType: structured?.source || 'medical', latitude: lat, longitude: lon, address: structured?.when_to_call_emergency_services || '' };
      await createEmergency(req);
      Alert.alert('Escalated', 'An emergency request was created. Navigating to Emergency tab.');
      // navigate to Emergency tab
      // @ts-ignore
      nav.navigate('Emergency');
    } catch (e) {
      Alert.alert('Escalation failed', String(e));
    }
  }

  function renderMessage({ item }: { item: Message }) {
    const isUser = item.sender === 'user';
    return (
      <View style={[styles.messageRow, isUser ? styles.messageRowUser : styles.messageRowAi]}>
        <View style={[styles.bubble, isUser ? styles.bubbleUser : styles.bubbleAi]}>
          <Text style={isUser ? styles.textUser : styles.textAi}>{item.text}</Text>
          {item.fallback ? <Text style={styles.fallback}>DEMO FALLBACK</Text> : null}
          {item.structured ? (
            <View style={styles.structured}>
              {Object.entries(item.structured).map(([k, v]) => (
                <View key={k} style={styles.structuredRow}>
                  <Text style={styles.structuredKey}>{k}:</Text>
                  <Text style={styles.structuredVal}>{typeof v === 'object' ? JSON.stringify(v) : String(v)}</Text>
                </View>
              ))}
              {(item.structured?.severity === 'high' || item.structured?.urgency === 'immediate') && (
                <PrimaryButton label="Escalate to SOS" onPress={() => handleEscalate(item.structured)} style={{ marginTop: 10 }} />
              )}
            </View>
          ) : null}
        </View>
      </View>
    );
  }

  return (
    <View style={styles.container}>
      <FlatList data={messages} keyExtractor={(i) => i.id} renderItem={renderMessage} contentContainerStyle={styles.list} ListEmptyComponent={<Text style={styles.empty}>Start a conversation with the AI assistant.</Text>} />

      {error ? (
        <View style={styles.errorRow}>
          <Text style={styles.errorText}>{String(error)}</Text>
          <PrimaryButton label="Retry" onPress={handleRetry} />
        </View>
      ) : null}

      <View style={styles.inputRow}>
        <TextInput placeholder="Describe the symptoms or ask for guidance..." placeholderTextColor={colors.textMuted} value={input} onChangeText={setInput} style={styles.input} editable={!loading} />
        <PrimaryButton label={loading ? 'Sending...' : 'Send'} onPress={handleSend} loading={loading} />
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: colors.background, padding: 12 },
  list: { paddingBottom: 12, gap: 12 },
  messageRow: { marginVertical: 6 },
  messageRowUser: { alignSelf: 'flex-end' },
  messageRowAi: { alignSelf: 'flex-start' },
  bubble: { maxWidth: '90%', padding: 12, borderRadius: 12 },
  bubbleUser: { backgroundColor: colors.primary, borderBottomRightRadius: 4 },
  bubbleAi: { backgroundColor: colors.surface, borderBottomLeftRadius: 4, borderWidth: 1, borderColor: colors.border },
  textUser: { color: colors.text },
  textAi: { color: colors.text },
  inputRow: { flexDirection: 'row', gap: 8, alignItems: 'center', paddingTop: 8 },
  input: { flex: 1, padding: 12, borderRadius: 12, backgroundColor: colors.surface, color: colors.text, borderWidth: 1, borderColor: colors.border },
  empty: { color: colors.textMuted, textAlign: 'center', marginTop: 40 },
  errorRow: { padding: 8, backgroundColor: 'rgba(255,0,0,0.06)', borderRadius: 8, marginVertical: 8 },
  errorText: { color: 'tomato', marginBottom: 8 },
  structured: { marginTop: 10, backgroundColor: 'rgba(0,0,0,0.03)', padding: 8, borderRadius: 8 },
  structuredRow: { flexDirection: 'row', gap: 8, marginBottom: 4 },
  structuredKey: { fontWeight: '700', color: colors.text },
  structuredVal: { color: colors.textMuted, flexShrink: 1 },
  fallback: { marginTop: 6, color: colors.secondary, fontWeight: '700' },
});

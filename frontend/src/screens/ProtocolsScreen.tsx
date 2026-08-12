import React, { useEffect, useState } from 'react';
import { View, Text, StyleSheet, ScrollView, Alert } from 'react-native';
import { colors } from '../theme/colors';
import { getProtocols } from '../services/emergency';
import { PrimaryButton } from '../components/PrimaryButton';

export const ProtocolsScreen: React.FC = () => {
  const [protocols, setProtocols] = useState<any[]>([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => { fetchProtocols(); }, []);

  async function fetchProtocols() {
    setLoading(true);
    try {
      const p = await getProtocols();
      setProtocols(p || []);
    } catch (e:any) {
      Alert.alert('Error', String(e?.message || e));
    } finally { setLoading(false); }
  }

  function openDetail(item:any) {
    Alert.alert(item.title || 'Protocol', item.responseInstructions || item.triageSummary || 'No details');
  }

  return (
    <ScrollView contentContainerStyle={styles.container}>
      <Text style={styles.heading}>Protocols</Text>
      <Text style={styles.sub}>Verified guidance for common emergencies.</Text>

      <View style={styles.list}>
        {protocols.map(p => (
          <View key={p.id} style={styles.item}>
            <View style={{ flex: 1 }}>
              <Text style={styles.title}>{p.title}</Text>
              <Text style={styles.meta}>Code: {p.code} • Severity: {p.severityRank}</Text>
            </View>
            <PrimaryButton label="View" onPress={() => openDetail(p)} />
          </View>
        ))}
        {protocols.length === 0 && !loading ? <Text style={styles.empty}>No protocols available</Text> : null}
      </View>
    </ScrollView>
  );
};

const styles = StyleSheet.create({
  container: { padding: 20, backgroundColor: colors.background, gap: 12 },
  heading: { fontSize: 24, fontWeight: '800', color: colors.text },
  sub: { color: colors.textMuted },
  list: { gap: 12, marginTop: 8 },
  item: { flexDirection: 'row', alignItems: 'center', backgroundColor: colors.surface, padding: 12, borderRadius: 12, borderWidth: 1, borderColor: colors.border },
  title: { color: colors.text, fontWeight: '700' },
  meta: { color: colors.textMuted, marginTop: 4 },
  empty: { color: colors.textMuted, textAlign: 'center', marginTop: 40 },
});

import React, { useEffect, useState } from 'react';
import { View, Text, ScrollView, StyleSheet, Alert } from 'react-native';
import { colors } from '../theme/colors';
import { getHospitals } from '../services/emergency';
import { PrimaryButton } from '../components/PrimaryButton';

export const HospitalsScreen: React.FC = () => {
  const [hospitals, setHospitals] = useState<any[]>([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => { fetchHospitals(); }, []);

  async function fetchHospitals() {
    setLoading(true);
    try {
      const res = await getHospitals();
      setHospitals(res || []);
    } catch (e:any) { Alert.alert('Error', String(e?.message || e)); }
    finally { setLoading(false); }
  }

  return (
    <ScrollView contentContainerStyle={styles.container}>
      <Text style={styles.heading}>Nearby hospitals</Text>
      <Text style={styles.sub}>Search and select hospitals for ambulance pickup.</Text>

      <View style={styles.list}>
        {hospitals.map(h => (
          <View key={h.id} style={styles.item}>
            <View style={{ flex: 1 }}>
              <Text style={styles.title}>{h.name}</Text>
              <Text style={styles.meta}>{h.address} • {h.city}</Text>
            </View>
            <PrimaryButton label="Select" onPress={() => Alert.alert('Selected', h.name)} />
          </View>
        ))}
        {hospitals.length === 0 && !loading ? <Text style={styles.empty}>No hospitals found</Text> : null}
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

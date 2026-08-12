import React, { useEffect, useState } from 'react';
import { View, Text, StyleSheet, Alert, TextInput, ScrollView } from 'react-native';
import { PrimaryButton } from '../components/PrimaryButton';
import { colors } from '../theme/colors';
import { createEmergency, listEmergencies, getProtocols, EmergencyResponse } from '../services/emergency';
import { createAmbulanceRequest, addEmergencyContact } from '../services/emergency';
import { createNotification, getHospitals } from '../services/emergency';
import { ActivityIndicator } from 'react-native';
import { Platform } from 'react-native';

export const EmergencyScreen: React.FC = () => {
  const [loading, setLoading] = useState(false);
  const [protocols, setProtocols] = useState<any[]>([]);
  const [recent, setRecent] = useState<EmergencyResponse[]>([]);
  const [emergencyType, setEmergencyType] = useState('');
  const [address, setAddress] = useState('');
  const [latitude, setLatitude] = useState<string>('12.9716');
  const [longitude, setLongitude] = useState<string>('77.5946');
  const [activeRequest, setActiveRequest] = useState<EmergencyResponse | null>(null);

  useEffect(() => {
    (async () => {
      setLoading(true);
      try {
        const p = await getProtocols();
        setProtocols(p || []);
        const r = await listEmergencies();
        setRecent(r || []);
        // try load hospitals but it's optional
        try { const hs = await getHospitals(); /* ignore for now */ } catch (e) {}
      } catch (e) {
        // ignore; UI will show empty states
      } finally {
        setLoading(false);
      }
    })();
  }, []);

  async function handleSOS() {
    if (!emergencyType) {
      Alert.alert('Select emergency type', 'Please choose a category or enter a type.');
      return;
    }

    Alert.alert('Confirm SOS', 'Are you sure you want to trigger an emergency? This will alert configured contacts.', [
      { text: 'Cancel', style: 'cancel' },
      { text: 'Send', style: 'destructive', onPress: sendEmergency },
    ]);
  }

  async function sendEmergency() {
    setLoading(true);
    try {
      const lat = parseFloat(latitude);
      const lon = parseFloat(longitude);
      const resp = await createEmergency({ emergencyType, latitude: lat, longitude: lon, address });
      setActiveRequest(resp);
      setRecent(prev => [resp, ...prev].slice(0, 5));
      Alert.alert('Emergency sent', `Request ${resp.id} created`);
      try {
        const prof = await (await import('../services/emergency')).getProfile();
        await createNotification({ userId: prof.userId, title: 'SOS triggered', message: `SOS ${resp.emergencyType} at ${resp.latitude},${resp.longitude}`, type: 'SOS' });
      } catch (e) {
        // ignore notification errors
      }
      // optionally request ambulance for severe events
      try {
        // simple heuristic: request ambulance for keywords
        const wantAmbulance = /cardiac|heart|stroke|unconscious|breath/i.test(emergencyType);
        if (wantAmbulance) {
          await createAmbulanceRequest({ latitude: resp.latitude, longitude: resp.longitude, pickupAddress: resp.address });
        }
      } catch (e) {
        // ignore ambulance failures; surface separate UI in contacts
      }
    } catch (err: any) {
      const message = err?.body || err?.message || 'Failed to create emergency';
      Alert.alert('Error', String(message));
    } finally {
      setLoading(false);
    }
  }

  function renderRecent() {
    if (!recent.length) return <Text style={styles.empty}>No recent emergencies</Text>;
    return recent.map(r => (
      <View key={r.id} style={styles.recentItem}>
        <Text style={styles.recentTitle}>{r.emergencyType}</Text>
        <Text style={styles.recentMeta}>{r.status} • {new Date(r.createdAt).toLocaleString()}</Text>
      </View>
    ));
  }

  return (
    <ScrollView contentContainerStyle={styles.container}>
      <Text style={styles.heading}>Emergency</Text>
      <Text style={styles.sub}>One tap to call for help. Use responsibly.</Text>

      <View style={styles.card}>
        <Text style={styles.label}>Emergency type</Text>
        <TextInput value={emergencyType} onChangeText={setEmergencyType} placeholder="e.g. Cardiac arrest, Severe bleeding" style={styles.input} />

        <Text style={styles.label}>Location (lat / long)</Text>
        <View style={{ flexDirection: 'row', gap: 8 }}>
          <TextInput value={latitude} onChangeText={setLatitude} style={[styles.input, { flex: 1 }]} keyboardType="numeric" />
          <TextInput value={longitude} onChangeText={setLongitude} style={[styles.input, { flex: 1 }]} keyboardType="numeric" />
        </View>
        <View style={{ marginTop: 8 }}>
          <PrimaryButton label="Use device location" variant="ghost" onPress={() => {
            if (!navigator?.geolocation) {
              Alert.alert('Unavailable', 'Device location API is not available.');
              return;
            }
            setLoading(true);
            navigator.geolocation.getCurrentPosition((pos:any) => {
              setLatitude(String(pos.coords.latitude));
              setLongitude(String(pos.coords.longitude));
              setLoading(false);
            }, (err:any) => {
              setLoading(false);
              Alert.alert('Location error', err?.message || 'Failed to get location');
            }, { enableHighAccuracy: true, timeout: 10000, maximumAge: 1000 });
          }} />
        </View>

        <Text style={styles.label}>Address (optional)</Text>
        <TextInput value={address} onChangeText={setAddress} style={styles.input} />

        <View style={{ marginTop: 12 }}>
          <PrimaryButton label="Send SOS" variant="secondary" onPress={handleSOS as any} loading={loading} />
        </View>
      </View>

      <View style={styles.card}>
        <Text style={styles.sectionTitle}>Active request</Text>
        {activeRequest ? (
          <View>
            <Text style={styles.recentTitle}>{activeRequest.emergencyType}</Text>
            <Text style={styles.recentMeta}>Status: {activeRequest.status}</Text>
            <Text style={styles.recentMeta}>Location: {activeRequest.latitude.toFixed(5)}, {activeRequest.longitude.toFixed(5)}</Text>
            {activeRequest.address ? <Text style={styles.recentMeta}>Address: {activeRequest.address}</Text> : null}
            <Text style={styles.recentMeta}>Created: {new Date(activeRequest.createdAt).toLocaleString()}</Text>
            <View style={{ marginTop: 10 }}>
              <PrimaryButton label="Request Ambulance" variant="secondary" onPress={async () => {
                setLoading(true);
                try {
                  await createAmbulanceRequest({ latitude: activeRequest.latitude, longitude: activeRequest.longitude, pickupAddress: activeRequest.address });
                  Alert.alert('Ambulance', 'Ambulance request created (demo).');
                } catch (err:any) {
                  Alert.alert('Ambulance error', String(err?.message || err));
                } finally { setLoading(false); }
              }} />
            </View>
          </View>
        ) : (
          <Text style={styles.empty}>No active request</Text>
        )}
      </View>

      <View style={styles.card}>
        <Text style={styles.sectionTitle}>Recent emergencies</Text>
        {loading ? <ActivityIndicator /> : renderRecent()}
      </View>

      <View style={{ height: 80 }} />
    </ScrollView>
  );
};

const styles = StyleSheet.create({
  container: {
    padding: 20,
    backgroundColor: colors.background,
    gap: 12,
  },
  heading: { fontSize: 28, fontWeight: '800', color: colors.text },
  sub: { color: colors.textMuted },
  card: { backgroundColor: colors.surface, padding: 16, borderRadius: 16, borderWidth: 1, borderColor: colors.border },
  label: { color: colors.textMuted, marginBottom: 6 },
  input: { backgroundColor: colors.surfaceAlt, padding: 10, borderRadius: 10, borderWidth: 1, borderColor: colors.border, color: colors.text, marginBottom: 8 },
  sectionTitle: { fontWeight: '800', color: colors.text, marginBottom: 8 },
  recentItem: { paddingVertical: 8, borderBottomWidth: 1, borderBottomColor: colors.border },
  recentTitle: { color: colors.text, fontWeight: '700' },
  recentMeta: { color: colors.textMuted },
  empty: { color: colors.textMuted },
});

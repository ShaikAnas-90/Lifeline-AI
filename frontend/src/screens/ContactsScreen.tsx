import React, { useEffect, useState } from 'react';
import { View, Text, StyleSheet, ScrollView, TextInput, Alert } from 'react-native';
import { colors } from '../theme/colors';
import { getProfile, addEmergencyContact, removeEmergencyContact } from '../services/emergency';
import { PrimaryButton } from '../components/PrimaryButton';

export const ContactsScreen: React.FC = () => {
  const [loading, setLoading] = useState(false);
  const [contacts, setContacts] = useState<any[]>([]);
  const [name, setName] = useState('');
  const [phone, setPhone] = useState('');
  const [relation, setRelation] = useState('');

  useEffect(() => { loadProfile(); }, []);

  async function loadProfile() {
    setLoading(true);
    try {
      const profile = await getProfile();
      setContacts(profile?.emergencyContacts || []);
    } catch (e:any) { Alert.alert('Error', String(e?.message || e)); }
    finally { setLoading(false); }
  }

  async function handleAdd() {
    if (!name || !phone) return Alert.alert('Validation', 'Name and phone required');
    setLoading(true);
    try {
      const added = await addEmergencyContact({ fullName: name, phoneNumber: phone, relationship: relation });
      setContacts(prev => [added, ...prev]);
      setName(''); setPhone(''); setRelation('');
    } catch (e:any) { Alert.alert('Error', String(e?.message || e)); }
    finally { setLoading(false); }
  }

  async function handleRemove(id:string) {
    Alert.alert('Remove contact', 'Are you sure?', [
      { text:'Cancel', style:'cancel' },
      { text:'Remove', style:'destructive', onPress: async () => {
        setLoading(true);
        try { await removeEmergencyContact(id); setContacts(prev => prev.filter(c=>c.id!==id)); }
        catch(e:any){ Alert.alert('Error', String(e?.message || e)); }
        finally{ setLoading(false); }
      }}
    ]);
  }

  return (
    <ScrollView contentContainerStyle={styles.container}>
      <Text style={styles.heading}>Emergency contacts</Text>
      <Text style={styles.sub}>People who will be notified during an emergency.</Text>

      <View style={styles.form}>
        <TextInput placeholder="Full name" value={name} onChangeText={setName} style={styles.input} />
        <TextInput placeholder="Phone number" value={phone} onChangeText={setPhone} style={styles.input} keyboardType="phone-pad" />
        <TextInput placeholder="Relationship" value={relation} onChangeText={setRelation} style={styles.input} />
        <PrimaryButton label="Add contact" onPress={handleAdd} loading={loading} />
      </View>

      <View style={styles.list}>
        {contacts.map(c => (
          <View key={c.id} style={styles.item}>
            <View style={{ flex: 1 }}>
              <Text style={styles.name}>{c.fullName}</Text>
              <Text style={styles.meta}>{c.phoneNumber} • {c.relationship}</Text>
            </View>
            <PrimaryButton label="Remove" variant="ghost" onPress={() => handleRemove(c.id)} />
          </View>
        ))}
        {contacts.length === 0 && !loading ? <Text style={styles.empty}>No contacts saved</Text> : null}
      </View>
    </ScrollView>
  );
};

const styles = StyleSheet.create({
  container: { padding: 20, backgroundColor: colors.background, gap: 12 },
  heading: { fontSize: 22, fontWeight: '800', color: colors.text },
  sub: { color: colors.textMuted },
  form: { gap: 8, backgroundColor: colors.surface, padding: 12, borderRadius: 12, borderWidth: 1, borderColor: colors.border },
  input: { backgroundColor: colors.surfaceAlt, padding: 10, borderRadius: 8, borderWidth: 1, borderColor: colors.border, color: colors.text },
  list: { gap: 8, marginTop: 12 },
  item: { flexDirection: 'row', alignItems: 'center', backgroundColor: colors.surface, padding: 12, borderRadius: 12, borderWidth: 1, borderColor: colors.border },
  name: { color: colors.text, fontWeight: '700' },
  meta: { color: colors.textMuted, marginTop: 4 },
  empty: { color: colors.textMuted, textAlign: 'center', marginTop: 40 },
});

import { apiJson } from './api';

export type EmergencyRequestCreate = {
  emergencyType: string;
  latitude: number;
  longitude: number;
  address?: string;
};

export type EmergencyResponse = {
  id: string;
  emergencyType: string;
  latitude: number;
  longitude: number;
  address?: string;
  status: 'ACTIVE' | 'RESOLVED' | string;
  createdAt: string;
  resolvedAt?: string;
};

export async function createEmergency(req: EmergencyRequestCreate): Promise<EmergencyResponse> {
  return apiJson('/api/v1/sos', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(req),
  });
}

export async function listEmergencies(): Promise<EmergencyResponse[]> {
  return apiJson('/api/v1/sos');
}

export async function getEmergency(id: string): Promise<EmergencyResponse> {
  return apiJson(`/api/v1/sos/${id}`);
}

export async function resolveEmergency(id: string): Promise<EmergencyResponse> {
  return apiJson(`/api/v1/sos/${id}/resolve`, { method: 'PATCH' });
}

export async function getProtocols() {
  return apiJson('/api/v1/protocols');
}

export async function getProfile() {
  return apiJson('/api/v1/users/profile');
}

export type AmbulanceRequestCreate = {
  latitude: number;
  longitude: number;
  pickupAddress?: string;
  notes?: string;
};

export async function createAmbulanceRequest(req: AmbulanceRequestCreate) {
  return apiJson('/api/v1/ambulance', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(req),
  });
}

export async function listAmbulanceRequests() {
  return apiJson('/api/v1/ambulance');
}

export async function getHospitals() {
  return apiJson('/api/v1/hospitals');
}

export async function createNotification(payload: { userId: string; title: string; message: string; type: 'SOS' | 'GENERAL' | 'MEDICINE' | 'APPOINTMENT' | 'PRESCRIPTION' }) {
  return apiJson('/api/notifications', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload),
  });
}

export async function addEmergencyContact(contact: { fullName: string; phoneNumber: string; relationship?: string }) {
  return apiJson('/api/v1/users/contacts', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(contact),
  });
}

export async function removeEmergencyContact(contactId: string) {
  return apiJson(`/api/v1/users/contacts/${contactId}`, { method: 'DELETE' });
}

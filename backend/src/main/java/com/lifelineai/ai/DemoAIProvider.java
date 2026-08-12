package com.lifelineai.ai;

import java.util.Locale;

public class DemoAIProvider implements AIProvider {
    @Override
    public String chat(String conversationId, String message) {
        String m = message == null ? "" : message.toLowerCase(Locale.ROOT);
        if (m.contains("chest") || m.contains("chest pain") || m.contains("heart")) {
            return "{\"severity\":\"high\",\"urgency\":\"immediate\",\"immediate_actions\":[\"Call emergency services immediately\",\"Have the person sit and rest\",\"If unresponsive start CPR if trained\"],\"avoid\":[\"Giving medications unless prescribed by a professional\"],\"when_to_call_emergency_services\":\"If chest pain persists, worsens, or is accompanied by breathlessness or sweating\",\"source\":\"protocol:cardiac\"}";
        }
        if (m.contains("bleed") || m.contains("bleeding") || m.contains("severe bleed")) {
            return "{\"severity\":\"high\",\"urgency\":\"immediate\",\"immediate_actions\":[\"Apply direct pressure to the wound\",\"Elevate the injured part if possible\",\"Do not remove embedded objects\"],\"avoid\":[\"Applying tourniquets unless trained and required\"],\"when_to_call_emergency_services\":\"If bleeding cannot be controlled within minutes or person is losing consciousness\",\"source\":\"protocol:bleeding\"}";
        }
        if (m.contains("burn")) {
            return "{\"severity\":\"medium\",\"urgency\":\"soon\",\"immediate_actions\":[\"Cool the burn under running water for 10-20 minutes\",\"Cover with sterile non-adhesive dressing\"],\"avoid\":[\"Applying ice directly\",\"Breaking blisters\"],\"when_to_call_emergency_services\":\"If burn is large, deep, or involves face/hands/genitals\",\"source\":\"protocol:burns\"}";
        }
        if (m.contains("choke") || m.contains("choking")) {
            return "{\"severity\":\"high\",\"urgency\":\"immediate\",\"immediate_actions\":[\"If the person can cough encourage coughing\",\"If cannot breathe, perform abdominal thrusts (Heimlich) if trained\",\"Call emergency services if airway not cleared\"],\"avoid\":[\"Slapping the back of an unconscious person\"],\"when_to_call_emergency_services\":\"If airway remains blocked or person becomes unresponsive\",\"source\":\"protocol:choking\"}";
        }
        if (m.contains("stroke") || (m.contains("face") && m.contains("arm") && m.contains("speech"))) {
            return "{\"severity\":\"high\",\"urgency\":\"immediate\",\"immediate_actions\":[\"Use FAST: Face, Arm, Speech, Time\",\"Call emergency services immediately\"],\"avoid\":[\"Giving fluids or medications without advice\"],\"when_to_call_emergency_services\":\"Any sudden weakness, drooping face, or speech difficulty\",\"source\":\"protocol:stroke\"}";
        }
        return "{\"severity\":\"unknown\",\"urgency\":\"assess\",\"immediate_actions\":[\"Check scene safety\",\"Call emergency services if life-threatening signs\"],\"avoid\":[],\"when_to_call_emergency_services\":\"If in doubt call local emergency services\",\"source\":\"protocol:general\",\"note\":\"This is a deterministic demo response. Replace with live AI provider for richer guidance.\"}";
    }
}

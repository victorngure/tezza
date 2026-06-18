package com.tezza.gatewayservice.shared.utils;

import com.tezza.gatewayservice.saga.ussdservice.model.UssdSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UssdInputTempData {

    private final Logger logger = LoggerFactory.getLogger(UssdInputTempData.class);

    public String getTempValue(UssdSession session, String key) {
        if (session == null || key == null) return null;
        String stored = session.getUssdTempData();
        if (stored == null || stored.isEmpty()) return null;
        // split on commas, pipes or semicolons to be tolerant of formats like "a=1,b=2" or "a=1|b=2"
        String[] parts = stored.split("[,|;]+");
        for (String p : parts) {
            String part = p.trim();
            if (part.isEmpty()) continue;
            int idx = part.indexOf('=');
            if (idx <= 0) continue;
            String k = part.substring(0, idx).trim();
            if (k.equalsIgnoreCase(key)) {
                return part.substring(idx + 1);
            }
        }

        // fallback: if stored itself is numeric, return it when looking for amount or tries
        String s = stored.trim();
        if (s.matches("^\\d+$")) return s;

        return null;
    }

    public void setTempValue(UssdSession session, String key, String value) {
        if (session == null || key == null) return;
        String stored = session.getUssdTempData();
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        boolean replaced = false;
        if (stored != null && !stored.isEmpty()) {
            String[] pairs = stored.split("[,|;]+");
            for (String p : pairs) {
                String part = p.trim();
                if (part.isEmpty()) continue;
                int idx = part.indexOf('=');
                if (idx <= 0) {
                    if (!first) sb.append(',');
                    sb.append(part);
                    first = false;
                    continue;
                }
                String k = part.substring(0, idx).trim();
                if (k.equalsIgnoreCase(key)) {
                    // replace or remove
                    if (value != null) {
                        if (!first) sb.append(',');
                        sb.append(k).append('=').append(value);
                        first = false;
                    }
                    replaced = true;
                } else {
                    if (!first) sb.append(',');
                    sb.append(part);
                    first = false;
                }
            }
        }
        if (!replaced && value != null) {
            if (!first) sb.append(',');
            sb.append(key).append('=').append(value);
        }
        String result = sb.length() == 0 ? null : sb.toString();
        session.setUssdTempData(result);
        // debug: log tempData after change to help trace missing keys
        try {
            logger.debug("TEMPDATA updated for sessionId={} -> {}", session == null ? null : session.getSessionId(), result);
        } catch (Exception ignored) {}
    }

    public void removeTempValue(UssdSession session, String key) {
        setTempValue(session, key, null);
    }

}

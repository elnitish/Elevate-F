package org.elevate.elevategui.common.backend;

import java.util.prefs.Preferences;

public class SessionManager {

    private static final Preferences prefs = Preferences.userNodeForPackage(SessionManager.class);
    private static String SESSION_KEY = "session_Key";

    public static void setSessionKey(String sessionKey) {
        prefs.put(SESSION_KEY, sessionKey);
    }

    public static String getSessionKey() {
        return  prefs.get(SESSION_KEY, null);
    }

    public static void clearSessionKey() {
        prefs.remove(SESSION_KEY);
    }
}

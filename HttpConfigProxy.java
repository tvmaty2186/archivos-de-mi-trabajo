package com.aliyun.sls.android.producer;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpConfigProxy {
    private static final Map<String, String> PLUGIN_USER_AGENTS = new LinkedHashMap();

    static {
        addPluginUserAgent("sls-android-sdk", BuildConfig.VERSION_NAME);
    }

    private HttpConfigProxy() {
    }

    public static void addPluginUserAgent(String str, String str2) {
        PLUGIN_USER_AGENTS.put(str, str2);
    }

    public static String getUserAgent() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : PLUGIN_USER_AGENTS.entrySet()) {
            sb.append(entry.getKey());
            sb.append("/");
            sb.append(entry.getValue());
            sb.append(";");
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static void removePluginUserAgent(String str) {
        PLUGIN_USER_AGENTS.remove(str);
    }
}

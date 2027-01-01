package io.opencensus.common;

import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public enum ServerStatsFieldEnums$Id {
    SERVER_STATS_LB_LATENCY_ID(0),
    SERVER_STATS_SERVICE_LATENCY_ID(1),
    SERVER_STATS_TRACE_OPTION_ID(2);

    private static final TreeMap<Integer, ServerStatsFieldEnums$Id> map = new TreeMap<>();
    private final int value;

    static {
        for (ServerStatsFieldEnums$Id serverStatsFieldEnums$Id : values()) {
            map.put(Integer.valueOf(serverStatsFieldEnums$Id.value), serverStatsFieldEnums$Id);
        }
    }

    ServerStatsFieldEnums$Id(int i2) {
        this.value = i2;
    }

    public static ServerStatsFieldEnums$Id valueOf(int i2) {
        return map.get(Integer.valueOf(i2));
    }

    public int value() {
        return this.value;
    }
}

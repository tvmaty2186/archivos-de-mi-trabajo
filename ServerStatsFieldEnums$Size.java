package io.opencensus.common;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum ServerStatsFieldEnums$Size {
    SERVER_STATS_LB_LATENCY_SIZE(8),
    SERVER_STATS_SERVICE_LATENCY_SIZE(8),
    SERVER_STATS_TRACE_OPTION_SIZE(1);

    private final int value;

    ServerStatsFieldEnums$Size(int i2) {
        this.value = i2;
    }

    public int value() {
        return this.value;
    }
}

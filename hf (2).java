package io.adjoe.core.net;

import io.adjoe.sdk.TelemetryConfig;
import io.adjoe.storage.Storage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hf {
    public final Storage a;
    public TelemetryConfig b;

    public hf(Storage storage) {
        storage.getClass();
        this.a = storage;
        this.b = (TelemetryConfig) storage.getObject("telemetry_config", TelemetryConfig.class, false);
    }
}

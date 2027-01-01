package io.adjoe.core.net;

import io.adjoe.monitoring.SDKMonitoringRemoteConfigProvider;
import io.adjoe.sdk.TelemetryConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fa implements SDKMonitoringRemoteConfigProvider {
    public final hf a;

    public fa(hf hfVar) {
        hfVar.getClass();
        this.a = hfVar;
    }

    @Override // io.adjoe.monitoring.SDKMonitoringRemoteConfigProvider
    public final boolean getEnableSDKMetrics() {
        Boolean bool;
        TelemetryConfig telemetryConfig = this.a.b;
        if (telemetryConfig == null || (bool = telemetryConfig.a) == null) {
            return false;
        }
        return bool.booleanValue();
    }
}

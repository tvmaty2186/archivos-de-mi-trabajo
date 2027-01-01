package io.adjoe.core.net;

import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import io.adjoe.sdk.TelemetryConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class da implements SDKLoggingRemoteConfigProvider {
    public final hf a;

    public da(hf hfVar) {
        hfVar.getClass();
        this.a = hfVar;
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final boolean getEnableForceSendLogsEscalation() {
        Boolean bool;
        TelemetryConfig telemetryConfig = this.a.b;
        if (telemetryConfig == null || (bool = telemetryConfig.d) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final boolean getEnableSDKLogs() {
        Boolean bool;
        TelemetryConfig telemetryConfig = this.a.b;
        if (telemetryConfig == null || (bool = telemetryConfig.b) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final boolean getEnableSoftwareLogging() {
        Boolean bool;
        TelemetryConfig telemetryConfig = this.a.b;
        if (telemetryConfig == null || (bool = telemetryConfig.c) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final String getLogsPublicKey() {
        TelemetryConfig telemetryConfig = this.a.b;
        if (telemetryConfig != null) {
            return telemetryConfig.f3088h;
        }
        return null;
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final String getMinimalEscalationLogsLevel() {
        TelemetryConfig telemetryConfig = this.a.b;
        if (telemetryConfig != null) {
            return telemetryConfig.g;
        }
        return null;
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final String getMinimalLogsLevel() {
        TelemetryConfig telemetryConfig = this.a.b;
        if (telemetryConfig != null) {
            return telemetryConfig.f;
        }
        return null;
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final int getStackTraceMaxDepth() {
        Integer num;
        TelemetryConfig telemetryConfig = this.a.b;
        if (telemetryConfig == null || (num = telemetryConfig.e) == null) {
            return 3;
        }
        return num.intValue();
    }
}

package io.adjoe.core.net;

import android.os.Build;
import io.adjoe.internal.SDKInfoProvider;
import io.adjoe.monitoring.SDKMonitoringMetadataProvider;
import io.adjoe.utils.DeviceInfoProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ea implements SDKMonitoringMetadataProvider {
    public final SDKInfoProvider a;
    public final DeviceInfoProvider b;
    public final cf c;

    public ea(SDKInfoProvider sDKInfoProvider, DeviceInfoProvider deviceInfoProvider, cf cfVar) {
        sDKInfoProvider.getClass();
        deviceInfoProvider.getClass();
        cfVar.getClass();
        this.a = sDKInfoProvider;
        this.b = deviceInfoProvider;
        this.c = cfVar;
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getOSVersion() {
        this.b.getOSVersion();
        return Build.VERSION.RELEASE;
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getPlatform() {
        return "Android";
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getSDKHash() {
        return (String) this.c.a("h", String.class, null);
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getSDKVersion() {
        this.a.getClass();
        return "4.5.2";
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getWrapper() {
        String strA = ge.a();
        return strA == null ? "Java" : strA;
    }
}

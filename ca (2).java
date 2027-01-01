package io.adjoe.core.net;

import android.os.Build;
import io.adjoe.internal.SDKInfoProvider;
import io.adjoe.logging.SDKLoggingMetadataProvider;
import io.adjoe.passkey.PasskeyData;
import io.adjoe.utils.ApplicationInfoProvider;
import io.adjoe.utils.DeviceInfoProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ca implements SDKLoggingMetadataProvider {
    public final ApplicationInfoProvider a;
    public final SDKInfoProvider b;
    public final DeviceInfoProvider c;
    public final cf d;
    public final i7 e;

    public ca(ApplicationInfoProvider applicationInfoProvider, SDKInfoProvider sDKInfoProvider, DeviceInfoProvider deviceInfoProvider, cf cfVar, i7 i7Var) {
        applicationInfoProvider.getClass();
        sDKInfoProvider.getClass();
        deviceInfoProvider.getClass();
        cfVar.getClass();
        i7Var.getClass();
        this.a = applicationInfoProvider;
        this.b = sDKInfoProvider;
        this.c = deviceInfoProvider;
        this.d = cfVar;
        this.e = i7Var;
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getAppID() {
        return this.a.getCurrentPackageName();
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getDeviceID() {
        return (String) this.d.a("c", String.class, null);
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getDeviceModel() {
        this.c.getDeviceModel();
        return Build.MODEL;
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getExternalUserUUID() {
        return (String) this.d.a("g", String.class, null);
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getOSVersion() {
        this.c.getOSVersion();
        return Build.VERSION.RELEASE;
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getPlatform() {
        return "Android";
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getRewardsConnectUUID() {
        PasskeyData passkeyData = this.e.b;
        if (passkeyData != null) {
            return passkeyData.getUuid();
        }
        return null;
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getSDKHash() {
        return (String) this.d.a("h", String.class, null);
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getSDKVersion() {
        this.b.getClass();
        return "4.5.2";
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getUserUUID() {
        return (String) this.d.a("f", String.class, null);
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getWrapper() {
        String strA = ge.a();
        return strA == null ? "Java" : strA;
    }
}

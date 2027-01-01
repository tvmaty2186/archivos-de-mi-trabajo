package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.impl.data.WebViewInitData;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzef {
    static final zzqx zza = zzqx.zzc("IABTCF_AddtlConsent", "String", "IABTCF_gdprApplies", "Number", AndroidTcfDataSource.TCF_TCSTRING_KEY, "String", "IABUSPrivacy_String", "String", "IABGPP_HDR_GppString", "String", "IABGPP_GppSID", "String");
    private final boolean zzb;
    private final zzqx zzc;

    private zzef(zzqx zzqxVar, boolean z) {
        this.zzc = zzqxVar;
        this.zzb = z;
    }

    public static zzef zza(WebViewInitData.JavaScriptNativeBridgeInitData javaScriptNativeBridgeInitData) {
        Map<String, String> map;
        zzqx zzqxVarZzd = zza;
        WebViewInitData.JavaScriptNativeBridgeInitData.ConsentSettingsConfig consentSettingsConfig = javaScriptNativeBridgeInitData.consentSettingsConfig;
        if (consentSettingsConfig != null && (map = consentSettingsConfig.consentKeyTypes) != null) {
            zzqxVarZzd = zzqx.zzd(map);
        }
        Boolean bool = javaScriptNativeBridgeInitData.disableJsIdLessEvaluation;
        boolean z = true;
        if (bool != null && bool.booleanValue()) {
            z = false;
        }
        return new zzef(zzqxVarZzd, z);
    }

    public final /* synthetic */ boolean zzb() {
        return this.zzb;
    }

    public final /* synthetic */ zzqx zzc() {
        return this.zzc;
    }
}

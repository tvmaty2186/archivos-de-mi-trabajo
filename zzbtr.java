package com.google.android.gms.internal.ads;

import defpackage.dv9;
import defpackage.js1;
import defpackage.v10;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzbtr extends zzbuc, zzbtq {
    @Override // com.google.android.gms.internal.ads.zzbuc
    void zza(String str);

    @Override // com.google.android.gms.internal.ads.zzbuc
    default void zzb(String str, JSONObject jSONObject) {
        zzc(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    default void zzc(String str, String str2) {
        zza(v10.j(new StringBuilder(js1.d(1, String.valueOf(str2).length(), str) + 2), str, "(", str2, ");"));
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    default void zzd(String str, JSONObject jSONObject) {
        StringBuilder sbO = dv9.o("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        String string = sbO.toString();
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Dispatching AFMA event: ".concat(string));
        zza(sbO.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    default void zze(String str, Map map) {
        try {
            zzd(str, com.google.android.gms.ads.internal.client.zzay.zza().zzm(map));
        } catch (JSONException unused) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not convert parameters to JSON.");
        }
    }
}

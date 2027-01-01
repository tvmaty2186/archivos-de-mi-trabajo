package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzepi implements zzenf {
    private final zzdyn zza;

    public zzepi(zzdyn zzdynVar) {
        this.zza = zzdynVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenf
    @Nullable
    public final zzeng zza(String str, JSONObject jSONObject) throws zzfmq {
        return new zzeng(this.zza.zza(str, jSONObject), new zzeos(), str);
    }
}

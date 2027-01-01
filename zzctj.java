package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzctj implements zzcsz {
    private final zzeec zza;

    public zzctj(zzeec zzeecVar) {
        this.zza = zzeecVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcsz
    public final void zza(JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkS)).booleanValue()) {
            this.zza.zzp(jSONObject);
        }
    }
}

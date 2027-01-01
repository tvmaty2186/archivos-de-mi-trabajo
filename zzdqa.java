package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdqa {
    private final JSONObject zza;
    private final zzdwi zzb;

    @Nullable
    private final com.google.android.gms.ads.internal.zzb zzc;

    @Nullable
    private final zzcer zzd;

    public zzdqa(JSONObject jSONObject, zzdwi zzdwiVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzcer zzcerVar) {
        this.zza = jSONObject;
        this.zzb = zzdwiVar;
        this.zzc = zzbVar;
        this.zzd = zzcerVar;
    }

    @Nullable
    public final com.google.android.gms.ads.internal.zzb zza() {
        return this.zzc;
    }

    @Nullable
    public final zzcer zzb() {
        return this.zzd;
    }

    public final JSONObject zzc() {
        return this.zza;
    }

    public final zzdwi zzd() {
        return this.zzb;
    }
}

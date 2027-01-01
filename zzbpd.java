package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbpd {
    private final com.google.android.gms.ads.formats.zze zza;

    @Nullable
    private final com.google.android.gms.ads.formats.zzd zzb;

    @Nullable
    private zzbny zzc;

    public zzbpd(com.google.android.gms.ads.formats.zze zzeVar, @Nullable com.google.android.gms.ads.formats.zzd zzdVar) {
        this.zza = zzeVar;
        this.zzb = zzdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final synchronized zzbny zze(zzbnx zzbnxVar) {
        zzbny zzbnyVar = this.zzc;
        if (zzbnyVar != null) {
            return zzbnyVar;
        }
        zzbny zzbnyVar2 = new zzbny(zzbnxVar);
        this.zzc = zzbnyVar2;
        return zzbnyVar2;
    }

    public final zzbok zza() {
        return new zzbpc(this, null);
    }

    @Nullable
    public final zzboh zzb() {
        if (this.zzb == null) {
            return null;
        }
        return new zzbpb(this, null);
    }

    public final /* synthetic */ com.google.android.gms.ads.formats.zze zzc() {
        return this.zza;
    }

    public final /* synthetic */ com.google.android.gms.ads.formats.zzd zzd() {
        return this.zzb;
    }
}

package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfiy implements zzfjh {
    private final zzfjh zza;

    @Nullable
    private zzddk zzb;

    public zzfiy(zzfjh zzfjhVar) {
        this.zza = zzfjhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    @Nullable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzddk zzd() {
        return this.zzb;
    }

    public final synchronized zu5 zzb(zzfji zzfjiVar, zzfjg zzfjgVar, @Nullable zzddk zzddkVar) {
        zzcch zzcchVar;
        this.zzb = zzddkVar;
        if (zzddkVar == null || (zzcchVar = zzfjiVar.zza) == null) {
            return ((zzfix) this.zza).zzb(zzfjiVar, zzfjgVar, zzddkVar);
        }
        zzdac zzdacVarZza = zzddkVar.zza();
        return zzdacVarZza.zzc(zzdacVarZza.zza(zzheh.zza(zzcchVar)));
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* bridge */ /* synthetic */ zu5 zzc(zzfji zzfjiVar, zzfjg zzfjgVar, @Nullable Object obj) {
        return zzb(zzfjiVar, zzfjgVar, null);
    }
}

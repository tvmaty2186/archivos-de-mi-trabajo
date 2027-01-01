package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfix implements zzfjh {

    @Nullable
    private zzddk zza;

    @Override // com.google.android.gms.internal.ads.zzfjh
    @Nullable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzddk zzd() {
        return this.zza;
    }

    public final synchronized zu5 zzb(zzfji zzfjiVar, zzfjg zzfjgVar, @Nullable zzddk zzddkVar) {
        zzdac zzdacVarZza;
        try {
            if (zzddkVar != null) {
                this.zza = zzddkVar;
            } else {
                this.zza = (zzddk) zzfjgVar.zza(zzfjiVar.zzb).zzh();
            }
            zzdacVarZza = this.zza.zza();
        } catch (Throwable th) {
            throw th;
        }
        return zzdacVarZza.zzc(zzdacVarZza.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* bridge */ /* synthetic */ zu5 zzc(zzfji zzfjiVar, zzfjg zzfjgVar, @Nullable Object obj) {
        return zzb(zzfjiVar, zzfjgVar, null);
    }
}

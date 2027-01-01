package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzetq implements zzevc {
    final /* synthetic */ zzetr zza;

    public zzetq(zzetr zzetrVar) {
        Objects.requireNonNull(zzetrVar);
        this.zza = zzetrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final void zza() {
        zzetr zzetrVar = this.zza;
        synchronized (zzetrVar) {
            zzetrVar.zzN(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzetr zzetrVar = this.zza;
        zzcwq zzcwqVar = (zzcwq) obj;
        synchronized (zzetrVar) {
            try {
                if (zzetrVar.zzM() != null) {
                    if (zzcwqVar.zzo() != null && zzetrVar.zzM().zzo() != null) {
                        zzcwqVar.zzo().zzb(zzetrVar.zzM().zzo().zza());
                    }
                    zzetrVar.zzM().zzd();
                }
                zzetrVar.zzN(zzcwqVar);
                zzetrVar.zzM().zzj();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

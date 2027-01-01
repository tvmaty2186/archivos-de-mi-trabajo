package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzejc implements zzhed {
    final /* synthetic */ zzcbq zza;
    final /* synthetic */ zzcbz zzb;

    public zzejc(zzejt zzejtVar, zzcbz zzcbzVar, zzcbq zzcbqVar) {
        this.zzb = zzcbzVar;
        this.zza = zzcbqVar;
        Objects.requireNonNull(zzejtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzcbz zzcbzVar = this.zzb;
        if (zzcbzVar != null) {
            try {
                zzcbzVar.zzf(com.google.android.gms.ads.internal.util.zzba.zza(th));
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcbz zzcbzVar = this.zzb;
        String str = (String) obj;
        if (zzcbzVar != null) {
            try {
                zzcbzVar.zze(str, this.zza);
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e);
            }
        }
    }
}

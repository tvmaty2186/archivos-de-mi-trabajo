package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfvm implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ com.google.android.gms.ads.internal.client.zzdx zzb;
    final /* synthetic */ zzfvw zzc;

    public zzfvm(zzfvw zzfvwVar, long j, com.google.android.gms.ads.internal.client.zzdx zzdxVar) {
        this.zza = j;
        this.zzb = zzdxVar;
        Objects.requireNonNull(zzfvwVar);
        this.zzc = zzfvwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfvw zzfvwVar = this.zzc;
        if (zzfvwVar.zzN() != null) {
            long j = this.zza;
            String strZzV = zzfvw.zzV(this.zzb);
            int iZzs = zzfvwVar.zzs();
            int iZzt = zzfvwVar.zzt();
            String strZzM = zzfvwVar.zzM();
            zzfvwVar.zzN().zzi(j, strZzV, zzfvwVar.zzP(), iZzs, iZzt, strZzM);
        }
    }
}

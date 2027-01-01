package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfg {
    final /* synthetic */ zzfh zza;
    private final int zzb;
    private int zzc;
    private boolean zzd;
    private long zze;

    public zzfg(zzfh zzfhVar, int i2) {
        Objects.requireNonNull(zzfhVar);
        this.zza = zzfhVar;
        this.zzb = i2;
    }

    public final void zza() {
        zzfh zzfhVar = this.zza;
        int iZzi = zzfhVar.zzd().zzi();
        if (!zzfhVar.zzd().zzk() || zzfhVar.zzd().zzh() == 1 || zzfhVar.zzd().zzh() == 4 || iZzi == 0 || iZzi == 1) {
            if (this.zzd) {
                zzfhVar.zzg().zzk(4);
            }
            this.zzd = false;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzd && this.zzc == iZzi) {
            long j = jElapsedRealtime - this.zze;
            int i2 = this.zzb;
            if (j >= i2) {
                zzfhVar.zze().zza(new zzfi(4, i2));
                return;
            }
            return;
        }
        this.zzd = true;
        this.zze = jElapsedRealtime;
        this.zzc = iZzi;
        zzfhVar.zzg().zzk(4);
        zzfhVar.zzg().zzi(4, this.zzb);
    }
}

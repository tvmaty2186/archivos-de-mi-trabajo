package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfc {
    final /* synthetic */ zzfh zza;
    private final int zzb;

    @Nullable
    private Object zzc;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private long zzi;

    public zzfc(zzfh zzfhVar, int i2) {
        Objects.requireNonNull(zzfhVar);
        this.zza = zzfhVar;
        this.zzb = i2;
    }

    public final void zza() {
        zzfh zzfhVar = this.zza;
        if (zzfhVar.zzd().zzh() != 2 || !zzfhVar.zzd().zzk() || zzfhVar.zzd().zzi() != 0) {
            if (this.zzh) {
                zzfhVar.zzg().zzk(1);
            }
            this.zzh = false;
            return;
        }
        zzbf zzbfVarZzq = zzfhVar.zzd().zzq();
        Object objZzf = zzbfVarZzq.zzg() ? null : zzbfVarZzq.zzf(zzfhVar.zzd().zzr());
        zzbb zzbbVarZzd = zzfhVar.zzd();
        zzbb zzbbVarZzd2 = zzfhVar.zzd();
        zzbb zzbbVarZzd3 = zzfhVar.zzd();
        zzbb zzbbVarZzd4 = zzfhVar.zzd();
        int iZzy = zzbbVarZzd.zzy();
        int iZzz = zzbbVarZzd2.zzz();
        long jZzv = zzbbVarZzd3.zzv();
        long jMax = Math.max(0L, zzfhVar.zzd().zzw() - Math.max(0L, jZzv - zzbbVarZzd4.zzu()));
        if (objZzf != null && iZzy == -1) {
            zzbfVarZzq.zzo(objZzf, zzfhVar.zzf());
            jZzv -= zzfq.zzs(0L);
            iZzy = -1;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzh && Objects.equals(objZzf, this.zzc) && iZzy == this.zzd && iZzz == this.zze && jZzv == this.zzf && jMax == this.zzg) {
            long j = jElapsedRealtime - this.zzi;
            int i2 = this.zzb;
            if (j >= i2) {
                zzfhVar.zze().zza(new zzfi(1, i2));
                return;
            }
            return;
        }
        this.zzh = true;
        this.zzi = jElapsedRealtime;
        this.zzc = objZzf;
        this.zzd = iZzy;
        this.zze = iZzz;
        this.zzf = jZzv;
        this.zzg = jMax;
        zzfhVar.zzg().zzk(1);
        zzfhVar.zzg().zzi(1, this.zzb);
    }
}

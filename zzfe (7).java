package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfe {
    final /* synthetic */ zzfh zza;
    private final int zzb;

    @Nullable
    private Object zzc;
    private int zzd;
    private int zze;
    private long zzf;
    private boolean zzg;
    private long zzh;

    public zzfe(zzfh zzfhVar, int i2) {
        Objects.requireNonNull(zzfhVar);
        this.zza = zzfhVar;
        this.zzb = i2;
    }

    public final void zza() {
        zzfh zzfhVar = this.zza;
        if (!zzfhVar.zzd().zza()) {
            if (this.zzg) {
                zzfhVar.zzg().zzk(2);
            }
            this.zzg = false;
            return;
        }
        zzbf zzbfVarZzq = zzfhVar.zzd().zzq();
        Object objZzf = zzbfVarZzq.zzg() ? null : zzbfVarZzq.zzf(zzfhVar.zzd().zzr());
        zzbb zzbbVarZzd = zzfhVar.zzd();
        zzbb zzbbVarZzd2 = zzfhVar.zzd();
        zzbb zzbbVarZzd3 = zzfhVar.zzd();
        int iZzy = zzbbVarZzd.zzy();
        int iZzz = zzbbVarZzd2.zzz();
        long jZzu = zzbbVarZzd3.zzu();
        if (objZzf != null && iZzy == -1) {
            zzbfVarZzq.zzo(objZzf, zzfhVar.zzf());
            jZzu -= zzfq.zzs(0L);
            iZzy = -1;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzg && Objects.equals(objZzf, this.zzc) && iZzy == this.zzd && iZzz == this.zze && jZzu == this.zzf) {
            long j = jElapsedRealtime - this.zzh;
            int i2 = this.zzb;
            if (j >= i2) {
                zzfhVar.zze().zza(new zzfi(2, i2));
                return;
            }
            return;
        }
        this.zzg = true;
        this.zzh = jElapsedRealtime;
        this.zzc = objZzf;
        this.zzd = iZzy;
        this.zze = iZzz;
        this.zzf = jZzu;
        zzfhVar.zzg().zzk(2);
        zzfhVar.zzg().zzi(2, this.zzb);
    }
}

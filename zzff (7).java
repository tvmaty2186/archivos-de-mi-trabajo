package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzff {
    final /* synthetic */ zzfh zza;
    private final int zzb;

    @Nullable
    private Object zzc;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;

    public zzff(zzfh zzfhVar, int i2) {
        Objects.requireNonNull(zzfhVar);
        this.zza = zzfhVar;
        this.zzb = i2;
    }

    public final void zza() {
        long jZzt;
        zzfh zzfhVar = this.zza;
        zzbf zzbfVarZzq = zzfhVar.zzd().zzq();
        Object objZzf = zzbfVarZzq.zzg() ? null : zzbfVarZzq.zzf(zzfhVar.zzd().zzr());
        zzbb zzbbVarZzd = zzfhVar.zzd();
        zzbb zzbbVarZzd2 = zzfhVar.zzd();
        zzbb zzbbVarZzd3 = zzfhVar.zzd();
        int iZzy = zzbbVarZzd.zzy();
        int iZzz = zzbbVarZzd2.zzz();
        long jZzu = zzbbVarZzd3.zzu();
        if (objZzf == null || iZzy != -1) {
            jZzt = iZzy != -1 ? zzfhVar.zzd().zzt() : -9223372036854775807L;
        } else {
            zzbfVarZzq.zzo(objZzf, zzfhVar.zzf());
            jZzu -= zzfq.zzs(0L);
            jZzt = zzfq.zzs(zzfhVar.zzf().zzd);
            iZzy = -1;
        }
        boolean zZza = zzfhVar.zzd().zza();
        if (!zZza || jZzt == C.TIME_UNSET || jZzu < jZzt) {
            zzfhVar.zzg().zzk(3);
            if (zZza && jZzt != C.TIME_UNSET) {
                zzfhVar.zzg().zzi(3, (int) Math.ceil((jZzt - jZzu) / zzfhVar.zzd().zzn().zzb));
            }
            this.zzf = false;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzf && Objects.equals(objZzf, this.zzc) && iZzy == this.zzd && iZzz == this.zze) {
            long j = jElapsedRealtime - this.zzg;
            int i2 = this.zzb;
            if (j >= i2) {
                zzfhVar.zze().zza(new zzfi(3, i2));
                return;
            }
            return;
        }
        this.zzf = true;
        this.zzg = jElapsedRealtime;
        this.zzc = objZzf;
        this.zzd = iZzy;
        this.zze = iZzz;
        zzfhVar.zzg().zzk(3);
        zzfhVar.zzg().zzi(3, this.zzb);
    }
}

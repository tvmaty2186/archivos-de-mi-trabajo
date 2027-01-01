package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.y02;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbd {

    @Nullable
    public Object zza;

    @Nullable
    public Object zzb;
    public int zzc;
    public long zzd;
    public long zze;
    public boolean zzf;
    public zzc zzg = zzc.zza;

    static {
        String str = zzfq.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbd.class.equals(obj.getClass())) {
            zzbd zzbdVar = (zzbd) obj;
            if (Objects.equals(this.zza, zzbdVar.zza) && Objects.equals(this.zzb, zzbdVar.zzb) && this.zzc == zzbdVar.zzc && this.zzd == zzbdVar.zzd && this.zzf == zzbdVar.zzf && Objects.equals(this.zzg, zzbdVar.zzg)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.zza;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.zzb;
        int iB = y02.b(iHashCode, 217, 31, obj2 != null ? obj2.hashCode() : 0, 31) + this.zzc;
        long j = this.zzd;
        return this.zzg.hashCode() + (((((iB * 31) + ((int) (j ^ (j >>> 32)))) * 961) + (this.zzf ? 1 : 0)) * 31);
    }

    public final zzbd zza(@Nullable Object obj, @Nullable Object obj2, int i2, long j, long j2, zzc zzcVar, boolean z) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = i2;
        this.zzd = j;
        this.zze = 0L;
        this.zzg = zzcVar;
        this.zzf = z;
        return this;
    }

    public final int zzb() {
        int i2 = this.zzg.zzb;
        return 0;
    }

    public final long zzc(int i2) {
        long j = this.zzg.zza(i2).zza;
        return 0L;
    }

    public final int zzd(int i2) {
        return this.zzg.zza(i2).zza(-1);
    }

    public final int zze(long j) {
        this.zzg.zza(-1);
        return -1;
    }

    public final int zzf(long j) {
        return -1;
    }

    public final int zzg(int i2) {
        return this.zzg.zza(i2).zzb;
    }

    public final long zzh(int i2, int i3) {
        zza zzaVarZza = this.zzg.zza(i2);
        return zzaVarZza.zzb != -1 ? zzaVarZza.zzf[i3] : C.TIME_UNSET;
    }

    public final long zzi() {
        long j = this.zzg.zzc;
        return 0L;
    }

    public final boolean zzj(int i2) {
        boolean z = this.zzg.zza(i2).zzj;
        return false;
    }
}

package com.google.android.gms.internal.ads;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzna {
    private static final zzxt zzv = new zzxt(new Object(), -1);
    public final zzbf zza;
    public final zzxt zzb;
    public final long zzc;
    public final long zzd;
    public final int zze;

    @Nullable
    public final zzjr zzf;
    public final boolean zzg;
    public final zzzx zzh;
    public final zzabs zzi;
    public final List zzj;
    public final zzxt zzk;
    public final boolean zzl;
    public final int zzm;
    public final int zzn;
    public final zzav zzo;
    public final boolean zzq;
    public volatile long zzr;
    public volatile long zzs;
    public volatile long zzt;
    public volatile long zzu;
    private volatile long zzw = 0;
    public final boolean zzp = false;

    public zzna(zzbf zzbfVar, zzxt zzxtVar, long j, long j2, int i2, @Nullable zzjr zzjrVar, boolean z, zzzx zzzxVar, zzabs zzabsVar, List list, zzxt zzxtVar2, boolean z2, int i3, int i4, zzav zzavVar, long j3, long j4, long j5, long j6, boolean z3, boolean z4) {
        this.zza = zzbfVar;
        this.zzb = zzxtVar;
        this.zzc = j;
        this.zzd = j2;
        this.zze = i2;
        this.zzf = zzjrVar;
        this.zzg = z;
        this.zzh = zzzxVar;
        this.zzi = zzabsVar;
        this.zzj = list;
        this.zzk = zzxtVar2;
        this.zzl = z2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzavVar;
        this.zzr = j3;
        this.zzs = j4;
        this.zzt = j5;
        this.zzu = j6;
        this.zzq = z4;
    }

    public static zzna zza(zzabs zzabsVar) {
        zzbf zzbfVar = zzbf.zza;
        zzxt zzxtVar = zzv;
        return new zzna(zzbfVar, zzxtVar, C.TIME_UNSET, 0L, 1, null, false, zzzx.zza, zzabsVar, zzgzb.zzi(), zzxtVar, false, 1, 0, zzav.zza, 0L, 0L, 0L, 0L, false, false);
    }

    public static zzxt zzb() {
        return zzv;
    }

    @CheckResult
    public final zzna zzc(zzxt zzxtVar, long j, long j2, long j3, long j4, long j5, zzzx zzzxVar, zzabs zzabsVar, List list) {
        boolean z = this.zzq;
        zzxt zzxtVar2 = this.zzk;
        boolean z2 = this.zzl;
        int i2 = this.zzm;
        int i3 = this.zzn;
        zzav zzavVar = this.zzo;
        long j6 = this.zzr;
        return new zzna(this.zza, zzxtVar, j2, j3, this.zze, this.zzf, this.zzg, zzzxVar, zzabsVar, list, zzxtVar2, z2, i2, i3, zzavVar, j6, j4, j, j5, false, z);
    }

    @CheckResult
    public final zzna zzd(zzbf zzbfVar) {
        return new zzna(zzbfVar, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzr, this.zzs, this.zzt, this.zzu, false, this.zzq);
    }

    @CheckResult
    public final zzna zze(int i2) {
        boolean z = this.zzq;
        return new zzna(this.zza, this.zzb, this.zzc, this.zzd, i2, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzr, this.zzs, this.zzt, this.zzu, false, z);
    }

    @CheckResult
    public final zzna zzf(@Nullable zzjr zzjrVar) {
        boolean z = this.zzq;
        return new zzna(this.zza, this.zzb, this.zzc, this.zzd, this.zze, zzjrVar, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzr, this.zzs, this.zzt, this.zzu, false, z);
    }

    @CheckResult
    public final zzna zzg(boolean z) {
        boolean z2 = this.zzq;
        return new zzna(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, z, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzr, this.zzs, this.zzt, this.zzu, false, z2);
    }

    @CheckResult
    public final zzna zzh(zzxt zzxtVar) {
        boolean z = this.zzq;
        return new zzna(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, zzxtVar, this.zzl, this.zzm, this.zzn, this.zzo, this.zzr, this.zzs, this.zzt, this.zzu, false, z);
    }

    @CheckResult
    public final zzna zzi(boolean z, int i2, int i3) {
        boolean z2 = this.zzq;
        return new zzna(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, z, i2, i3, this.zzo, this.zzr, this.zzs, this.zzt, this.zzu, false, z2);
    }

    @CheckResult
    public final zzna zzj(long j) {
        return new zzna(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzr, this.zzs, zzl(j), j, false, this.zzq);
    }

    public final void zzk(long j, long j2) {
        this.zzw++;
        this.zzt = j;
        this.zzu = j2;
        this.zzw++;
    }

    public final long zzl(long j) {
        if (!zzm()) {
            return this.zzt;
        }
        while (true) {
            long j2 = this.zzw;
            long j3 = this.zzt;
            long j4 = this.zzu;
            if (j2 % 2 == 0 && j2 == this.zzw) {
                return zzfq.zzt(zzfq.zzs(j3) + ((long) (Math.min(j - j4, 1500L) * this.zzo.zzb)));
            }
        }
    }

    public final boolean zzm() {
        return this.zze == 3 && this.zzl && this.zzn == 0;
    }
}

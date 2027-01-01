package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzys {
    private long zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zza = 1;
    private long zzc = C.TIME_UNSET;

    public final boolean zza() {
        return this.zza == 4;
    }

    public final boolean zzb() {
        return false;
    }

    public final boolean zzc() {
        return false;
    }

    public final boolean zzd() {
        return this.zza == 5;
    }

    public final boolean zze(long j) {
        return this.zzb == j;
    }

    public final boolean zzf(int i2) {
        return i2 > this.zzd;
    }

    public final boolean zzg() {
        return this.zzc != C.TIME_UNSET;
    }

    public final long zzh() {
        return this.zzc;
    }

    public final long zzi() {
        return this.zzb;
    }

    public final void zzj() {
        this.zzh = true;
    }

    public final boolean zzk() {
        return this.zzg;
    }

    public final boolean zzl() {
        return this.zze || zzg();
    }

    public final boolean zzm() {
        return this.zza == 3;
    }

    public final boolean zzn() {
        return this.zza == 2 || zzm();
    }

    public final boolean zzo(int i2) {
        int i3;
        if (zzg() || i2 == 7) {
            return false;
        }
        return zza() || (i3 = this.zza) == 2 || i3 == 5;
    }

    public final boolean zzp(boolean z, int i2) {
        int i3 = this.zza;
        if (i3 == 1 || i3 == 2) {
            return !z || i2 > 0;
        }
        return false;
    }

    public final long zzq(int i2) {
        if (!this.zzh && this.zzf) {
            this.zzf = false;
        } else {
            if (!this.zze) {
                return C.TIME_UNSET;
            }
            if (!zza() && i2 <= this.zzd) {
                return C.TIME_UNSET;
            }
            this.zze = false;
        }
        return this.zzb;
    }

    public final void zzr(boolean z, int i2) {
        if (i2 == 0) {
            this.zze = false;
            this.zzf = false;
            int i3 = this.zza;
            if (i3 == 2 || i3 == 3) {
                this.zza = 3;
            } else {
                this.zza = 1;
            }
        } else if (this.zzf || !this.zzg) {
            this.zzf = z;
        }
        this.zzg = true;
    }

    public final void zzs(boolean z, long j, long j2, int i2) {
        int i3;
        if (!z || !zzg() || j2 == C.TIME_UNSET || this.zzc <= j2) {
            this.zzd = i2;
            this.zzc = C.TIME_UNSET;
            i3 = 2;
        } else {
            this.zzc = C.TIME_UNSET;
            i3 = 4;
        }
        this.zza = i3;
    }

    public final void zzt() {
        this.zzc = C.TIME_UNSET;
        this.zza = 4;
    }

    public final void zzu(boolean z, boolean z2) {
        if (z || this.zza != 3) {
            return;
        }
        this.zza = 1;
    }

    public final void zzv() {
        this.zza = 6;
    }

    public final void zzw(boolean z, boolean z2, int i2) {
        if (z) {
            this.zzd = i2;
            this.zza = 2;
        } else {
            if (z2 && !zzl()) {
                this.zza = 5;
                return;
            }
            this.zze = z2;
            this.zzb = 0L;
            this.zzd = 0;
            this.zza = 2;
        }
    }

    public final void zzx() {
        this.zzc = 0L;
        this.zze = true;
        this.zzb = 0L;
        this.zzd = 0;
        this.zza = 1;
    }

    public final void zzy(long j, boolean z) {
        this.zze = false;
        this.zzb = j;
        if (zzg()) {
            this.zzc = j;
            return;
        }
        if (z) {
            return;
        }
        this.zzc = j;
        this.zzf = false;
        int i2 = this.zza;
        int i3 = 3;
        if (i2 != 2 && i2 != 3) {
            i3 = 1;
        }
        this.zza = i3;
    }
}

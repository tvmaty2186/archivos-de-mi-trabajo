package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzckq implements zzmg {
    private final zzacb zza;
    private long zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private int zzf;
    private boolean zzg;

    public zzckq(int i2, int i3, long j, long j2) {
        this.zza = new zzacb(true, 65536, 0);
        this.zzb = 15000000L;
        this.zzc = 30000000L;
        this.zzd = 2500000L;
        this.zze = 5000000L;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zza(zzqn zzqnVar) {
        zzo(false);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzb(zzmf zzmfVar, zzzx zzzxVar, zzabk[] zzabkVarArr) {
        int i2;
        this.zzf = 0;
        for (zzabk zzabkVar : zzabkVarArr) {
            if (zzabkVar != null) {
                int i3 = this.zzf;
                int i4 = zzabkVar.zza().zzc;
                if (i4 == 0) {
                    i2 = 144310272;
                } else if (i4 == 1) {
                    i2 = C.DEFAULT_VIDEO_BUFFER_SIZE;
                } else if (i4 != 2) {
                    i2 = 131072;
                    if (i4 != 3 && i4 != 5 && i4 != 6) {
                        gx8.c();
                        return;
                    }
                } else {
                    i2 = 131072000;
                }
                this.zzf = i3 + i2;
            }
        }
        this.zza.zzf(this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzc(zzqn zzqnVar) {
        zzo(true);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzd(zzqn zzqnVar) {
        zzo(true);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final zzabv zze(zzqn zzqnVar) {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final long zzf(zzqn zzqnVar) {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzg(zzqn zzqnVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzh(zzmf zzmfVar) {
        char c;
        long j = zzmfVar.zze;
        boolean z = true;
        if (j > this.zzc) {
            c = 0;
        } else {
            c = j < this.zzb ? (char) 2 : (char) 1;
        }
        int iZzg = this.zza.zzg();
        int i2 = this.zzf;
        if (c != 2 && (c != 1 || !this.zzg || iZzg >= i2)) {
            z = false;
        }
        this.zzg = z;
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzi(zzmf zzmfVar) {
        long j = zzmfVar.zzg ? this.zze : this.zzd;
        return j <= 0 || zzmfVar.zze >= j;
    }

    public final synchronized void zzk(int i2) {
        this.zzb = ((long) i2) * 1000;
    }

    public final synchronized void zzl(int i2) {
        this.zzc = ((long) i2) * 1000;
    }

    public final synchronized void zzm(int i2) {
        this.zzd = ((long) i2) * 1000;
    }

    public final synchronized void zzn(int i2) {
        this.zze = ((long) i2) * 1000;
    }

    public final void zzo(boolean z) {
        this.zzf = 0;
        this.zzg = false;
        if (z) {
            this.zza.zze();
        }
    }

    public zzckq() {
        throw null;
    }
}

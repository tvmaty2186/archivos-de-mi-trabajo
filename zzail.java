package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzail implements zzaig {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;

    private zzail(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.zza = i2;
        this.zzb = i4;
        this.zzc = i5;
        this.zzd = i6;
        this.zze = i7;
        this.zzf = i8;
    }

    public static zzail zzb(zzey zzeyVar) {
        int iZzC = zzeyVar.zzC();
        zzeyVar.zzk(12);
        int iZzC2 = zzeyVar.zzC();
        int iZzC3 = zzeyVar.zzC();
        int iZzC4 = zzeyVar.zzC();
        zzeyVar.zzk(4);
        int iZzC5 = zzeyVar.zzC();
        int iZzC6 = zzeyVar.zzC();
        zzeyVar.zzk(4);
        return new zzail(iZzC, iZzC2, iZzC3, iZzC4, iZzC5, iZzC6, zzeyVar.zzC());
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zza() {
        return 1752331379;
    }

    public final int zzc() {
        int i2 = this.zza;
        if (i2 == 1935960438) {
            return 2;
        }
        if (i2 == 1935963489) {
            return 1;
        }
        if (i2 == 1937012852) {
            return 3;
        }
        zzeh.zzc("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i2))));
        return -1;
    }

    public final long zzd() {
        long j = this.zzb;
        return zzfq.zzw(this.zzd, j * 1000000, this.zzc, RoundingMode.DOWN);
    }
}

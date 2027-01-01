package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzalq implements zzaln {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final int zzd;
    private final long zze;
    private final long zzf;

    @Nullable
    private final long[] zzg;

    private zzalq(long j, int i2, long j2, long j3, @Nullable long[] jArr) {
        this.zza = j;
        this.zzb = i2;
        this.zzc = j2;
        this.zzd = zzall.zza(j3 - ((long) i2), j2);
        this.zze = j3;
        this.zzg = jArr;
        this.zzf = j3 != -1 ? j + j3 : -1L;
    }

    @Nullable
    public static zzalq zze(zzalp zzalpVar, long j, long j2) {
        long jZzb = zzalpVar.zzb();
        if (jZzb == C.TIME_UNSET) {
            return null;
        }
        long jMin = zzalpVar.zzc;
        if (jMin != -1 && j2 != -1 && j + jMin != j2) {
            long j3 = j2 - j;
            int length = String.valueOf(j3).length();
            StringBuilder sb = new StringBuilder(String.valueOf(jMin).length() + length + 53 + 23);
            ij6.y(sb, j3, "Data size mismatch between stream (", ") and Xing frame (");
            sb.append(jMin);
            sb.append("), using smaller value.");
            zzeh.zzb("XingSeeker", sb.toString());
            jMin = Math.min(jMin, j3);
        }
        zzahl zzahlVar = zzalpVar.zza;
        long[] jArr = zzalpVar.zzg;
        return new zzalq(j, zzahlVar.zzc, jZzb, jMin, jArr);
    }

    private final long zzf(int i2) {
        return (this.zzc * ((long) i2)) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return this.zzg != null;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        if (!zzb()) {
            zzahs zzahsVar = new zzahs(0L, this.zza + ((long) this.zzb));
            return new zzahp(zzahsVar, zzahsVar);
        }
        long j2 = this.zzc;
        String str = zzfq.zza;
        long jMax = Math.max(0L, Math.min(j, j2));
        double d = (jMax * 100.0d) / j2;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i2 = (int) d;
                long[] jArr = this.zzg;
                jArr.getClass();
                double d3 = jArr[i2];
                d2 = (((i2 == 99 ? 256.0d : jArr[i2 + 1]) - d3) * (d - ((double) i2))) + d3;
            }
        }
        long j3 = this.zze;
        zzahs zzahsVar2 = new zzahs(jMax, this.zza + Math.max(this.zzb, Math.min(Math.round((d2 / 256.0d) * j3), j3 - 1)));
        return new zzahp(zzahsVar2, zzahsVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzi(long j) {
        if (!zzb()) {
            return 0L;
        }
        long j2 = j - this.zza;
        if (j2 <= this.zzb) {
            return 0L;
        }
        long[] jArr = this.zzg;
        jArr.getClass();
        double d = (j2 * 256.0d) / this.zze;
        int iZzo = zzfq.zzo(jArr, (long) d, true, true);
        long jZzf = zzf(iZzo);
        long j3 = jArr[iZzo];
        int i2 = iZzo + 1;
        long jZzf2 = zzf(i2);
        long j4 = iZzo == 99 ? 256L : jArr[i2];
        return Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (jZzf2 - jZzf)) + jZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzj() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final int zzk() {
        return this.zzd;
    }
}

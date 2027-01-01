package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzalf implements zzaln {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;

    private zzalf(long[] jArr, long[] jArr2, long j) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j == C.TIME_UNSET ? zzfq.zzt(jArr2[jArr2.length - 1]) : j;
    }

    public static zzalf zze(long j, zzakj zzakjVar, long j2) {
        int[] iArr = zzakjVar.zzd;
        int length = iArr.length;
        int i2 = length + 1;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i3 = 1; i3 <= length; i3++) {
            int i4 = i3 - 1;
            j += (long) (zzakjVar.zzb + iArr[i4]);
            j3 += (long) (zzakjVar.zzc + zzakjVar.zze[i4]);
            jArr[i3] = j;
            jArr2[i3] = j3;
        }
        return new zzalf(jArr, jArr2, j2);
    }

    private static Pair zzf(long j, long[] jArr, long[] jArr2) {
        int iZzo = zzfq.zzo(jArr, j, true, true);
        long j2 = jArr[iZzo];
        long j3 = jArr2[iZzo];
        int i2 = iZzo + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i2];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i2] - j3))) + j3));
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        String str = zzfq.zza;
        Pair pairZzf = zzf(zzfq.zzs(Math.max(0L, Math.min(j, this.zzc))), this.zzb, this.zza);
        zzahs zzahsVar = new zzahs(zzfq.zzt(((Long) pairZzf.first).longValue()), ((Long) pairZzf.second).longValue());
        return new zzahp(zzahsVar, zzahsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzi(long j) {
        return zzfq.zzt(((Long) zzf(j, this.zza, this.zzb).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzj() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final int zzk() {
        return -2147483647;
    }
}

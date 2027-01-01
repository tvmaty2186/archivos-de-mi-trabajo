package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzamv implements zzahr {
    private final long zza;
    private final zzamw[] zzb;
    private final int zzc;

    public zzamv(long j, zzamw[] zzamwVarArr, int i2) {
        this.zza = j;
        this.zzb = zzamwVarArr;
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        long j2;
        long j3;
        long j4;
        int iZzc;
        long j5 = j;
        zzamw[] zzamwVarArr = this.zzb;
        if (zzamwVarArr.length == 0) {
            zzahs zzahsVar = zzahs.zza;
            return new zzahp(zzahsVar, zzahsVar);
        }
        int i2 = this.zzc;
        if (i2 != -1) {
            zzanh zzanhVar = zzamwVarArr[i2].zzb;
            int iZzl = zzamx.zzl(zzanhVar, j5);
            if (iZzl == -1) {
                zzahs zzahsVar2 = zzahs.zza;
                return new zzahp(zzahsVar2, zzahsVar2);
            }
            long[] jArr = zzanhVar.zzf;
            long j6 = jArr[iZzl];
            long[] jArr2 = zzanhVar.zzc;
            j2 = jArr2[iZzl];
            if (j6 >= j5 || iZzl >= zzanhVar.zzb - 1 || (iZzc = zzanhVar.zzc(j5)) == -1 || iZzc == iZzl) {
                j3 = -9223372036854775807L;
                j4 = -1;
            } else {
                j3 = jArr[iZzc];
                j4 = jArr2[iZzc];
            }
            j5 = j6;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
            j4 = -1;
        }
        long jZzh = j2;
        long jZzh2 = j4;
        for (int i3 = 0; i3 < zzamwVarArr.length; i3++) {
            if (i3 != i2) {
                zzanh zzanhVar2 = zzamwVarArr[i3].zzb;
                jZzh = zzamx.zzh(zzanhVar2, j5, jZzh);
                if (j3 != C.TIME_UNSET) {
                    jZzh2 = zzamx.zzh(zzanhVar2, j3, jZzh2);
                }
            }
        }
        zzahs zzahsVar3 = new zzahs(j5, jZzh);
        return j3 == C.TIME_UNSET ? new zzahp(zzahsVar3, zzahsVar3) : new zzahp(zzahsVar3, new zzahs(j3, jZzh2));
    }
}

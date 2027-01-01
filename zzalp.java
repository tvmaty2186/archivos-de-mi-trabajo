package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzalp {
    public final zzahl zza;
    public final long zzb;
    public final long zzc;

    @Nullable
    public final zzalk zzd;
    public final int zze;
    public final int zzf;

    @Nullable
    public final long[] zzg;

    private zzalp(zzahl zzahlVar, long j, long j2, @Nullable long[] jArr, @Nullable zzalk zzalkVar, int i2, int i3) {
        this.zza = new zzahl(zzahlVar);
        this.zzb = j;
        this.zzc = j2;
        this.zzg = jArr;
        this.zzd = zzalkVar;
        this.zze = i2;
        this.zzf = i3;
    }

    public static zzalp zza(zzahl zzahlVar, zzey zzeyVar) {
        long[] jArr;
        int i2;
        int i3;
        int iZzB = zzeyVar.zzB();
        int iZzH = (iZzB & 1) != 0 ? zzeyVar.zzH() : -1;
        long jZzz = (iZzB & 2) != 0 ? zzeyVar.zzz() : -1L;
        zzalk zzalkVarZzb = null;
        if ((iZzB & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i4 = 0; i4 < 100; i4++) {
                jArr2[i4] = zzeyVar.zzs();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iZzB & 8) != 0) {
            zzeyVar.zzk(4);
        }
        if (zzeyVar.zzd() >= 24) {
            String strZzK = zzeyVar.zzK(9, StandardCharsets.UTF_8);
            zzeyVar.zzk(2);
            zzalkVarZzb = zzalk.zzb(Float.intBitsToFloat(zzeyVar.zzB()), zzeyVar.zzt(), zzeyVar.zzt());
            zzeyVar.zzk(2);
            int iZzx = zzeyVar.zzx();
            int i5 = iZzx >> 12;
            int iMax = iZzx & 4095;
            if (strZzK.startsWith("LAME") || strZzK.startsWith("Lavf") || strZzK.startsWith("Lavc")) {
                i5 += 529;
                iMax = Math.max(0, iMax - 529);
            }
            i2 = i5;
            i3 = iMax;
        } else {
            i2 = -1;
            i3 = -1;
        }
        return new zzalp(zzahlVar, iZzH, jZzz, jArr, zzalkVarZzb, i2, i3);
    }

    public final long zzb() {
        int i2;
        long j = this.zzb;
        if (j == -1 || j == 0) {
            return C.TIME_UNSET;
        }
        zzahl zzahlVar = this.zza;
        long j2 = zzahlVar.zzg;
        int i3 = this.zze;
        long j3 = j * j2;
        if (i3 != -1 && (i2 = this.zzf) != -1) {
            j3 -= (long) (i3 + i2);
        }
        return j3 > 0 ? zzfq.zzu(j3 - 1, zzahlVar.zzd) : C.TIME_UNSET;
    }
}

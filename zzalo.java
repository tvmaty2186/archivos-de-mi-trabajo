package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzalo implements zzaln {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;
    private final int zze;

    private zzalo(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j;
        this.zzd = j3;
        this.zze = zzall.zza(j3 - j2, j);
    }

    @Nullable
    public static zzalo zze(long j, long j2, zzahl zzahlVar, zzey zzeyVar) {
        int iZzs;
        zzeyVar.zzk(6);
        int iZzB = zzeyVar.zzB();
        long j3 = zzahlVar.zzc;
        long j4 = iZzB;
        int iZzB2 = zzeyVar.zzB();
        if (iZzB2 <= 0) {
            return null;
        }
        long jZzu = zzfq.zzu((((long) iZzB2) * ((long) zzahlVar.zzg)) - 1, zzahlVar.zzd);
        int iZzt = zzeyVar.zzt();
        int iZzt2 = zzeyVar.zzt();
        int iZzt3 = zzeyVar.zzt();
        zzeyVar.zzk(2);
        long[] jArr = new long[iZzt];
        long[] jArr2 = new long[iZzt];
        int i2 = 0;
        long j5 = j2 + ((long) zzahlVar.zzc);
        while (i2 < iZzt) {
            long[] jArr3 = jArr2;
            int i3 = i2;
            jArr[i3] = (((long) i2) * jZzu) / ((long) iZzt);
            jArr3[i3] = j5;
            if (iZzt3 == 1) {
                iZzs = zzeyVar.zzs();
            } else if (iZzt3 == 2) {
                iZzs = zzeyVar.zzt();
            } else if (iZzt3 == 3) {
                iZzs = zzeyVar.zzx();
            } else {
                if (iZzt3 != 4) {
                    return null;
                }
                iZzs = zzeyVar.zzH();
            }
            j5 += ((long) iZzs) * ((long) iZzt2);
            i2 = i3 + 1;
            jArr2 = jArr3;
        }
        long[] jArr4 = jArr2;
        long j6 = j2 + j3;
        long jMax = j4 + j6;
        if (j != -1 && j != jMax) {
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 27 + String.valueOf(jMax).length());
            ij6.y(sb, j, "VBRI data size mismatch: ", ", ");
            sb.append(jMax);
            zzeh.zzc("VbriSeeker", sb.toString());
        }
        if (jMax != j5) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j5).length() + String.valueOf(jMax).length() + 43 + 28);
            ij6.y(sb2, jMax, "VBRI bytes and ToC mismatch (using max): ", ", ");
            sb2.append(j5);
            sb2.append("\nSeeking will be inaccurate.");
            zzeh.zzc("VbriSeeker", sb2.toString());
            jMax = Math.max(jMax, j5);
        }
        return new zzalo(jArr, jArr4, jZzu, j6, jMax);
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
        long[] jArr = this.zza;
        int iZzo = zzfq.zzo(jArr, j, true, true);
        long j2 = jArr[iZzo];
        long[] jArr2 = this.zzb;
        zzahs zzahsVar = new zzahs(j2, jArr2[iZzo]);
        if (zzahsVar.zzb >= j || iZzo == jArr.length - 1) {
            return new zzahp(zzahsVar, zzahsVar);
        }
        int i2 = iZzo + 1;
        return new zzahp(zzahsVar, new zzahs(jArr[i2], jArr2[i2]));
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzi(long j) {
        return this.zza[zzfq.zzo(this.zzb, j, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzj() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final int zzk() {
        return this.zze;
    }
}

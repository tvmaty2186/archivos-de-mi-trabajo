package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaae extends zzaag {
    public zzaae(zzbg zzbgVar, int[] iArr, int i2, zzaca zzacaVar, long j, long j2, long j3, int i3, int i4, float f, float f2, List list, zzdp zzdpVar, Comparator comparator) {
        super(zzbgVar, iArr, 0, comparator);
        zzgzb.zzp(list);
    }

    public static /* synthetic */ zzgzb zzd(zzabj[] zzabjVarArr) {
        int i2;
        int i3;
        long[][] jArr;
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i2 = 1;
            if (i5 >= 2) {
                break;
            }
            zzabj zzabjVar = zzabjVarArr[i5];
            if (zzabjVar == null || zzabjVar.zzb.length <= 1) {
                arrayList.add(null);
            } else {
                int i6 = zzgzb.zzd;
                zzgyy zzgyyVar = new zzgyy();
                zzgyyVar.zzf(new zzaac(0L, 0L));
                arrayList.add(zzgyyVar);
            }
            i5++;
        }
        long[][] jArr2 = new long[2][];
        for (int i7 = 0; i7 < 2; i7++) {
            zzabj zzabjVar2 = zzabjVarArr[i7];
            if (zzabjVar2 == null) {
                jArr2[i7] = new long[0];
            } else {
                int[] iArr = zzabjVar2.zzb;
                jArr2[i7] = new long[iArr.length];
                for (int i8 = 0; i8 < iArr.length; i8++) {
                    long j = zzabjVar2.zza.zza(iArr[i8]).zzj;
                    long[] jArr3 = jArr2[i7];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i8] = j;
                }
                Arrays.sort(jArr2[i7]);
            }
        }
        int[] iArr2 = new int[2];
        long[] jArr4 = new long[2];
        for (int i9 = 0; i9 < 2; i9++) {
            long[] jArr5 = jArr2[i9];
            jArr4[i9] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        zzi(arrayList, jArr4);
        zzgzw zzgzwVarZza = zzhaq.zzc(zzhav.zzb()).zzb(2).zza();
        int i10 = 0;
        while (i10 < 2) {
            int length = jArr2[i10].length;
            if (length <= i2) {
                i3 = i4;
                jArr = jArr2;
            } else {
                double[] dArr = new double[length];
                int i11 = i4;
                while (true) {
                    long[] jArr6 = jArr2[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr6.length) {
                        break;
                    }
                    int i12 = i4;
                    long[][] jArr7 = jArr2;
                    long j2 = jArr6[i11];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i11] = dLog;
                    i11++;
                    i4 = i12;
                    jArr2 = jArr7;
                }
                i3 = i4;
                jArr = jArr2;
                int i13 = length - 1;
                double d = dArr[i13] - dArr[i3];
                int i14 = i3;
                while (i14 < i13) {
                    double d2 = dArr[i14];
                    i14++;
                    zzgzwVarZza.zze(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i14]) * 0.5d) - dArr[i3]) / d), Integer.valueOf(i10));
                    i2 = i2;
                }
            }
            i10++;
            i4 = i3;
            jArr2 = jArr;
            i2 = i2;
        }
        int i15 = i4;
        long[][] jArr8 = jArr2;
        zzgzb zzgzbVarZzp = zzgzb.zzp(zzgzwVarZza.zzt());
        for (int i16 = i15; i16 < zzgzbVarZzp.size(); i16++) {
            int iIntValue = ((Integer) zzgzbVarZzp.get(i16)).intValue();
            int i17 = iArr2[iIntValue] + 1;
            iArr2[iIntValue] = i17;
            jArr4[iIntValue] = jArr8[iIntValue][i17];
            zzi(arrayList, jArr4);
        }
        for (int i18 = i15; i18 < 2; i18++) {
            if (arrayList.get(i18) != null) {
                long j3 = jArr4[i18];
                jArr4[i18] = j3 + j3;
            }
        }
        zzi(arrayList, jArr4);
        zzgyy zzgyyVar2 = new zzgyy();
        while (i15 < arrayList.size()) {
            zzgyy zzgyyVar3 = (zzgyy) arrayList.get(i15);
            zzgyyVar2.zzf(zzgyyVar3 == null ? zzgzb.zzi() : zzgyyVar3.zzi());
            i15++;
        }
        return zzgyyVar2.zzi();
    }

    private static void zzi(List list, long[] jArr) {
        long j = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            j += jArr[i2];
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzgyy zzgyyVar = (zzgyy) list.get(i3);
            if (zzgyyVar != null) {
                zzgyyVar.zzf(new zzaac(j, jArr[i3]));
            }
        }
    }
}

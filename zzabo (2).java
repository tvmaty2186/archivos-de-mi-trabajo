package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzabo extends zzabr {
    public abstract Pair zzj(zzabn zzabnVar, int[][][] iArr, int[] iArr2, zzxt zzxtVar, zzbf zzbfVar) throws zzjr;

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzs(@Nullable Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final zzabs zzt(zznk[] zznkVarArr, zzzx zzzxVar, zzxt zzxtVar, zzbf zzbfVar) throws zzjr {
        int[] iArr;
        int[] iArr2 = new int[3];
        zzbg[][] zzbgVarArr = new zzbg[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = zzzxVar.zzb;
            zzbgVarArr[i2] = new zzbg[i3];
            iArr3[i2] = new int[i3][];
        }
        int i4 = 2;
        int[] iArr4 = new int[2];
        for (int i5 = 0; i5 < 2; i5++) {
            iArr4[i5] = zznkVarArr[i5].zzu();
        }
        int i6 = 0;
        while (i6 < zzzxVar.zzb) {
            zzbg zzbgVarZza = zzzxVar.zza(i6);
            int i7 = zzbgVarZza.zzc;
            int i8 = i4;
            int i9 = 0;
            int i10 = 0;
            boolean z = true;
            while (i9 < i4) {
                zznk zznkVar = zznkVarArr[i9];
                int iMax = 0;
                for (int i11 = 0; i11 < zzbgVarZza.zza; i11++) {
                    iMax = Math.max(iMax, zznkVar.zzae(zzbgVarZza.zza(i11)) & 7);
                }
                boolean z2 = iArr2[i9] == 0;
                if (iMax > i10) {
                    z = z2;
                    i8 = i9;
                    i10 = iMax;
                } else if (iMax == i10 && i7 == 5 && !z && z2) {
                    i8 = i9;
                    i10 = iMax;
                    z = true;
                }
                i9++;
                i4 = 2;
            }
            if (i8 == i4) {
                iArr = new int[zzbgVarZza.zza];
            } else {
                zznk zznkVar2 = zznkVarArr[i8];
                int i12 = zzbgVarZza.zza;
                int[] iArr5 = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr5[i13] = zznkVar2.zzae(zzbgVarZza.zza(i13));
                }
                iArr = iArr5;
            }
            int i14 = iArr2[i8];
            zzbgVarArr[i8][i14] = zzbgVarZza;
            iArr3[i8][i14] = iArr;
            iArr2[i8] = i14 + 1;
            i6++;
            i4 = 2;
        }
        zzzx[] zzzxVarArr = new zzzx[i4];
        String[] strArr = new String[i4];
        int[] iArr6 = new int[i4];
        int i15 = 0;
        while (i15 < i4) {
            int i16 = iArr2[i15];
            zzzxVarArr[i15] = new zzzx((zzbg[]) zzfq.zzb(zzbgVarArr[i15], i16));
            iArr3[i15] = (int[][]) zzfq.zzb(iArr3[i15], i16);
            strArr[i15] = zznkVarArr[i15].zzV();
            iArr6[i15] = zznkVarArr[i15].zza();
            i15++;
            i4 = 2;
        }
        int i17 = i4;
        zzabn zzabnVar = new zzabn(strArr, iArr6, zzzxVarArr, iArr4, iArr3, new zzzx((zzbg[]) zzfq.zzb(zzbgVarArr[i17], iArr2[i17])));
        Pair pairZzj = zzj(zzabnVar, iArr3, iArr4, zzxtVar, zzbfVar);
        zzabp[] zzabpVarArr = (zzabp[]) pairZzj.second;
        int length = zzabpVarArr.length;
        List[] listArr = new List[length];
        for (int i18 = 0; i18 < zzabpVarArr.length; i18++) {
            zzabp zzabpVar = zzabpVarArr[i18];
            listArr[i18] = zzabpVar != null ? zzgzb.zzj(zzabpVar) : zzgzb.zzi();
        }
        zzgyy zzgyyVar = new zzgyy();
        for (int i19 = 0; i19 < 2; i19++) {
            zzzx zzzxVarZzb = zzabnVar.zzb(i19);
            int i20 = 0;
            while (i20 < zzzxVarZzb.zzb) {
                zzbg zzbgVarZza2 = zzzxVarZzb.zza(i20);
                boolean z3 = zzabnVar.zzd(i19, i20, false) != 0;
                int i21 = zzbgVarZza2.zza;
                int[] iArr7 = new int[i21];
                boolean[] zArr = new boolean[i21];
                for (int i22 = 0; i22 < i21; i22++) {
                    iArr7[i22] = zzabnVar.zzc(i19, i20, i22) & 7;
                    int i23 = 0;
                    boolean z4 = false;
                    while (i23 < length) {
                        List list = listArr[i23];
                        int i24 = length;
                        List[] listArr2 = listArr;
                        int i25 = 0;
                        while (i25 < list.size()) {
                            zzabp zzabpVar2 = (zzabp) list.get(i25);
                            int i26 = i25;
                            if (zzabpVar2.zza().equals(zzbgVarZza2) && zzabpVar2.zzg(i22) != -1) {
                                z4 = true;
                                break;
                            }
                            i25 = i26 + 1;
                        }
                        i23++;
                        length = i24;
                        listArr = listArr2;
                    }
                    zArr[i22] = z4;
                }
                zzgyyVar.zzf(new zzbm(zzbgVarZza2, z3, iArr7, zArr));
                i20++;
                length = length;
            }
        }
        zzzx zzzxVarZze = zzabnVar.zze();
        for (int i27 = 0; i27 < zzzxVarZze.zzb; i27++) {
            zzbg zzbgVarZza3 = zzzxVarZze.zza(i27);
            int i28 = zzbgVarZza3.zza;
            int[] iArr8 = new int[i28];
            Arrays.fill(iArr8, 0);
            zzgyyVar.zzf(new zzbm(zzbgVarZza3, false, iArr8, new boolean[i28]));
        }
        return new zzabs((zznl[]) pairZzj.first, (zzabk[]) pairZzj.second, new zzbn(zzgyyVar.zzi()), zzabnVar);
    }
}

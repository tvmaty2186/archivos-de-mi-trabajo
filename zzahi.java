package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzahi {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final int zzk;
    public final float zzl;
    public final int zzm;

    @Nullable
    public final String zzn;

    @Nullable
    public final zzgs zzo;

    private zzahi(List list, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, float f, int i14, @Nullable String str, @Nullable zzgs zzgsVar) {
        this.zza = list;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i6;
        this.zze = i7;
        this.zzf = i8;
        this.zzg = i9;
        this.zzh = i10;
        this.zzi = i11;
        this.zzj = i12;
        this.zzk = i13;
        this.zzl = f;
        this.zzm = i14;
        this.zzn = str;
        this.zzo = zzgsVar;
    }

    public static zzahi zza(zzey zzeyVar) throws zzat {
        return zzc(zzeyVar, false, null);
    }

    public static zzahi zzb(zzey zzeyVar, zzgs zzgsVar) throws zzat {
        return zzc(zzeyVar, true, zzgsVar);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0296  */
    /* JADX WARN: Code duplicated, block: B:116:0x0299  */
    /* JADX WARN: Code duplicated, block: B:39:0x0133 A[PHI: r34
      0x0133: PHI (r34v2 int) = (r34v0 int), (r34v0 int), (r34v0 int), (r34v0 int), (r34v3 int) binds: [B:41:0x013c, B:42:0x013e, B:96:0x023e, B:97:0x0240, B:38:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    private static zzahi zzc(zzey zzeyVar, boolean z, @Nullable zzgs zzgsVar) throws zzat {
        boolean z2;
        boolean z3;
        String str;
        int i2;
        int i3;
        zzgo zzgoVar;
        int i4;
        int iMax;
        int i5;
        int iMax2;
        int i6;
        int i7;
        int i8 = 4;
        boolean z4 = true;
        if (z) {
            try {
                zzeyVar.zzk(4);
            } catch (ArrayIndexOutOfBoundsException e) {
                e = e;
                z3 = true;
                if (z3 != z) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw zzat.zzb("Error parsing".concat(str), e);
            }
        } else {
            try {
                zzeyVar.zzk(21);
            } catch (ArrayIndexOutOfBoundsException e2) {
                e = e2;
                z2 = z4;
                z3 = z2;
                if (z3 != z) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw zzat.zzb("Error parsing".concat(str), e);
            }
        }
        int iZzs = zzeyVar.zzs() & 3;
        int iZzs2 = zzeyVar.zzs();
        int iZzg = zzeyVar.zzg();
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iZzs2; i11++) {
            zzeyVar.zzk(1);
            int iZzt = zzeyVar.zzt();
            for (int i12 = 0; i12 < iZzt; i12++) {
                int iZzt2 = zzeyVar.zzt();
                i10 += iZzt2 + 4;
                zzeyVar.zzk(iZzt2);
            }
        }
        zzeyVar.zzh(iZzg);
        byte[] bArr = new byte[i10];
        zzgs zzgsVar2 = zzgsVar;
        int i13 = 0;
        float f = 1.0f;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        int i18 = -1;
        int i19 = -1;
        int i20 = -1;
        int i21 = -1;
        int i22 = -1;
        int i23 = -1;
        int i24 = -1;
        int i25 = -1;
        String strZzc = null;
        int i26 = 0;
        while (i26 < iZzs2) {
            int iZzs3 = zzeyVar.zzs() & 63;
            int iZzt3 = zzeyVar.zzt();
            z2 = z4;
            int i27 = i9;
            zzgs zzgsVarZzf = zzgsVar2;
            while (i27 < iZzt3) {
                try {
                    int iZzt4 = zzeyVar.zzt();
                    int i28 = i27;
                    System.arraycopy(zzgv.zza, i9, bArr, i13, i8);
                    int i29 = i13 + 4;
                    System.arraycopy(zzeyVar.zzi(), zzeyVar.zzg(), bArr, i29, iZzt4);
                    int i30 = 32;
                    if (iZzs3 == 32) {
                        if (i28 == 0) {
                            zzgsVarZzf = zzgv.zzf(bArr, i29, i29 + iZzt4);
                            i3 = i29;
                            i2 = iZzs;
                            i7 = 0;
                            i6 = 0;
                        }
                        i13 = i3 + iZzt4;
                        zzeyVar.zzk(iZzt4);
                        i27 = i7 + 1;
                        i9 = i6;
                        iZzs = i2;
                        i8 = 4;
                    } else {
                        i30 = iZzs3;
                    }
                    i2 = iZzs;
                    if (i30 != 33) {
                        i3 = i29;
                        int i31 = 8;
                        if (i30 == 39 && i28 == 0) {
                            int i32 = i13 + 6;
                            int i33 = (i3 + iZzt4) - 1;
                            while (true) {
                                byte b = bArr[i33];
                                if (b != 0) {
                                    if (b == 0 || i33 <= i32) {
                                        break;
                                    }
                                    zzhd zzhdVar = new zzhd(bArr, i32, i33 + 1);
                                    while (true) {
                                        if (zzhdVar.zzd(16)) {
                                            int i34 = i31;
                                            int iZzf = zzhdVar.zzf(i34);
                                            int i35 = 0;
                                            while (iZzf == 255) {
                                                i35 += 255;
                                                iZzf = zzhdVar.zzf(i34);
                                            }
                                            int i36 = i35 + iZzf;
                                            int iZzf2 = zzhdVar.zzf(i34);
                                            int i37 = 0;
                                            while (iZzf2 == 255) {
                                                i37 += 255;
                                                iZzf2 = zzhdVar.zzf(8);
                                            }
                                            i31 = 8;
                                            int i38 = i37 + iZzf2;
                                            if (i38 == 0 || !zzhdVar.zzd(i38)) {
                                                break;
                                            }
                                            if (i36 == 176) {
                                                int iZzg2 = zzhdVar.zzg();
                                                boolean zZze = zzhdVar.zze();
                                                int iZzg3 = zZze ? zzhdVar.zzg() : 0;
                                                int iZzg4 = zzhdVar.zzg();
                                                int iZzg5 = -1;
                                                int iZzg6 = -1;
                                                int i39 = -1;
                                                int iZzf3 = -1;
                                                int i40 = -1;
                                                int iZzf4 = -1;
                                                int i41 = 0;
                                                while (true) {
                                                    if (i41 > iZzg4) {
                                                        zzgoVar = new zzgo(iZzg2, iZzg3, iZzg4 + 1, iZzg5, iZzg6, i39, iZzf3, i40, iZzf4);
                                                        break;
                                                    }
                                                    iZzg5 = zzhdVar.zzg();
                                                    iZzg6 = zzhdVar.zzg();
                                                    boolean z5 = zZze;
                                                    int iZzf5 = zzhdVar.zzf(6);
                                                    if (iZzf5 != 63) {
                                                        if (iZzf5 == 0) {
                                                            i4 = iZzf5;
                                                            iMax = Math.max(0, iZzg2 - 30);
                                                        } else {
                                                            i4 = iZzf5;
                                                            iMax = Math.max(0, (i4 + iZzg2) - 31);
                                                        }
                                                        iZzf3 = zzhdVar.zzf(iMax);
                                                        if (z5) {
                                                            int iZzf6 = zzhdVar.zzf(6);
                                                            if (iZzf6 != 63) {
                                                                if (iZzf6 == 0) {
                                                                    i5 = iZzf6;
                                                                    iMax2 = Math.max(0, iZzg3 - 30);
                                                                } else {
                                                                    i5 = iZzf6;
                                                                    iMax2 = Math.max(0, (i5 + iZzg3) - 31);
                                                                }
                                                                iZzf4 = zzhdVar.zzf(iMax2);
                                                                i40 = i5;
                                                            }
                                                        }
                                                        if (zzhdVar.zze()) {
                                                            zzhdVar.zzb(10);
                                                        }
                                                        i41++;
                                                        zZze = z5;
                                                        i39 = i4;
                                                    }
                                                }
                                            } else {
                                                zzhdVar.zzb(i38 * 8);
                                            }
                                        }
                                    }
                                } else if (i33 > i32) {
                                    i33--;
                                }
                                zzgoVar = null;
                                break;
                            }
                            if (zzgoVar == null || zzgsVarZzf == null) {
                                i6 = 0;
                            } else {
                                i6 = 0;
                                if (zzgoVar.zza == ((zzgi) zzgsVarZzf.zza.get(0)).zzb) {
                                    i7 = i28;
                                    i24 = 4;
                                } else {
                                    i24 = 5;
                                }
                            }
                            i7 = i28;
                        } else {
                            i6 = 0;
                            i7 = i28;
                        }
                    } else if (i28 == 0) {
                        zzgp zzgpVarZzg = zzgv.zzg(bArr, i29, i29 + iZzt4, zzgsVarZzf);
                        int i42 = zzgpVarZzg.zza + 1;
                        int i43 = zzgpVarZzg.zze;
                        int i44 = zzgpVarZzg.zzf;
                        int i45 = zzgpVarZzg.zzg;
                        i3 = i29;
                        int i46 = zzgpVarZzg.zzh;
                        int i47 = zzgpVarZzg.zzc + 8;
                        int i48 = zzgpVarZzg.zzd + 8;
                        int i49 = zzgpVarZzg.zzk;
                        int i50 = zzgpVarZzg.zzl;
                        int i51 = zzgpVarZzg.zzm;
                        float f2 = zzgpVarZzg.zzi;
                        int i52 = zzgpVarZzg.zzj;
                        zzgk zzgkVar = zzgpVarZzg.zzb;
                        if (zzgkVar != null) {
                            strZzc = zzdr.zzc(zzgkVar.zza, zzgkVar.zzb, zzgkVar.zzc, zzgkVar.zzd, zzgkVar.zze, zzgkVar.zzf);
                        }
                        i23 = i51;
                        f = f2;
                        i25 = i52;
                        i7 = i28;
                        i20 = i48;
                        i21 = i49;
                        i22 = i50;
                        i17 = i45;
                        i18 = i46;
                        i19 = i47;
                        i6 = 0;
                        i15 = i43;
                        i16 = i44;
                        i14 = i42;
                    } else {
                        i3 = i29;
                        i6 = 0;
                        i7 = i28;
                    }
                    i13 = i3 + iZzt4;
                    zzeyVar.zzk(iZzt4);
                    i27 = i7 + 1;
                    i9 = i6;
                    iZzs = i2;
                    i8 = 4;
                } catch (ArrayIndexOutOfBoundsException e3) {
                    e = e3;
                    z3 = z2;
                    if (z3 != z) {
                        str = "HEVC config";
                    } else {
                        str = "L-HEVC config";
                    }
                    throw zzat.zzb("Error parsing".concat(str), e);
                }
            }
            i26++;
            zzgsVar2 = zzgsVarZzf;
            z4 = z2;
            iZzs = iZzs;
            i8 = 4;
        }
        z2 = z4;
        return new zzahi(i10 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iZzs + 1, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, f, i25, strZzc, zzgsVar2);
    }
}

package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.do3;
import defpackage.k5c;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgv {
    public static final byte[] zza = {0, 0, 0, 1};
    public static final float[] zzb = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object zzc = new Object();
    private static int[] zzd = new int[10];

    public static int zza(byte[] bArr, int i2) {
        int i3;
        synchronized (zzc) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                while (true) {
                    try {
                        if (i4 >= i2 - 2) {
                            i4 = i2;
                            break;
                        }
                        int i6 = i4 + 1;
                        if (bArr[i4] == 0 && bArr[i6] == 0 && bArr[i4 + 2] == 3) {
                            break;
                        }
                        i4 = i6;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i4 < i2) {
                    int[] iArr = zzd;
                    int length = iArr.length;
                    if (length <= i5) {
                        zzd = Arrays.copyOf(iArr, length + length);
                    }
                    zzd[i5] = i4;
                    i4 += 3;
                    i5++;
                }
            }
            i3 = i2 - i5;
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                int i10 = zzd[i9] - i7;
                System.arraycopy(bArr, i7, bArr, i8, i10);
                int i11 = i8 + i10;
                int i12 = i11 + 1;
                bArr[i11] = 0;
                i8 = i11 + 2;
                bArr[i12] = 0;
                i7 += i10 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i8, i3 - i8);
        }
        return i3;
    }

    public static boolean zzb(zzv zzvVar, byte[] bArr, int i2) {
        String strZzp = zzp(zzvVar);
        if (strZzp == null) {
            return false;
        }
        int iHashCode = strZzp.hashCode();
        if (iHashCode != -1662541442) {
            if (iHashCode != 1331836730) {
                return iHashCode == 1331856911 && strZzp.equals("video/vvc") && ((bArr[5] & 248) >> 3) == 23;
            }
            return strZzp.equals("video/avc") && (bArr[4] & 31) == 6;
        }
        if (strZzp.equals("video/hevc") && ((bArr[4] & 126) >> 1) == 39) {
            return true;
        }
        return false;
    }

    public static int zzc(zzv zzvVar) {
        String strZzp = zzp(zzvVar);
        if (Objects.equals(strZzp, "video/avc")) {
            return 1;
        }
        return (Objects.equals(strZzp, "video/hevc") || Objects.equals(strZzp, "video/vvc")) ? 2 : 0;
    }

    public static boolean zzd(byte[] bArr, int i2, int i3, zzv zzvVar) {
        String str = zzvVar.zzp;
        if (Objects.equals(str, "video/avc")) {
            byte b = bArr[4];
            if (((b & 96) >> 5) != 0) {
                return true;
            }
            int i4 = b & 31;
            return (i4 == 1 || i4 == 9 || i4 == 14) ? false : true;
        }
        if (Objects.equals(str, "video/hevc")) {
            zzgj zzgjVarZzl = zzl(new zzhd(bArr, 4, i3 + 4));
            int i5 = zzgjVarZzl.zza;
            if (i5 == 35) {
                return false;
            }
            return (i5 <= 14 && i5 % 2 == 0 && zzgjVarZzl.zzc == zzvVar.zzH + (-1)) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:105:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:120:0x0201  */
    /* JADX WARN: Code duplicated, block: B:122:0x021a  */
    /* JADX WARN: Code duplicated, block: B:123:0x021d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0225  */
    /* JADX WARN: Code duplicated, block: B:129:0x0231  */
    /* JADX WARN: Code duplicated, block: B:132:0x023c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0245  */
    /* JADX WARN: Code duplicated, block: B:138:0x024c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0258  */
    /* JADX WARN: Code duplicated, block: B:143:0x0278  */
    /* JADX WARN: Code duplicated, block: B:148:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x0149  */
    /* JADX WARN: Code duplicated, block: B:72:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0151  */
    /* JADX WARN: Code duplicated, block: B:77:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:0x0187 A[PHI: r2
      0x0187: PHI (r2v30 int) = (r2v4 int), (r2v3 int) binds: [B:92:0x018d, B:88:0x0183] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x018b A[PHI: r2
      0x018b: PHI (r2v4 int) = (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v31 int) binds: [B:78:0x016f, B:80:0x0173, B:82:0x0177, B:84:0x017b, B:86:0x017f, B:89:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x018f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0198  */
    /* JADX WARN: Code duplicated, block: B:98:0x019e  */
    public static zzgu zze(byte[] bArr, int i2, int i3) {
        int iZzg;
        int i4;
        boolean zZze;
        int i5;
        int iZzg2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iZzh;
        int i11;
        int iZzg3;
        boolean z;
        boolean zZze2;
        int i12;
        int iA;
        int iA2;
        int i13;
        int iZzg4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        float f;
        float f2;
        int i19;
        int iZzc;
        boolean zZze3;
        boolean zZze4;
        int i20;
        int iZzf;
        int iZzf2;
        int i21;
        int i22;
        int i23;
        zzhd zzhdVar = new zzhd(bArr, i2, i3);
        int iZzf3 = zzhdVar.zzf(8);
        int iZzf4 = zzhdVar.zzf(8);
        int iZzf5 = zzhdVar.zzf(8);
        int iZzg5 = zzhdVar.zzg();
        if (iZzf3 == 100 || iZzf3 == 110 || iZzf3 == 122 || iZzf3 == 244 || iZzf3 == 44 || iZzf3 == 83 || iZzf3 == 86 || iZzf3 == 118 || iZzf3 == 128) {
            iZzg = zzhdVar.zzg();
            if (iZzg == 3) {
                zZze = zzhdVar.zze();
                i4 = 3;
            } else {
                i4 = iZzg;
                zZze = false;
            }
            i5 = 16;
            int iZzg6 = zzhdVar.zzg();
            iZzg2 = zzhdVar.zzg();
            zzhdVar.zza();
            if (zzhdVar.zze()) {
                if (i4 != 3) {
                    i7 = 8;
                } else {
                    i7 = 12;
                }
                for (i8 = 0; i8 < i7; i8++) {
                    if (!zzhdVar.zze()) {
                        if (i8 < 6) {
                            i9 = 16;
                        } else {
                            i9 = 64;
                        }
                        iZzh = 8;
                        i11 = 8;
                        for (i10 = 0; i10 < i9; i10++) {
                            if (iZzh != 0) {
                                iZzh = ((zzhdVar.zzh() + i11) + 256) % 256;
                            }
                            if (iZzh != 0) {
                                i11 = iZzh;
                            }
                        }
                    }
                }
            }
            i6 = iZzg6;
        } else if (iZzf3 == 138) {
            iZzf3 = 138;
            iZzg = zzhdVar.zzg();
            if (iZzg == 3) {
                zZze = zzhdVar.zze();
                i4 = 3;
            } else {
                i4 = iZzg;
                zZze = false;
            }
            i5 = 16;
            int iZzg7 = zzhdVar.zzg();
            iZzg2 = zzhdVar.zzg();
            zzhdVar.zza();
            if (zzhdVar.zze()) {
                if (i4 != 3) {
                    i7 = 8;
                } else {
                    i7 = 12;
                }
                while (i8 < i7) {
                    if (!zzhdVar.zze()) {
                        if (i8 < 6) {
                            i9 = 16;
                        } else {
                            i9 = 64;
                        }
                        iZzh = 8;
                        i11 = 8;
                        while (i10 < i9) {
                            if (iZzh != 0) {
                                iZzh = ((zzhdVar.zzh() + i11) + 256) % 256;
                            }
                            if (iZzh != 0) {
                                i11 = iZzh;
                            }
                        }
                    }
                }
            }
            i6 = iZzg7;
        } else {
            iZzg = 1;
            i5 = 16;
            i6 = 0;
            zZze = false;
            iZzg2 = 0;
        }
        int iZzg8 = zzhdVar.zzg() + 4;
        int iZzg9 = zzhdVar.zzg();
        if (iZzg9 != 0) {
            if (iZzg9 == 1) {
                boolean zZze5 = zzhdVar.zze();
                zzhdVar.zzh();
                zzhdVar.zzh();
                long jZzg = zzhdVar.zzg();
                for (int i24 = 0; i24 < jZzg; i24++) {
                    zzhdVar.zzg();
                }
                z = zZze5;
                iZzg9 = 1;
                iZzg3 = 0;
            } else {
                iZzg3 = 0;
            }
            int iZzg10 = zzhdVar.zzg();
            zzhdVar.zza();
            int iZzg11 = zzhdVar.zzg() + 1;
            int iZzg12 = zzhdVar.zzg() + 1;
            zZze2 = zzhdVar.zze();
            i12 = 2 - (zZze2 ? 1 : 0);
            if (!zZze2) {
                zzhdVar.zza();
            }
            zzhdVar.zza();
            iA = iZzg11 * 16;
            iA2 = iZzg12 * i12 * 16;
            if (zzhdVar.zze()) {
                int iZzg13 = zzhdVar.zzg();
                int iZzg14 = zzhdVar.zzg();
                int iZzg15 = zzhdVar.zzg();
                int iZzg16 = zzhdVar.zzg();
                if (iZzg == 0) {
                    i23 = 1;
                } else {
                    if (iZzg == 3) {
                        i21 = 1;
                    } else {
                        i21 = 2;
                    }
                    if (iZzg == 1) {
                        i22 = 2;
                    } else {
                        i22 = 1;
                    }
                    i12 *= i22;
                    i23 = i21;
                }
                int i25 = i12;
                iA = do3.a(iZzg13, iZzg14, i23, iA);
                iA2 = do3.a(iZzg15, iZzg16, i25, iA2);
            } else {
                iZzf4 = iZzf4;
            }
            int i26 = iZzg2;
            int i27 = iZzg3;
            int i28 = iA;
            int i29 = iA2;
            if (iZzf3 != 44 || iZzf3 == 86 || iZzf3 == 100 || iZzf3 == 110 || iZzf3 == 122) {
                if ((iZzf4 & 16) != 0) {
                    i13 = iZzf3;
                    iZzg4 = 0;
                } else {
                    iZzg4 = i5;
                    i13 = iZzf3;
                }
            } else if (iZzf3 == 244) {
                iZzf3 = 244;
                if ((iZzf4 & 16) != 0) {
                    i13 = iZzf3;
                    iZzg4 = 0;
                } else {
                    iZzg4 = i5;
                    i13 = iZzf3;
                }
            } else {
                iZzg4 = i5;
                i13 = iZzf3;
            }
            i14 = -1;
            if (zzhdVar.zze()) {
                if (zzhdVar.zze()) {
                    iZzf = zzhdVar.zzf(8);
                    if (iZzf == 255) {
                        int i30 = i5;
                        iZzf2 = zzhdVar.zzf(i30);
                        int iZzf6 = zzhdVar.zzf(i30);
                        if (iZzf2 != 0 || iZzf6 == 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = iZzf2 / iZzf6;
                        }
                    } else if (iZzf < 17) {
                        f2 = zzb[iZzf];
                    } else {
                        k5c.v(new StringBuilder(String.valueOf(iZzf).length() + 35), "Unexpected aspect_ratio_idc value: ", iZzf, "NalUnitUtil");
                        f2 = 1.0f;
                    }
                } else {
                    f2 = 1.0f;
                }
                if (zzhdVar.zze()) {
                    zzhdVar.zza();
                }
                if (zzhdVar.zze()) {
                    zzhdVar.zzb(3);
                    if (true != zzhdVar.zze()) {
                        i20 = 2;
                    } else {
                        i20 = 1;
                    }
                    if (zzhdVar.zze()) {
                        int iZzf7 = zzhdVar.zzf(8);
                        int iZzf8 = zzhdVar.zzf(8);
                        zzhdVar.zzb(8);
                        int iZzb = zzi.zzb(iZzf7);
                        iZzc = zzi.zzc(iZzf8);
                        i19 = iZzb;
                    } else {
                        i19 = -1;
                        iZzc = -1;
                    }
                    i14 = i20;
                } else {
                    i19 = -1;
                    iZzc = -1;
                }
                if (zzhdVar.zze()) {
                    zzhdVar.zzg();
                    zzhdVar.zzg();
                }
                if (zzhdVar.zze()) {
                    zzhdVar.zzb(65);
                }
                zZze3 = zzhdVar.zze();
                if (zZze3) {
                    zzo(zzhdVar);
                }
                zZze4 = zzhdVar.zze();
                if (zZze4) {
                    zzo(zzhdVar);
                }
                if (zZze3 || zZze4) {
                    zzhdVar.zza();
                }
                zzhdVar.zza();
                if (zzhdVar.zze()) {
                    zzhdVar.zza();
                    zzhdVar.zzg();
                    zzhdVar.zzg();
                    zzhdVar.zzg();
                    zzhdVar.zzg();
                    iZzg4 = zzhdVar.zzg();
                    zzhdVar.zzg();
                }
                i15 = iZzg4;
                i16 = i19;
                i17 = i14;
                i18 = iZzc;
                f = f2;
            } else {
                i15 = iZzg4;
                i16 = -1;
                i17 = -1;
                i18 = -1;
                f = 1.0f;
            }
            return new zzgu(i13, iZzf4, iZzf5, iZzg5, iZzg10, i28, i29, f, i6, i26, zZze, zZze2, iZzg8, iZzg9, i27, z, i16, i17, i18, i15);
        }
        iZzg3 = zzhdVar.zzg() + 4;
        z = false;
        int iZzg17 = zzhdVar.zzg();
        zzhdVar.zza();
        int iZzg18 = zzhdVar.zzg() + 1;
        int iZzg19 = zzhdVar.zzg() + 1;
        zZze2 = zzhdVar.zze();
        i12 = 2 - (zZze2 ? 1 : 0);
        if (!zZze2) {
            zzhdVar.zza();
        }
        zzhdVar.zza();
        iA = iZzg18 * 16;
        iA2 = iZzg19 * i12 * 16;
        if (zzhdVar.zze()) {
            int iZzg110 = zzhdVar.zzg();
            int iZzg111 = zzhdVar.zzg();
            int iZzg112 = zzhdVar.zzg();
            int iZzg113 = zzhdVar.zzg();
            if (iZzg == 0) {
                i23 = 1;
            } else {
                if (iZzg == 3) {
                    i21 = 1;
                } else {
                    i21 = 2;
                }
                if (iZzg == 1) {
                    i22 = 2;
                } else {
                    i22 = 1;
                }
                i12 *= i22;
                i23 = i21;
            }
            int i210 = i12;
            iA = do3.a(iZzg110, iZzg111, i23, iA);
            iA2 = do3.a(iZzg112, iZzg113, i210, iA2);
        } else {
            iZzf4 = iZzf4;
        }
        int i211 = iZzg2;
        int i212 = iZzg3;
        int i213 = iA;
        int i214 = iA2;
        if (iZzf3 != 44) {
            if ((iZzf4 & 16) != 0) {
                i13 = iZzf3;
                iZzg4 = 0;
            } else {
                iZzg4 = i5;
                i13 = iZzf3;
            }
        } else if ((iZzf4 & 16) != 0) {
            i13 = iZzf3;
            iZzg4 = 0;
        } else {
            iZzg4 = i5;
            i13 = iZzf3;
        }
        i14 = -1;
        if (zzhdVar.zze()) {
            if (zzhdVar.zze()) {
                f2 = 1.0f;
            } else {
                iZzf = zzhdVar.zzf(8);
                if (iZzf == 255) {
                    int i31 = i5;
                    iZzf2 = zzhdVar.zzf(i31);
                    int iZzf9 = zzhdVar.zzf(i31);
                    if (iZzf2 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                    }
                } else if (iZzf < 17) {
                    f2 = zzb[iZzf];
                } else {
                    k5c.v(new StringBuilder(String.valueOf(iZzf).length() + 35), "Unexpected aspect_ratio_idc value: ", iZzf, "NalUnitUtil");
                    f2 = 1.0f;
                }
            }
            if (zzhdVar.zze()) {
                zzhdVar.zza();
            }
            if (zzhdVar.zze()) {
                zzhdVar.zzb(3);
                if (true != zzhdVar.zze()) {
                    i20 = 2;
                } else {
                    i20 = 1;
                }
                if (zzhdVar.zze()) {
                    int iZzf10 = zzhdVar.zzf(8);
                    int iZzf11 = zzhdVar.zzf(8);
                    zzhdVar.zzb(8);
                    int iZzb2 = zzi.zzb(iZzf10);
                    iZzc = zzi.zzc(iZzf11);
                    i19 = iZzb2;
                } else {
                    i19 = -1;
                    iZzc = -1;
                }
                i14 = i20;
            } else {
                i19 = -1;
                iZzc = -1;
            }
            if (zzhdVar.zze()) {
                zzhdVar.zzg();
                zzhdVar.zzg();
            }
            if (zzhdVar.zze()) {
                zzhdVar.zzb(65);
            }
            zZze3 = zzhdVar.zze();
            if (zZze3) {
                zzo(zzhdVar);
            }
            zZze4 = zzhdVar.zze();
            if (zZze4) {
                zzo(zzhdVar);
            }
            if (zZze3) {
                zzhdVar.zza();
            } else {
                zzhdVar.zza();
            }
            zzhdVar.zza();
            if (zzhdVar.zze()) {
                zzhdVar.zza();
                zzhdVar.zzg();
                zzhdVar.zzg();
                zzhdVar.zzg();
                zzhdVar.zzg();
                iZzg4 = zzhdVar.zzg();
                zzhdVar.zzg();
            }
            i15 = iZzg4;
            i16 = i19;
            i17 = i14;
            i18 = iZzc;
            f = f2;
        } else {
            i15 = iZzg4;
            i16 = -1;
            i17 = -1;
            i18 = -1;
            f = 1.0f;
        }
        return new zzgu(i13, iZzf4, iZzf5, iZzg5, iZzg17, i213, i214, f, i6, i211, zZze, zZze2, iZzg8, iZzg9, i212, z, i16, i17, i18, i15);
    }

    /* JADX WARN: Code duplicated, block: B:462:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0152  */
    /* JADX WARN: Multi-variable type inference failed */
    public static zzgs zzf(byte[] bArr, int i2, int i3) {
        int i4;
        zzgr zzgrVar;
        boolean z;
        int iZzf;
        int iZzf2;
        int iZzf3;
        int iZzf4;
        int i5;
        int i6;
        int i7;
        boolean[][] zArr;
        int[] iArr;
        boolean[][] zArr2;
        int[] iArr2;
        int i8;
        int i9;
        boolean zZze;
        int i10;
        int i11;
        int i12;
        int iZzg;
        int i13;
        int i14;
        int i15;
        boolean z2;
        boolean z3;
        zzhd zzhdVar = new zzhd(bArr, i2, i3);
        zzgj zzgjVarZzl = zzl(zzhdVar);
        zzhdVar.zzb(4);
        boolean zZze2 = zzhdVar.zze();
        boolean zZze3 = zzhdVar.zze();
        int iZzf5 = zzhdVar.zzf(6);
        int i16 = iZzf5 + 1;
        int iZzf6 = zzhdVar.zzf(3);
        zzhdVar.zzb(17);
        zzgk zzgkVarZzm = zzm(zzhdVar, true, iZzf6, null);
        for (int i17 = true != zzhdVar.zze() ? iZzf6 : 0; i17 <= iZzf6; i17++) {
            zzhdVar.zzg();
            zzhdVar.zzg();
            zzhdVar.zzg();
        }
        int iZzf7 = zzhdVar.zzf(6);
        int iZzg2 = zzhdVar.zzg() + 1;
        int i18 = 6;
        zzgl zzglVar = new zzgl(zzgzb.zzj(zzgkVarZzm), new int[1]);
        boolean z4 = i16 >= 2 && iZzg2 >= 2;
        boolean z5 = zZze2 && zZze3;
        int i19 = 1;
        int i20 = iZzf7 + 1;
        if (!z4 || !z5 || i20 < i16) {
            return new zzgs(zzgjVarZzl, null, zzglVar, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, iZzg2, i20);
        int[] iArr4 = new int[iZzg2];
        int[] iArr5 = new int[iZzg2];
        iArr3[0][0] = 0;
        iArr4[0] = 1;
        iArr5[0] = 0;
        for (int i21 = 1; i21 < iZzg2; i21++) {
            int i22 = 0;
            for (int i23 = 0; i23 <= iZzf7; i23++) {
                if (zzhdVar.zze()) {
                    iArr3[i21][i22] = i23;
                    iArr5[i21] = i23;
                    i22++;
                }
                iArr4[i21] = i22;
            }
        }
        if (zzhdVar.zze()) {
            zzhdVar.zzb(64);
            if (zzhdVar.zze()) {
                zzhdVar.zzg();
            }
            int iZzg3 = zzhdVar.zzg();
            int i24 = 0;
            while (i24 < iZzg3) {
                zzhdVar.zzg();
                if (i24 == 0 || zzhdVar.zze()) {
                    boolean zZze4 = zzhdVar.zze();
                    boolean zZze5 = zzhdVar.zze();
                    if (zZze4 || zZze5) {
                        zZze = zzhdVar.zze();
                        iZzg3 = iZzg3;
                        if (zZze) {
                            zzhdVar.zzb(19);
                        }
                        zzhdVar.zzb(8);
                        if (zZze) {
                            zzhdVar.zzb(4);
                        }
                        zzhdVar.zzb(15);
                        i11 = zZze4;
                        i10 = zZze5;
                    } else {
                        z3 = zZze4;
                        z2 = zZze5;
                    }
                    i12 = 0;
                    while (i12 <= iZzf6) {
                        if (!zzhdVar.zze() || zzhdVar.zze()) {
                            zzhdVar.zzg();
                        } else {
                            if (zzhdVar.zze()) {
                                iZzg = 0;
                            }
                            zzgj zzgjVar = zzgjVarZzl;
                            i13 = i11 + i10;
                            int[][] iArr6 = iArr3;
                            i14 = 0;
                            while (i14 < i13) {
                                int i25 = i13;
                                for (i15 = 0; i15 <= iZzg; i15++) {
                                    zzhdVar.zzg();
                                    zzhdVar.zzg();
                                    if (zZze) {
                                        zzhdVar.zzg();
                                        zzhdVar.zzg();
                                    }
                                    zzhdVar.zza();
                                }
                                i14++;
                                i13 = i25;
                            }
                            i12++;
                            zzgjVarZzl = zzgjVar;
                            iArr3 = iArr6;
                        }
                        iZzg = zzhdVar.zzg();
                        zzgj zzgjVar2 = zzgjVarZzl;
                        i13 = i11 + i10;
                        int[][] iArr7 = iArr3;
                        i14 = 0;
                        while (i14 < i13) {
                            int i26 = i13;
                            while (i15 <= iZzg) {
                                zzhdVar.zzg();
                                zzhdVar.zzg();
                                if (zZze) {
                                    zzhdVar.zzg();
                                    zzhdVar.zzg();
                                }
                                zzhdVar.zza();
                            }
                            i14++;
                            i13 = i26;
                        }
                        i12++;
                        zzgjVarZzl = zzgjVar2;
                        iArr3 = iArr7;
                    }
                    i24++;
                    iZzg3 = iZzg3;
                } else {
                    z3 = false;
                    z2 = false;
                }
                zZze = false;
                i11 = z3;
                i10 = z2;
                i12 = 0;
                while (i12 <= iZzf6) {
                    if (zzhdVar.zze()) {
                        zzhdVar.zzg();
                        iZzg = zzhdVar.zzg();
                    } else {
                        zzhdVar.zzg();
                        iZzg = zzhdVar.zzg();
                    }
                    zzgj zzgjVar3 = zzgjVarZzl;
                    i13 = i11 + i10;
                    int[][] iArr8 = iArr3;
                    i14 = 0;
                    while (i14 < i13) {
                        int i27 = i13;
                        while (i15 <= iZzg) {
                            zzhdVar.zzg();
                            zzhdVar.zzg();
                            if (zZze) {
                                zzhdVar.zzg();
                                zzhdVar.zzg();
                            }
                            zzhdVar.zza();
                        }
                        i14++;
                        i13 = i27;
                    }
                    i12++;
                    zzgjVarZzl = zzgjVar3;
                    iArr3 = iArr8;
                }
                i24++;
                iZzg3 = iZzg3;
            }
        }
        zzgj zzgjVar4 = zzgjVarZzl;
        int[][] iArr9 = iArr3;
        if (!zzhdVar.zze()) {
            return new zzgs(zzgjVar4, null, zzglVar, null, null);
        }
        zzhdVar.zzc();
        zzgk zzgkVarZzm2 = zzm(zzhdVar, false, iZzf6, zzgkVarZzm);
        boolean zZze6 = zzhdVar.zze();
        boolean[] zArr3 = new boolean[16];
        int i28 = 0;
        for (int i29 = 0; i29 < 16; i29++) {
            boolean zZze7 = zzhdVar.zze();
            zArr3[i29] = zZze7;
            if (zZze7) {
                i28++;
            }
        }
        if (i28 == 0 || !zArr3[1]) {
            return new zzgs(zzgjVar4, null, zzglVar, null, null);
        }
        int i30 = i28 + 1;
        int[] iArr10 = new int[i28];
        for (int i31 = 0; i31 < i28 - (zZze6 ? 1 : 0); i31++) {
            iArr10[i31] = zzhdVar.zzf(3);
        }
        int[] iArr11 = new int[i30];
        if (zZze6) {
            for (int i32 = 1; i32 < i28; i32++) {
                for (int i33 = 0; i33 < i32; i33++) {
                    iArr11[i32] = iArr10[i33] + 1 + iArr11[i32];
                }
            }
            iArr11[i28] = 6;
        }
        int[][] iArr12 = (int[][]) Array.newInstance((Class<?>) cls, i16, i28);
        int[] iArr13 = new int[i16];
        iArr13[0] = 0;
        boolean zZze8 = zzhdVar.zze();
        int i34 = 1;
        while (i34 < i16) {
            if (zZze8) {
                iArr13[i34] = zzhdVar.zzf(i18);
            } else {
                iArr13[i34] = i34;
            }
            if (zZze6) {
                i9 = i34;
                int i35 = 0;
                while (i35 < i28) {
                    int i36 = i35 + 1;
                    iArr12[i9][i35] = (iArr13[i9] & ((1 << iArr11[i36]) - 1)) >> iArr11[i35];
                    i35 = i36;
                }
            } else {
                int i37 = 0;
                while (i37 < i28) {
                    iArr12[i34][i37] = zzhdVar.zzf(iArr10[i37] + 1);
                    i37++;
                    i34 = i34;
                }
                i9 = i34;
            }
            i34 = i9 + 1;
            i18 = 6;
        }
        int[] iArr14 = new int[i20];
        int i38 = 1;
        int i39 = 0;
        while (i39 < i16) {
            iArr14[iArr13[i39]] = -1;
            int[] iArr15 = iArr14;
            int i40 = 0;
            int i41 = 0;
            while (i40 < 16) {
                if (zArr3[i40]) {
                    i8 = i19;
                    if (i40 == i8) {
                        iArr15[iArr13[i39]] = iArr12[i39][i41];
                        i40 = i8;
                    }
                    i41++;
                } else {
                    i8 = i19;
                }
                i40 += i8;
                i19 = i8;
            }
            if (i39 > 0) {
                int i42 = 0;
                while (true) {
                    if (i42 >= i39) {
                        i38++;
                        break;
                    }
                    if (iArr15[iArr13[i39]] == iArr15[iArr13[i42]]) {
                        break;
                    }
                    i42++;
                }
            }
            i39++;
            iArr14 = iArr15;
            i19 = 1;
        }
        int[] iArr16 = iArr14;
        int iZzf8 = zzhdVar.zzf(4);
        if (i38 < 2 || iZzf8 == 0) {
            return new zzgs(zzgjVar4, null, zzglVar, null, null);
        }
        int[] iArr17 = new int[i38];
        for (int i43 = 0; i43 < i38; i43++) {
            iArr17[i43] = zzhdVar.zzf(iZzf8);
        }
        int[] iArr18 = new int[i20];
        for (int i44 = 0; i44 < i16; i44++) {
            iArr18[Math.min(iArr13[i44], iZzf7)] = i44;
        }
        zzgyy zzgyyVar = new zzgyy();
        int i45 = 0;
        while (i45 <= iZzf7) {
            int[] iArr19 = iArr17;
            int i46 = i38;
            int iMin = Math.min(iArr16[i45], i46 - 1);
            int[] iArr20 = iArr18;
            zzgyyVar.zzf(new zzgi(iArr20[i45], iMin >= 0 ? iArr19[iMin] : -1));
            i45++;
            i38 = i46;
            iArr17 = iArr19;
            iArr18 = iArr20;
        }
        zzgzb zzgzbVarZzi = zzgyyVar.zzi();
        if (((zzgi) zzgzbVarZzi.get(0)).zzb == -1) {
            return new zzgs(zzgjVar4, null, zzglVar, null, null);
        }
        int i47 = 1;
        while (true) {
            zzgj zzgjVar5 = zzgjVar4;
            if (i47 > iZzf7) {
                zzgjVar4 = zzgjVar5;
                i4 = -1;
                i47 = -1;
                break;
            }
            zzgjVar4 = zzgjVar5;
            i4 = -1;
            if (((zzgi) zzgzbVarZzi.get(i47)).zzb != -1) {
                break;
            }
            i47++;
        }
        if (i47 == i4) {
            return new zzgs(zzgjVar4, null, zzglVar, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i16, i16);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i16, i16);
        int i48 = 1;
        while (i48 < i16) {
            boolean[][] zArr6 = zArr5;
            for (int i49 = 0; i49 < i48; i49++) {
                boolean[] zArr7 = zArr4[i48];
                boolean[] zArr8 = zArr6[i48];
                boolean zZze9 = zzhdVar.zze();
                zArr8[i49] = zZze9;
                zArr7[i49] = zZze9;
            }
            i48++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i50 = 1; i50 < i16; i50++) {
            int i51 = 0;
            while (i51 < iZzf5) {
                int i52 = i51;
                for (int i53 = 0; i53 < i50; i53++) {
                    boolean[] zArr10 = zArr9[i50];
                    if (zArr10[i53] && zArr9[i53][i52]) {
                        zArr10[i52] = true;
                        break;
                    }
                }
                i51 = i52 + 1;
            }
        }
        int[] iArr21 = new int[i20];
        int i54 = 0;
        while (i54 < i16) {
            int[] iArr22 = iArr21;
            int i55 = 0;
            for (int i56 = 0; i56 < i54; i56++) {
                i55 += zArr4[i54][i56] ? 1 : 0;
            }
            iArr22[iArr13[i54]] = i55;
            i54++;
            iArr21 = iArr22;
        }
        int[] iArr23 = iArr21;
        int i57 = 0;
        for (int i58 = 0; i58 < i16; i58++) {
            if (iArr23[iArr13[i58]] == 0) {
                i57++;
            }
        }
        if (i57 > 1) {
            return new zzgs(zzgjVar4, null, zzglVar, null, null);
        }
        int[] iArr24 = new int[i16];
        int[] iArr25 = new int[iZzg2];
        if (zzhdVar.zze()) {
            int i59 = 0;
            while (i59 < i16) {
                int i60 = i59;
                iArr24[i60] = zzhdVar.zzf(3);
                i59 = i60 + 1;
            }
        } else {
            Arrays.fill(iArr24, 0, i16, iZzf6);
        }
        int i61 = 0;
        while (i61 < iZzg2) {
            int[] iArr26 = iArr24;
            int i62 = i61;
            int[] iArr27 = iArr13;
            int iMax = 0;
            for (int i63 = 0; i63 < iArr4[i62]; i63++) {
                iMax = Math.max(iMax, iArr26[((zzgi) zzgzbVarZzi.get(iArr9[i62][i63])).zza]);
            }
            iArr25[i62] = iMax + 1;
            i61 = i62 + 1;
            iArr24 = iArr26;
            iArr13 = iArr27;
        }
        int[] iArr28 = iArr13;
        if (zzhdVar.zze()) {
            int i64 = 0;
            while (i64 < iZzf5) {
                int i65 = i64 + 1;
                int i66 = i65;
                while (i66 < i16) {
                    if (zArr4[i66][i64]) {
                        zzhdVar.zzb(3);
                    }
                    i66++;
                    i64 = i64;
                }
                i64 = i65;
            }
        }
        zzhdVar.zza();
        int iZzg4 = zzhdVar.zzg() + 1;
        zzgyy zzgyyVar2 = new zzgyy();
        zzgyyVar2.zzf(zzgkVarZzm);
        if (iZzg4 > 1) {
            zzgyyVar2.zzf(zzgkVarZzm2);
            for (int i67 = 2; i67 < iZzg4; i67++) {
                zzgkVarZzm2 = zzm(zzhdVar, zzhdVar.zze(), iZzf6, zzgkVarZzm2);
                zzgyyVar2.zzf(zzgkVarZzm2);
            }
        }
        zzgzb zzgzbVarZzi2 = zzgyyVar2.zzi();
        int iZzg5 = zzhdVar.zzg() + iZzg2;
        if (iZzg5 > iZzg2) {
            return new zzgs(zzgjVar4, null, zzglVar, null, null);
        }
        int iZzf9 = zzhdVar.zzf(2);
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) cls2, iZzg5, i20);
        int[] iArr29 = new int[iZzg5];
        int i68 = 0;
        int[] iArr30 = new int[iZzg5];
        int i69 = 0;
        while (i69 < iZzg2) {
            iArr29[i69] = i68;
            int i70 = i69;
            int i71 = iArr5[i70];
            iArr30[i70] = i71;
            if (iZzf9 == 0) {
                iArr = iArr5;
                zArr2 = zArr11;
                iArr2 = iArr29;
                Arrays.fill(zArr11[i70], i68, iArr4[i70], true);
                iArr2[i70] = iArr4[i70];
            } else {
                iArr = iArr5;
                zArr2 = zArr11;
                iArr2 = iArr29;
                if (iZzf9 == 1) {
                    for (int i72 = 0; i72 < iArr4[i70]; i72++) {
                        zArr2[i70][i72] = iArr9[i70][i72] == i71;
                    }
                    iArr2[i70] = 1;
                } else {
                    i68 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i69 = i70 + 1;
                iArr5 = iArr;
                zArr11 = zArr2;
                iArr29 = iArr2;
            }
            i68 = 0;
            i69 = i70 + 1;
            iArr5 = iArr;
            zArr11 = zArr2;
            iArr29 = iArr2;
        }
        boolean[][] zArr12 = zArr11;
        int[] iArr31 = iArr29;
        int[] iArr32 = new int[i20];
        int i73 = 2;
        int[] iArr33 = new int[2];
        iArr33[1] = i20;
        iArr33[i68] = iZzg5;
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr33);
        int i74 = 1;
        int i75 = 0;
        while (i74 < iZzg5) {
            if (iZzf9 == i73) {
                for (int i76 = 0; i76 < iArr4[i74]; i76++) {
                    zArr12[i74][i76] = zzhdVar.zze();
                    int i77 = iArr31[i74];
                    boolean z6 = zArr12[i74][i76];
                    iArr31[i74] = i77 + (z6 ? 1 : 0);
                    if (z6) {
                        iArr30[i74] = iArr9[i74][i76];
                    }
                }
            }
            if (i75 == 0) {
                i5 = 0;
                if (iArr9[i74][0] == 0 && zArr12[i74][0]) {
                    i75 = 0;
                    for (int i78 = 1; i78 < iArr4[i74]; i78++) {
                        if (iArr9[i74][i78] == i47 && zArr12[i74][i47]) {
                            i75 = i74;
                        }
                    }
                } else {
                    i75 = 0;
                }
            } else {
                i5 = 0;
            }
            int i79 = i5;
            while (i79 < iArr4[i74]) {
                if (iZzg4 > 1) {
                    zArr13[i74][i79] = zArr12[i74][i79];
                    zArr = zArr4;
                    i6 = iZzg4;
                    int iZzc = zzhcg.zzc(iZzg4, RoundingMode.CEILING);
                    if (zArr13[i74][i79]) {
                        i7 = iZzf9;
                        break;
                    }
                    int i80 = ((zzgi) zzgzbVarZzi.get(iArr9[i74][i79])).zza;
                    int i81 = i5;
                    while (true) {
                        if (i81 >= i79) {
                            i7 = iZzf9;
                            break;
                        }
                        i7 = iZzf9;
                        if (zArr9[i80][((zzgi) zzgzbVarZzi.get(iArr9[i74][i81])).zza]) {
                            zArr13[i74][i79] = true;
                            break;
                        }
                        i81++;
                        iZzf9 = i7;
                    }
                    if (zArr13[i74][i79]) {
                        if (i75 <= 0 || i74 != i75) {
                            zzhdVar.zzb(iZzc);
                        } else {
                            iArr32[i79] = zzhdVar.zzf(iZzc);
                        }
                    }
                } else {
                    i6 = iZzg4;
                    i7 = iZzf9;
                    zArr = zArr4;
                }
                i79++;
                zArr4 = zArr;
                iZzg4 = i6;
                iZzf9 = i7;
            }
            int i82 = iZzg4;
            int i83 = iZzf9;
            boolean[][] zArr14 = zArr4;
            if (iArr31[i74] == 1 && iArr23[iArr30[i74]] > 0) {
                zzhdVar.zza();
            }
            i74++;
            zArr4 = zArr14;
            iZzg4 = i82;
            iZzf9 = i83;
            i73 = 2;
        }
        boolean[][] zArr15 = zArr4;
        if (i75 == 0) {
            return new zzgs(zzgjVar4, null, zzglVar, null, null);
        }
        zzgj zzgjVar6 = zzgjVar4;
        int iZzg6 = zzhdVar.zzg();
        int i84 = iZzg6 + 1;
        zzgyy zzgyyVarZzu = zzgzb.zzu(i84);
        int[] iArr34 = new int[i16];
        int i85 = 0;
        while (i85 < i84) {
            int iZzf10 = zzhdVar.zzf(16);
            int iZzf11 = zzhdVar.zzf(16);
            if (zzhdVar.zze()) {
                iZzf2 = zzhdVar.zzf(2);
                if (iZzf2 == 3) {
                    zzhdVar.zza();
                }
                iZzf3 = zzhdVar.zzf(4);
                iZzf4 = zzhdVar.zzf(4);
            } else {
                iZzf2 = 0;
                iZzf3 = 0;
                iZzf4 = 0;
            }
            if (zzhdVar.zze()) {
                int iZzg7 = zzhdVar.zzg();
                int iZzg8 = zzhdVar.zzg();
                int iZzg9 = zzhdVar.zzg();
                int iZzg10 = zzhdVar.zzg();
                iZzf10 = zzn(iZzf10, iZzf2, iZzg7, iZzg8);
                iZzf11 -= (iZzf2 == 1 ? 2 : 1) * (iZzg9 + iZzg10);
            }
            zzgyyVarZzu.zzf(new zzgm(iZzf2, iZzf3, iZzf4, iZzf10, iZzf11));
            i85++;
            zzgzbVarZzi = zzgzbVarZzi;
            zzgjVar6 = zzgjVar6;
        }
        zzgzb zzgzbVar = zzgzbVarZzi;
        zzgj zzgjVar7 = zzgjVar6;
        if (i84 <= 1 || !zzhdVar.zze()) {
            for (int i86 = 1; i86 < i16; i86++) {
                iArr34[i86] = Math.min(i86, iZzg6);
            }
        } else {
            int iZzc2 = zzhcg.zzc(i84, RoundingMode.CEILING);
            for (int i87 = 1; i87 < i16; i87++) {
                iArr34[i87] = zzhdVar.zzf(iZzc2);
            }
        }
        zzgn zzgnVar = new zzgn(zzgyyVarZzu.zzi(), iArr34);
        zzhdVar.zzb(2);
        for (int i88 = 1; i88 < i16; i88++) {
            if (iArr23[iArr28[i88]] == 0) {
                zzhdVar.zza();
            }
        }
        for (int i89 = 1; i89 < iZzg5; i89++) {
            boolean zZze10 = zzhdVar.zze();
            int i90 = 0;
            while (i90 < iArr25[i89]) {
                if ((i90 <= 0 || !zZze10) ? i90 == 0 : zzhdVar.zze()) {
                    for (int i91 = 0; i91 < iArr4[i89]; i91++) {
                        if (zArr13[i89][i91]) {
                            zzhdVar.zzg();
                        }
                    }
                    zzhdVar.zzg();
                    zzhdVar.zzg();
                }
                i90++;
            }
        }
        int iZzg11 = zzhdVar.zzg() + 2;
        if (zzhdVar.zze()) {
            zzhdVar.zzb(iZzg11);
        } else {
            for (int i92 = 1; i92 < i16; i92++) {
                for (int i93 = 0; i93 < i92; i93++) {
                    if (zArr15[i92][i93]) {
                        zzhdVar.zzb(iZzg11);
                    }
                }
            }
        }
        int iZzg12 = zzhdVar.zzg();
        for (int i94 = 1; i94 <= iZzg12; i94++) {
            zzhdVar.zzb(8);
        }
        if (zzhdVar.zze()) {
            zzhdVar.zzc();
            if (zzhdVar.zze() || zzhdVar.zze()) {
                zzhdVar.zza();
            }
            boolean zZze11 = zzhdVar.zze();
            boolean zZze12 = zzhdVar.zze();
            if (zZze11 || zZze12) {
                for (int i95 = 0; i95 < iZzg2; i95++) {
                    for (int i96 = 0; i96 < iArr25[i95]; i96++) {
                        boolean zZze13 = zZze11 ? zzhdVar.zze() : false;
                        boolean zZze14 = zZze12 ? zzhdVar.zze() : false;
                        if (zZze13) {
                            zzhdVar.zzb(32);
                        }
                        if (zZze14) {
                            zzhdVar.zzb(18);
                        }
                    }
                }
            }
            boolean zZze15 = zzhdVar.zze();
            if (zZze15) {
                z = true;
                iZzf = zzhdVar.zzf(4) + 1;
            } else {
                z = true;
                iZzf = i16;
            }
            zzgyy zzgyyVarZzu2 = zzgzb.zzu(iZzf);
            int[] iArr35 = new int[i16];
            int i97 = 0;
            while (i97 < iZzf) {
                zzhdVar.zzb(3);
                int i98 = z != zzhdVar.zze() ? 2 : 1;
                int iZzb = zzi.zzb(zzhdVar.zzf(8));
                int iZzc3 = zzi.zzc(zzhdVar.zzf(8));
                zzhdVar.zzb(8);
                zzgyyVarZzu2.zzf(new zzgq(iZzb, i98, iZzc3));
                i97++;
                z = true;
            }
            if (zZze15 && iZzf > 1) {
                for (int i99 = 0; i99 < i16; i99++) {
                    iArr35[i99] = zzhdVar.zzf(4);
                }
            }
            zzgrVar = new zzgr(zzgyyVarZzu2.zzi(), iArr35);
        } else {
            zzgrVar = null;
        }
        return new zzgs(zzgjVar7, zzgzbVar, new zzgl(zzgzbVarZzi2, iArr32), zzgnVar, zzgrVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX WARN: Code duplicated, block: B:199:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    public static zzgp zzg(byte[] bArr, int i2, int i3, @Nullable zzgs zzgsVar) {
        boolean z;
        int i4;
        int i5;
        int i6;
        int iZzn;
        int i7;
        int i8;
        int i9;
        int iZzg;
        int i10;
        int iZzg2;
        int i11;
        int iMax;
        float f;
        int i12;
        int i13;
        int i14;
        int iZzb;
        int iZzc;
        int i15;
        zzgr zzgrVar;
        int i16;
        zzgn zzgnVar;
        zzgj zzgjVarZzl = zzl(new zzhd(bArr, i2, i3));
        zzhd zzhdVar = new zzhd(bArr, i2 + 2, i3);
        zzhdVar.zzb(4);
        int iZzf = zzhdVar.zzf(3);
        int i17 = zzgjVarZzl.zzb;
        int i18 = 1;
        if (i17 == 0 || iZzf != 7) {
            z = false;
        } else {
            iZzf = 7;
            z = true;
        }
        if (zzgsVar != null) {
            zzgzb zzgzbVar = zzgsVar.zza;
            if (zzgzbVar.isEmpty()) {
                i4 = 0;
            } else {
                i4 = ((zzgi) zzgzbVar.get(Math.min(i17, zzgzbVar.size() - 1))).zza;
            }
        } else {
            i4 = 0;
        }
        zzgk zzgkVarZzm = null;
        if (!z) {
            zzhdVar.zza();
            zzgkVarZzm = zzm(zzhdVar, true, iZzf, null);
        } else if (zzgsVar != null) {
            zzgl zzglVar = zzgsVar.zzb;
            int i19 = zzglVar.zzb[i4];
            zzgzb zzgzbVar2 = zzglVar.zza;
            if (zzgzbVar2.size() > i19) {
                zzgkVarZzm = (zzgk) zzgzbVar2.get(i19);
            }
        }
        int iZzg3 = zzhdVar.zzg();
        if (z) {
            int iZzf2 = zzhdVar.zze() ? zzhdVar.zzf(8) : -1;
            if (zzgsVar == null || (zzgnVar = zzgsVar.zzc) == null) {
                i8 = 0;
                iZzg = 0;
                i10 = 0;
                iZzg2 = 0;
                i9 = 0;
                i7 = 0;
                i11 = 0;
            } else {
                if (iZzf2 == -1) {
                    iZzf2 = zzgnVar.zzb[i4];
                }
                if (iZzf2 != -1) {
                    zzgzb zzgzbVar3 = zzgnVar.zza;
                    if (zzgzbVar3.size() > iZzf2) {
                        zzgm zzgmVar = (zzgm) zzgzbVar3.get(iZzf2);
                        int i20 = zzgmVar.zza;
                        i7 = zzgmVar.zzd;
                        i9 = zzgmVar.zze;
                        iZzg = zzgmVar.zzb;
                        iZzg2 = zzgmVar.zzc;
                        i10 = i20;
                        i8 = i9;
                        i11 = i7;
                    } else {
                        i8 = 0;
                        iZzg = 0;
                        i10 = 0;
                        iZzg2 = 0;
                        i9 = 0;
                        i7 = 0;
                        i11 = 0;
                    }
                } else {
                    i8 = 0;
                    iZzg = 0;
                    i10 = 0;
                    iZzg2 = 0;
                    i9 = 0;
                    i7 = 0;
                    i11 = 0;
                }
            }
        } else {
            int iZzg4 = zzhdVar.zzg();
            if (iZzg4 == 3) {
                zzhdVar.zza();
                i5 = 3;
            } else {
                i5 = iZzg4;
            }
            int iZzg5 = zzhdVar.zzg();
            int iZzg6 = zzhdVar.zzg();
            if (zzhdVar.zze()) {
                int iZzg7 = zzhdVar.zzg();
                int iZzg8 = zzhdVar.zzg();
                int iZzg9 = zzhdVar.zzg();
                int iZzg10 = zzhdVar.zzg();
                iZzn = zzn(iZzg5, i5, iZzg7, iZzg8);
                i6 = iZzg6 - ((i5 == 1 ? 2 : 1) * (iZzg9 + iZzg10));
            } else {
                i6 = iZzg6;
                iZzn = iZzg5;
            }
            i7 = iZzn;
            i8 = iZzg6;
            i9 = i6;
            iZzg = zzhdVar.zzg();
            i10 = iZzg4;
            iZzg2 = zzhdVar.zzg();
            i11 = iZzg5;
        }
        int iZzg11 = zzhdVar.zzg();
        if (z) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i21 = true != zzhdVar.zze() ? iZzf : 0; i21 <= iZzf; i21++) {
                zzhdVar.zzg();
                iMax = Math.max(zzhdVar.zzg(), iMax);
                zzhdVar.zzg();
            }
        }
        zzhdVar.zzg();
        zzhdVar.zzg();
        zzhdVar.zzg();
        zzhdVar.zzg();
        zzhdVar.zzg();
        zzhdVar.zzg();
        if (zzhdVar.zze()) {
            if (z && zzhdVar.zze()) {
                zzhdVar.zzb(6);
            } else if (zzhdVar.zze()) {
                int i22 = 4;
                int i23 = 0;
                while (i23 < i22) {
                    int i24 = i22;
                    int i25 = i8;
                    int i26 = 0;
                    while (i26 < 6) {
                        if (zzhdVar.zze()) {
                            int iMin = Math.min(64, i18 << ((i23 + i23) + 4));
                            if (i23 > i18) {
                                zzhdVar.zzh();
                            }
                            for (int i27 = 0; i27 < iMin; i27++) {
                                zzhdVar.zzh();
                            }
                        } else {
                            zzhdVar.zzg();
                        }
                        i26 += i23 == 3 ? 3 : 1;
                        i18 = 1;
                    }
                    i23++;
                    i8 = i25;
                    i22 = i24;
                    i18 = 1;
                }
            }
        }
        int i28 = i8;
        zzhdVar.zzb(2);
        if (zzhdVar.zze()) {
            zzhdVar.zzb(8);
            zzhdVar.zzg();
            zzhdVar.zzg();
            zzhdVar.zza();
        }
        int iZzg12 = zzhdVar.zzg();
        int i29 = 0;
        int[] iArr = new int[0];
        int i30 = iZzf;
        int[] iArrCopyOf = new int[0];
        int i31 = iZzg;
        int i32 = -1;
        int i33 = -1;
        while (i29 < iZzg12) {
            if (i29 == 0 || !zzhdVar.zze()) {
                int iZzg13 = zzhdVar.zzg();
                int iZzg14 = zzhdVar.zzg();
                int[] iArr2 = new int[iZzg13];
                int i34 = 0;
                while (i34 < iZzg13) {
                    iArr2[i34] = (i34 > 0 ? iArr2[i34 - 1] : 0) - (zzhdVar.zzg() + 1);
                    zzhdVar.zza();
                    i34++;
                }
                int[] iArr3 = new int[iZzg14];
                int i35 = 0;
                while (i35 < iZzg14) {
                    iArr3[i35] = zzhdVar.zzg() + 1 + (i35 > 0 ? iArr3[i35 - 1] : 0);
                    zzhdVar.zza();
                    i35++;
                }
                iArr = iArr2;
                iArrCopyOf = iArr3;
                i32 = iZzg13;
                i33 = iZzg14;
            } else {
                int i36 = i32 + i33;
                boolean zZze = zzhdVar.zze();
                boolean z2 = true;
                int iZzg15 = zzhdVar.zzg() + 1;
                int i37 = 1 - ((zZze ? 1 : 0) + (zZze ? 1 : 0));
                int i38 = i36 + 1;
                boolean[] zArr = new boolean[i38];
                int i39 = 0;
                while (i39 <= i36) {
                    if (zzhdVar.zze()) {
                        zArr[i39] = z2;
                    } else {
                        zArr[i39] = zzhdVar.zze();
                    }
                    i39++;
                    z2 = true;
                }
                int i40 = i33 - 1;
                int[] iArr4 = new int[i38];
                int[] iArr5 = new int[i38];
                int i41 = 0;
                while (true) {
                    i16 = i37 * iZzg15;
                    if (i40 < 0) {
                        break;
                    }
                    int i42 = iArrCopyOf[i40] + i16;
                    if (i42 < 0 && zArr[i32 + i40]) {
                        iArr4[i41] = i42;
                        i41++;
                    }
                    i40--;
                }
                if (i16 < 0 && zArr[i36]) {
                    iArr4[i41] = i16;
                    i41++;
                }
                int i43 = i41;
                for (int i44 = 0; i44 < i32; i44++) {
                    int i45 = iArr[i44] + i16;
                    if (i45 < 0 && zArr[i44]) {
                        iArr4[i43] = i45;
                        i43++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i43);
                int i46 = 0;
                for (int i47 = i32 - 1; i47 >= 0; i47--) {
                    int i48 = iArr[i47] + i16;
                    if (i48 > 0 && zArr[i47]) {
                        iArr5[i46] = i48;
                        i46++;
                    }
                }
                if (i16 > 0 && zArr[i36]) {
                    iArr5[i46] = i16;
                    i46++;
                }
                int i49 = i46;
                for (int i50 = 0; i50 < i33; i50++) {
                    int i51 = iArrCopyOf[i50] + i16;
                    if (i51 > 0 && zArr[i32 + i50]) {
                        iArr5[i49] = i51;
                        i49++;
                    }
                }
                iArr = iArrCopyOf2;
                iArrCopyOf = Arrays.copyOf(iArr5, i49);
                i32 = i43;
                i33 = i49;
            }
            i29++;
            iZzg12 = iZzg12;
            i4 = i4;
            zzgjVarZzl = zzgjVarZzl;
        }
        zzgj zzgjVar = zzgjVarZzl;
        int i52 = i4;
        if (zzhdVar.zze()) {
            int iZzg16 = zzhdVar.zzg();
            for (int i53 = 0; i53 < iZzg16; i53++) {
                zzhdVar.zzb(iZzg11 + 5);
            }
        }
        zzhdVar.zzb(2);
        float f2 = 1.0f;
        if (zzhdVar.zze()) {
            if (zzhdVar.zze()) {
                int iZzf3 = zzhdVar.zzf(8);
                if (iZzf3 == 255) {
                    int iZzf4 = zzhdVar.zzf(16);
                    int iZzf5 = zzhdVar.zzf(16);
                    if (iZzf4 != 0 && iZzf5 != 0) {
                        f2 = iZzf4 / iZzf5;
                    }
                } else if (iZzf3 < 17) {
                    f2 = zzb[iZzf3];
                } else {
                    k5c.v(new StringBuilder(String.valueOf(iZzf3).length() + 35), "Unexpected aspect_ratio_idc value: ", iZzf3, "NalUnitUtil");
                }
            }
            if (zzhdVar.zze()) {
                zzhdVar.zza();
            }
            if (zzhdVar.zze()) {
                zzhdVar.zzb(3);
                i15 = true != zzhdVar.zze() ? 2 : 1;
                if (zzhdVar.zze()) {
                    int iZzf6 = zzhdVar.zzf(8);
                    int iZzf7 = zzhdVar.zzf(8);
                    zzhdVar.zzb(8);
                    iZzb = zzi.zzb(iZzf6);
                    iZzc = zzi.zzc(iZzf7);
                } else {
                    iZzb = -1;
                    iZzc = -1;
                }
            } else if (zzgsVar == null || (zzgrVar = zzgsVar.zzd) == null) {
                iZzb = -1;
                iZzc = -1;
                i15 = -1;
            } else {
                int i54 = zzgrVar.zzb[i52];
                zzgzb zzgzbVar4 = zzgrVar.zza;
                if (zzgzbVar4.size() > i54) {
                    zzgq zzgqVar = (zzgq) zzgzbVar4.get(i54);
                    int i55 = zzgqVar.zza;
                    int i56 = zzgqVar.zzb;
                    iZzc = zzgqVar.zzc;
                    iZzb = i55;
                    i15 = i56;
                } else {
                    iZzb = -1;
                    iZzc = -1;
                    i15 = -1;
                }
            }
            if (zzhdVar.zze()) {
                zzhdVar.zzg();
                zzhdVar.zzg();
            }
            zzhdVar.zza();
            if (zzhdVar.zze()) {
                i9 += i9;
            }
            i12 = iZzb;
            i14 = iZzc;
            f = f2;
            i13 = i15;
        } else {
            f = 1.0f;
            i12 = -1;
            i13 = -1;
            i14 = -1;
        }
        return new zzgp(zzgjVar, i30, zzgkVarZzm, i10, i31, iZzg2, iZzg3, i7, i9, i11, i28, f, iMax, i12, i13, i14);
    }

    public static zzgt zzh(byte[] bArr, int i2, int i3) {
        zzhd zzhdVar = new zzhd(bArr, 4, i3);
        int iZzg = zzhdVar.zzg();
        int iZzg2 = zzhdVar.zzg();
        zzhdVar.zza();
        return new zzgt(iZzg, iZzg2, zzhdVar.zze());
    }

    public static int zzi(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        zzgvz.zzh(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            zzj(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            zzj(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            zzj(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b = bArr[i6];
            if ((b & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b == 1) {
                    zzj(zArr);
                    return i7;
                }
                i6 = i7;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    public static void zzj(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    @Nullable
    public static String zzk(List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = (byte[]) list.get(i2);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                int i3 = zzgzb.zzd;
                zzgyy zzgyyVar = new zzgyy();
                int i4 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i4 >= length2) {
                        break;
                    }
                    int iZzi = zzi(bArr, i4, length2, zArr);
                    if (iZzi != length2) {
                        zzgyyVar.zzf(Integer.valueOf(iZzi));
                    }
                    i4 = iZzi + 3;
                }
                zzgzb zzgzbVarZzi = zzgyyVar.zzi();
                for (int i5 = 0; i5 < zzgzbVarZzi.size(); i5++) {
                    if (((Integer) zzgzbVarZzi.get(i5)).intValue() + 3 < length) {
                        zzhd zzhdVar = new zzhd(bArr, ((Integer) zzgzbVarZzi.get(i5)).intValue() + 3, length);
                        zzgj zzgjVarZzl = zzl(zzhdVar);
                        if (zzgjVarZzl.zza == 33 && zzgjVarZzl.zzb == 0) {
                            zzhdVar.zzb(4);
                            int iZzf = zzhdVar.zzf(3);
                            zzhdVar.zza();
                            zzgk zzgkVarZzm = zzm(zzhdVar, true, iZzf, null);
                            return zzdr.zzc(zzgkVarZzm.zza, zzgkVarZzm.zzb, zzgkVarZzm.zzc, zzgkVarZzm.zzd, zzgkVarZzm.zze, zzgkVarZzm.zzf);
                        }
                    }
                }
            }
        }
        return null;
    }

    private static zzgj zzl(zzhd zzhdVar) {
        zzhdVar.zza();
        return new zzgj(zzhdVar.zzf(6), zzhdVar.zzf(6), zzhdVar.zzf(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c A[SYNTHETIC] */
    private static zzgk zzm(zzhd zzhdVar, boolean z, int i2, @Nullable zzgk zzgkVar) {
        int[] iArr;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean zZze;
        int iZzf;
        int i6;
        int i7;
        int[] iArr2 = new int[6];
        if (!z) {
            if (zzgkVar != null) {
                int i8 = zzgkVar.zza;
                zZze = zzgkVar.zzb;
                iZzf = zzgkVar.zzc;
                i6 = zzgkVar.zzd;
                iArr2 = zzgkVar.zze;
                i3 = i8;
            } else {
                iArr = iArr2;
                i3 = 0;
                z2 = false;
                i4 = 0;
                i5 = 0;
            }
            int iZzf2 = zzhdVar.zzf(8);
            i7 = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                if (zzhdVar.zze()) {
                    i7 += 88;
                }
                if (zzhdVar.zze()) {
                    i7 += 8;
                }
            }
            zzhdVar.zzb(i7);
            if (i2 > 0) {
                int i10 = 8 - i2;
                zzhdVar.zzb(i10 + i10);
            }
            return new zzgk(i3, z2, i4, i5, iArr, iZzf2);
        }
        int iZzf3 = zzhdVar.zzf(2);
        zZze = zzhdVar.zze();
        iZzf = zzhdVar.zzf(5);
        i6 = 0;
        for (int i11 = 0; i11 < 32; i11++) {
            if (zzhdVar.zze()) {
                i6 |= 1 << i11;
            }
        }
        for (int i12 = 0; i12 < 6; i12++) {
            iArr2[i12] = zzhdVar.zzf(8);
        }
        i3 = iZzf3;
        iArr = iArr2;
        z2 = zZze;
        i4 = iZzf;
        i5 = i6;
        int iZzf4 = zzhdVar.zzf(8);
        i7 = 0;
        while (i9 < i2) {
            if (zzhdVar.zze()) {
                i7 += 88;
            }
            if (zzhdVar.zze()) {
                i7 += 8;
            }
        }
        zzhdVar.zzb(i7);
        if (i2 > 0) {
            int i13 = 8 - i2;
            zzhdVar.zzb(i13 + i13);
        }
        return new zzgk(i3, z2, i4, i5, iArr, iZzf4);
    }

    private static int zzn(int i2, int i3, int i4, int i5) {
        int i6 = 2;
        if (i3 != 1 && i3 != 2) {
            i6 = 1;
        }
        return do3.a(i4, i5, i6, i2);
    }

    private static void zzo(zzhd zzhdVar) {
        int iZzg = zzhdVar.zzg() + 1;
        zzhdVar.zzb(8);
        for (int i2 = 0; i2 < iZzg; i2++) {
            zzhdVar.zzg();
            zzhdVar.zzg();
            zzhdVar.zza();
        }
        zzhdVar.zzb(20);
    }

    @Nullable
    private static String zzp(zzv zzvVar) {
        String str;
        String str2 = zzvVar.zzp;
        if (Objects.equals(str2, "video/dolby-vision") && (str = zzvVar.zzk) != null) {
            if (str.startsWith("dva1") || str.startsWith("dvav")) {
                return "video/avc";
            }
            if (str.startsWith("dvh1") || str.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return str2;
    }
}

package com.google.android.gms.internal.ads;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.dv9;
import defpackage.js1;
import defpackage.k5c;
import defpackage.kd4;
import defpackage.my5;
import defpackage.v10;
import defpackage.x7c;
import defpackage.yz0;
import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziil<T> implements zziiz<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzijr.zzn();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zziii zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzijk zzm;
    private final zzign zzn;

    private zziil(int[] iArr, Object[] objArr, int i2, int i3, zziii zziiiVar, boolean z, int[] iArr2, int i4, int i5, zziio zziioVar, zzihy zzihyVar, zzijk zzijkVar, zzign zzignVar, zziie zziieVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzi = zziiiVar instanceof zzihc;
        boolean z2 = false;
        if (zzignVar != null && (zziiiVar instanceof zzigy)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i4;
        this.zzl = i5;
        this.zzm = zzijkVar;
        this.zzn = zzignVar;
        this.zzg = zziiiVar;
    }

    private final int zzA(int i2) {
        return this.zzc[i2 + 1];
    }

    private final int zzB(int i2) {
        return this.zzc[i2 + 2];
    }

    private static boolean zzC(int i2) {
        return (i2 & 536870912) != 0;
    }

    private static boolean zzD(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzihc) {
            return ((zzihc) obj).zzaX();
        }
        return true;
    }

    private static void zzE(Object obj) {
        if (zzD(obj)) {
            return;
        }
        zg0.p("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private static int zzF(Object obj, long j) {
        return ((Integer) zzijr.zzl(obj, j)).intValue();
    }

    private static long zzG(Object obj, long j) {
        return ((Long) zzijr.zzl(obj, j)).longValue();
    }

    private final boolean zzH(Object obj, Object obj2, int i2) {
        return zzJ(obj, i2) == zzJ(obj2, i2);
    }

    private final boolean zzI(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzJ(obj, i2);
        }
        return (i4 & i5) != 0;
    }

    private final boolean zzJ(Object obj, int i2) {
        int iZzB = zzB(i2);
        long j = iZzB & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzB >>> 20)) & zzijr.zzb(obj, j)) != 0;
        }
        int iZzA = zzA(i2);
        long j2 = iZzA & 1048575;
        switch ((iZzA >>> 20) & 255) {
            case 0:
                return Double.doubleToRawLongBits(zzijr.zzj(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzijr.zzh(obj, j2)) != 0;
            case 2:
                return zzijr.zzd(obj, j2) != 0;
            case 3:
                return zzijr.zzd(obj, j2) != 0;
            case 4:
                return zzijr.zzb(obj, j2) != 0;
            case 5:
                return zzijr.zzd(obj, j2) != 0;
            case 6:
                return zzijr.zzb(obj, j2) != 0;
            case 7:
                return zzijr.zzf(obj, j2);
            case 8:
                Object objZzl = zzijr.zzl(obj, j2);
                if (objZzl instanceof String) {
                    return !((String) objZzl).isEmpty();
                }
                if (objZzl instanceof zzifx) {
                    return !zzifx.zza.equals(objZzl);
                }
                return zzQ();
            case 9:
                return zzijr.zzl(obj, j2) != null;
            case 10:
                return !zzifx.zza.equals(zzijr.zzl(obj, j2));
            case 11:
                return zzijr.zzb(obj, j2) != 0;
            case 12:
                return zzijr.zzb(obj, j2) != 0;
            case 13:
                return zzijr.zzb(obj, j2) != 0;
            case 14:
                return zzijr.zzd(obj, j2) != 0;
            case 15:
                return zzijr.zzb(obj, j2) != 0;
            case 16:
                return zzijr.zzd(obj, j2) != 0;
            case 17:
                return zzijr.zzl(obj, j2) != null;
            default:
                return zzQ();
        }
    }

    private final void zzK(Object obj, int i2) {
        int iZzB = zzB(i2);
        long j = 1048575 & iZzB;
        if (j == 1048575) {
            return;
        }
        zzijr.zzc(obj, j, (1 << (iZzB >>> 20)) | zzijr.zzb(obj, j));
    }

    private final boolean zzL(Object obj, int i2, int i3) {
        return zzijr.zzb(obj, (long) (zzB(i3) & 1048575)) == i2;
    }

    private final boolean zzM(Object obj, Object obj2, int i2) {
        long jZzB = zzB(i2) & 1048575;
        return zzijr.zzb(obj, jZzB) == zzijr.zzb(obj2, jZzB);
    }

    private final void zzN(Object obj, int i2, int i3) {
        zzijr.zzc(obj, zzB(i3) & 1048575, i2);
    }

    private final int zzO(int i2) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zzP(i2, 0);
    }

    private final int zzP(int i2, int i3) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = iArr[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    private boolean zzQ() {
        throw new IllegalArgumentException();
    }

    private static final int zzR(byte[] bArr, int i2, int i3, zzijx zzijxVar, Class cls, zzifl zziflVar) throws IOException {
        zzijx zzijxVar2 = zzijx.zza;
        switch (zzijxVar.ordinal()) {
            case 0:
                int i4 = i2 + 8;
                zziflVar.zzc = Double.valueOf(Double.longBitsToDouble(zzifm.zzf(bArr, i2)));
                return i4;
            case 1:
                int i5 = i2 + 4;
                zziflVar.zzc = Float.valueOf(Float.intBitsToFloat(zzifm.zze(bArr, i2)));
                return i5;
            case 2:
            case 3:
                int iZzd = zzifm.zzd(bArr, i2, zziflVar);
                zziflVar.zzc = Long.valueOf(zziflVar.zzb);
                return iZzd;
            case 4:
            case 12:
            case 13:
                int iZza = zzifm.zza(bArr, i2, zziflVar);
                zziflVar.zzc = Integer.valueOf(zziflVar.zza);
                return iZza;
            case 5:
            case 15:
                int i6 = i2 + 8;
                zziflVar.zzc = Long.valueOf(zzifm.zzf(bArr, i2));
                return i6;
            case 6:
            case 14:
                int i7 = i2 + 4;
                zziflVar.zzc = Integer.valueOf(zzifm.zze(bArr, i2));
                return i7;
            case 7:
                int iZzd2 = zzifm.zzd(bArr, i2, zziflVar);
                zziflVar.zzc = Boolean.valueOf(zziflVar.zzb != 0);
                return iZzd2;
            case 8:
                return zzifm.zzg(bArr, i2, zziflVar);
            case 9:
            default:
                my5.h("unsupported field type.");
                return 0;
            case 10:
                return zzifm.zzi(zziis.zza().zzb(cls), bArr, i2, i3, zziflVar);
            case 11:
                return zzifm.zzh(bArr, i2, zziflVar);
            case 16:
                int iZza2 = zzifm.zza(bArr, i2, zziflVar);
                int i8 = zziflVar.zza;
                zziflVar.zzc = Integer.valueOf((-(i8 & 1)) ^ (i8 >>> 1));
                return iZza2;
            case 17:
                int iZzd3 = zzifm.zzd(bArr, i2, zziflVar);
                long j = zziflVar.zzb;
                zziflVar.zzc = Long.valueOf((-(j & 1)) ^ (j >>> 1));
                return iZzd3;
        }
    }

    private static final void zzS(int i2, Object obj, zzigi zzigiVar) throws IOException {
        if (obj instanceof String) {
            zzigiVar.zzm(i2, (String) obj);
        } else {
            zzigiVar.zzn(i2, (zzifx) obj);
        }
    }

    public static zzijl zzh(Object obj) {
        zzihc zzihcVar = (zzihc) obj;
        zzijl zzijlVar = zzihcVar.zzt;
        if (zzijlVar != zzijl.zza()) {
            return zzijlVar;
        }
        zzijl zzijlVarZzb = zzijl.zzb();
        zzihcVar.zzt = zzijlVarZzb;
        return zzijlVarZzb;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03b6  */
    public static zziil zzm(Class cls, zziig zziigVar, zziio zziioVar, zzihy zzihyVar, zzijk zzijkVar, zzign zzignVar, zziie zziieVar) {
        int i2;
        int iCharAt;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        char c;
        int i21;
        int i22;
        Field fieldZzn;
        int i23;
        char cCharAt8;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Field fieldZzn2;
        Field fieldZzn3;
        int i29;
        char cCharAt9;
        int i30;
        char cCharAt10;
        int i31;
        char cCharAt11;
        int i32;
        char cCharAt12;
        Unsafe unsafe = zzb;
        if (unsafe == null) {
            my5.h("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
            return null;
        }
        if (!(zziigVar instanceof zziiu)) {
            throw null;
        }
        zziiu zziiuVar = (zziiu) zziigVar;
        String strZzd = zziiuVar.zzd();
        int length = strZzd.length();
        int i33 = 0;
        char c2 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i34 = 1;
            while (true) {
                i2 = i34 + 1;
                if (strZzd.charAt(i34) < 55296) {
                    break;
                }
                i34 = i2;
            }
        } else {
            i2 = 1;
        }
        int i35 = i2 + 1;
        int iCharAt2 = strZzd.charAt(i2);
        if (iCharAt2 >= 55296) {
            int i36 = iCharAt2 & 8191;
            int i37 = 13;
            while (true) {
                i32 = i35 + 1;
                cCharAt12 = strZzd.charAt(i35);
                if (cCharAt12 < 55296) {
                    break;
                }
                i36 |= (cCharAt12 & 8191) << i37;
                i37 += 13;
                i35 = i32;
            }
            iCharAt2 = i36 | (cCharAt12 << i37);
            i35 = i32;
        }
        if (iCharAt2 == 0) {
            iCharAt = 0;
            i6 = 0;
            i7 = 0;
            i3 = 0;
            i5 = 0;
            iArr = zza;
            i4 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt3 = strZzd.charAt(i35);
            if (iCharAt3 >= 55296) {
                int i39 = iCharAt3 & 8191;
                int i40 = 13;
                while (true) {
                    i15 = i38 + 1;
                    cCharAt7 = strZzd.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i15;
                }
                iCharAt3 = i39 | (cCharAt7 << i40);
                i38 = i15;
            }
            int i41 = i38 + 1;
            int iCharAt4 = strZzd.charAt(i38);
            if (iCharAt4 >= 55296) {
                int i42 = iCharAt4 & 8191;
                int i43 = 13;
                while (true) {
                    i14 = i41 + 1;
                    cCharAt6 = strZzd.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i14;
                }
                iCharAt4 = i42 | (cCharAt6 << i43);
                i41 = i14;
            }
            int i44 = i41 + 1;
            int iCharAt5 = strZzd.charAt(i41);
            if (iCharAt5 >= 55296) {
                int i45 = iCharAt5 & 8191;
                int i46 = 13;
                while (true) {
                    i13 = i44 + 1;
                    cCharAt5 = strZzd.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i13;
                }
                iCharAt5 = i45 | (cCharAt5 << i46);
                i44 = i13;
            }
            int i47 = i44 + 1;
            int iCharAt6 = strZzd.charAt(i44);
            if (iCharAt6 >= 55296) {
                int i48 = iCharAt6 & 8191;
                int i49 = 13;
                while (true) {
                    i12 = i47 + 1;
                    cCharAt4 = strZzd.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i12;
                }
                iCharAt6 = i48 | (cCharAt4 << i49);
                i47 = i12;
            }
            int i50 = i47 + 1;
            iCharAt = strZzd.charAt(i47);
            if (iCharAt >= 55296) {
                int i51 = iCharAt & 8191;
                int i52 = 13;
                while (true) {
                    i11 = i50 + 1;
                    cCharAt3 = strZzd.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i11;
                }
                iCharAt = i51 | (cCharAt3 << i52);
                i50 = i11;
            }
            int i53 = i50 + 1;
            int iCharAt7 = strZzd.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i10 = i53 + 1;
                    cCharAt2 = strZzd.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i10;
                }
                iCharAt7 = i54 | (cCharAt2 << i55);
                i53 = i10;
            }
            int i56 = i53 + 1;
            if (strZzd.charAt(i53) >= 55296) {
                while (true) {
                    i9 = i56 + 1;
                    if (strZzd.charAt(i56) < 55296) {
                        break;
                    }
                    i56 = i9;
                }
                i56 = i9;
            }
            int i57 = i56 + 1;
            int iCharAt8 = strZzd.charAt(i56);
            if (iCharAt8 >= 55296) {
                int i58 = iCharAt8 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    cCharAt = strZzd.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                iCharAt8 = i58 | (cCharAt << i59);
                i57 = i8;
            }
            i3 = iCharAt3 + iCharAt3 + iCharAt4;
            i33 = iCharAt3;
            iArr = new int[iCharAt8 + iCharAt7 + iCharAt3];
            i4 = iCharAt7;
            i35 = i57;
            i5 = iCharAt8;
            i6 = iCharAt5;
            i7 = iCharAt6;
        }
        Object[] objArrZze = zziiuVar.zze();
        Class<?> cls2 = zziiuVar.zzb().getClass();
        int i60 = i5 + i4;
        int i61 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i61];
        int i62 = i5;
        int i63 = i60;
        int i64 = 0;
        int i65 = 0;
        while (i35 < length) {
            int i66 = i35 + 1;
            int iCharAt9 = strZzd.charAt(i35);
            if (iCharAt9 >= c2) {
                int i67 = iCharAt9 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i31 = i68 + 1;
                    cCharAt11 = strZzd.charAt(i68);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i67 |= (cCharAt11 & 8191) << i69;
                    i69 += 13;
                    i68 = i31;
                }
                iCharAt9 = i67 | (cCharAt11 << i69);
                i16 = i31;
            } else {
                i16 = i66;
            }
            int i70 = i16 + 1;
            int iCharAt10 = strZzd.charAt(i16);
            if (iCharAt10 >= c2) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i30 = i72 + 1;
                    cCharAt10 = strZzd.charAt(i72);
                    if (cCharAt10 < c2) {
                        break;
                    }
                    i71 |= (cCharAt10 & 8191) << i73;
                    i73 += 13;
                    i72 = i30;
                }
                iCharAt10 = i71 | (cCharAt10 << i73);
                i17 = i30;
            } else {
                i17 = i70;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i65] = i64;
                i65++;
            }
            int i74 = iCharAt10 & 255;
            zziiu zziiuVar2 = zziiuVar;
            int i75 = iCharAt10 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            if (i74 >= 51) {
                int i76 = i17 + 1;
                int iCharAt11 = strZzd.charAt(i17);
                char c3 = 55296;
                if (iCharAt11 >= 55296) {
                    int i77 = iCharAt11 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i29 = i78 + 1;
                        cCharAt9 = strZzd.charAt(i78);
                        if (cCharAt9 < c3) {
                            break;
                        }
                        i77 |= (cCharAt9 & 8191) << i79;
                        i79 += 13;
                        i78 = i29;
                        c3 = 55296;
                    }
                    iCharAt11 = i77 | (cCharAt9 << i79);
                    i27 = i29;
                } else {
                    i27 = i76;
                }
                int i80 = i27;
                int i81 = i74 - 51;
                i18 = length;
                if (i81 == 9 || i81 == 17) {
                    objArr[k5c.x(i64, 3, 1)] = objArrZze[i3];
                    i28 = i75;
                    i3++;
                } else if (i81 != 12) {
                    i28 = i75;
                } else if (zziiuVar2.zzc() == 1 || i75 != 0) {
                    objArr[k5c.x(i64, 3, 1)] = objArrZze[i3];
                    i3++;
                    i28 = i75;
                } else {
                    i28 = 0;
                }
                int i82 = iCharAt11 + iCharAt11;
                Object obj = objArrZze[i82];
                int i83 = i28;
                if (obj instanceof Field) {
                    fieldZzn2 = (Field) obj;
                } else {
                    fieldZzn2 = zzn(cls2, (String) obj);
                    objArrZze[i82] = fieldZzn2;
                    iArr[i63] = i64;
                    i63++;
                }
                int i84 = i33;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzn2);
                int i85 = i82 + 1;
                Object obj2 = objArrZze[i85];
                i19 = i84;
                if (obj2 instanceof Field) {
                    fieldZzn3 = (Field) obj2;
                } else {
                    fieldZzn3 = zzn(cls2, (String) obj2);
                    objArrZze[i85] = fieldZzn3;
                }
                i17 = i80;
                i22 = 0;
                c = 55296;
                i20 = i3;
                iCharAt9 = iCharAt9;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzn3);
                iObjectFieldOffset = iObjectFieldOffset3;
                i21 = i83;
            } else {
                i18 = length;
                i19 = i33;
                int i86 = i3 + 1;
                Field fieldZzn4 = zzn(cls2, (String) objArrZze[i3]);
                if (i74 == 9 || i74 == 17) {
                    i20 = i86;
                    objArr[k5c.x(i64, 3, 1)] = fieldZzn4.getType();
                } else {
                    if (i74 != 27) {
                        if (i74 == 49) {
                            i26 = i3 + 2;
                            i24 = 1;
                            i25 = 3;
                        } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                            i20 = i86;
                            if (zziiuVar2.zzc() == 1 || i75 != 0) {
                                i26 = i3 + 2;
                                objArr[k5c.x(i64, 3, 1)] = objArrZze[i20];
                                i20 = i26;
                            } else {
                                i75 = 0;
                            }
                        } else if (i74 == 50) {
                            int i87 = i3 + 2;
                            int i88 = i62 + 1;
                            iArr[i62] = i64;
                            int i89 = i64 / 3;
                            int i90 = i89 + i89;
                            objArr[i90] = objArrZze[i86];
                            if (i75 != 0) {
                                objArr[i90 + 1] = objArrZze[i87];
                                i62 = i88;
                                i20 = i3 + 3;
                            } else {
                                i62 = i88;
                                i75 = 0;
                                i20 = i87;
                            }
                        } else {
                            i20 = i86;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & 4096) != 0 || i74 > 17) {
                            c = 55296;
                            i21 = i75;
                            i22 = 0;
                        } else {
                            int i91 = i17 + 1;
                            int iCharAt12 = strZzd.charAt(i17);
                            if (iCharAt12 >= 55296) {
                                int i92 = iCharAt12 & 8191;
                                int i93 = 13;
                                while (true) {
                                    i23 = i91 + 1;
                                    cCharAt8 = strZzd.charAt(i91);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i92 |= (cCharAt8 & 8191) << i93;
                                    i93 += 13;
                                    i91 = i23;
                                }
                                iCharAt12 = i92 | (cCharAt8 << i93);
                                i91 = i23;
                            }
                            int i94 = (iCharAt12 / 32) + i19 + i19;
                            Object obj3 = objArrZze[i94];
                            if (obj3 instanceof Field) {
                                fieldZzn = (Field) obj3;
                            } else {
                                fieldZzn = zzn(cls2, (String) obj3);
                                objArrZze[i94] = fieldZzn;
                            }
                            int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzn);
                            i17 = i91;
                            i22 = iCharAt12 % 32;
                            i21 = i75;
                            c = 55296;
                            iObjectFieldOffset2 = iObjectFieldOffset4;
                            iObjectFieldOffset = iObjectFieldOffset;
                        }
                    } else {
                        i24 = 1;
                        i25 = 3;
                        i26 = i3 + 2;
                    }
                    objArr[k5c.x(i64, i25, i24)] = objArrZze[i86];
                    i20 = i26;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) != 0) {
                    c = 55296;
                    i21 = i75;
                    i22 = 0;
                } else {
                    c = 55296;
                    i21 = i75;
                    i22 = 0;
                }
            }
            int i95 = i64 + 1;
            iArr2[i64] = iCharAt9;
            int i96 = i64 + 2;
            iArr2[i95] = ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | (i21 != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | iObjectFieldOffset;
            i64 += 3;
            iArr2[i96] = (i22 << 20) | iObjectFieldOffset2;
            i35 = i17;
            strZzd = strZzd;
            zziiuVar = zziiuVar2;
            i3 = i20;
            c2 = c;
            length = i18;
            i33 = i19;
        }
        return new zziil(iArr2, objArr, i6, i7, zziiuVar.zzb(), false, iArr, i5, i60, zziioVar, zzihyVar, zzijkVar, zzignVar, zziieVar);
    }

    private static Field zzn(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(k5c.d(11, str) + name.length() + 29 + String.valueOf(string).length());
            dv9.x(sb, "Field ", str, " for ", name);
            x7c.o(dv9.l(sb, " not found. Known fields are ", string), e);
            return null;
        }
    }

    private final void zzo(Object obj, Object obj2, int i2) {
        if (zzJ(obj2, i2)) {
            int iZzA = zzA(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzA;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = this.zzc[i2];
                String string = obj2.toString();
                x7c.h(v10.a(i3, 38) + string.length(), i3, string);
                return;
            }
            zziiz zziizVarZzq = zzq(i2);
            if (!zzJ(obj, i2)) {
                if (zzD(object)) {
                    Object objZza = zziizVarZzq.zza();
                    zziizVarZzq.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzK(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzD(object2)) {
                Object objZza2 = zziizVarZzq.zza();
                zziizVarZzq.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zziizVarZzq.zzd(object2, object);
        }
    }

    private final void zzp(Object obj, Object obj2, int i2) {
        int[] iArr = this.zzc;
        int i3 = iArr[i2];
        if (zzL(obj2, i3, i2)) {
            int iZzA = zzA(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzA;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i4 = iArr[i2];
                String string = obj2.toString();
                x7c.h(v10.a(i4, 38) + string.length(), i4, string);
                return;
            }
            zziiz zziizVarZzq = zzq(i2);
            if (!zzL(obj, i3, i2)) {
                if (zzD(object)) {
                    Object objZza = zziizVarZzq.zza();
                    zziizVarZzq.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzN(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzD(object2)) {
                Object objZza2 = zziizVarZzq.zza();
                zziizVarZzq.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zziizVarZzq.zzd(object2, object);
        }
    }

    private final zziiz zzq(int i2) {
        Object[] objArr = this.zzd;
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zziiz zziizVar = (zziiz) objArr[i4];
        if (zziizVar != null) {
            return zziizVar;
        }
        zziiz zziizVarZzb = zziis.zza().zzb((Class) objArr[i4 + 1]);
        objArr[i4] = zziizVarZzb;
        return zziizVarZzb;
    }

    private final Object zzr(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    private final zzihi zzs(int i2) {
        int i3 = i2 / 3;
        return (zzihi) this.zzd[i3 + i3 + 1];
    }

    private final Object zzt(Object obj, int i2) {
        zziiz zziizVarZzq = zzq(i2);
        int iZzA = zzA(i2) & 1048575;
        if (!zzJ(obj, i2)) {
            return zziizVarZzq.zza();
        }
        Object object = zzb.getObject(obj, iZzA);
        if (zzD(object)) {
            return object;
        }
        Object objZza = zziizVarZzq.zza();
        if (object != null) {
            zziizVarZzq.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzu(Object obj, int i2, Object obj2) {
        zzb.putObject(obj, zzA(i2) & 1048575, obj2);
        zzK(obj, i2);
    }

    private final Object zzv(Object obj, int i2, int i3) {
        zziiz zziizVarZzq = zzq(i3);
        if (!zzL(obj, i2, i3)) {
            return zziizVarZzq.zza();
        }
        Object object = zzb.getObject(obj, zzA(i3) & 1048575);
        if (zzD(object)) {
            return object;
        }
        Object objZza = zziizVarZzq.zza();
        if (object != null) {
            zziizVarZzq.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzw(Object obj, int i2, int i3, Object obj2) {
        zzb.putObject(obj, zzA(i3) & 1048575, obj2);
        zzN(obj, i2, i3);
    }

    private final Object zzx(Object obj, int i2, Object obj2, zzijk zzijkVar, Object obj3) {
        zzihi zzihiVarZzs;
        int i3 = this.zzc[i2];
        Object objZzl = zzijr.zzl(obj, zzA(i2) & 1048575);
        if (objZzl == null || (zzihiVarZzs = zzs(i2)) == null) {
            return obj2;
        }
        zziib zziibVarZze = ((zziic) zzr(i2)).zze();
        Iterator it = ((zziid) objZzl).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzihiVarZzs.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zzijm.zzj(obj3);
                }
                int iZzc = zziic.zzc(zziibVarZze, entry.getKey(), entry.getValue());
                zzifx zzifxVar = zzifx.zza;
                byte[] bArr = new byte[iZzc];
                zzigd zzigdVar = new zzigd(bArr, 0, iZzc, null);
                try {
                    zziic.zzb(zzigdVar, zziibVarZze, entry.getKey(), entry.getValue());
                    ((zzijl) obj2).zzk((i3 << 3) | 2, zzift.zza(zzigdVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    kd4.k(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    private static boolean zzy(Object obj, int i2, zziiz zziizVar) {
        return zziizVar.zzl(zzijr.zzl(obj, i2 & 1048575));
    }

    private final void zzz(Object obj, int i2, zzigc zzigcVar) throws IOException {
        long j = i2 & 1048575;
        if (zzC(i2)) {
            zzijr.zzm(obj, j, zzigcVar.zzn());
        } else if (this.zzi) {
            zzijr.zzm(obj, j, zzigcVar.zzm());
        } else {
            zzijr.zzm(obj, j, zzigcVar.zzq());
        }
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final Object zza() {
        return ((zzihc) this.zzg).zzbg();
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzD;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzA = zzA(i2);
            int i3 = (iZzA >>> 20) & 255;
            if (i3 <= 50 || i3 >= 69) {
                long j = iZzA & 1048575;
                switch (i3) {
                    case 0:
                        if (!zzH(obj, obj2, i2) || Double.doubleToLongBits(zzijr.zzj(obj, j)) != Double.doubleToLongBits(zzijr.zzj(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 1:
                        if (!zzH(obj, obj2, i2) || Float.floatToIntBits(zzijr.zzh(obj, j)) != Float.floatToIntBits(zzijr.zzh(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 2:
                        if (!zzH(obj, obj2, i2) || zzijr.zzd(obj, j) != zzijr.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 3:
                        if (!zzH(obj, obj2, i2) || zzijr.zzd(obj, j) != zzijr.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 4:
                        if (!zzH(obj, obj2, i2) || zzijr.zzb(obj, j) != zzijr.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 5:
                        if (!zzH(obj, obj2, i2) || zzijr.zzd(obj, j) != zzijr.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 6:
                        if (!zzH(obj, obj2, i2) || zzijr.zzb(obj, j) != zzijr.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 7:
                        if (!zzH(obj, obj2, i2) || zzijr.zzf(obj, j) != zzijr.zzf(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 8:
                        if (!zzH(obj, obj2, i2) || !zzija.zzD(zzijr.zzl(obj, j), zzijr.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 9:
                        if (!zzH(obj, obj2, i2) || !zzija.zzD(zzijr.zzl(obj, j), zzijr.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 10:
                        if (!zzH(obj, obj2, i2) || !zzija.zzD(zzijr.zzl(obj, j), zzijr.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 11:
                        if (!zzH(obj, obj2, i2) || zzijr.zzb(obj, j) != zzijr.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 12:
                        if (!zzH(obj, obj2, i2) || zzijr.zzb(obj, j) != zzijr.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 13:
                        if (!zzH(obj, obj2, i2) || zzijr.zzb(obj, j) != zzijr.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 14:
                        if (!zzH(obj, obj2, i2) || zzijr.zzd(obj, j) != zzijr.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 15:
                        if (!zzH(obj, obj2, i2) || zzijr.zzb(obj, j) != zzijr.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 16:
                        if (!zzH(obj, obj2, i2) || zzijr.zzd(obj, j) != zzijr.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 17:
                        if (!zzH(obj, obj2, i2) || !zzija.zzD(zzijr.zzl(obj, j), zzijr.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zZzD = zzija.zzD(zzijr.zzl(obj, j), zzijr.zzl(obj2, j));
                        break;
                    case 50:
                        zZzD = zzija.zzD(zzijr.zzl(obj, j), zzijr.zzl(obj2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        if (!zzM(obj, obj2, i2) || !zzija.zzD(zzijr.zzl(obj, j), zzijr.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    default:
                        continue;
                }
                if (!zZzD) {
                    return false;
                }
            }
        }
        int i4 = this.zzl;
        while (true) {
            int[] iArr = this.zzj;
            if (i4 >= iArr.length) {
                if (!((zzihc) obj).zzt.equals(((zzihc) obj2).zzt)) {
                    return false;
                }
                if (this.zzh) {
                    return ((zzigy) obj).zza.equals(((zzigy) obj2).zza);
                }
                return true;
            }
            int i5 = iArr[i4];
            if (!zzM(obj, obj2, i5)) {
                return false;
            }
            if (!zzL(obj, 0, i5)) {
                long jZzA = zzA(i5) & 1048575;
                if (!zzija.zzD(zzijr.zzl(obj, jZzA), zzijr.zzl(obj2, jZzA))) {
                    return false;
                }
            }
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final int zzc(Object obj) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int iZzb;
        int i4;
        int iHashCode = 0;
        for (int i5 = 0; i5 < this.zzc.length; i5 += 3) {
            int iZzA = zzA(i5);
            int i6 = (iZzA >>> 20) & 255;
            if (i6 <= 50 || i6 >= 69) {
                long j = iZzA & 1048575;
                int iHashCode2 = 37;
                switch (i6) {
                    case 0:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzijr.zzj(obj, j));
                        byte[] bArr = zzihp.zza;
                        iZzb = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + iZzb;
                        break;
                    case 1:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzijr.zzh(obj, j));
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 2:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr2 = zzihp.zza;
                        iZzb = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + iZzb;
                        break;
                    case 3:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr3 = zzihp.zza;
                        iZzb = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + iZzb;
                        break;
                    case 4:
                        i2 = iHashCode * 53;
                        iZzb = zzijr.zzb(obj, j);
                        iHashCode = i2 + iZzb;
                        break;
                    case 5:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr4 = zzihp.zza;
                        iZzb = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + iZzb;
                        break;
                    case 6:
                        i2 = iHashCode * 53;
                        iZzb = zzijr.zzb(obj, j);
                        iHashCode = i2 + iZzb;
                        break;
                    case 7:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = zzihp.zzb(zzijr.zzf(obj, j));
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 8:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = ((String) zzijr.zzl(obj, j)).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 9:
                        i4 = iHashCode * 53;
                        Object objZzl = zzijr.zzl(obj, j);
                        if (objZzl != null) {
                            iHashCode2 = objZzl.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
                        break;
                    case 10:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = zzijr.zzl(obj, j).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 11:
                        i2 = iHashCode * 53;
                        iZzb = zzijr.zzb(obj, j);
                        iHashCode = i2 + iZzb;
                        break;
                    case 12:
                        i2 = iHashCode * 53;
                        iZzb = zzijr.zzb(obj, j);
                        iHashCode = i2 + iZzb;
                        break;
                    case 13:
                        i2 = iHashCode * 53;
                        iZzb = zzijr.zzb(obj, j);
                        iHashCode = i2 + iZzb;
                        break;
                    case 14:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr5 = zzihp.zza;
                        iZzb = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + iZzb;
                        break;
                    case 15:
                        i2 = iHashCode * 53;
                        iZzb = zzijr.zzb(obj, j);
                        iHashCode = i2 + iZzb;
                        break;
                    case 16:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = zzijr.zzd(obj, j);
                        byte[] bArr6 = zzihp.zza;
                        iZzb = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + iZzb;
                        break;
                    case 17:
                        i4 = iHashCode * 53;
                        Object objZzl2 = zzijr.zzl(obj, j);
                        if (objZzl2 != null) {
                            iHashCode2 = objZzl2.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = zzijr.zzl(obj, j).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 50:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = zzijr.zzl(obj, j).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i7 = this.zzl;
        while (true) {
            int[] iArr = this.zzj;
            if (i7 >= iArr.length) {
                break;
            }
            int i8 = iArr[i7];
            if (!zzL(obj, 0, i8)) {
                iHashCode = zzijr.zzl(obj, zzA(i8) & 1048575).hashCode() + (iHashCode * 53);
            }
            i7++;
        }
        int iHashCode3 = ((zzihc) obj).zzt.hashCode() + (iHashCode * 53);
        return this.zzh ? (iHashCode3 * 53) + ((zzigy) obj).zza.zza.hashCode() : iHashCode3;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzd(Object obj, Object obj2) {
        zzE(obj);
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i2 >= iArr.length) {
                break;
            }
            int iZzA = zzA(i2);
            int i3 = iArr[i2];
            long j = 1048575 & iZzA;
            switch ((iZzA >>> 20) & 255) {
                case 0:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzk(obj, j, zzijr.zzj(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 1:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzi(obj, j, zzijr.zzh(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 2:
                    if (zzJ(obj2, i2)) {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 3:
                    if (zzJ(obj2, i2)) {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 4:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 5:
                    if (zzJ(obj2, i2)) {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 6:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 7:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzg(obj, j, zzijr.zzf(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 8:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzm(obj, j, zzijr.zzl(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 9:
                    zzo(obj, obj2, i2);
                    break;
                case 10:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzm(obj, j, zzijr.zzl(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 11:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 12:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 13:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 14:
                    if (zzJ(obj2, i2)) {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 15:
                    if (zzJ(obj2, i2)) {
                        zzijr.zzc(obj, j, zzijr.zzb(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 16:
                    if (zzJ(obj2, i2)) {
                        zzijr.zze(obj, j, zzijr.zzd(obj2, j));
                        zzK(obj, i2);
                    }
                    break;
                case 17:
                    zzo(obj, obj2, i2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zziho zzihoVarZzh = (zziho) zzijr.zzl(obj, j);
                    zziho zzihoVar = (zziho) zzijr.zzl(obj2, j);
                    int size = zzihoVarZzh.size();
                    int size2 = zzihoVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzihoVarZzh.zza()) {
                            zzihoVarZzh = zzihoVarZzh.zzh(size2 + size);
                        }
                        zzihoVarZzh.addAll(zzihoVar);
                    }
                    if (size > 0) {
                        zzihoVar = zzihoVarZzh;
                    }
                    zzijr.zzm(obj, j, zzihoVar);
                    break;
                case 50:
                    int i4 = zzija.zza;
                    zzijr.zzm(obj, j, zziie.zzb(zzijr.zzl(obj, j), zzijr.zzl(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzL(obj2, i3, i2)) {
                        zzijr.zzm(obj, j, zzijr.zzl(obj2, j));
                        zzN(obj, i3, i2);
                    }
                    break;
                case 60:
                    zzp(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzL(obj2, i3, i2)) {
                        zzijr.zzm(obj, j, zzijr.zzl(obj2, j));
                        zzN(obj, i3, i2);
                    }
                    break;
                case 68:
                    zzp(obj, obj2, i2);
                    break;
            }
            i2 += 3;
        }
        zzija.zzF(this.zzm, obj, obj2);
        if (this.zzh) {
            zzija.zzE(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0498  */
    /* JADX WARN: Code duplicated, block: B:171:0x0558  */
    @Override // com.google.android.gms.internal.ads.zziiz
    public final int zze(Object obj) {
        int i2;
        int iA;
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iA2;
        int iA3;
        int iNumberOfLeadingZeros3;
        int iZzc;
        int iA4;
        int iNumberOfLeadingZeros4;
        int iZzaT;
        int iA5;
        int iNumberOfLeadingZeros5;
        int iNumberOfLeadingZeros6;
        int i3;
        int i4;
        int iZzB;
        int size;
        int iZzt;
        int iA6;
        int iNumberOfLeadingZeros7;
        int iZzc2;
        int iA7;
        int iZzc3;
        int iA8;
        int iA9;
        int iZzB2;
        int iZzd;
        int iA10;
        int iA11;
        int iNumberOfLeadingZeros8;
        int iNumberOfLeadingZeros9;
        int iA12;
        int iNumberOfLeadingZeros10;
        int iNumberOfLeadingZeros11;
        int i5;
        int i6;
        zziil<T> zziilVar = this;
        Unsafe unsafe = zzb;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int iA13 = 0;
        int i10 = 1048575;
        while (true) {
            int[] iArr = zziilVar.zzc;
            if (i8 >= iArr.length) {
                break;
            }
            int iZzA = zziilVar.zzA(i8);
            int i11 = iArr[i8];
            int i12 = iArr[i8 + 2];
            int i13 = i12 & i7;
            int i14 = (iZzA >>> 20) & 255;
            if (i14 <= 17) {
                if (i13 != i10) {
                    i9 = i13 == i7 ? 0 : unsafe.getInt(obj, i13);
                    i10 = i13;
                }
                i2 = 1 << (i12 >>> 20);
            } else {
                i2 = 0;
            }
            int i15 = iZzA & i7;
            if (i14 >= zzigs.zzJ.zza()) {
                zzigs.zzW.zza();
            }
            long j = i15;
            switch (i14) {
                case 0:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        iA13 += (yz0.a(i11 << 3, 9, 352) >>> 6) + 8;
                    }
                    break;
                case 1:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        iA = yz0.a(i11 << 3, 9, 352);
                        iA3 = (iA >>> 6) + 4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 2:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j2);
                        i3 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i4 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA3 = i3 + i4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 3:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        long j3 = unsafe.getLong(obj, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j3);
                        i3 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i4 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA3 = i3 + i4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 4:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        int i16 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(i16);
                        i3 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i4 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA3 = i3 + i4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 5:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        iA2 = yz0.a(i11 << 3, 9, 352);
                        iA3 = (iA2 >>> 6) + 8;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 6:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        iA = yz0.a(i11 << 3, 9, 352);
                        iA3 = (iA >>> 6) + 4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 7:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        iA3 = (yz0.a(i11 << 3, 9, 352) >>> 6) + 1;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 8:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        int i17 = i11 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzifx) {
                            iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i17) * 9;
                            iZzc = ((zzifx) object).zzb();
                            iA4 = yz0.a(iZzc, 9, 352);
                        } else {
                            iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i17) * 9;
                            iZzc = zzijw.zzc((String) object);
                            iA4 = yz0.a(iZzc, 9, 352);
                        }
                        iA3 = ((352 - iNumberOfLeadingZeros3) >>> 6) + (iA4 >>> 6) + iZzc;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 9:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        int i18 = i11 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        zziiz zziizVarZzq = zziilVar.zzq(i8);
                        int i19 = zzija.zza;
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i18) * 9;
                        iZzaT = ((zzifg) object2).zzaT(zziizVarZzq);
                        iA5 = yz0.a(iZzaT, 9, 352);
                        iA12 = ((352 - iNumberOfLeadingZeros4) >>> 6) + (iA5 >>> 6) + iZzaT;
                        iA13 += iA12;
                    }
                    break;
                case 10:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        zzifx zzifxVar = (zzifx) unsafe.getObject(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iZzc = zzifxVar.zzb();
                        iA4 = yz0.a(iZzc, 9, 352);
                        iA3 = ((352 - iNumberOfLeadingZeros3) >>> 6) + (iA4 >>> 6) + iZzc;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 11:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        int i20 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i20);
                        i3 = (352 - iNumberOfLeadingZeros5) >>> 6;
                        i4 = (352 - (iNumberOfLeadingZeros6 * 9)) >>> 6;
                        iA3 = i3 + i4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 12:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        int i21 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(i21);
                        i3 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i4 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA3 = i3 + i4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 13:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        iA = yz0.a(i11 << 3, 9, 352);
                        iA3 = (iA >>> 6) + 4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 14:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        iA2 = yz0.a(i11 << 3, 9, 352);
                        iA3 = (iA2 >>> 6) + 8;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 15:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        int i22 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros((i22 >> 31) ^ (i22 + i22));
                        i3 = (352 - iNumberOfLeadingZeros5) >>> 6;
                        i4 = (352 - (iNumberOfLeadingZeros6 * 9)) >>> 6;
                        iA3 = i3 + i4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 16:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        long j4 = unsafe.getLong(obj, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros((j4 >> 63) ^ (j4 + j4));
                        i3 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i4 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA3 = i3 + i4;
                        iA13 += iA3;
                    }
                    zziilVar = this;
                    break;
                case 17:
                    if (zziilVar.zzI(obj, i8, i10, i9, i2)) {
                        iZzB = zzija.zzB(i11, (zziii) unsafe.getObject(obj, j), zziilVar.zzq(i8));
                        iA13 += iZzB;
                    }
                    break;
                case 18:
                    iZzB = zzija.zzA(i11, (List) unsafe.getObject(obj, j), false);
                    iA13 += iZzB;
                    break;
                case 19:
                    iZzB = zzija.zzz(i11, (List) unsafe.getObject(obj, j), false);
                    iA13 += iZzB;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i23 = zzija.zza;
                    iZzB = list.size() == 0 ? 0 : (list.size() * (yz0.a(i11 << 3, 9, 352) >>> 6)) + zzija.zzs(list);
                    iA13 += iZzB;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i24 = zzija.zza;
                    size = list2.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iZzt = zzija.zzt(list2);
                        iA6 = yz0.a(i11 << 3, 9, 352);
                        iA9 = (size * (iA6 >>> 6)) + iZzt;
                    }
                    iA13 += iA9;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i25 = zzija.zza;
                    size = list3.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iZzt = zzija.zzw(list3);
                        iA6 = yz0.a(i11 << 3, 9, 352);
                        iA9 = (size * (iA6 >>> 6)) + iZzt;
                    }
                    iA13 += iA9;
                    break;
                case 23:
                    iZzB = zzija.zzA(i11, (List) unsafe.getObject(obj, j), false);
                    iA13 += iZzB;
                    break;
                case 24:
                    iZzB = zzija.zzz(i11, (List) unsafe.getObject(obj, j), false);
                    iA13 += iZzB;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i26 = zzija.zza;
                    int size2 = list4.size();
                    iA13 += size2 == 0 ? 0 : ((yz0.a(i11 << 3, 9, 352) >>> 6) + 1) * size2;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i27 = zzija.zza;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iNumberOfLeadingZeros7 = 0;
                    } else {
                        boolean z = list5 instanceof zzihx;
                        iNumberOfLeadingZeros7 = ((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6) * size3;
                        if (z) {
                            zzihx zzihxVar = (zzihx) list5;
                            for (int i28 = 0; i28 < size3; i28++) {
                                Object objZzc = zzihxVar.zzc();
                                if (objZzc instanceof zzifx) {
                                    iZzc3 = ((zzifx) objZzc).zzb();
                                    iA8 = yz0.a(iZzc3, 9, 352);
                                } else {
                                    iZzc3 = zzijw.zzc((String) objZzc);
                                    iA8 = yz0.a(iZzc3, 9, 352);
                                }
                                iNumberOfLeadingZeros7 = (iA8 >>> 6) + iZzc3 + iNumberOfLeadingZeros7;
                            }
                        } else {
                            for (int i29 = 0; i29 < size3; i29++) {
                                Object obj2 = list5.get(i29);
                                if (obj2 instanceof zzifx) {
                                    iZzc2 = ((zzifx) obj2).zzb();
                                    iA7 = yz0.a(iZzc2, 9, 352);
                                } else {
                                    iZzc2 = zzijw.zzc((String) obj2);
                                    iA7 = yz0.a(iZzc2, 9, 352);
                                }
                                iNumberOfLeadingZeros7 = (iA7 >>> 6) + iZzc2 + iNumberOfLeadingZeros7;
                            }
                        }
                    }
                    iA13 += iNumberOfLeadingZeros7;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    zziiz zziizVarZzq2 = zziilVar.zzq(i8);
                    int i30 = zzija.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iNumberOfLeadingZeros7 = 0;
                    } else {
                        iNumberOfLeadingZeros7 = (yz0.a(i11 << 3, 9, 352) >>> 6) * size4;
                        for (int i31 = 0; i31 < size4; i31++) {
                            int iZzaT2 = ((zzifg) list6.get(i31)).zzaT(zziizVarZzq2);
                            iNumberOfLeadingZeros7 = (yz0.a(iZzaT2, 9, 352) >>> 6) + iZzaT2 + iNumberOfLeadingZeros7;
                        }
                    }
                    iA13 += iNumberOfLeadingZeros7;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i32 = zzija.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iA9 = 0;
                    } else {
                        iA9 = size5 * (yz0.a(i11 << 3, 9, 352) >>> 6);
                        for (int i33 = 0; i33 < list7.size(); i33++) {
                            int iZzb = ((zzifx) list7.get(i33)).zzb();
                            iA9 += (yz0.a(iZzb, 9, 352) >>> 6) + iZzb;
                        }
                    }
                    iA13 += iA9;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i34 = zzija.zza;
                    size = list8.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iZzt = zzija.zzx(list8);
                        iA6 = yz0.a(i11 << 3, 9, 352);
                        iA9 = (size * (iA6 >>> 6)) + iZzt;
                    }
                    iA13 += iA9;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i35 = zzija.zza;
                    size = list9.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iZzt = zzija.zzv(list9);
                        iA6 = yz0.a(i11 << 3, 9, 352);
                        iA9 = (size * (iA6 >>> 6)) + iZzt;
                    }
                    iA13 += iA9;
                    break;
                case 31:
                    iZzB = zzija.zzz(i11, (List) unsafe.getObject(obj, j), false);
                    iA13 += iZzB;
                    break;
                case 32:
                    iZzB = zzija.zzA(i11, (List) unsafe.getObject(obj, j), false);
                    iA13 += iZzB;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i36 = zzija.zza;
                    size = list10.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iZzt = zzija.zzy(list10);
                        iA6 = yz0.a(i11 << 3, 9, 352);
                        iA9 = (size * (iA6 >>> 6)) + iZzt;
                    }
                    iA13 += iA9;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i37 = zzija.zza;
                    size = list11.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iZzt = zzija.zzu(list11);
                        iA6 = yz0.a(i11 << 3, 9, 352);
                        iA9 = (size * (iA6 >>> 6)) + iZzt;
                    }
                    iA13 += iA9;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i38 = zzija.zza;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size6) * 9)) >>> 6, size6, iA13);
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(obj, j);
                    int i39 = zzija.zza;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size7) * 9)) >>> 6, size7, iA13);
                    }
                    break;
                case 37:
                    int iZzs = zzija.zzs((List) unsafe.getObject(obj, j));
                    if (iZzs > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iZzs) * 9)) >>> 6, iZzs, iA13);
                    }
                    break;
                case 38:
                    int iZzt2 = zzija.zzt((List) unsafe.getObject(obj, j));
                    if (iZzt2 > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iZzt2) * 9)) >>> 6, iZzt2, iA13);
                    }
                    break;
                case 39:
                    int iZzw = zzija.zzw((List) unsafe.getObject(obj, j));
                    if (iZzw > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iZzw) * 9)) >>> 6, iZzw, iA13);
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(obj, j);
                    int i40 = zzija.zza;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size8) * 9)) >>> 6, size8, iA13);
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(obj, j);
                    int i41 = zzija.zza;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size9) * 9)) >>> 6, size9, iA13);
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(obj, j);
                    int i42 = zzija.zza;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size10) * 9)) >>> 6, size10, iA13);
                    }
                    break;
                case 43:
                    int iZzx = zzija.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iZzx) * 9)) >>> 6, iZzx, iA13);
                    }
                    break;
                case 44:
                    int iZzv = zzija.zzv((List) unsafe.getObject(obj, j));
                    if (iZzv > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iZzv) * 9)) >>> 6, iZzv, iA13);
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(obj, j);
                    int i43 = zzija.zza;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size11) * 9)) >>> 6, size11, iA13);
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(obj, j);
                    int i44 = zzija.zza;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size12) * 9)) >>> 6, size12, iA13);
                    }
                    break;
                case 47:
                    int iZzy = zzija.zzy((List) unsafe.getObject(obj, j));
                    if (iZzy > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iZzy) * 9)) >>> 6, iZzy, iA13);
                    }
                    break;
                case 48:
                    int iZzu = zzija.zzu((List) unsafe.getObject(obj, j));
                    if (iZzu > 0) {
                        iA13 = js1.b((352 - (Integer.numberOfLeadingZeros(i11 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iZzu) * 9)) >>> 6, iZzu, iA13);
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(obj, j);
                    zziiz zziizVarZzq3 = zziilVar.zzq(i8);
                    int i45 = zzija.zza;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        iZzB2 = 0;
                    } else {
                        iZzB2 = 0;
                        for (int i46 = 0; i46 < size13; i46++) {
                            iZzB2 += zzija.zzB(i11, (zziii) list19.get(i46), zziizVarZzq3);
                        }
                    }
                    iA13 += iZzB2;
                    break;
                case 50:
                    zziid zziidVar = (zziid) unsafe.getObject(obj, j);
                    zziic zziicVar = (zziic) zziilVar.zzr(i8);
                    if (zziidVar.isEmpty()) {
                        iZzd = 0;
                    } else {
                        iZzd = 0;
                        for (Map.Entry entry : zziidVar.entrySet()) {
                            iZzd += zziicVar.zzd(i11, entry.getKey(), entry.getValue());
                        }
                    }
                    iA13 += iZzd;
                    break;
                case 51:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        iA10 = yz0.a(i11 << 3, 9, 352);
                        iA12 = (iA10 >>> 6) + 8;
                        iA13 += iA12;
                    }
                    break;
                case 52:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        iA11 = yz0.a(i11 << 3, 9, 352);
                        iA12 = (iA11 >>> 6) + 4;
                        iA13 += iA12;
                    }
                    break;
                case 53:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        long jZzG = zzG(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros9 = Long.numberOfLeadingZeros(jZzG);
                        i5 = (352 - iNumberOfLeadingZeros8) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros9 * 9);
                        iA12 = i5 + (i6 >>> 6);
                        iA13 += iA12;
                    }
                    break;
                case 54:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        long jZzG2 = zzG(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros9 = Long.numberOfLeadingZeros(jZzG2);
                        i5 = (352 - iNumberOfLeadingZeros8) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros9 * 9);
                        iA12 = i5 + (i6 >>> 6);
                        iA13 += iA12;
                    }
                    break;
                case 55:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        int iZzF = zzF(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros9 = Long.numberOfLeadingZeros(iZzF);
                        i5 = (352 - iNumberOfLeadingZeros8) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros9 * 9);
                        iA12 = i5 + (i6 >>> 6);
                        iA13 += iA12;
                    }
                    break;
                case 56:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        iA10 = yz0.a(i11 << 3, 9, 352);
                        iA12 = (iA10 >>> 6) + 8;
                        iA13 += iA12;
                    }
                    break;
                case 57:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        iA11 = yz0.a(i11 << 3, 9, 352);
                        iA12 = (iA11 >>> 6) + 4;
                        iA13 += iA12;
                    }
                    break;
                case 58:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        iA12 = (yz0.a(i11 << 3, 9, 352) >>> 6) + 1;
                        iA13 += iA12;
                    }
                    break;
                case 59:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        int i47 = i11 << 3;
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof zzifx) {
                            iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i47) * 9;
                            iZzaT = ((zzifx) object3).zzb();
                            iA5 = yz0.a(iZzaT, 9, 352);
                        } else {
                            iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i47) * 9;
                            iZzaT = zzijw.zzc((String) object3);
                            iA5 = yz0.a(iZzaT, 9, 352);
                        }
                        iA12 = ((352 - iNumberOfLeadingZeros4) >>> 6) + (iA5 >>> 6) + iZzaT;
                        iA13 += iA12;
                    }
                    break;
                case 60:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        int i48 = i11 << 3;
                        Object object4 = unsafe.getObject(obj, j);
                        zziiz zziizVarZzq4 = zziilVar.zzq(i8);
                        int i49 = zzija.zza;
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i48) * 9;
                        iZzaT = ((zzifg) object4).zzaT(zziizVarZzq4);
                        iA5 = yz0.a(iZzaT, 9, 352);
                        iA12 = ((352 - iNumberOfLeadingZeros4) >>> 6) + (iA5 >>> 6) + iZzaT;
                        iA13 += iA12;
                    }
                    break;
                case 61:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        zzifx zzifxVar2 = (zzifx) unsafe.getObject(obj, j);
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iZzaT = zzifxVar2.zzb();
                        iA5 = yz0.a(iZzaT, 9, 352);
                        iA12 = ((352 - iNumberOfLeadingZeros4) >>> 6) + (iA5 >>> 6) + iZzaT;
                        iA13 += iA12;
                    }
                    break;
                case 62:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        int iZzF2 = zzF(obj, j);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(iZzF2);
                        i5 = (352 - iNumberOfLeadingZeros10) >>> 6;
                        i6 = 352 - (iNumberOfLeadingZeros11 * 9);
                        iA12 = i5 + (i6 >>> 6);
                        iA13 += iA12;
                    }
                    break;
                case 63:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        int iZzF3 = zzF(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros9 = Long.numberOfLeadingZeros(iZzF3);
                        i5 = (352 - iNumberOfLeadingZeros8) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros9 * 9);
                        iA12 = i5 + (i6 >>> 6);
                        iA13 += iA12;
                    }
                    break;
                case 64:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        iA11 = yz0.a(i11 << 3, 9, 352);
                        iA12 = (iA11 >>> 6) + 4;
                        iA13 += iA12;
                    }
                    break;
                case 65:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        iA10 = yz0.a(i11 << 3, 9, 352);
                        iA12 = (iA10 >>> 6) + 8;
                        iA13 += iA12;
                    }
                    break;
                case 66:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        int iZzF4 = zzF(obj, j);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros((iZzF4 >> 31) ^ (iZzF4 + iZzF4));
                        i5 = (352 - iNumberOfLeadingZeros10) >>> 6;
                        i6 = 352 - (iNumberOfLeadingZeros11 * 9);
                        iA12 = i5 + (i6 >>> 6);
                        iA13 += iA12;
                    }
                    break;
                case 67:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        long jZzG3 = zzG(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros9 = Long.numberOfLeadingZeros((jZzG3 >> 63) ^ (jZzG3 + jZzG3));
                        i5 = (352 - iNumberOfLeadingZeros8) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros9 * 9);
                        iA12 = i5 + (i6 >>> 6);
                        iA13 += iA12;
                    }
                    break;
                case 68:
                    if (zziilVar.zzL(obj, i11, i8)) {
                        iZzB = zzija.zzB(i11, (zziii) unsafe.getObject(obj, j), zziilVar.zzq(i8));
                        iA13 += iZzB;
                    }
                    break;
            }
            i8 += 3;
            i7 = 1048575;
        }
        int iZzi = ((zzihc) obj).zzt.zzi() + iA13;
        if (!zziilVar.zzh) {
            return iZzi;
        }
        zzije zzijeVar = ((zzigy) obj).zza.zza;
        int size14 = zzijeVar.size();
        int iZzh = 0;
        for (int i50 = 0; i50 < size14; i50++) {
            Map.Entry entryZzb = zzijeVar.zzb(i50);
            iZzh += zzigr.zzh(((zzijb) entryZzb).zza(), entryZzb.getValue());
        }
        return iZzi + iZzh;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzf(Object obj, zzigi zzigiVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        boolean z;
        int i2;
        int i3;
        int i4;
        zziil<T> zziilVar = this;
        if (zziilVar.zzh) {
            zzigr zzigrVar = ((zzigy) obj).zza;
            if (zzigrVar.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzc = zzigrVar.zzc();
                entry = (Map.Entry) itZzc.next();
                it = itZzc;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = zziilVar.zzc;
        Unsafe unsafe = zzb;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < iArr.length) {
            int iZzA = zziilVar.zzA(i6);
            int i8 = iArr[i6];
            int i9 = (iZzA >>> 20) & 255;
            if (i9 <= 17) {
                int i10 = iArr[i6 + 2];
                z = true;
                int i11 = i10 & 1048575;
                if (i11 != i5) {
                    i7 = i11 == 1048575 ? 0 : unsafe.getInt(obj, i11);
                    i5 = i11;
                }
                i2 = i5;
                i3 = i7;
                i4 = 1 << (i10 >>> 20);
            } else {
                z = true;
                i2 = i5;
                i3 = i7;
                i4 = 0;
            }
            while (entry != null && ((zzigz) entry.getKey()).zza <= i8) {
                zziilVar.zzn.zza(zzigiVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzA & 1048575;
            switch (i9) {
                case 0:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzf(i8, zzijr.zzj(obj, j));
                    }
                    break;
                case 1:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zze(i8, zzijr.zzh(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 2:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzc(i8, unsafe.getLong(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 3:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzh(i8, unsafe.getLong(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 4:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzi(i8, unsafe.getInt(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 5:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzj(i8, unsafe.getLong(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 6:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzk(i8, unsafe.getInt(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 7:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzl(i8, zzijr.zzf(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 8:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzS(i8, unsafe.getObject(obj, j), zzigiVar);
                    }
                    zziilVar = this;
                    break;
                case 9:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzr(i8, unsafe.getObject(obj, j), zziilVar.zzq(i6));
                    }
                    break;
                case 10:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzn(i8, (zzifx) unsafe.getObject(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 11:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzo(i8, unsafe.getInt(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 12:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzg(i8, unsafe.getInt(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 13:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzb(i8, unsafe.getInt(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 14:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzd(i8, unsafe.getLong(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 15:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzp(i8, unsafe.getInt(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 16:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzq(i8, unsafe.getLong(obj, j));
                    }
                    zziilVar = this;
                    break;
                case 17:
                    if (zziilVar.zzI(obj, i6, i2, i3, i4)) {
                        zzigiVar.zzs(i8, unsafe.getObject(obj, j), zziilVar.zzq(i6));
                    }
                    break;
                case 18:
                    zzija.zza(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 19:
                    zzija.zzb(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 20:
                    zzija.zzc(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 21:
                    zzija.zzd(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 22:
                    zzija.zzh(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 23:
                    zzija.zzf(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 24:
                    zzija.zzk(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 25:
                    zzija.zzn(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 26:
                    zzija.zzo(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar);
                    break;
                case 27:
                    zzija.zzq(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, zziilVar.zzq(i6));
                    break;
                case 28:
                    zzija.zzp(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar);
                    break;
                case 29:
                    zzija.zzi(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 30:
                    zzija.zzm(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 31:
                    zzija.zzl(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 32:
                    zzija.zzg(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 33:
                    zzija.zzj(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 34:
                    zzija.zze(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, false);
                    break;
                case 35:
                    zzija.zza(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 36:
                    zzija.zzb(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 37:
                    zzija.zzc(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 38:
                    zzija.zzd(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 39:
                    zzija.zzh(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 40:
                    zzija.zzf(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 41:
                    zzija.zzk(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 42:
                    zzija.zzn(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 43:
                    zzija.zzi(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 44:
                    zzija.zzm(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 45:
                    zzija.zzl(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 46:
                    zzija.zzg(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 47:
                    zzija.zzj(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 48:
                    zzija.zze(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, z);
                    break;
                case 49:
                    zzija.zzr(iArr[i6], (List) unsafe.getObject(obj, j), zzigiVar, zziilVar.zzq(i6));
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zzigiVar.zzM(i8, ((zziic) zziilVar.zzr(i6)).zze(), (zziid) object);
                    }
                    break;
                case 51:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzf(i8, ((Double) zzijr.zzl(obj, j)).doubleValue());
                    }
                    break;
                case 52:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zze(i8, ((Float) zzijr.zzl(obj, j)).floatValue());
                    }
                    break;
                case 53:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzc(i8, zzG(obj, j));
                    }
                    break;
                case 54:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzh(i8, zzG(obj, j));
                    }
                    break;
                case 55:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzi(i8, zzF(obj, j));
                    }
                    break;
                case 56:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzj(i8, zzG(obj, j));
                    }
                    break;
                case 57:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzk(i8, zzF(obj, j));
                    }
                    break;
                case 58:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzl(i8, ((Boolean) zzijr.zzl(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzS(i8, unsafe.getObject(obj, j), zzigiVar);
                    }
                    break;
                case 60:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzr(i8, unsafe.getObject(obj, j), zziilVar.zzq(i6));
                    }
                    break;
                case 61:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzn(i8, (zzifx) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzo(i8, zzF(obj, j));
                    }
                    break;
                case 63:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzg(i8, zzF(obj, j));
                    }
                    break;
                case 64:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzb(i8, zzF(obj, j));
                    }
                    break;
                case 65:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzd(i8, zzG(obj, j));
                    }
                    break;
                case 66:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzp(i8, zzF(obj, j));
                    }
                    break;
                case 67:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzq(i8, zzG(obj, j));
                    }
                    break;
                case 68:
                    if (zziilVar.zzL(obj, i8, i6)) {
                        zzigiVar.zzs(i8, unsafe.getObject(obj, j), zziilVar.zzq(i6));
                    }
                    break;
                default:
                    break;
            }
            i6 += 3;
            i7 = i3;
            i5 = i2;
            entry = entry;
        }
        while (entry != null) {
            zziilVar.zzn.zza(zzigiVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((zzihc) obj).zzt.zzg(zzigiVar);
    }

    /* JADX WARN: Code duplicated, block: B:175:0x0532 A[LOOP:3: B:173:0x052e->B:175:0x0532, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0543  */
    /* JADX WARN: Code duplicated, block: B:189:0x055e A[LOOP:2: B:187:0x055a->B:189:0x055e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x056e  */
    /* JADX WARN: Code duplicated, block: B:198:0x051b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x052b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:? A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzg(Object obj, zzigc zzigcVar, zzigm zzigmVar) throws Throwable {
        Object obj2;
        Throwable th;
        int i2;
        Object objZzx;
        Object objZzx2;
        Object obj3;
        int i3;
        zzigmVar.getClass();
        zzE(obj);
        zzijk zzijkVar = this.zzm;
        Object objZzj = null;
        while (true) {
            try {
                int iZzb = zzigcVar.zzb();
                int iZzO = this.zzO(iZzb);
                if (iZzO >= 0) {
                    obj3 = obj;
                    try {
                        int iZzA = this.zzA(iZzO);
                        switch ((iZzA >>> 20) & 255) {
                            case 0:
                                obj2 = obj3;
                                zzijr.zzk(obj2, iZzA & 1048575, zzigcVar.zze());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 1:
                                obj2 = obj3;
                                zzijr.zzi(obj2, iZzA & 1048575, zzigcVar.zzf());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 2:
                                obj2 = obj3;
                                zzijr.zze(obj2, iZzA & 1048575, zzigcVar.zzh());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 3:
                                obj2 = obj3;
                                zzijr.zze(obj2, iZzA & 1048575, zzigcVar.zzg());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 4:
                                obj2 = obj3;
                                zzijr.zzc(obj2, iZzA & 1048575, zzigcVar.zzi());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 5:
                                obj2 = obj3;
                                zzijr.zze(obj2, iZzA & 1048575, zzigcVar.zzj());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 6:
                                obj2 = obj3;
                                zzijr.zzc(obj2, iZzA & 1048575, zzigcVar.zzk());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 7:
                                obj2 = obj3;
                                zzijr.zzg(obj2, iZzA & 1048575, zzigcVar.zzl());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 8:
                                obj2 = obj3;
                                this.zzz(obj2, iZzA, zzigcVar);
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 9:
                                obj2 = obj3;
                                zziii zziiiVar = (zziii) this.zzt(obj2, iZzO);
                                zzigcVar.zzo(zziiiVar, this.zzq(iZzO), zzigmVar);
                                this.zzu(obj2, iZzO, zziiiVar);
                                obj = obj2;
                                break;
                            case 10:
                                obj2 = obj3;
                                zzijr.zzm(obj2, iZzA & 1048575, zzigcVar.zzq());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 11:
                                obj2 = obj3;
                                zzijr.zzc(obj2, iZzA & 1048575, zzigcVar.zzr());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 12:
                                obj2 = obj3;
                                int iZzs = zzigcVar.zzs();
                                zzihi zzihiVarZzs = this.zzs(iZzO);
                                if (zzihiVarZzs == null || zzihiVarZzs.zza(iZzs)) {
                                    zzijr.zzc(obj2, iZzA & 1048575, iZzs);
                                    this.zzK(obj2, iZzO);
                                } else {
                                    objZzj = zzija.zzH(obj2, iZzb, iZzs, objZzj, zzijkVar);
                                }
                                obj = obj2;
                                break;
                            case 13:
                                obj2 = obj3;
                                zzijr.zzc(obj2, iZzA & 1048575, zzigcVar.zzt());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 14:
                                obj2 = obj3;
                                zzijr.zze(obj2, iZzA & 1048575, zzigcVar.zzu());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 15:
                                obj2 = obj3;
                                zzijr.zzc(obj2, iZzA & 1048575, zzigcVar.zzv());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 16:
                                obj2 = obj3;
                                zzijr.zze(obj2, iZzA & 1048575, zzigcVar.zzw());
                                this.zzK(obj2, iZzO);
                                obj = obj2;
                                break;
                            case 17:
                                obj2 = obj3;
                                zziii zziiiVar2 = (zziii) this.zzt(obj2, iZzO);
                                zzigcVar.zzp(zziiiVar2, this.zzq(iZzO), zzigmVar);
                                this.zzu(obj2, iZzO, zziiiVar2);
                                obj = obj2;
                                break;
                            case 18:
                                obj2 = obj3;
                                zzigcVar.zzx(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 19:
                                obj2 = obj3;
                                zzigcVar.zzy(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 20:
                                obj2 = obj3;
                                zzigcVar.zzA(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 21:
                                obj2 = obj3;
                                zzigcVar.zzz(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 22:
                                obj2 = obj3;
                                zzigcVar.zzB(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 23:
                                obj2 = obj3;
                                zzigcVar.zzC(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 24:
                                obj2 = obj3;
                                zzigcVar.zzD(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 25:
                                obj2 = obj3;
                                zzigcVar.zzE(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 26:
                                obj2 = obj3;
                                if (zzC(iZzA)) {
                                    zzigcVar.zzF(zzihy.zza(obj2, iZzA & 1048575), true);
                                } else {
                                    zzigcVar.zzF(zzihy.zza(obj2, iZzA & 1048575), false);
                                }
                                obj = obj2;
                                break;
                            case 27:
                                obj2 = obj3;
                                zzigcVar.zzG(zzihy.zza(obj2, iZzA & 1048575), this.zzq(iZzO), zzigmVar);
                                obj = obj2;
                                break;
                            case 28:
                                obj2 = obj3;
                                zzigcVar.zzI(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 29:
                                obj2 = obj3;
                                zzigcVar.zzJ(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 30:
                                List listZza = zzihy.zza(obj3, iZzA & 1048575);
                                zzigcVar.zzK(listZza);
                                objZzj = zzija.zzG(obj3, iZzb, listZza, this.zzs(iZzO), objZzj, zzijkVar);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 31:
                                obj2 = obj3;
                                zzigcVar.zzL(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 32:
                                obj2 = obj3;
                                zzigcVar.zzM(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 33:
                                obj2 = obj3;
                                zzigcVar.zzN(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 34:
                                obj2 = obj3;
                                zzigcVar.zzO(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 35:
                                obj2 = obj3;
                                zzigcVar.zzx(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 36:
                                obj2 = obj3;
                                zzigcVar.zzy(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 37:
                                obj2 = obj3;
                                zzigcVar.zzA(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 38:
                                obj2 = obj3;
                                zzigcVar.zzz(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 39:
                                obj2 = obj3;
                                zzigcVar.zzB(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 40:
                                obj2 = obj3;
                                zzigcVar.zzC(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 41:
                                obj2 = obj3;
                                zzigcVar.zzD(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 42:
                                obj2 = obj3;
                                zzigcVar.zzE(zzihy.zza(obj2, iZzA & 1048575));
                                obj = obj2;
                                break;
                            case 43:
                                obj2 = obj3;
                                try {
                                    zzigcVar.zzJ(zzihy.zza(obj2, iZzA & 1048575));
                                    break;
                                } catch (zziht unused) {
                                    if (objZzj == null) {
                                        try {
                                            objZzj = zzijm.zzj(obj2);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            th = th;
                                            this = this;
                                            i2 = this.zzk;
                                            objZzx = objZzj;
                                            while (i2 < this.zzl) {
                                                zzijk zzijkVar2 = zzijkVar;
                                                objZzx = this.zzx(obj2, this.zzj[i2], objZzx, zzijkVar2, obj2);
                                                i2++;
                                                zzijkVar = zzijkVar2;
                                            }
                                            if (objZzx != null) {
                                                throw th;
                                            }
                                            ((zzihc) obj2).zzt = (zzijl) objZzx;
                                            throw th;
                                        }
                                    }
                                    try {
                                        if (!zzijkVar.zzh(objZzj, zzigcVar, 0)) {
                                            objZzx2 = objZzj;
                                            for (i3 = this.zzk; i3 < this.zzl; i3++) {
                                                zzijk zzijkVar3 = zzijkVar;
                                                objZzx2 = this.zzx(obj2, this.zzj[i3], objZzx2, zzijkVar3, obj2);
                                                zzijkVar = zzijkVar3;
                                            }
                                            if (objZzx2 != null) {
                                                ((zzihc) obj2).zzt = (zzijl) objZzx2;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th = th;
                                        i2 = this.zzk;
                                        objZzx = objZzj;
                                        while (i2 < this.zzl) {
                                            zzijk zzijkVar4 = zzijkVar;
                                            objZzx = this.zzx(obj2, this.zzj[i2], objZzx, zzijkVar4, obj2);
                                            i2++;
                                            zzijkVar = zzijkVar4;
                                        }
                                        if (objZzx != null) {
                                            throw th;
                                        }
                                        ((zzihc) obj2).zzt = (zzijl) objZzx;
                                        throw th;
                                    }
                                }
                                obj = obj2;
                                break;
                            case 44:
                                try {
                                    List listZza2 = zzihy.zza(obj3, iZzA & 1048575);
                                    zzigcVar.zzK(listZza2);
                                    try {
                                        objZzj = zzija.zzG(obj3, iZzb, listZza2, this.zzs(iZzO), objZzj, zzijkVar);
                                        obj2 = obj3;
                                    } catch (zziht unused2) {
                                        obj2 = obj3;
                                        if (objZzj == null) {
                                            objZzj = zzijm.zzj(obj2);
                                        }
                                        if (!zzijkVar.zzh(objZzj, zzigcVar, 0)) {
                                            objZzx2 = objZzj;
                                            while (i3 < this.zzl) {
                                                zzijk zzijkVar5 = zzijkVar;
                                                objZzx2 = this.zzx(obj2, this.zzj[i3], objZzx2, zzijkVar5, obj2);
                                                zzijkVar = zzijkVar5;
                                            }
                                            if (objZzx2 != null) {
                                                ((zzihc) obj2).zzt = (zzijl) objZzx2;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        obj2 = obj3;
                                        th = th;
                                        this = this;
                                        i2 = this.zzk;
                                        objZzx = objZzj;
                                        while (i2 < this.zzl) {
                                            zzijk zzijkVar6 = zzijkVar;
                                            objZzx = this.zzx(obj2, this.zzj[i2], objZzx, zzijkVar6, obj2);
                                            i2++;
                                            zzijkVar = zzijkVar6;
                                        }
                                        if (objZzx != null) {
                                            throw th;
                                        }
                                        ((zzihc) obj2).zzt = (zzijl) objZzx;
                                        throw th;
                                    }
                                    obj = obj2;
                                } catch (Throwable th5) {
                                    th = th5;
                                    obj2 = obj3;
                                }
                                break;
                            case 45:
                                zzigcVar.zzL(zzihy.zza(obj3, iZzA & 1048575));
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 46:
                                zzigcVar.zzM(zzihy.zza(obj3, iZzA & 1048575));
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 47:
                                zzigcVar.zzN(zzihy.zza(obj3, iZzA & 1048575));
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 48:
                                zzigcVar.zzO(zzihy.zza(obj3, iZzA & 1048575));
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 49:
                                zzigcVar.zzH(zzihy.zza(obj3, iZzA & 1048575), this.zzq(iZzO), zzigmVar);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 50:
                                Object objZzr = this.zzr(iZzO);
                                long jZzA = this.zzA(iZzO) & 1048575;
                                Object objZzl = zzijr.zzl(obj3, jZzA);
                                if (objZzl == null) {
                                    objZzl = zziid.zza().zzc();
                                    zzijr.zzm(obj3, jZzA, objZzl);
                                } else if (zziie.zza(objZzl)) {
                                    Object objZzc = zziid.zza().zzc();
                                    zziie.zzb(objZzc, objZzl);
                                    zzijr.zzm(obj3, jZzA, objZzc);
                                    objZzl = objZzc;
                                }
                                zzigcVar.zzP((zziid) objZzl, ((zziic) objZzr).zze(), zzigmVar);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 51:
                                zzijr.zzm(obj3, iZzA & 1048575, Double.valueOf(zzigcVar.zze()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 52:
                                zzijr.zzm(obj3, iZzA & 1048575, Float.valueOf(zzigcVar.zzf()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 53:
                                zzijr.zzm(obj3, iZzA & 1048575, Long.valueOf(zzigcVar.zzh()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 54:
                                zzijr.zzm(obj3, iZzA & 1048575, Long.valueOf(zzigcVar.zzg()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 55:
                                zzijr.zzm(obj3, iZzA & 1048575, Integer.valueOf(zzigcVar.zzi()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 56:
                                zzijr.zzm(obj3, iZzA & 1048575, Long.valueOf(zzigcVar.zzj()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 57:
                                zzijr.zzm(obj3, iZzA & 1048575, Integer.valueOf(zzigcVar.zzk()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 58:
                                zzijr.zzm(obj3, iZzA & 1048575, Boolean.valueOf(zzigcVar.zzl()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 59:
                                this.zzz(obj3, iZzA, zzigcVar);
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 60:
                                zziii zziiiVar3 = (zziii) this.zzv(obj3, iZzb, iZzO);
                                zzigcVar.zzo(zziiiVar3, this.zzq(iZzO), zzigmVar);
                                this.zzw(obj3, iZzb, iZzO, zziiiVar3);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 61:
                                zzijr.zzm(obj3, iZzA & 1048575, zzigcVar.zzq());
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 62:
                                zzijr.zzm(obj3, iZzA & 1048575, Integer.valueOf(zzigcVar.zzr()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 63:
                                int iZzs2 = zzigcVar.zzs();
                                zzihi zzihiVarZzs2 = this.zzs(iZzO);
                                if (zzihiVarZzs2 != null && !zzihiVarZzs2.zza(iZzs2)) {
                                    objZzj = zzija.zzH(obj3, iZzb, iZzs2, objZzj, zzijkVar);
                                    obj = obj3;
                                }
                                zzijr.zzm(obj3, iZzA & 1048575, Integer.valueOf(iZzs2));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 64:
                                zzijr.zzm(obj3, iZzA & 1048575, Integer.valueOf(zzigcVar.zzt()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 65:
                                zzijr.zzm(obj3, iZzA & 1048575, Long.valueOf(zzigcVar.zzu()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 66:
                                zzijr.zzm(obj3, iZzA & 1048575, Integer.valueOf(zzigcVar.zzv()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 67:
                                zzijr.zzm(obj3, iZzA & 1048575, Long.valueOf(zzigcVar.zzw()));
                                this.zzN(obj3, iZzb, iZzO);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 68:
                                zziii zziiiVar4 = (zziii) this.zzv(obj3, iZzb, iZzO);
                                zzigcVar.zzp(zziiiVar4, this.zzq(iZzO), zzigmVar);
                                this.zzw(obj3, iZzb, iZzO, zziiiVar4);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            default:
                                if (objZzj == null) {
                                    try {
                                        try {
                                            objZzj = zzijm.zzj(obj3);
                                        } catch (Throwable th6) {
                                            th = th6;
                                            this = this;
                                            obj2 = obj3;
                                            i2 = this.zzk;
                                            objZzx = objZzj;
                                            while (i2 < this.zzl) {
                                                zzijk zzijkVar7 = zzijkVar;
                                                objZzx = this.zzx(obj2, this.zzj[i2], objZzx, zzijkVar7, obj2);
                                                i2++;
                                                zzijkVar = zzijkVar7;
                                            }
                                            if (objZzx != null) {
                                                throw th;
                                            }
                                            ((zzihc) obj2).zzt = (zzijl) objZzx;
                                            throw th;
                                        }
                                    } catch (zziht unused3) {
                                        obj2 = obj3;
                                        if (objZzj == null) {
                                            objZzj = zzijm.zzj(obj2);
                                        }
                                        if (!zzijkVar.zzh(objZzj, zzigcVar, 0)) {
                                            objZzx2 = objZzj;
                                            while (i3 < this.zzl) {
                                                zzijk zzijkVar8 = zzijkVar;
                                                objZzx2 = this.zzx(obj2, this.zzj[i3], objZzx2, zzijkVar8, obj2);
                                                zzijkVar = zzijkVar8;
                                            }
                                        }
                                        obj = obj2;
                                        break;
                                    }
                                }
                                if (!zzijkVar.zzh(objZzj, zzigcVar, 0)) {
                                    objZzx2 = objZzj;
                                    for (int i4 = this.zzk; i4 < this.zzl; i4++) {
                                        zzijk zzijkVar9 = zzijkVar;
                                        Object obj4 = obj3;
                                        objZzx2 = this.zzx(obj4, this.zzj[i4], objZzx2, zzijkVar9, obj3);
                                        obj3 = obj4;
                                        zzijkVar = zzijkVar9;
                                    }
                                    obj2 = obj3;
                                }
                                obj = obj3;
                                break;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        obj2 = obj3;
                    }
                } else {
                    if (iZzb == Integer.MAX_VALUE) {
                        int i5 = this.zzk;
                        objZzx2 = objZzj;
                        while (i5 < this.zzl) {
                            zzijk zzijkVar10 = zzijkVar;
                            zziil<T> zziilVar = this;
                            Object obj5 = obj;
                            objZzx2 = zziilVar.zzx(obj5, this.zzj[i5], objZzx2, zzijkVar10, obj);
                            zzijkVar = zzijkVar10;
                            i5++;
                            obj = obj5;
                            this = zziilVar;
                        }
                        obj2 = obj;
                        break;
                    }
                    this = this;
                    Object obj6 = obj;
                    try {
                        if ((!this.zzh ? null : zzigmVar.zzd(this.zzg, iZzb)) != null) {
                            obj3 = obj6;
                            this = this;
                            throw null;
                        }
                        if (objZzj == null) {
                            try {
                                objZzj = zzijm.zzj(obj6);
                            } catch (Throwable th8) {
                                th = th8;
                                obj2 = obj6;
                                i2 = this.zzk;
                                objZzx = objZzj;
                                while (i2 < this.zzl) {
                                    zzijk zzijkVar11 = zzijkVar;
                                    objZzx = this.zzx(obj2, this.zzj[i2], objZzx, zzijkVar11, obj2);
                                    i2++;
                                    zzijkVar = zzijkVar11;
                                }
                                if (objZzx != null) {
                                    throw th;
                                }
                                ((zzihc) obj2).zzt = (zzijl) objZzx;
                                throw th;
                            }
                        }
                        if (!zzijkVar.zzh(objZzj, zzigcVar, 0)) {
                            int i6 = this.zzk;
                            objZzx2 = objZzj;
                            while (i6 < this.zzl) {
                                zzijk zzijkVar12 = zzijkVar;
                                Object obj7 = obj6;
                                objZzx2 = this.zzx(obj7, this.zzj[i6], objZzx2, zzijkVar12, obj6);
                                zzijkVar = zzijkVar12;
                                i6++;
                                obj6 = obj7;
                            }
                            obj2 = obj6;
                            break;
                        }
                        obj3 = obj6;
                        this = this;
                        obj = obj3;
                    } catch (Throwable th9) {
                        obj3 = obj6;
                        th = th9;
                        obj2 = obj3;
                        i2 = this.zzk;
                        objZzx = objZzj;
                        while (i2 < this.zzl) {
                            zzijk zzijkVar13 = zzijkVar;
                            objZzx = this.zzx(obj2, this.zzj[i2], objZzx, zzijkVar13, obj2);
                            i2++;
                            zzijkVar = zzijkVar13;
                        }
                        if (objZzx != null) {
                            throw th;
                        }
                        ((zzihc) obj2).zzt = (zzijl) objZzx;
                        throw th;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                obj2 = obj;
            }
        }
        if (objZzx2 != null) {
            ((zzihc) obj2).zzt = (zzijl) objZzx2;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36041. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzi(java.lang.Object r35, byte[] r36, int r37, int r38, int r39, com.google.android.gms.internal.ads.zzifl r40) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zziil.zzi(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.zzifl):int");
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzj(Object obj, byte[] bArr, int i2, int i3, zzifl zziflVar) throws IOException {
        zzi(obj, bArr, i2, i3, 0, zziflVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzk(Object obj) {
        if (zzD(obj)) {
            if (obj instanceof zzihc) {
                zzihc zzihcVar = (zzihc) obj;
                zzihcVar.zzbq();
                zzihcVar.zzbb();
                zzihcVar.zzaY();
            }
            int[] iArr = this.zzc;
            for (int i2 = 0; i2 < iArr.length; i2 += 3) {
                int iZzA = zzA(i2);
                int i3 = 1048575 & iZzA;
                int i4 = (iZzA >>> 20) & 255;
                long j = i3;
                if (i4 != 9) {
                    if (i4 != 60 && i4 != 68) {
                        switch (i4) {
                            case 17:
                                if (zzJ(obj, i2)) {
                                    zzq(i2).zzk(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zziho) zzijr.zzl(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zziid) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzL(obj, iArr[i2], i2)) {
                        zzq(i2).zzk(zzb.getObject(obj, j));
                    }
                } else if (zzJ(obj, i2)) {
                    zzq(i2).zzk(zzb.getObject(obj, j));
                }
            }
            ((zzihc) obj).zzt.zzd();
            if (this.zzh) {
                ((zzigy) obj).zza.zzb();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7 A[LOOP:2: B:53:0x00d6->B:58:0x00e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zziiz
    public final boolean zzl(Object obj) {
        int i2;
        int i3;
        List list;
        zziiz zziizVarZzq;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i5 < this.zzk) {
            int i8 = this.zzj[i5];
            int iZzA = this.zzA(i8);
            int[] iArr = this.zzc;
            int i9 = iArr[i8 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i7) {
                if (i10 != 1048575) {
                    i6 = zzb.getInt(obj, i10);
                }
                i3 = i6;
                i2 = i10;
            } else {
                i2 = i7;
                i3 = i6;
            }
            zziil<T> zziilVar = this;
            Object obj2 = obj;
            if ((268435456 & iZzA) != 0 && !zziilVar.zzI(obj2, i8, i2, i3, i11)) {
                return false;
            }
            int i12 = (iZzA >>> 20) & 255;
            if (i12 == 9 || i12 == 17) {
                if (zziilVar.zzI(obj2, i8, i2, i3, i11) && !zzy(obj2, iZzA, zziilVar.zzq(i8))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzijr.zzl(obj2, iZzA & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zziizVarZzq = zziilVar.zzq(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zziizVarZzq.zzl(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zziilVar.zzL(obj2, iArr[i8], i8) && !zzy(obj2, iZzA, zziilVar.zzq(i8))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzijr.zzl(obj2, iZzA & 1048575);
                if (list.isEmpty()) {
                    zziizVarZzq = zziilVar.zzq(i8);
                    while (i4 < list.size()) {
                        if (!zziizVarZzq.zzl(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                zziid zziidVar = (zziid) zzijr.zzl(obj2, iZzA & 1048575);
                if (!zziidVar.isEmpty() && ((zziic) zziilVar.zzr(i8)).zze().zzc.zza() == zzijy.MESSAGE) {
                    zziiz zziizVarZzb = null;
                    for (Object obj3 : zziidVar.values()) {
                        if (zziizVarZzb == null) {
                            zziizVarZzb = zziis.zza().zzb(((zzihc) obj3).getClass());
                        }
                        if (!zziizVarZzb.zzl(obj3)) {
                            return false;
                        }
                    }
                }
            }
            i5++;
            this = zziilVar;
            obj = obj2;
            i7 = i2;
            i6 = i3;
        }
        return !this.zzh || ((zzigy) obj).zza.zzd();
    }
}

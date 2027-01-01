package com.google.ads.interactivemedia.v3.internal;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.dv9;
import defpackage.gx8;
import defpackage.k5c;
import defpackage.v10;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaea<T> implements zzaem<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzafe.zzq();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzadx zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzaex zzm;
    private final zzacf zzn;

    private zzaea(int[] iArr, Object[] objArr, int i2, int i3, zzadx zzadxVar, boolean z, int[] iArr2, int i4, int i5, zzaec zzaecVar, zzadk zzadkVar, zzaex zzaexVar, zzacf zzacfVar, zzads zzadsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzi = zzadxVar instanceof zzacs;
        boolean z2 = false;
        if (zzacfVar != null && (zzadxVar instanceof zzacp)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i4;
        this.zzl = i5;
        this.zzm = zzaexVar;
        this.zzn = zzacfVar;
        this.zzg = zzadxVar;
    }

    private final int zzA(int i2) {
        return this.zzc[i2 + 1];
    }

    private final int zzB(int i2) {
        return this.zzc[i2 + 2];
    }

    private static int zzC(int i2) {
        return (i2 >>> 20) & 255;
    }

    private static boolean zzD(int i2) {
        return (i2 & 536870912) != 0;
    }

    private static boolean zzE(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzacs) {
            return ((zzacs) obj).zzas();
        }
        return true;
    }

    private static void zzF(Object obj) {
        if (zzE(obj)) {
            return;
        }
        zg0.p("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private static double zzG(Object obj, long j) {
        return ((Double) zzafe.zzn(obj, j)).doubleValue();
    }

    private static float zzH(Object obj, long j) {
        return ((Float) zzafe.zzn(obj, j)).floatValue();
    }

    private static int zzI(Object obj, long j) {
        return ((Integer) zzafe.zzn(obj, j)).intValue();
    }

    private static long zzJ(Object obj, long j) {
        return ((Long) zzafe.zzn(obj, j)).longValue();
    }

    private static boolean zzK(Object obj, long j) {
        return ((Boolean) zzafe.zzn(obj, j)).booleanValue();
    }

    private final boolean zzL(Object obj, Object obj2, int i2) {
        return zzN(obj, i2) == zzN(obj2, i2);
    }

    private final boolean zzM(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzN(obj, i2);
        }
        return (i4 & i5) != 0;
    }

    private final boolean zzN(Object obj, int i2) {
        int iZzB = zzB(i2);
        long j = iZzB & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzB >>> 20)) & zzafe.zzd(obj, j)) != 0;
        }
        int iZzA = zzA(i2);
        long j2 = iZzA & 1048575;
        switch (zzC(iZzA)) {
            case 0:
                return Double.doubleToRawLongBits(zzafe.zzl(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzafe.zzj(obj, j2)) != 0;
            case 2:
                return zzafe.zzf(obj, j2) != 0;
            case 3:
                return zzafe.zzf(obj, j2) != 0;
            case 4:
                return zzafe.zzd(obj, j2) != 0;
            case 5:
                return zzafe.zzf(obj, j2) != 0;
            case 6:
                return zzafe.zzd(obj, j2) != 0;
            case 7:
                return zzafe.zzh(obj, j2);
            case 8:
                Object objZzn = zzafe.zzn(obj, j2);
                if (objZzn instanceof String) {
                    return !((String) objZzn).isEmpty();
                }
                if (objZzn instanceof zzabt) {
                    return !zzabt.zzb.equals(objZzn);
                }
                gx8.c();
                return false;
            case 9:
                return zzafe.zzn(obj, j2) != null;
            case 10:
                return !zzabt.zzb.equals(zzafe.zzn(obj, j2));
            case 11:
                return zzafe.zzd(obj, j2) != 0;
            case 12:
                return zzafe.zzd(obj, j2) != 0;
            case 13:
                return zzafe.zzd(obj, j2) != 0;
            case 14:
                return zzafe.zzf(obj, j2) != 0;
            case 15:
                return zzafe.zzd(obj, j2) != 0;
            case 16:
                return zzafe.zzf(obj, j2) != 0;
            case 17:
                return zzafe.zzn(obj, j2) != null;
            default:
                gx8.c();
                return false;
        }
    }

    private final void zzO(Object obj, int i2) {
        int iZzB = zzB(i2);
        long j = 1048575 & iZzB;
        if (j == 1048575) {
            return;
        }
        zzafe.zze(obj, j, (1 << (iZzB >>> 20)) | zzafe.zzd(obj, j));
    }

    private final boolean zzP(Object obj, int i2, int i3) {
        return zzafe.zzd(obj, (long) (zzB(i3) & 1048575)) == i2;
    }

    private final void zzQ(Object obj, int i2, int i3) {
        zzafe.zze(obj, zzB(i3) & 1048575, i2);
    }

    private final int zzR(int i2) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zzS(i2, 0);
    }

    private final int zzS(int i2, int i3) {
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

    private static final void zzT(int i2, Object obj, zzafk zzafkVar) throws IOException {
        if (obj instanceof String) {
            zzafkVar.zzm(i2, (String) obj);
        } else {
            zzafkVar.zzn(i2, (zzabt) obj);
        }
    }

    public static zzaey zzh(Object obj) {
        zzacs zzacsVar = (zzacs) obj;
        zzaey zzaeyVar = zzacsVar.zzc;
        if (zzaeyVar != zzaey.zza()) {
            return zzaeyVar;
        }
        zzaey zzaeyVarZzb = zzaey.zzb();
        zzacsVar.zzc = zzaeyVarZzb;
        return zzaeyVarZzb;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e2  */
    public static zzaea zzm(Class cls, zzadu zzaduVar, zzaec zzaecVar, zzadk zzadkVar, zzaex zzaexVar, zzacf zzacfVar, zzads zzadsVar) {
        int i2;
        int iCharAt;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        char cCharAt;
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
        char cCharAt8;
        int i17;
        zzaeg zzaegVar;
        int i18;
        Object[] objArr;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        char c;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Field fieldZzn;
        char cCharAt9;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Field fieldZzn2;
        Field fieldZzn3;
        int i31;
        char cCharAt10;
        int i32;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        if (!(zzaduVar instanceof zzaeg)) {
            throw null;
        }
        zzaeg zzaegVar2 = (zzaeg) zzaduVar;
        String strZzd = zzaegVar2.zzd();
        int length = strZzd.length();
        char c2 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i2 = i36 + 1;
                if (strZzd.charAt(i36) < 55296) {
                    break;
                }
                i36 = i2;
            }
        } else {
            i2 = 1;
        }
        int i37 = i2 + 1;
        int iCharAt2 = strZzd.charAt(i2);
        if (iCharAt2 >= 55296) {
            int i38 = iCharAt2 & 8191;
            int i39 = 13;
            while (true) {
                i35 = i37 + 1;
                cCharAt13 = strZzd.charAt(i37);
                if (cCharAt13 < 55296) {
                    break;
                }
                i38 |= (cCharAt13 & 8191) << i39;
                i39 += 13;
                i37 = i35;
            }
            iCharAt2 = i38 | (cCharAt13 << i39);
            i37 = i35;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            i7 = 0;
            iCharAt = 0;
            i3 = 0;
            i5 = 0;
            i6 = 0;
            iArr = zza;
            i8 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt3 = strZzd.charAt(i37);
            if (iCharAt3 >= 55296) {
                int i41 = iCharAt3 & 8191;
                int i42 = 13;
                while (true) {
                    i16 = i40 + 1;
                    cCharAt8 = strZzd.charAt(i40);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i16;
                }
                iCharAt3 = i41 | (cCharAt8 << i42);
                i40 = i16;
            }
            int i43 = i40 + 1;
            int iCharAt4 = strZzd.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & 8191;
                int i45 = 13;
                while (true) {
                    i15 = i43 + 1;
                    cCharAt7 = strZzd.charAt(i43);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i15;
                }
                iCharAt4 = i44 | (cCharAt7 << i45);
                i43 = i15;
            }
            int i46 = i43 + 1;
            int iCharAt5 = strZzd.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i14 = i46 + 1;
                    cCharAt6 = strZzd.charAt(i46);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i14;
                }
                iCharAt5 = i47 | (cCharAt6 << i48);
                i46 = i14;
            }
            int i49 = i46 + 1;
            int iCharAt6 = strZzd.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i13 = i49 + 1;
                    cCharAt5 = strZzd.charAt(i49);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i13;
                }
                iCharAt6 = i50 | (cCharAt5 << i51);
                i49 = i13;
            }
            int i52 = i49 + 1;
            iCharAt = strZzd.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & 8191;
                int i54 = 13;
                while (true) {
                    i12 = i52 + 1;
                    cCharAt4 = strZzd.charAt(i52);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i12;
                }
                iCharAt = i53 | (cCharAt4 << i54);
                i52 = i12;
            }
            int i55 = i52 + 1;
            int iCharAt7 = strZzd.charAt(i52);
            if (iCharAt7 >= 55296) {
                int i56 = iCharAt7 & 8191;
                int i57 = 13;
                while (true) {
                    i11 = i55 + 1;
                    cCharAt3 = strZzd.charAt(i55);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i11;
                }
                iCharAt7 = i56 | (cCharAt3 << i57);
                i55 = i11;
            }
            int i58 = i55 + 1;
            int iCharAt8 = strZzd.charAt(i55);
            if (iCharAt8 >= 55296) {
                int i59 = iCharAt8 & 8191;
                int i60 = 13;
                while (true) {
                    i10 = i58 + 1;
                    cCharAt2 = strZzd.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt2 & 8191) << i60;
                    i60 += 13;
                    i58 = i10;
                }
                iCharAt8 = i59 | (cCharAt2 << i60);
                i58 = i10;
            }
            int i61 = i58 + 1;
            int iCharAt9 = strZzd.charAt(i58);
            if (iCharAt9 >= 55296) {
                int i62 = iCharAt9 & 8191;
                int i63 = 13;
                while (true) {
                    i9 = i61 + 1;
                    cCharAt = strZzd.charAt(i61);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i62 |= (cCharAt & 8191) << i63;
                    i63 += 13;
                    i61 = i9;
                }
                iCharAt9 = i62 | (cCharAt << i63);
                i61 = i9;
            }
            int i64 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i65 = iCharAt7;
            i3 = iCharAt5;
            i4 = i65;
            i5 = iCharAt6;
            i6 = iCharAt9;
            i7 = i64;
            iArr = iArr2;
            i8 = iCharAt3;
            i37 = i61;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzaegVar2.zze();
        Class<?> cls2 = zzaegVar2.zzb().getClass();
        int i66 = i6 + i4;
        int i67 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i67];
        int i68 = i6;
        int i69 = i66;
        int i70 = 0;
        int i71 = 0;
        while (i37 < length) {
            int i72 = i37 + 1;
            int iCharAt10 = strZzd.charAt(i37);
            if (iCharAt10 >= c2) {
                int i73 = iCharAt10 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i34 = i74 + 1;
                    cCharAt12 = strZzd.charAt(i74);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i73 |= (cCharAt12 & 8191) << i75;
                    i75 += 13;
                    i74 = i34;
                }
                iCharAt10 = i73 | (cCharAt12 << i75);
                i17 = i34;
            } else {
                i17 = i72;
            }
            int i76 = i17 + 1;
            int iCharAt11 = strZzd.charAt(i17);
            if (iCharAt11 >= c2) {
                int i77 = iCharAt11 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i33 = i78 + 1;
                    cCharAt11 = strZzd.charAt(i78);
                    zzaegVar = zzaegVar2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i33;
                    zzaegVar2 = zzaegVar;
                }
                iCharAt11 = i77 | (cCharAt11 << i79);
                i18 = i33;
            } else {
                zzaegVar = zzaegVar2;
                i18 = i76;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i71] = i70;
                i71++;
            }
            int i80 = iCharAt11 & 255;
            int i81 = length;
            int i82 = iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            if (i80 >= 51) {
                int i83 = i18 + 1;
                int iCharAt12 = strZzd.charAt(i18);
                if (iCharAt12 >= 55296) {
                    int i84 = iCharAt12 & 8191;
                    int i85 = i83;
                    int i86 = 13;
                    while (true) {
                        i31 = i85 + 1;
                        cCharAt10 = strZzd.charAt(i85);
                        i32 = i84;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i84 = i32 | ((cCharAt10 & 8191) << i86);
                        i86 += 13;
                        i85 = i31;
                    }
                    iCharAt12 = i32 | (cCharAt10 << i86);
                    i29 = i31;
                } else {
                    i29 = i83;
                }
                int i87 = iCharAt12;
                int i88 = i80 - 51;
                int i89 = i29;
                if (i88 == 9 || i88 == 17) {
                    objArr2[k5c.x(i70, 3, 1)] = objArrZze[i7];
                    i30 = i82;
                    i7++;
                } else if (i88 != 12) {
                    i30 = i82;
                } else if (zzaegVar.zzc() == 1 || i82 != 0) {
                    objArr2[k5c.x(i70, 3, 1)] = objArrZze[i7];
                    i7++;
                    i30 = i82;
                } else {
                    i30 = 0;
                }
                int i90 = i87 + i87;
                Object obj = objArrZze[i90];
                int i91 = i30;
                if (obj instanceof Field) {
                    fieldZzn2 = (Field) obj;
                } else {
                    fieldZzn2 = zzn(cls2, (String) obj);
                    objArrZze[i90] = fieldZzn2;
                }
                Object[] objArr3 = objArr2;
                int i92 = i7;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzn2);
                int i93 = i90 + 1;
                Object obj2 = objArrZze[i93];
                if (obj2 instanceof Field) {
                    fieldZzn3 = (Field) obj2;
                } else {
                    fieldZzn3 = zzn(cls2, (String) obj2);
                    objArrZze[i93] = fieldZzn3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzn3);
                i8 = i8;
                i24 = i92;
                i70 = i70;
                c = 55296;
                iObjectFieldOffset2 = iObjectFieldOffset4;
                i23 = iObjectFieldOffset3;
                i82 = i91;
                i19 = iCharAt10;
                i37 = i89;
                objArr = objArr3;
                i22 = 0;
            } else {
                Object[] objArr4 = objArr2;
                int i94 = i7 + 1;
                objArr = objArr4;
                Field fieldZzn4 = zzn(cls2, (String) objArrZze[i7]);
                i19 = iCharAt10;
                if (i80 == 9 || i80 == 17) {
                    i8 = i8;
                    objArr[k5c.x(i70, 3, 1)] = fieldZzn4.getType();
                } else {
                    if (i80 != 27) {
                        if (i80 == 49) {
                            i28 = i7 + 2;
                            i26 = 3;
                            i27 = 1;
                        } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                            i8 = i8;
                            if (zzaegVar.zzc() == 1 || i82 != 0) {
                                i28 = i7 + 2;
                                objArr[k5c.x(i70, 3, 1)] = objArrZze[i94];
                                i94 = i28;
                            } else {
                                i70 = i70;
                                i82 = 0;
                            }
                        } else if (i80 == 50) {
                            int i95 = i7 + 2;
                            i68++;
                            iArr[i68] = i70;
                            int i96 = i70 / 3;
                            int i97 = i96 + i96;
                            objArr[i97] = objArrZze[i94];
                            if (i82 != 0) {
                                i94 = i7 + 3;
                                objArr[i97 + 1] = objArrZze[i95];
                            } else {
                                i94 = i95;
                                i82 = 0;
                            }
                            i8 = i8;
                        } else {
                            i8 = i8;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i80 > 17) {
                            c = 55296;
                            i20 = i18;
                            i21 = 0;
                        } else {
                            int i98 = i18 + 1;
                            int iCharAt13 = strZzd.charAt(i18);
                            if (iCharAt13 >= 55296) {
                                int i99 = iCharAt13 & 8191;
                                int i100 = 13;
                                while (true) {
                                    i25 = i98 + 1;
                                    cCharAt9 = strZzd.charAt(i98);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i99 |= (cCharAt9 & 8191) << i100;
                                    i100 += 13;
                                    i98 = i25;
                                }
                                iCharAt13 = i99 | (cCharAt9 << i100);
                            } else {
                                i25 = i98;
                            }
                            int i101 = (iCharAt13 / 32) + i8 + i8;
                            Object obj3 = objArrZze[i101];
                            if (obj3 instanceof Field) {
                                fieldZzn = (Field) obj3;
                            } else {
                                fieldZzn = zzn(cls2, (String) obj3);
                                objArrZze[i101] = fieldZzn;
                            }
                            i21 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzn);
                            i20 = i25;
                            c = 55296;
                        }
                        if (i80 >= 18 || i80 > 49) {
                            i22 = i21;
                            i23 = iObjectFieldOffset;
                            int i102 = i20;
                            i24 = i94;
                            i37 = i102;
                        } else {
                            int i103 = i69 + 1;
                            iArr[i69] = iObjectFieldOffset;
                            i22 = i21;
                            i23 = iObjectFieldOffset;
                            int i104 = i20;
                            i24 = i94;
                            i37 = i104;
                            i69 = i103;
                        }
                    } else {
                        i26 = 3;
                        i27 = 1;
                        i28 = i7 + 2;
                    }
                    objArr[k5c.x(i70, i26, i27)] = objArrZze[i94];
                    i94 = i28;
                }
                i70 = i70;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    c = 55296;
                    i20 = i18;
                    i21 = 0;
                } else {
                    c = 55296;
                    i20 = i18;
                    i21 = 0;
                }
                if (i80 >= 18) {
                    i22 = i21;
                    i23 = iObjectFieldOffset;
                    int i105 = i20;
                    i24 = i94;
                    i37 = i105;
                } else {
                    i22 = i21;
                    i23 = iObjectFieldOffset;
                    int i106 = i20;
                    i24 = i94;
                    i37 = i106;
                }
            }
            int i107 = i70 + 1;
            iArr3[i70] = i19;
            int i108 = i70 + 2;
            iArr3[i107] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i82 != 0 ? Integer.MIN_VALUE : 0) | (i80 << 20) | i23;
            iArr3[i108] = (i22 << 20) | iObjectFieldOffset2;
            i70 += 3;
            i7 = i24;
            length = i81;
            c2 = c;
            zzaegVar2 = zzaegVar;
            i8 = i8;
            objArr2 = objArr;
        }
        return new zzaea(iArr3, objArr2, i3, i5, zzaegVar2.zzb(), false, iArr, i6, i66, zzaecVar, zzadkVar, zzaexVar, zzacfVar, zzadsVar);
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
        if (zzN(obj2, i2)) {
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
            zzaem zzaemVarZzq = zzq(i2);
            if (!zzN(obj, i2)) {
                if (zzE(object)) {
                    Object objZza = zzaemVarZzq.zza();
                    zzaemVarZzq.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzO(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzE(object2)) {
                Object objZza2 = zzaemVarZzq.zza();
                zzaemVarZzq.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zzaemVarZzq.zzd(object2, object);
        }
    }

    private final void zzp(Object obj, Object obj2, int i2) {
        int[] iArr = this.zzc;
        int i3 = iArr[i2];
        if (zzP(obj2, i3, i2)) {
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
            zzaem zzaemVarZzq = zzq(i2);
            if (!zzP(obj, i3, i2)) {
                if (zzE(object)) {
                    Object objZza = zzaemVarZzq.zza();
                    zzaemVarZzq.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzQ(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzE(object2)) {
                Object objZza2 = zzaemVarZzq.zza();
                zzaemVarZzq.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zzaemVarZzq.zzd(object2, object);
        }
    }

    private final zzaem zzq(int i2) {
        Object[] objArr = this.zzd;
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzaem zzaemVar = (zzaem) objArr[i4];
        if (zzaemVar != null) {
            return zzaemVar;
        }
        zzaem zzaemVarZzb = zzaee.zza().zzb((Class) objArr[i4 + 1]);
        objArr[i4] = zzaemVarZzb;
        return zzaemVarZzb;
    }

    private final Object zzr(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    private final zzacw zzs(int i2) {
        int i3 = i2 / 3;
        return (zzacw) this.zzd[i3 + i3 + 1];
    }

    private final Object zzt(Object obj, int i2) {
        zzaem zzaemVarZzq = zzq(i2);
        int iZzA = zzA(i2) & 1048575;
        if (!zzN(obj, i2)) {
            return zzaemVarZzq.zza();
        }
        Object object = zzb.getObject(obj, iZzA);
        if (zzE(object)) {
            return object;
        }
        Object objZza = zzaemVarZzq.zza();
        if (object != null) {
            zzaemVarZzq.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzu(Object obj, int i2, Object obj2) {
        zzb.putObject(obj, zzA(i2) & 1048575, obj2);
        zzO(obj, i2);
    }

    private final Object zzv(Object obj, int i2, int i3) {
        zzaem zzaemVarZzq = zzq(i3);
        if (!zzP(obj, i2, i3)) {
            return zzaemVarZzq.zza();
        }
        Object object = zzb.getObject(obj, zzA(i3) & 1048575);
        if (zzE(object)) {
            return object;
        }
        Object objZza = zzaemVarZzq.zza();
        if (object != null) {
            zzaemVarZzq.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzw(Object obj, int i2, int i3, Object obj2) {
        zzb.putObject(obj, zzA(i3) & 1048575, obj2);
        zzQ(obj, i2, i3);
    }

    private final Object zzx(Object obj, int i2, Object obj2, zzaex zzaexVar, Object obj3) {
        int i3 = this.zzc[i2];
        Object objZzn = zzafe.zzn(obj, zzA(i2) & 1048575);
        if (objZzn == null || zzs(i2) == null) {
            return obj2;
        }
        throw null;
    }

    private static boolean zzy(Object obj, int i2, zzaem zzaemVar) {
        return zzaemVar.zzl(zzafe.zzn(obj, i2 & 1048575));
    }

    private final void zzz(Object obj, int i2, zzaeh zzaehVar) throws IOException {
        long j = i2 & 1048575;
        if (zzD(i2)) {
            zzafe.zzo(obj, j, zzaehVar.zzm());
        } else if (this.zzi) {
            zzafe.zzo(obj, j, zzaehVar.zzl());
        } else {
            zzafe.zzo(obj, j, zzaehVar.zzp());
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final Object zza() {
        return ((zzacs) this.zzg).zzau();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzC;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzA = zzA(i2);
            long j = iZzA & 1048575;
            switch (zzC(iZzA)) {
                case 0:
                    if (!zzL(obj, obj2, i2) || Double.doubleToLongBits(zzafe.zzl(obj, j)) != Double.doubleToLongBits(zzafe.zzl(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i2) || Float.floatToIntBits(zzafe.zzj(obj, j)) != Float.floatToIntBits(zzafe.zzj(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i2) || zzafe.zzf(obj, j) != zzafe.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i2) || zzafe.zzf(obj, j) != zzafe.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i2) || zzafe.zzd(obj, j) != zzafe.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i2) || zzafe.zzf(obj, j) != zzafe.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i2) || zzafe.zzd(obj, j) != zzafe.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i2) || zzafe.zzh(obj, j) != zzafe.zzh(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i2) || !zzaeo.zzC(zzafe.zzn(obj, j), zzafe.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i2) || !zzaeo.zzC(zzafe.zzn(obj, j), zzafe.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i2) || !zzaeo.zzC(zzafe.zzn(obj, j), zzafe.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i2) || zzafe.zzd(obj, j) != zzafe.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i2) || zzafe.zzd(obj, j) != zzafe.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i2) || zzafe.zzd(obj, j) != zzafe.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i2) || zzafe.zzf(obj, j) != zzafe.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i2) || zzafe.zzd(obj, j) != zzafe.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i2) || zzafe.zzf(obj, j) != zzafe.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i2) || !zzaeo.zzC(zzafe.zzn(obj, j), zzafe.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zZzC = zzaeo.zzC(zzafe.zzn(obj, j), zzafe.zzn(obj2, j));
                    break;
                case 50:
                    zZzC = zzaeo.zzC(zzafe.zzn(obj, j), zzafe.zzn(obj2, j));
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
                    long jZzB = zzB(i2) & 1048575;
                    if (zzafe.zzd(obj, jZzB) != zzafe.zzd(obj2, jZzB) || !zzaeo.zzC(zzafe.zzn(obj, j), zzafe.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzC) {
                return false;
            }
        }
        if (!((zzacs) obj).zzc.equals(((zzacs) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzacp) obj).zzb.equals(((zzacp) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final int zzc(Object obj) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int iZzd;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i5 >= iArr.length) {
                break;
            }
            int iZzA = zzA(i5);
            int i7 = 1048575 & iZzA;
            int iZzC = zzC(iZzA);
            int i8 = iArr[i5];
            long j = i7;
            int iHashCode = 37;
            switch (iZzC) {
                case 0:
                    i2 = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzafe.zzl(obj, j));
                    byte[] bArr = zzadb.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 1:
                    i3 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzafe.zzj(obj, j));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzafe.zzf(obj, j);
                    byte[] bArr2 = zzadb.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 3:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzafe.zzf(obj, j);
                    byte[] bArr3 = zzadb.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 4:
                    i2 = i6 * 53;
                    iZzd = zzafe.zzd(obj, j);
                    i6 = i2 + iZzd;
                    break;
                case 5:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzafe.zzf(obj, j);
                    byte[] bArr4 = zzadb.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 6:
                    i2 = i6 * 53;
                    iZzd = zzafe.zzd(obj, j);
                    i6 = i2 + iZzd;
                    break;
                case 7:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzadb.zzb(zzafe.zzh(obj, j));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 8:
                    i3 = i6 * 53;
                    iFloatToIntBits = ((String) zzafe.zzn(obj, j)).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objZzn = zzafe.zzn(obj, j);
                    if (objZzn != null) {
                        iHashCode = objZzn.hashCode();
                    }
                    i6 = i4 + iHashCode;
                    break;
                case 10:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzafe.zzn(obj, j).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iZzd = zzafe.zzd(obj, j);
                    i6 = i2 + iZzd;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iZzd = zzafe.zzd(obj, j);
                    i6 = i2 + iZzd;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iZzd = zzafe.zzd(obj, j);
                    i6 = i2 + iZzd;
                    break;
                case 14:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzafe.zzf(obj, j);
                    byte[] bArr5 = zzadb.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 15:
                    i2 = i6 * 53;
                    iZzd = zzafe.zzd(obj, j);
                    i6 = i2 + iZzd;
                    break;
                case 16:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzafe.zzf(obj, j);
                    byte[] bArr6 = zzadb.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objZzn2 = zzafe.zzn(obj, j);
                    if (objZzn2 != null) {
                        iHashCode = objZzn2.hashCode();
                    }
                    i6 = i4 + iHashCode;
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
                    i3 = i6 * 53;
                    iFloatToIntBits = zzafe.zzn(obj, j).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 50:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzafe.zzn(obj, j).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzG(obj, j));
                        byte[] bArr7 = zzadb.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 52:
                    if (zzP(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzH(obj, j));
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr8 = zzadb.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 54:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr9 = zzadb.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 55:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzI(obj, j);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 56:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr10 = zzadb.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 57:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzI(obj, j);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 58:
                    if (zzP(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzadb.zzb(zzK(obj, j));
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 59:
                    if (zzP(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = ((String) zzafe.zzn(obj, j)).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 60:
                    if (zzP(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzafe.zzn(obj, j).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (zzP(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzafe.zzn(obj, j).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzI(obj, j);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 63:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzI(obj, j);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 64:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzI(obj, j);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 65:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr11 = zzadb.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 66:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzI(obj, j);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 67:
                    if (zzP(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr12 = zzadb.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 68:
                    if (zzP(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzafe.zzn(obj, j).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
            }
            i5 += 3;
        }
        int iHashCode2 = ((zzacs) obj).zzc.hashCode() + (i6 * 53);
        return this.zzh ? (iHashCode2 * 53) + ((zzacp) obj).zzb.zza.hashCode() : iHashCode2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzd(Object obj, Object obj2) {
        zzF(obj);
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i2 >= iArr.length) {
                break;
            }
            int iZzA = zzA(i2);
            int i3 = 1048575 & iZzA;
            int iZzC = zzC(iZzA);
            int i4 = iArr[i2];
            long j = i3;
            switch (iZzC) {
                case 0:
                    if (zzN(obj2, i2)) {
                        zzafe.zzm(obj, j, zzafe.zzl(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i2)) {
                        zzafe.zzk(obj, j, zzafe.zzj(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i2)) {
                        zzafe.zzg(obj, j, zzafe.zzf(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i2)) {
                        zzafe.zzg(obj, j, zzafe.zzf(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i2)) {
                        zzafe.zze(obj, j, zzafe.zzd(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i2)) {
                        zzafe.zzg(obj, j, zzafe.zzf(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i2)) {
                        zzafe.zze(obj, j, zzafe.zzd(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i2)) {
                        zzafe.zzi(obj, j, zzafe.zzh(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i2)) {
                        zzafe.zzo(obj, j, zzafe.zzn(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 9:
                    zzo(obj, obj2, i2);
                    break;
                case 10:
                    if (zzN(obj2, i2)) {
                        zzafe.zzo(obj, j, zzafe.zzn(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i2)) {
                        zzafe.zze(obj, j, zzafe.zzd(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i2)) {
                        zzafe.zze(obj, j, zzafe.zzd(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i2)) {
                        zzafe.zze(obj, j, zzafe.zzd(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i2)) {
                        zzafe.zzg(obj, j, zzafe.zzf(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i2)) {
                        zzafe.zze(obj, j, zzafe.zzd(obj2, j));
                        zzO(obj, i2);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i2)) {
                        zzafe.zzg(obj, j, zzafe.zzf(obj2, j));
                        zzO(obj, i2);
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
                    zzada zzadaVarZzg = (zzada) zzafe.zzn(obj, j);
                    zzada zzadaVar = (zzada) zzafe.zzn(obj2, j);
                    int size = zzadaVarZzg.size();
                    int size2 = zzadaVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzadaVarZzg.zza()) {
                            zzadaVarZzg = zzadaVarZzg.zzg(size2 + size);
                        }
                        zzadaVarZzg.addAll(zzadaVar);
                    }
                    if (size > 0) {
                        zzadaVar = zzadaVarZzg;
                    }
                    zzafe.zzo(obj, j, zzadaVar);
                    break;
                case 50:
                    int i5 = zzaeo.zza;
                    zzafe.zzo(obj, j, zzads.zzb(zzafe.zzn(obj, j), zzafe.zzn(obj2, j)));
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
                    if (zzP(obj2, i4, i2)) {
                        zzafe.zzo(obj, j, zzafe.zzn(obj2, j));
                        zzQ(obj, i4, i2);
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
                    if (zzP(obj2, i4, i2)) {
                        zzafe.zzo(obj, j, zzafe.zzn(obj2, j));
                        zzQ(obj, i4, i2);
                    }
                    break;
                case 68:
                    zzp(obj, obj2, i2);
                    break;
            }
            i2 += 3;
        }
        zzaeo.zzE(this.zzm, obj, obj2);
        if (this.zzh) {
            zzaeo.zzD(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x038b  */
    /* JADX WARN: Code duplicated, block: B:195:0x04df  */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final int zze(Object obj) {
        int i2;
        int iZzv;
        int iZzw;
        int iZzv2;
        int iZzc;
        int iZzv3;
        int iZzz;
        int iZzv4;
        int size;
        int iZzp;
        int iZzv5;
        int iZzv6;
        int iZzv7;
        int iZzx;
        int iZzv8;
        int iZzv9;
        int iZzA;
        int iZzv10;
        int iZzw2;
        zzaea<T> zzaeaVar = this;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int iA = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = zzaeaVar.zzc;
            if (i4 >= iArr.length) {
                int iZzi = ((zzacs) obj).zzc.zzi() + iA;
                if (!zzaeaVar.zzh) {
                    return iZzi;
                }
                zzaet zzaetVar = ((zzacp) obj).zzb.zza;
                int iZzc2 = zzaetVar.zzc();
                int iZzg = 0;
                for (int i7 = 0; i7 < iZzc2; i7++) {
                    Map.Entry entryZzd = zzaetVar.zzd(i7);
                    iZzg += zzacj.zzg((zzaci) ((zzaeq) entryZzd).zza(), entryZzd.getValue());
                }
                for (Map.Entry entry : zzaetVar.zze()) {
                    iZzg += zzacj.zzg((zzaci) entry.getKey(), entry.getValue());
                }
                return iZzi + iZzg;
            }
            int iZzA2 = zzaeaVar.zzA(i4);
            int iZzC = zzC(iZzA2);
            int i8 = iArr[i4];
            int i9 = iArr[i4 + 2];
            int i10 = i9 & i3;
            if (iZzC <= 17) {
                if (i10 != i6) {
                    i5 = i10 == i3 ? 0 : unsafe.getInt(obj, i10);
                    i6 = i10;
                }
                i2 = 1 << (i9 >>> 20);
            } else {
                i2 = 0;
            }
            int i11 = iZzA2 & i3;
            if (iZzC >= zzack.zzJ.zza()) {
                zzack.zzW.zza();
            }
            long j = i11;
            switch (iZzC) {
                case 0:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iA = k5c.a(i8 << 3, 8, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iA = k5c.a(i8 << 3, 4, iA);
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 2:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzv = zzabz.zzv(i8 << 3);
                        iZzw = zzabz.zzw(j2);
                        iA += iZzw + iZzv;
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 3:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzv = zzabz.zzv(i8 << 3);
                        iZzw = zzabz.zzw(j3);
                        iA += iZzw + iZzv;
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 4:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzv = zzabz.zzv(i8 << 3);
                        iZzw = zzabz.zzw(j4);
                        iA += iZzw + iZzv;
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 5:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iA = k5c.a(i8 << 3, 8, iA);
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 6:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iA = k5c.a(i8 << 3, 4, iA);
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 7:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iA = k5c.a(i8 << 3, 1, iA);
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 8:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        int i12 = i8 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzabt) {
                            iZzv2 = zzabz.zzv(i12);
                            iZzc = ((zzabt) object).zzc();
                            iZzv3 = zzabz.zzv(iZzc);
                            iA += iZzv3 + iZzc + iZzv2;
                        } else {
                            iZzv = zzabz.zzv(i12);
                            iZzw = zzabz.zzx((String) object);
                            iA += iZzw + iZzv;
                        }
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 9:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iZzz = zzaeo.zzz(i8, unsafe.getObject(obj, j), zzaeaVar.zzq(i4));
                        iA += iZzz;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        zzabt zzabtVar = (zzabt) unsafe.getObject(obj, j);
                        iZzv2 = zzabz.zzv(i8 << 3);
                        iZzc = zzabtVar.zzc();
                        iZzv3 = zzabz.zzv(iZzc);
                        iA += iZzv3 + iZzc + iZzv2;
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 11:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iA = k5c.a(unsafe.getInt(obj, j), zzabz.zzv(i8 << 3), iA);
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 12:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzv = zzabz.zzv(i8 << 3);
                        iZzw = zzabz.zzw(j5);
                        iA += iZzw + iZzv;
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 13:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iA = k5c.a(i8 << 3, 4, iA);
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 14:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iA = k5c.a(i8 << 3, 8, iA);
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 15:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        int i13 = unsafe.getInt(obj, j);
                        iA = k5c.a((i13 >> 31) ^ (i13 + i13), zzabz.zzv(i8 << 3), iA);
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 16:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzv = zzabz.zzv(i8 << 3);
                        iZzw = zzabz.zzw((j6 >> 63) ^ (j6 + j6));
                        iA += iZzw + iZzv;
                    }
                    zzaeaVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 17:
                    if (zzaeaVar.zzM(obj, i4, i6, i5, i2)) {
                        iZzz = zzaeo.zzA(i8, (zzadx) unsafe.getObject(obj, j), zzaeaVar.zzq(i4));
                        iA += iZzz;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 18:
                    iZzz = zzaeo.zzy(i8, (List) unsafe.getObject(obj, j), false);
                    iA += iZzz;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 19:
                    iZzz = zzaeo.zzw(i8, (List) unsafe.getObject(obj, j), false);
                    iA += iZzz;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = zzaeo.zza;
                    if (list.size() == 0) {
                        iZzv4 = 0;
                    } else {
                        iZzv4 = (zzabz.zzv(i8 << 3) * list.size()) + zzaeo.zzo(list);
                    }
                    iA += iZzv4;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i15 = zzaeo.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzv6 = 0;
                    } else {
                        iZzp = zzaeo.zzp(list2);
                        iZzv5 = zzabz.zzv(i8 << 3);
                        iZzv6 = (iZzv5 * size) + iZzp;
                    }
                    iA += iZzv6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzaeo.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzv6 = 0;
                    } else {
                        iZzp = zzaeo.zzs(list3);
                        iZzv5 = zzabz.zzv(i8 << 3);
                        iZzv6 = (iZzv5 * size) + iZzp;
                    }
                    iA += iZzv6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 23:
                    iZzz = zzaeo.zzy(i8, (List) unsafe.getObject(obj, j), false);
                    iA += iZzz;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 24:
                    iZzz = zzaeo.zzw(i8, (List) unsafe.getObject(obj, j), false);
                    iA += iZzz;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i17 = zzaeo.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iZzv4 = 0;
                    } else {
                        iZzv4 = (zzabz.zzv(i8 << 3) + 1) * size2;
                    }
                    iA += iZzv4;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i18 = zzaeo.zza;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iZzv6 = 0;
                    } else {
                        iZzv6 = zzabz.zzv(i8 << 3) * size3;
                        if (list5 instanceof zzadj) {
                            zzadj zzadjVar = (zzadj) list5;
                            for (int i19 = 0; i19 < size3; i19++) {
                                Object objZzb = zzadjVar.zzb();
                                if (objZzb instanceof zzabt) {
                                    int iZzc3 = ((zzabt) objZzb).zzc();
                                    iZzv6 = k5c.a(iZzc3, iZzc3, iZzv6);
                                } else {
                                    iZzv6 = zzabz.zzx((String) objZzb) + iZzv6;
                                }
                            }
                        } else {
                            for (int i20 = 0; i20 < size3; i20++) {
                                Object obj2 = list5.get(i20);
                                if (obj2 instanceof zzabt) {
                                    int iZzc4 = ((zzabt) obj2).zzc();
                                    iZzv6 = k5c.a(iZzc4, iZzc4, iZzv6);
                                } else {
                                    iZzv6 = zzabz.zzx((String) obj2) + iZzv6;
                                }
                            }
                        }
                    }
                    iA += iZzv6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    zzaem zzaemVarZzq = zzaeaVar.zzq(i4);
                    int i21 = zzaeo.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzv7 = 0;
                    } else {
                        iZzv7 = zzabz.zzv(i8 << 3) * size4;
                        for (int i22 = 0; i22 < size4; i22++) {
                            Object obj3 = list6.get(i22);
                            if (obj3 instanceof zzadi) {
                                int iZzb = ((zzadi) obj3).zzb();
                                iZzv7 = k5c.a(iZzb, iZzb, iZzv7);
                            } else {
                                int iZzar = ((zzabg) obj3).zzar(zzaemVarZzq);
                                iZzv7 = k5c.a(iZzar, iZzar, iZzv7);
                            }
                        }
                    }
                    iA += iZzv7;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i23 = zzaeo.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzv6 = 0;
                    } else {
                        iZzv6 = zzabz.zzv(i8 << 3) * size5;
                        for (int i24 = 0; i24 < list7.size(); i24++) {
                            int iZzc5 = ((zzabt) list7.get(i24)).zzc();
                            iZzv6 = k5c.a(iZzc5, iZzc5, iZzv6);
                        }
                    }
                    iA += iZzv6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i25 = zzaeo.zza;
                    size = list8.size();
                    if (size == 0) {
                        iZzv6 = 0;
                    } else {
                        iZzp = zzaeo.zzt(list8);
                        iZzv5 = zzabz.zzv(i8 << 3);
                        iZzv6 = (iZzv5 * size) + iZzp;
                    }
                    iA += iZzv6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i26 = zzaeo.zza;
                    size = list9.size();
                    if (size == 0) {
                        iZzv6 = 0;
                    } else {
                        iZzp = zzaeo.zzr(list9);
                        iZzv5 = zzabz.zzv(i8 << 3);
                        iZzv6 = (iZzv5 * size) + iZzp;
                    }
                    iA += iZzv6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 31:
                    iZzz = zzaeo.zzw(i8, (List) unsafe.getObject(obj, j), false);
                    iA += iZzz;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 32:
                    iZzz = zzaeo.zzy(i8, (List) unsafe.getObject(obj, j), false);
                    iA += iZzz;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i27 = zzaeo.zza;
                    size = list10.size();
                    if (size == 0) {
                        iZzv6 = 0;
                    } else {
                        iZzp = zzaeo.zzu(list10);
                        iZzv5 = zzabz.zzv(i8 << 3);
                        iZzv6 = (iZzv5 * size) + iZzp;
                    }
                    iA += iZzv6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i28 = zzaeo.zza;
                    size = list11.size();
                    if (size == 0) {
                        iZzv6 = 0;
                    } else {
                        iZzp = zzaeo.zzq(list11);
                        iZzv5 = zzabz.zzv(i8 << 3);
                        iZzv6 = (iZzv5 * size) + iZzp;
                    }
                    iA += iZzv6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 35:
                    iZzx = zzaeo.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 36:
                    iZzx = zzaeo.zzv((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 37:
                    iZzx = zzaeo.zzo((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 38:
                    iZzx = zzaeo.zzp((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 39:
                    iZzx = zzaeo.zzs((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 40:
                    iZzx = zzaeo.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 41:
                    iZzx = zzaeo.zzv((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i29 = zzaeo.zza;
                    iZzx = list12.size();
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 43:
                    iZzx = zzaeo.zzt((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 44:
                    iZzx = zzaeo.zzr((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 45:
                    iZzx = zzaeo.zzv((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 46:
                    iZzx = zzaeo.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 47:
                    iZzx = zzaeo.zzu((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 48:
                    iZzx = zzaeo.zzq((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzv8 = zzabz.zzv(i8 << 3);
                        iZzv9 = zzabz.zzv(iZzx);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    zzaem zzaemVarZzq2 = zzaeaVar.zzq(i4);
                    int i30 = zzaeo.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZzA = 0;
                    } else {
                        iZzA = 0;
                        for (int i31 = 0; i31 < size6; i31++) {
                            iZzA += zzaeo.zzA(i8, (zzadx) list13.get(i31), zzaemVarZzq2);
                        }
                    }
                    iA += iZzA;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 50:
                    zzadr zzadrVar = (zzadr) unsafe.getObject(obj, j);
                    if (zzadrVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzadrVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 51:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iA = k5c.a(i8 << 3, 8, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 52:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iA = k5c.a(i8 << 3, 4, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 53:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        long jZzJ = zzJ(obj, j);
                        iZzv10 = zzabz.zzv(i8 << 3);
                        iZzw2 = zzabz.zzw(jZzJ);
                        iA += iZzw2 + iZzv10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 54:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        long jZzJ2 = zzJ(obj, j);
                        iZzv10 = zzabz.zzv(i8 << 3);
                        iZzw2 = zzabz.zzw(jZzJ2);
                        iA += iZzw2 + iZzv10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 55:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        long jZzI = zzI(obj, j);
                        iZzv10 = zzabz.zzv(i8 << 3);
                        iZzw2 = zzabz.zzw(jZzI);
                        iA += iZzw2 + iZzv10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 56:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iA = k5c.a(i8 << 3, 8, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 57:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iA = k5c.a(i8 << 3, 4, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 58:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iA = k5c.a(i8 << 3, 1, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 59:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        int i32 = i8 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzabt) {
                            iZzx = zzabz.zzv(i32);
                            iZzv8 = ((zzabt) object2).zzc();
                            iZzv9 = zzabz.zzv(iZzv8);
                            iA += iZzv9 + iZzv8 + iZzx;
                        } else {
                            iZzv10 = zzabz.zzv(i32);
                            iZzw2 = zzabz.zzx((String) object2);
                            iA += iZzw2 + iZzv10;
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 60:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iZzz = zzaeo.zzz(i8, unsafe.getObject(obj, j), zzaeaVar.zzq(i4));
                        iA += iZzz;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 61:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        zzabt zzabtVar2 = (zzabt) unsafe.getObject(obj, j);
                        iZzx = zzabz.zzv(i8 << 3);
                        iZzv8 = zzabtVar2.zzc();
                        iZzv9 = zzabz.zzv(iZzv8);
                        iA += iZzv9 + iZzv8 + iZzx;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 62:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iA = k5c.a(zzI(obj, j), zzabz.zzv(i8 << 3), iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 63:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        long jZzI2 = zzI(obj, j);
                        iZzv10 = zzabz.zzv(i8 << 3);
                        iZzw2 = zzabz.zzw(jZzI2);
                        iA += iZzw2 + iZzv10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 64:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iA = k5c.a(i8 << 3, 4, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 65:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iA = k5c.a(i8 << 3, 8, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 66:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        int iZzI = zzI(obj, j);
                        iA = k5c.a((iZzI >> 31) ^ (iZzI + iZzI), zzabz.zzv(i8 << 3), iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 67:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        long jZzJ3 = zzJ(obj, j);
                        iZzv10 = zzabz.zzv(i8 << 3);
                        iZzw2 = zzabz.zzw((jZzJ3 >> 63) ^ (jZzJ3 + jZzJ3));
                        iA += iZzw2 + iZzv10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 68:
                    if (zzaeaVar.zzP(obj, i8, i4)) {
                        iZzz = zzaeo.zzA(i8, (zzadx) unsafe.getObject(obj, j), zzaeaVar.zzq(i4));
                        iA += iZzz;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                default:
                    i4 += 3;
                    i3 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzf(Object obj, zzafk zzafkVar) throws IOException {
        Map.Entry entry;
        int i2;
        zzaea<T> zzaeaVar = this;
        if (zzaeaVar.zzh) {
            zzacj zzacjVar = ((zzacp) obj).zzb;
            if (zzacjVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzacjVar.zzc().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = zzaeaVar.zzc;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < iArr.length) {
            int iZzA = zzaeaVar.zzA(i5);
            int iZzC = zzC(iZzA);
            int i7 = iArr[i5];
            if (iZzC <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = iZzA & i3;
            switch (iZzC) {
                case 0:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzf(i7, zzafe.zzl(obj, j));
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 1:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zze(i7, zzafe.zzj(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 2:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzc(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 3:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzh(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 4:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzi(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 5:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzj(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 6:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzk(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 7:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzl(i7, zzafe.zzh(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 8:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzT(i7, unsafe.getObject(obj, j), zzafkVar);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 9:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzr(i7, unsafe.getObject(obj, j), zzaeaVar.zzq(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 10:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzn(i7, (zzabt) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 11:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzo(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 12:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzg(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 13:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzb(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 14:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzd(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 15:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzp(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 16:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzq(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 17:
                    if (zzaeaVar.zzM(obj, i5, i4, i6, i2)) {
                        zzafkVar.zzs(i7, unsafe.getObject(obj, j), zzaeaVar.zzq(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 18:
                    zzaeo.zza(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 19:
                    zzaeo.zzb(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 20:
                    zzaeo.zzc(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 21:
                    zzaeo.zzd(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 22:
                    zzaeo.zzh(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 23:
                    zzaeo.zzf(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 24:
                    zzaeo.zzk(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 25:
                    zzaeo.zzn(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 26:
                    int i10 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    int i11 = zzaeo.zza;
                    if (list != null && !list.isEmpty()) {
                        zzafkVar.zzF(i10, list);
                    }
                    break;
                case 27:
                    int i12 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzaem zzaemVarZzq = zzaeaVar.zzq(i5);
                    int i13 = zzaeo.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((zzaca) zzafkVar).zzr(i12, list2.get(i14), zzaemVarZzq);
                        }
                    }
                    break;
                case 28:
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzaeo.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzafkVar.zzG(i15, list3);
                    }
                    break;
                case 29:
                    zzaeo.zzi(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 30:
                    zzaeo.zzm(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 31:
                    zzaeo.zzl(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 32:
                    zzaeo.zzg(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 33:
                    zzaeo.zzj(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 34:
                    zzaeo.zze(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzaeaVar = this;
                    break;
                case 35:
                    zzaeo.zza(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 36:
                    zzaeo.zzb(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 37:
                    zzaeo.zzc(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 38:
                    zzaeo.zzd(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 39:
                    zzaeo.zzh(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 40:
                    zzaeo.zzf(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 41:
                    zzaeo.zzk(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 42:
                    zzaeo.zzn(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 43:
                    zzaeo.zzi(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 44:
                    zzaeo.zzm(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 45:
                    zzaeo.zzl(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 46:
                    zzaeo.zzg(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 47:
                    zzaeo.zzj(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 48:
                    zzaeo.zze(iArr[i5], (List) unsafe.getObject(obj, j), zzafkVar, true);
                    break;
                case 49:
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzaem zzaemVarZzq2 = zzaeaVar.zzq(i5);
                    int i18 = zzaeo.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i19 = 0; i19 < list4.size(); i19++) {
                            ((zzaca) zzafkVar).zzs(i17, list4.get(i19), zzaemVarZzq2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    break;
                case 51:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzf(i7, zzG(obj, j));
                    }
                    break;
                case 52:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zze(i7, zzH(obj, j));
                    }
                    break;
                case 53:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzc(i7, zzJ(obj, j));
                    }
                    break;
                case 54:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzh(i7, zzJ(obj, j));
                    }
                    break;
                case 55:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzi(i7, zzI(obj, j));
                    }
                    break;
                case 56:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzj(i7, zzJ(obj, j));
                    }
                    break;
                case 57:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzk(i7, zzI(obj, j));
                    }
                    break;
                case 58:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzl(i7, zzK(obj, j));
                    }
                    break;
                case 59:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzT(i7, unsafe.getObject(obj, j), zzafkVar);
                    }
                    break;
                case 60:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzr(i7, unsafe.getObject(obj, j), zzaeaVar.zzq(i5));
                    }
                    break;
                case 61:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzn(i7, (zzabt) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzo(i7, zzI(obj, j));
                    }
                    break;
                case 63:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzg(i7, zzI(obj, j));
                    }
                    break;
                case 64:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzb(i7, zzI(obj, j));
                    }
                    break;
                case 65:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzd(i7, zzJ(obj, j));
                    }
                    break;
                case 66:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzp(i7, zzI(obj, j));
                    }
                    break;
                case 67:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzq(i7, zzJ(obj, j));
                    }
                    break;
                case 68:
                    if (zzaeaVar.zzP(obj, i7, i5)) {
                        zzafkVar.zzs(i7, unsafe.getObject(obj, j), zzaeaVar.zzq(i5));
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
            zzaeaVar = this;
        }
        if (entry != null) {
            throw null;
        }
        ((zzacs) obj).zzc.zzg(zzafkVar);
    }

    /* JADX WARN: Code duplicated, block: B:197:0x05a7 A[LOOP:3: B:195:0x05a3->B:197:0x05a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:211:0x05cd A[LOOP:2: B:209:0x05c9->B:211:0x05cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:213:0x05da  */
    /* JADX WARN: Code duplicated, block: B:226:0x0592 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x05a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:? A[SYNTHETIC] */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzg(Object obj, zzaeh zzaehVar, zzace zzaceVar) throws Throwable {
        Object obj2;
        Throwable th;
        int i2;
        zzaex zzaexVar;
        Object obj3;
        Object obj4;
        int i3;
        zzaceVar.getClass();
        zzF(obj);
        zzaex zzaexVar2 = this.zzm;
        Object objZzh = null;
        while (true) {
            try {
                int iZzb = zzaehVar.zzb();
                int iZzR = this.zzR(iZzb);
                if (iZzR < 0) {
                    if (iZzb == Integer.MAX_VALUE) {
                        int i4 = this.zzk;
                        while (i4 < this.zzl) {
                            zzaea<T> zzaeaVar = this;
                            Object obj5 = obj;
                            zzaeaVar.zzx(obj5, this.zzj[i4], objZzh, zzaexVar2, obj);
                            i4++;
                            obj = obj5;
                            this = zzaeaVar;
                            zzaexVar2 = zzaexVar2;
                        }
                        zzaexVar = zzaexVar2;
                        obj2 = obj;
                    } else {
                        this = this;
                        Object obj6 = obj;
                        zzaexVar = zzaexVar2;
                        obj3 = objZzh;
                        try {
                            if ((!this.zzh ? null : zzaceVar.zzc(this.zzg, iZzb)) != null) {
                                throw null;
                            }
                            if (obj3 == null) {
                                try {
                                    objZzh = zzaexVar.zzh(obj6);
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj2 = obj6;
                                    objZzh = obj3;
                                    zzaexVar2 = zzaexVar;
                                    for (i2 = this.zzk; i2 < this.zzl; i2++) {
                                        this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
                                    }
                                    if (objZzh != null) {
                                        throw th;
                                    }
                                    zzaexVar2.zzi(obj2, objZzh);
                                    throw th;
                                }
                            } else {
                                objZzh = obj3;
                            }
                            try {
                                if (zzaexVar.zzk(objZzh, zzaehVar, 0)) {
                                    obj4 = obj6;
                                    this = this;
                                    obj = obj4;
                                    zzaexVar2 = zzaexVar;
                                } else {
                                    int i5 = this.zzk;
                                    while (i5 < this.zzl) {
                                        zzaex zzaexVar3 = zzaexVar;
                                        Object obj7 = obj6;
                                        this.zzx(obj7, this.zzj[i5], objZzh, zzaexVar3, obj6);
                                        zzaexVar = zzaexVar3;
                                        i5++;
                                        obj6 = obj7;
                                    }
                                    obj2 = obj6;
                                }
                            } catch (Throwable th3) {
                                obj4 = obj6;
                                th = th3;
                                obj2 = obj4;
                                zzaexVar2 = zzaexVar;
                                while (i2 < this.zzl) {
                                    this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
                                }
                                if (objZzh != null) {
                                    throw th;
                                }
                                zzaexVar2.zzi(obj2, objZzh);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            obj4 = obj6;
                            th = th4;
                            obj2 = obj4;
                            objZzh = obj3;
                            zzaexVar2 = zzaexVar;
                            while (i2 < this.zzl) {
                                this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
                            }
                            if (objZzh != null) {
                                throw th;
                            }
                            zzaexVar2.zzi(obj2, objZzh);
                            throw th;
                        }
                    }
                    zzaexVar2 = zzaexVar;
                } else {
                    obj4 = obj;
                    zzaexVar = zzaexVar2;
                    obj3 = objZzh;
                    try {
                        int iZzA = this.zzA(iZzR);
                        try {
                            try {
                                switch (zzC(iZzA)) {
                                    case 0:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zzm(obj2, iZzA & 1048575, zzaehVar.zzd());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 1:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zzk(obj2, iZzA & 1048575, zzaehVar.zze());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 2:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zzg(obj2, iZzA & 1048575, zzaehVar.zzg());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 3:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zzg(obj2, iZzA & 1048575, zzaehVar.zzf());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 4:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zze(obj2, iZzA & 1048575, zzaehVar.zzh());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 5:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zzg(obj2, iZzA & 1048575, zzaehVar.zzi());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 6:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zze(obj2, iZzA & 1048575, zzaehVar.zzj());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 7:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zzi(obj2, iZzA & 1048575, zzaehVar.zzk());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 8:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        this.zzz(obj2, iZzA, zzaehVar);
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 9:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzadx zzadxVar = (zzadx) this.zzt(obj2, iZzR);
                                        zzaehVar.zzn(zzadxVar, this.zzq(iZzR), zzaceVar);
                                        this.zzu(obj2, iZzR, zzadxVar);
                                        obj = obj2;
                                        break;
                                    case 10:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zzo(obj2, iZzA & 1048575, zzaehVar.zzp());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 11:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zze(obj2, iZzA & 1048575, zzaehVar.zzq());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 12:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        int iZzr = zzaehVar.zzr();
                                        zzacw zzacwVarZzs = this.zzs(iZzR);
                                        if (zzacwVarZzs == null || zzacwVarZzs.zza(iZzr)) {
                                            zzafe.zze(obj2, iZzA & 1048575, iZzr);
                                            this.zzO(obj2, iZzR);
                                        } else {
                                            objZzh = zzaeo.zzG(obj2, iZzb, iZzr, objZzh, zzaexVar2);
                                        }
                                        obj = obj2;
                                        break;
                                    case 13:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zze(obj2, iZzA & 1048575, zzaehVar.zzs());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 14:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zzg(obj2, iZzA & 1048575, zzaehVar.zzt());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 15:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zze(obj2, iZzA & 1048575, zzaehVar.zzu());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 16:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzafe.zzg(obj2, iZzA & 1048575, zzaehVar.zzv());
                                        this.zzO(obj2, iZzR);
                                        obj = obj2;
                                        break;
                                    case 17:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzadx zzadxVar2 = (zzadx) this.zzt(obj2, iZzR);
                                        zzaehVar.zzo(zzadxVar2, this.zzq(iZzR), zzaceVar);
                                        this.zzu(obj2, iZzR, zzadxVar2);
                                        obj = obj2;
                                        break;
                                    case 18:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzw(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 19:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzx(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 20:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzz(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 21:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzy(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 22:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzA(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 23:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzB(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 24:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzC(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 25:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzD(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 26:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        if (zzD(iZzA)) {
                                            ((zzabw) zzaehVar).zzE(zzadk.zza(obj2, iZzA & 1048575), true);
                                        } else {
                                            ((zzabw) zzaehVar).zzE(zzadk.zza(obj2, iZzA & 1048575), false);
                                        }
                                        obj = obj2;
                                        break;
                                    case 27:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzF(zzadk.zza(obj2, iZzA & 1048575), this.zzq(iZzR), zzaceVar);
                                        obj = obj2;
                                        break;
                                    case 28:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzH(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 29:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzI(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 30:
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        try {
                                            List listZza = zzadk.zza(obj4, iZzA & 1048575);
                                            zzaehVar.zzJ(listZza);
                                            objZzh = zzaeo.zzF(obj4, iZzb, listZza, this.zzs(iZzR), objZzh, zzaexVar2);
                                            obj2 = obj4;
                                            zzaexVar2 = zzaexVar2;
                                        } catch (zzadc unused) {
                                            obj2 = obj4;
                                            if (objZzh == null) {
                                                try {
                                                    objZzh = zzaexVar2.zzh(obj2);
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    th = th;
                                                    this = this;
                                                    while (i2 < this.zzl) {
                                                        this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
                                                    }
                                                    if (objZzh != null) {
                                                        throw th;
                                                    }
                                                    zzaexVar2.zzi(obj2, objZzh);
                                                    throw th;
                                                }
                                            }
                                            try {
                                                if (!zzaexVar2.zzk(objZzh, zzaehVar, 0)) {
                                                    for (i3 = this.zzk; i3 < this.zzl; i3++) {
                                                        this.zzx(obj2, this.zzj[i3], objZzh, zzaexVar2, obj2);
                                                    }
                                                    if (objZzh != null) {
                                                        zzaexVar2.zzi(obj2, objZzh);
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                th = th;
                                                while (i2 < this.zzl) {
                                                    this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
                                                }
                                                if (objZzh != null) {
                                                    throw th;
                                                }
                                                zzaexVar2.zzi(obj2, objZzh);
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            obj2 = obj4;
                                            th = th;
                                            this = this;
                                            while (i2 < this.zzl) {
                                                this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
                                            }
                                            if (objZzh != null) {
                                                throw th;
                                            }
                                            zzaexVar2.zzi(obj2, objZzh);
                                            throw th;
                                        }
                                        obj = obj2;
                                        break;
                                    case 31:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzK(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 32:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzL(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 33:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzM(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 34:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzN(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 35:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzw(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 36:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzx(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 37:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzz(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 38:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzy(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 39:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzA(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 40:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzB(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 41:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzC(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 42:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        zzaehVar.zzD(zzadk.zza(obj2, iZzA & 1048575));
                                        obj = obj2;
                                        break;
                                    case 43:
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        try {
                                            zzaehVar.zzI(zzadk.zza(obj2, iZzA & 1048575));
                                        } catch (zzadc unused2) {
                                            if (objZzh == null) {
                                                objZzh = zzaexVar2.zzh(obj2);
                                            }
                                            if (!zzaexVar2.zzk(objZzh, zzaehVar, 0)) {
                                                while (i3 < this.zzl) {
                                                    this.zzx(obj2, this.zzj[i3], objZzh, zzaexVar2, obj2);
                                                }
                                                if (objZzh != null) {
                                                    zzaexVar2.zzi(obj2, objZzh);
                                                }
                                            }
                                        }
                                        obj = obj2;
                                        break;
                                    case 44:
                                        List listZza2 = zzadk.zza(obj4, iZzA & 1048575);
                                        zzaehVar.zzJ(listZza2);
                                        try {
                                            objZzh = zzaeo.zzF(obj4, iZzb, listZza2, this.zzs(iZzR), obj3, zzaexVar);
                                            obj2 = obj4;
                                            zzaexVar2 = zzaexVar;
                                        } catch (zzadc unused3) {
                                            obj2 = obj4;
                                            objZzh = obj3;
                                            zzaexVar2 = zzaexVar;
                                            if (objZzh == null) {
                                                objZzh = zzaexVar2.zzh(obj2);
                                            }
                                            if (!zzaexVar2.zzk(objZzh, zzaehVar, 0)) {
                                                while (i3 < this.zzl) {
                                                    this.zzx(obj2, this.zzj[i3], objZzh, zzaexVar2, obj2);
                                                }
                                                if (objZzh != null) {
                                                    zzaexVar2.zzi(obj2, objZzh);
                                                }
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            obj2 = obj4;
                                            objZzh = obj3;
                                            zzaexVar2 = zzaexVar;
                                            th = th;
                                            this = this;
                                            while (i2 < this.zzl) {
                                                this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
                                            }
                                            if (objZzh != null) {
                                                throw th;
                                            }
                                            zzaexVar2.zzi(obj2, objZzh);
                                            throw th;
                                        }
                                        obj = obj2;
                                        break;
                                    case 45:
                                        zzaehVar.zzK(zzadk.zza(obj4, iZzA & 1048575));
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 46:
                                        zzaehVar.zzL(zzadk.zza(obj4, iZzA & 1048575));
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 47:
                                        zzaehVar.zzM(zzadk.zza(obj4, iZzA & 1048575));
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 48:
                                        zzaehVar.zzN(zzadk.zza(obj4, iZzA & 1048575));
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 49:
                                        zzaehVar.zzG(zzadk.zza(obj4, iZzA & 1048575), this.zzq(iZzR), zzaceVar);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 50:
                                        Object objZzr = this.zzr(iZzR);
                                        long jZzA = this.zzA(iZzR) & 1048575;
                                        Object objZzn = zzafe.zzn(obj4, jZzA);
                                        if (objZzn == null) {
                                            objZzn = zzadr.zza().zzc();
                                            zzafe.zzo(obj4, jZzA, objZzn);
                                        } else if (zzads.zza(objZzn)) {
                                            Object objZzc = zzadr.zza().zzc();
                                            zzads.zzb(objZzc, objZzn);
                                            zzafe.zzo(obj4, jZzA, objZzc);
                                            objZzn = objZzc;
                                        }
                                        throw null;
                                    case 51:
                                        zzafe.zzo(obj4, iZzA & 1048575, Double.valueOf(zzaehVar.zzd()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 52:
                                        zzafe.zzo(obj4, iZzA & 1048575, Float.valueOf(zzaehVar.zze()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 53:
                                        zzafe.zzo(obj4, iZzA & 1048575, Long.valueOf(zzaehVar.zzg()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 54:
                                        zzafe.zzo(obj4, iZzA & 1048575, Long.valueOf(zzaehVar.zzf()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 55:
                                        zzafe.zzo(obj4, iZzA & 1048575, Integer.valueOf(zzaehVar.zzh()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 56:
                                        zzafe.zzo(obj4, iZzA & 1048575, Long.valueOf(zzaehVar.zzi()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 57:
                                        zzafe.zzo(obj4, iZzA & 1048575, Integer.valueOf(zzaehVar.zzj()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 58:
                                        zzafe.zzo(obj4, iZzA & 1048575, Boolean.valueOf(zzaehVar.zzk()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 59:
                                        this.zzz(obj4, iZzA, zzaehVar);
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 60:
                                        zzadx zzadxVar3 = (zzadx) this.zzv(obj4, iZzb, iZzR);
                                        zzaehVar.zzn(zzadxVar3, this.zzq(iZzR), zzaceVar);
                                        this.zzw(obj4, iZzb, iZzR, zzadxVar3);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 61:
                                        zzafe.zzo(obj4, iZzA & 1048575, zzaehVar.zzp());
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 62:
                                        zzafe.zzo(obj4, iZzA & 1048575, Integer.valueOf(zzaehVar.zzq()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 63:
                                        int iZzr2 = zzaehVar.zzr();
                                        zzacw zzacwVarZzs2 = this.zzs(iZzR);
                                        if (zzacwVarZzs2 != null && !zzacwVarZzs2.zza(iZzr2)) {
                                            objZzh = zzaeo.zzG(obj4, iZzb, iZzr2, obj3, zzaexVar);
                                            obj = obj4;
                                            zzaexVar2 = zzaexVar;
                                        }
                                        zzafe.zzo(obj4, iZzA & 1048575, Integer.valueOf(iZzr2));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 64:
                                        zzafe.zzo(obj4, iZzA & 1048575, Integer.valueOf(zzaehVar.zzs()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 65:
                                        zzafe.zzo(obj4, iZzA & 1048575, Long.valueOf(zzaehVar.zzt()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 66:
                                        zzafe.zzo(obj4, iZzA & 1048575, Integer.valueOf(zzaehVar.zzu()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 67:
                                        zzafe.zzo(obj4, iZzA & 1048575, Long.valueOf(zzaehVar.zzv()));
                                        this.zzQ(obj4, iZzb, iZzR);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    case 68:
                                        zzadx zzadxVar4 = (zzadx) this.zzv(obj4, iZzb, iZzR);
                                        zzaehVar.zzo(zzadxVar4, this.zzq(iZzR), zzaceVar);
                                        this.zzw(obj4, iZzb, iZzR, zzadxVar4);
                                        obj2 = obj4;
                                        objZzh = obj3;
                                        zzaexVar2 = zzaexVar;
                                        obj = obj2;
                                        break;
                                    default:
                                        if (obj3 == null) {
                                            try {
                                                objZzh = zzaexVar.zzh(obj4);
                                            } catch (Throwable th9) {
                                                th = th9;
                                                this = this;
                                                obj2 = obj4;
                                                objZzh = obj3;
                                                zzaexVar2 = zzaexVar;
                                                while (i2 < this.zzl) {
                                                    this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
                                                }
                                                if (objZzh != null) {
                                                    throw th;
                                                }
                                                zzaexVar2.zzi(obj2, objZzh);
                                                throw th;
                                            }
                                        } else {
                                            objZzh = obj3;
                                        }
                                        try {
                                            if (!zzaexVar.zzk(objZzh, zzaehVar, 0)) {
                                                for (int i6 = this.zzk; i6 < this.zzl; i6++) {
                                                    zzaex zzaexVar4 = zzaexVar;
                                                    Object obj8 = obj4;
                                                    this.zzx(obj8, this.zzj[i6], objZzh, zzaexVar4, obj4);
                                                    obj4 = obj8;
                                                    zzaexVar = zzaexVar4;
                                                }
                                                obj2 = obj4;
                                                zzaexVar2 = zzaexVar;
                                            }
                                            obj = obj4;
                                            zzaexVar2 = zzaexVar;
                                        } catch (zzadc unused4) {
                                            obj2 = obj4;
                                            zzaexVar2 = zzaexVar;
                                            if (objZzh == null) {
                                                objZzh = zzaexVar2.zzh(obj2);
                                            }
                                            if (!zzaexVar2.zzk(objZzh, zzaehVar, 0)) {
                                                while (i3 < this.zzl) {
                                                    this.zzx(obj2, this.zzj[i3], objZzh, zzaexVar2, obj2);
                                                }
                                            }
                                            obj = obj2;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            this = this;
                                            obj2 = obj4;
                                            zzaexVar2 = zzaexVar;
                                            while (i2 < this.zzl) {
                                                this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
                                            }
                                            if (objZzh != null) {
                                                throw th;
                                            }
                                            zzaexVar2.zzi(obj2, objZzh);
                                            throw th;
                                        }
                                        break;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                obj2 = obj4;
                            }
                        } catch (zzadc unused5) {
                            obj2 = obj4;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        obj2 = obj4;
                        objZzh = obj3;
                        zzaexVar2 = zzaexVar;
                    }
                }
            } catch (Throwable th13) {
                th = th13;
                obj2 = obj;
            }
            while (i2 < this.zzl) {
                this.zzx(obj2, this.zzj[i2], objZzh, zzaexVar2, obj2);
            }
            if (objZzh != null) {
                throw th;
            }
            zzaexVar2.zzi(obj2, objZzh);
            throw th;
        }
        if (objZzh != null) {
            zzaexVar2.zzi(obj2, objZzh);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 35521. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzi(java.lang.Object r32, byte[] r33, int r34, int r35, int r36, com.google.ads.interactivemedia.v3.internal.zzabj r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.zzaea.zzi(java.lang.Object, byte[], int, int, int, com.google.ads.interactivemedia.v3.internal.zzabj):int");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzj(Object obj, byte[] bArr, int i2, int i3, zzabj zzabjVar) throws IOException {
        zzi(obj, bArr, i2, i3, 0, zzabjVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzk(Object obj) {
        if (zzE(obj)) {
            if (obj instanceof zzacs) {
                zzacs zzacsVar = (zzacs) obj;
                zzacsVar.zzaz(Integer.MAX_VALUE);
                zzacsVar.zza = 0;
                zzacsVar.zzat();
            }
            int[] iArr = this.zzc;
            for (int i2 = 0; i2 < iArr.length; i2 += 3) {
                int iZzA = zzA(i2);
                int i3 = 1048575 & iZzA;
                int iZzC = zzC(iZzA);
                long j = i3;
                if (iZzC != 9) {
                    if (iZzC != 60 && iZzC != 68) {
                        switch (iZzC) {
                            case 17:
                                if (zzN(obj, i2)) {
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
                                ((zzada) zzafe.zzn(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzadr) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzP(obj, iArr[i2], i2)) {
                        zzq(i2).zzk(zzb.getObject(obj, j));
                    }
                } else if (zzN(obj, i2)) {
                    zzq(i2).zzk(zzb.getObject(obj, j));
                }
            }
            this.zzm.zzj(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8 A[SYNTHETIC] */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final boolean zzl(Object obj) {
        int i2;
        int i3;
        List list;
        zzaem zzaemVarZzq;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i8 = iArr[i6];
            int i9 = iArr2[i8];
            int iZzA = zzA(i8);
            int i10 = iArr2[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i5 = zzb.getInt(obj, i11);
                }
                i3 = i5;
                i2 = i11;
            } else {
                int i13 = i5;
                i2 = i7;
                i3 = i13;
            }
            if ((268435456 & iZzA) != 0 && !zzM(obj, i8, i2, i3, i12)) {
                return false;
            }
            int iZzC = zzC(iZzA);
            if (iZzC == 9 || iZzC == 17) {
                if (zzM(obj, i8, i2, i3, i12) && !zzy(obj, iZzA, zzq(i8))) {
                    return false;
                }
            } else if (iZzC == 27) {
                list = (List) zzafe.zzn(obj, iZzA & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzaemVarZzq = zzq(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zzaemVarZzq.zzl(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iZzC == 60 || iZzC == 68) {
                if (zzP(obj, i9, i8) && !zzy(obj, iZzA, zzq(i8))) {
                    return false;
                }
            } else if (iZzC == 49) {
                list = (List) zzafe.zzn(obj, iZzA & 1048575);
                if (list.isEmpty()) {
                    zzaemVarZzq = zzq(i8);
                    while (i4 < list.size()) {
                        if (!zzaemVarZzq.zzl(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzC == 50 && !((zzadr) zzafe.zzn(obj, iZzA & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i7 = i2;
            i5 = i3;
        }
        return !this.zzh || ((zzacp) obj).zzb.zze();
    }
}

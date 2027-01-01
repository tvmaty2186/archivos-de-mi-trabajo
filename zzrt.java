package com.google.android.gms.internal.consent_sdk;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.dv9;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.k5c;
import defpackage.lhc;
import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzrt<T> implements zzsa<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzsw.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final zzrq zze;
    private final boolean zzf;
    private final int[] zzg;
    private final int zzh;
    private final zzsp zzi;
    private final zzqb zzj;

    private zzrt(int[] iArr, Object[] objArr, int i2, int i3, zzrq zzrqVar, boolean z, int[] iArr2, int i4, int i5, zzrv zzrvVar, zzrc zzrcVar, zzsp zzspVar, zzqb zzqbVar, zzrl zzrlVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        boolean z2 = false;
        if (zzqbVar != null && (zzrqVar instanceof zzqk)) {
            z2 = true;
        }
        this.zzf = z2;
        this.zzg = iArr2;
        this.zzh = i4;
        this.zzi = zzspVar;
        this.zzj = zzqbVar;
        this.zze = zzrqVar;
    }

    private static boolean zzA(Object obj, int i2, zzsa zzsaVar) {
        return zzsaVar.zzh(zzsw.zzf(obj, i2 & 1048575));
    }

    private static boolean zzB(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzqm) {
            return ((zzqm) obj).zzD();
        }
        return true;
    }

    private final boolean zzC(Object obj, int i2, int i3) {
        return zzsw.zzc(obj, (long) (zzm(i3) & 1048575)) == i2;
    }

    private static boolean zzD(Object obj, long j) {
        return ((Boolean) zzsw.zzf(obj, j)).booleanValue();
    }

    private static final void zzE(int i2, Object obj, zztb zztbVar) throws IOException {
        if (obj instanceof String) {
            zztbVar.zzF(i2, (String) obj);
        } else {
            zztbVar.zzd(i2, (zzpm) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e2  */
    public static zzrt zzi(Class cls, zzrn zzrnVar, zzrv zzrvVar, zzrc zzrcVar, zzsp zzspVar, zzqb zzqbVar, zzrl zzrlVar) {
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
        zzrz zzrzVar;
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
        Field fieldZzs;
        char cCharAt9;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Field fieldZzs2;
        Field fieldZzs3;
        int i31;
        char cCharAt10;
        int i32;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        if (!(zzrnVar instanceof zzrz)) {
            throw null;
        }
        zzrz zzrzVar2 = (zzrz) zzrnVar;
        String strZzd = zzrzVar2.zzd();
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
        Object[] objArrZze = zzrzVar2.zze();
        Class<?> cls2 = zzrzVar2.zza().getClass();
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
                    zzrzVar = zzrzVar2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i33;
                    zzrzVar2 = zzrzVar;
                }
                iCharAt11 = i77 | (cCharAt11 << i79);
                i18 = i33;
            } else {
                zzrzVar = zzrzVar2;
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
                } else if (zzrzVar.zzc() == 1 || i82 != 0) {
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
                    fieldZzs2 = (Field) obj;
                } else {
                    fieldZzs2 = zzs(cls2, (String) obj);
                    objArrZze[i90] = fieldZzs2;
                }
                Object[] objArr3 = objArr2;
                int i92 = i7;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzs2);
                int i93 = i90 + 1;
                Object obj2 = objArrZze[i93];
                if (obj2 instanceof Field) {
                    fieldZzs3 = (Field) obj2;
                } else {
                    fieldZzs3 = zzs(cls2, (String) obj2);
                    objArrZze[i93] = fieldZzs3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzs3);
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
                Field fieldZzs4 = zzs(cls2, (String) objArrZze[i7]);
                i19 = iCharAt10;
                if (i80 == 9 || i80 == 17) {
                    i8 = i8;
                    objArr[k5c.x(i70, 3, 1)] = fieldZzs4.getType();
                } else {
                    if (i80 != 27) {
                        if (i80 == 49) {
                            i28 = i7 + 2;
                            i26 = 3;
                            i27 = 1;
                        } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                            i8 = i8;
                            if (zzrzVar.zzc() == 1 || i82 != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs4);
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
                                fieldZzs = (Field) obj3;
                            } else {
                                fieldZzs = zzs(cls2, (String) obj3);
                                objArrZze[i101] = fieldZzs;
                            }
                            i21 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzs);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs4);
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
            zzrzVar2 = zzrzVar;
            i8 = i8;
            objArr2 = objArr;
        }
        return new zzrt(iArr3, objArr2, i3, i5, zzrzVar2.zza(), false, iArr, i6, i66, zzrvVar, zzrcVar, zzspVar, zzqbVar, zzrlVar);
    }

    private static double zzj(Object obj, long j) {
        return ((Double) zzsw.zzf(obj, j)).doubleValue();
    }

    private static float zzk(Object obj, long j) {
        return ((Float) zzsw.zzf(obj, j)).floatValue();
    }

    private static int zzl(Object obj, long j) {
        return ((Integer) zzsw.zzf(obj, j)).intValue();
    }

    private final int zzm(int i2) {
        return this.zzc[i2 + 2];
    }

    private static int zzn(int i2) {
        return (i2 >>> 20) & 255;
    }

    private final int zzo(int i2) {
        return this.zzc[i2 + 1];
    }

    private static long zzp(Object obj, long j) {
        return ((Long) zzsw.zzf(obj, j)).longValue();
    }

    private final zzsa zzq(int i2) {
        Object[] objArr = this.zzd;
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzsa zzsaVar = (zzsa) objArr[i4];
        if (zzsaVar != null) {
            return zzsaVar;
        }
        zzsa zzsaVarZzb = zzrx.zza().zzb((Class) objArr[i4 + 1]);
        objArr[i4] = zzsaVarZzb;
        return zzsaVarZzb;
    }

    private final Object zzr(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    private static Field zzs(Class cls, String str) {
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
            StringBuilder sbO = dv9.o("Field ", str, " for ", name, " not found. Known fields are ");
            sbO.append(string);
            throw new RuntimeException(sbO.toString(), e);
        }
    }

    private final void zzt(Object obj, Object obj2, int i2) {
        if (zzy(obj2, i2)) {
            int iZzo = zzo(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                j2b.h(jl5.f(this.zzc[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzsa zzsaVarZzq = zzq(i2);
            if (!zzy(obj, i2)) {
                if (zzB(object)) {
                    Object objZzc = zzsaVarZzq.zzc();
                    zzsaVarZzq.zze(objZzc, object);
                    unsafe.putObject(obj, j, objZzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzv(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzB(object2)) {
                Object objZzc2 = zzsaVarZzq.zzc();
                zzsaVarZzq.zze(objZzc2, object2);
                unsafe.putObject(obj, j, objZzc2);
                object2 = objZzc2;
            }
            zzsaVarZzq.zze(object2, object);
        }
    }

    private final void zzu(Object obj, Object obj2, int i2) {
        int[] iArr = this.zzc;
        int i3 = iArr[i2];
        if (zzC(obj2, i3, i2)) {
            int iZzo = zzo(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                j2b.h(jl5.f(iArr[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzsa zzsaVarZzq = zzq(i2);
            if (!zzC(obj, i3, i2)) {
                if (zzB(object)) {
                    Object objZzc = zzsaVarZzq.zzc();
                    zzsaVarZzq.zze(objZzc, object);
                    unsafe.putObject(obj, j, objZzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzw(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzB(object2)) {
                Object objZzc2 = zzsaVarZzq.zzc();
                zzsaVarZzq.zze(objZzc2, object2);
                unsafe.putObject(obj, j, objZzc2);
                object2 = objZzc2;
            }
            zzsaVarZzq.zze(object2, object);
        }
    }

    private final void zzv(Object obj, int i2) {
        int iZzm = zzm(i2);
        long j = 1048575 & iZzm;
        if (j == 1048575) {
            return;
        }
        zzsw.zzq(obj, j, (1 << (iZzm >>> 20)) | zzsw.zzc(obj, j));
    }

    private final void zzw(Object obj, int i2, int i3) {
        zzsw.zzq(obj, zzm(i3) & 1048575, i2);
    }

    private final boolean zzx(Object obj, Object obj2, int i2) {
        return zzy(obj, i2) == zzy(obj2, i2);
    }

    private final boolean zzy(Object obj, int i2) {
        int iZzm = zzm(i2);
        long j = iZzm & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzm >>> 20)) & zzsw.zzc(obj, j)) != 0;
        }
        int iZzo = zzo(i2);
        long j2 = iZzo & 1048575;
        switch (zzn(iZzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzsw.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzsw.zzb(obj, j2)) != 0;
            case 2:
                return zzsw.zzd(obj, j2) != 0;
            case 3:
                return zzsw.zzd(obj, j2) != 0;
            case 4:
                return zzsw.zzc(obj, j2) != 0;
            case 5:
                return zzsw.zzd(obj, j2) != 0;
            case 6:
                return zzsw.zzc(obj, j2) != 0;
            case 7:
                return zzsw.zzw(obj, j2);
            case 8:
                Object objZzf = zzsw.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzpm) {
                    return !zzpm.zzb.equals(objZzf);
                }
                gx8.c();
                return false;
            case 9:
                return zzsw.zzf(obj, j2) != null;
            case 10:
                return !zzpm.zzb.equals(zzsw.zzf(obj, j2));
            case 11:
                return zzsw.zzc(obj, j2) != 0;
            case 12:
                return zzsw.zzc(obj, j2) != 0;
            case 13:
                return zzsw.zzc(obj, j2) != 0;
            case 14:
                return zzsw.zzd(obj, j2) != 0;
            case 15:
                return zzsw.zzc(obj, j2) != 0;
            case 16:
                return zzsw.zzd(obj, j2) != 0;
            case 17:
                return zzsw.zzf(obj, j2) != null;
            default:
                gx8.c();
                return false;
        }
    }

    private final boolean zzz(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzy(obj, i2);
        }
        return (i4 & i5) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:195:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e4  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final int zza(Object obj) {
        int i2;
        int iZzC;
        int iZzD;
        int iZzC2;
        int iZzd;
        int iZzC3;
        int iZzi;
        int iZzC4;
        int size;
        int iZzm;
        int iZzC5;
        int iZzC6;
        int iZzC7;
        int iZzf;
        int iZzC8;
        int iZzC9;
        int iZza;
        int iZzC10;
        int iZzD2;
        zzrt<T> zzrtVar = this;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int iA = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = zzrtVar.zzc;
            if (i4 >= iArr.length) {
                break;
            }
            int iZzo = zzrtVar.zzo(i4);
            int iZzn = zzn(iZzo);
            int i7 = iArr[i4];
            int i8 = iArr[i4 + 2];
            int i9 = i8 & i3;
            if (iZzn <= 17) {
                if (i9 != i6) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            int i10 = iZzo & i3;
            if (iZzn >= zzqg.zzJ.zza()) {
                zzqg.zzW.zza();
            }
            long j = i10;
            switch (iZzn) {
                case 0:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iA = lhc.a(i7 << 3, 8, iA);
                    }
                    break;
                case 1:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iA = lhc.a(i7 << 3, 4, iA);
                    }
                    zzrtVar = this;
                    break;
                case 2:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzC = zzpv.zzC(i7 << 3);
                        iZzD = zzpv.zzD(j2);
                        iA += iZzD + iZzC;
                    }
                    zzrtVar = this;
                    break;
                case 3:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzC = zzpv.zzC(i7 << 3);
                        iZzD = zzpv.zzD(j3);
                        iA += iZzD + iZzC;
                    }
                    zzrtVar = this;
                    break;
                case 4:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzC = zzpv.zzC(i7 << 3);
                        iZzD = zzpv.zzD(j4);
                        iA += iZzD + iZzC;
                    }
                    zzrtVar = this;
                    break;
                case 5:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iA = lhc.a(i7 << 3, 8, iA);
                    }
                    zzrtVar = this;
                    break;
                case 6:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iA = lhc.a(i7 << 3, 4, iA);
                    }
                    zzrtVar = this;
                    break;
                case 7:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iA = lhc.a(i7 << 3, 1, iA);
                    }
                    zzrtVar = this;
                    break;
                case 8:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzpm) {
                            iZzC2 = zzpv.zzC(i11);
                            iZzd = ((zzpm) object).zzd();
                            iZzC3 = zzpv.zzC(iZzd);
                            iA += iZzC3 + iZzd + iZzC2;
                        } else {
                            iZzC = zzpv.zzC(i11);
                            iZzD = zzpv.zzB((String) object);
                            iA += iZzD + iZzC;
                        }
                    }
                    zzrtVar = this;
                    break;
                case 9:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iZzi = zzsc.zzi(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i4));
                        iA += iZzi;
                    }
                    break;
                case 10:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        zzpm zzpmVar = (zzpm) unsafe.getObject(obj, j);
                        iZzC2 = zzpv.zzC(i7 << 3);
                        iZzd = zzpmVar.zzd();
                        iZzC3 = zzpv.zzC(iZzd);
                        iA += iZzC3 + iZzd + iZzC2;
                    }
                    zzrtVar = this;
                    break;
                case 11:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iA = lhc.a(unsafe.getInt(obj, j), zzpv.zzC(i7 << 3), iA);
                    }
                    zzrtVar = this;
                    break;
                case 12:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzC = zzpv.zzC(i7 << 3);
                        iZzD = zzpv.zzD(j5);
                        iA += iZzD + iZzC;
                    }
                    zzrtVar = this;
                    break;
                case 13:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iA = lhc.a(i7 << 3, 4, iA);
                    }
                    zzrtVar = this;
                    break;
                case 14:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iA = lhc.a(i7 << 3, 8, iA);
                    }
                    zzrtVar = this;
                    break;
                case 15:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        iA = lhc.a((i12 >> 31) ^ (i12 + i12), zzpv.zzC(i7 << 3), iA);
                    }
                    zzrtVar = this;
                    break;
                case 16:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzC = zzpv.zzC(i7 << 3);
                        iZzD = zzpv.zzD((j6 >> 63) ^ (j6 + j6));
                        iA += iZzD + iZzC;
                    }
                    zzrtVar = this;
                    break;
                case 17:
                    if (zzrtVar.zzz(obj, i4, i6, i5, i2)) {
                        iZzi = zzsc.zza(i7, (zzrq) unsafe.getObject(obj, j), zzrtVar.zzq(i4));
                        iA += iZzi;
                    }
                    break;
                case 18:
                    iZzi = zzsc.zze(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzi;
                    break;
                case 19:
                    iZzi = zzsc.zzc(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzi;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i13 = zzsc.zza;
                    if (list.size() == 0) {
                        iZzC4 = 0;
                    } else {
                        iZzC4 = (zzpv.zzC(i7 << 3) * list.size()) + zzsc.zzh(list);
                    }
                    iA += iZzC4;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i14 = zzsc.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzC6 = 0;
                    } else {
                        iZzm = zzsc.zzm(list2);
                        iZzC5 = zzpv.zzC(i7 << 3);
                        iZzC6 = (iZzC5 * size) + iZzm;
                    }
                    iA += iZzC6;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i15 = zzsc.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzC6 = 0;
                    } else {
                        iZzm = zzsc.zzg(list3);
                        iZzC5 = zzpv.zzC(i7 << 3);
                        iZzC6 = (iZzC5 * size) + iZzm;
                    }
                    iA += iZzC6;
                    break;
                case 23:
                    iZzi = zzsc.zze(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzi;
                    break;
                case 24:
                    iZzi = zzsc.zzc(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzi;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i16 = zzsc.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iZzC4 = 0;
                    } else {
                        iZzC4 = (zzpv.zzC(i7 << 3) + 1) * size2;
                    }
                    iA += iZzC4;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i17 = zzsc.zza;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iZzC6 = 0;
                    } else {
                        iZzC6 = zzpv.zzC(i7 << 3) * size3;
                        if (list5 instanceof zzrb) {
                            zzrb zzrbVar = (zzrb) list5;
                            for (int i18 = 0; i18 < size3; i18++) {
                                Object objZza = zzrbVar.zza();
                                if (objZza instanceof zzpm) {
                                    int iZzd2 = ((zzpm) objZza).zzd();
                                    iZzC6 = lhc.a(iZzd2, iZzd2, iZzC6);
                                } else {
                                    iZzC6 = zzpv.zzB((String) objZza) + iZzC6;
                                }
                            }
                        } else {
                            for (int i19 = 0; i19 < size3; i19++) {
                                Object obj2 = list5.get(i19);
                                if (obj2 instanceof zzpm) {
                                    int iZzd3 = ((zzpm) obj2).zzd();
                                    iZzC6 = lhc.a(iZzd3, iZzd3, iZzC6);
                                } else {
                                    iZzC6 = zzpv.zzB((String) obj2) + iZzC6;
                                }
                            }
                        }
                    }
                    iA += iZzC6;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    zzsa zzsaVarZzq = zzrtVar.zzq(i4);
                    int i20 = zzsc.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzC7 = 0;
                    } else {
                        iZzC7 = zzpv.zzC(i7 << 3) * size4;
                        for (int i21 = 0; i21 < size4; i21++) {
                            Object obj3 = list6.get(i21);
                            if (obj3 instanceof zzra) {
                                int iZza2 = ((zzra) obj3).zza();
                                iZzC7 = lhc.a(iZza2, iZza2, iZzC7);
                            } else {
                                int iZzj = ((zzpa) obj3).zzj(zzsaVarZzq);
                                iZzC7 = lhc.a(iZzj, iZzj, iZzC7);
                            }
                        }
                    }
                    iA += iZzC7;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i22 = zzsc.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzC6 = 0;
                    } else {
                        iZzC6 = zzpv.zzC(i7 << 3) * size5;
                        for (int i23 = 0; i23 < list7.size(); i23++) {
                            int iZzd4 = ((zzpm) list7.get(i23)).zzd();
                            iZzC6 = lhc.a(iZzd4, iZzd4, iZzC6);
                        }
                    }
                    iA += iZzC6;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zzsc.zza;
                    size = list8.size();
                    if (size == 0) {
                        iZzC6 = 0;
                    } else {
                        iZzm = zzsc.zzl(list8);
                        iZzC5 = zzpv.zzC(i7 << 3);
                        iZzC6 = (iZzC5 * size) + iZzm;
                    }
                    iA += iZzC6;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zzsc.zza;
                    size = list9.size();
                    if (size == 0) {
                        iZzC6 = 0;
                    } else {
                        iZzm = zzsc.zzb(list9);
                        iZzC5 = zzpv.zzC(i7 << 3);
                        iZzC6 = (iZzC5 * size) + iZzm;
                    }
                    iA += iZzC6;
                    break;
                case 31:
                    iZzi = zzsc.zzc(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzi;
                    break;
                case 32:
                    iZzi = zzsc.zze(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzi;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i26 = zzsc.zza;
                    size = list10.size();
                    if (size == 0) {
                        iZzC6 = 0;
                    } else {
                        iZzm = zzsc.zzj(list10);
                        iZzC5 = zzpv.zzC(i7 << 3);
                        iZzC6 = (iZzC5 * size) + iZzm;
                    }
                    iA += iZzC6;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i27 = zzsc.zza;
                    size = list11.size();
                    if (size == 0) {
                        iZzC6 = 0;
                    } else {
                        iZzm = zzsc.zzk(list11);
                        iZzC5 = zzpv.zzC(i7 << 3);
                        iZzC6 = (iZzC5 * size) + iZzm;
                    }
                    iA += iZzC6;
                    break;
                case 35:
                    iZzf = zzsc.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 36:
                    iZzf = zzsc.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 37:
                    iZzf = zzsc.zzh((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 38:
                    iZzf = zzsc.zzm((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 39:
                    iZzf = zzsc.zzg((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 40:
                    iZzf = zzsc.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 41:
                    iZzf = zzsc.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i28 = zzsc.zza;
                    iZzf = list12.size();
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 43:
                    iZzf = zzsc.zzl((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 44:
                    iZzf = zzsc.zzb((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 45:
                    iZzf = zzsc.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 46:
                    iZzf = zzsc.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 47:
                    iZzf = zzsc.zzj((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 48:
                    iZzf = zzsc.zzk((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzC8 = zzpv.zzC(i7 << 3);
                        iZzC9 = zzpv.zzC(iZzf);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    zzsa zzsaVarZzq2 = zzrtVar.zzq(i4);
                    int i29 = zzsc.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZza = 0;
                    } else {
                        iZza = 0;
                        for (int i30 = 0; i30 < size6; i30++) {
                            iZza += zzsc.zza(i7, (zzrq) list13.get(i30), zzsaVarZzq2);
                        }
                    }
                    iA += iZza;
                    break;
                case 50:
                    zzrk zzrkVar = (zzrk) unsafe.getObject(obj, j);
                    zzrj zzrjVar = (zzrj) zzrtVar.zzr(i4);
                    if (zzrkVar.isEmpty()) {
                        iZzC6 = 0;
                    } else {
                        iZzC6 = 0;
                        for (Map.Entry entry : zzrkVar.entrySet()) {
                            iZzC6 += zzrjVar.zza(i7, entry.getKey(), entry.getValue());
                        }
                    }
                    iA += iZzC6;
                    break;
                case 51:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iA = lhc.a(i7 << 3, 8, iA);
                    }
                    break;
                case 52:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iA = lhc.a(i7 << 3, 4, iA);
                    }
                    break;
                case 53:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        long jZzp = zzp(obj, j);
                        iZzC10 = zzpv.zzC(i7 << 3);
                        iZzD2 = zzpv.zzD(jZzp);
                        iA += iZzD2 + iZzC10;
                    }
                    break;
                case 54:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        long jZzp2 = zzp(obj, j);
                        iZzC10 = zzpv.zzC(i7 << 3);
                        iZzD2 = zzpv.zzD(jZzp2);
                        iA += iZzD2 + iZzC10;
                    }
                    break;
                case 55:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        long jZzl = zzl(obj, j);
                        iZzC10 = zzpv.zzC(i7 << 3);
                        iZzD2 = zzpv.zzD(jZzl);
                        iA += iZzD2 + iZzC10;
                    }
                    break;
                case 56:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iA = lhc.a(i7 << 3, 8, iA);
                    }
                    break;
                case 57:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iA = lhc.a(i7 << 3, 4, iA);
                    }
                    break;
                case 58:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iA = lhc.a(i7 << 3, 1, iA);
                    }
                    break;
                case 59:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        int i31 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzpm) {
                            iZzf = zzpv.zzC(i31);
                            iZzC8 = ((zzpm) object2).zzd();
                            iZzC9 = zzpv.zzC(iZzC8);
                            iA += iZzC9 + iZzC8 + iZzf;
                        } else {
                            iZzC10 = zzpv.zzC(i31);
                            iZzD2 = zzpv.zzB((String) object2);
                            iA += iZzD2 + iZzC10;
                        }
                    }
                    break;
                case 60:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iZzi = zzsc.zzi(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i4));
                        iA += iZzi;
                    }
                    break;
                case 61:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        zzpm zzpmVar2 = (zzpm) unsafe.getObject(obj, j);
                        iZzf = zzpv.zzC(i7 << 3);
                        iZzC8 = zzpmVar2.zzd();
                        iZzC9 = zzpv.zzC(iZzC8);
                        iA += iZzC9 + iZzC8 + iZzf;
                    }
                    break;
                case 62:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iA = lhc.a(zzl(obj, j), zzpv.zzC(i7 << 3), iA);
                    }
                    break;
                case 63:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        long jZzl2 = zzl(obj, j);
                        iZzC10 = zzpv.zzC(i7 << 3);
                        iZzD2 = zzpv.zzD(jZzl2);
                        iA += iZzD2 + iZzC10;
                    }
                    break;
                case 64:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iA = lhc.a(i7 << 3, 4, iA);
                    }
                    break;
                case 65:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iA = lhc.a(i7 << 3, 8, iA);
                    }
                    break;
                case 66:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        int iZzl = zzl(obj, j);
                        iA = lhc.a((iZzl >> 31) ^ (iZzl + iZzl), zzpv.zzC(i7 << 3), iA);
                    }
                    break;
                case 67:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        long jZzp3 = zzp(obj, j);
                        iZzC10 = zzpv.zzC(i7 << 3);
                        iZzD2 = zzpv.zzD((jZzp3 >> 63) ^ (jZzp3 + jZzp3));
                        iA += iZzD2 + iZzC10;
                    }
                    break;
                case 68:
                    if (zzrtVar.zzC(obj, i7, i4)) {
                        iZzi = zzsc.zza(i7, (zzrq) unsafe.getObject(obj, j), zzrtVar.zzq(i4));
                        iA += iZzi;
                    }
                    break;
            }
            i4 += 3;
            i3 = 1048575;
        }
        int iZza3 = ((zzqm) obj).zzc.zza() + iA;
        if (!zzrtVar.zzf) {
            return iZza3;
        }
        zzsi zzsiVar = ((zzqk) obj).zzb.zza;
        int iZzc = zzsiVar.zzc();
        int iZzc2 = 0;
        for (int i32 = 0; i32 < iZzc; i32++) {
            Map.Entry entryZzg = zzsiVar.zzg(i32);
            iZzc2 += zzqf.zzc((zzqe) ((zzse) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzsiVar.zzd()) {
            iZzc2 += zzqf.zzc((zzqe) entry2.getKey(), entry2.getValue());
        }
        return iZza3 + iZzc2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final int zzb(Object obj) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int iZzc;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i5 >= iArr.length) {
                break;
            }
            int iZzo = zzo(i5);
            int i7 = 1048575 & iZzo;
            int iZzn = zzn(iZzo);
            int i8 = iArr[i5];
            long j = i7;
            int iHashCode = 37;
            switch (iZzn) {
                case 0:
                    i2 = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzsw.zza(obj, j));
                    byte[] bArr = zzqs.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 1:
                    i3 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzsw.zzb(obj, j));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr2 = zzqs.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 3:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr3 = zzqs.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 4:
                    i2 = i6 * 53;
                    iZzc = zzsw.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 5:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr4 = zzqs.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 6:
                    i2 = i6 * 53;
                    iZzc = zzsw.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 7:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzqs.zza(zzsw.zzw(obj, j));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 8:
                    i3 = i6 * 53;
                    iFloatToIntBits = ((String) zzsw.zzf(obj, j)).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objZzf = zzsw.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i6 = i4 + iHashCode;
                    break;
                case 10:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iZzc = zzsw.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iZzc = zzsw.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iZzc = zzsw.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 14:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr5 = zzqs.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 15:
                    i2 = i6 * 53;
                    iZzc = zzsw.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 16:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr6 = zzqs.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objZzf2 = zzsw.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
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
                    iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 50:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzj(obj, j));
                        byte[] bArr7 = zzqs.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 52:
                    if (zzC(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzk(obj, j));
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr8 = zzqs.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 54:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr9 = zzqs.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 55:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzl(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 56:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr10 = zzqs.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 57:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzl(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 58:
                    if (zzC(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzqs.zza(zzD(obj, j));
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 59:
                    if (zzC(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = ((String) zzsw.zzf(obj, j)).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 60:
                    if (zzC(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (zzC(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzl(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 63:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzl(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 64:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzl(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 65:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr11 = zzqs.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 66:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzl(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 67:
                    if (zzC(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr12 = zzqs.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 68:
                    if (zzC(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
            }
            i5 += 3;
        }
        int iHashCode2 = ((zzqm) obj).zzc.hashCode() + (i6 * 53);
        return this.zzf ? (iHashCode2 * 53) + ((zzqk) obj).zzb.zza.hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final Object zzc() {
        return ((zzqm) this.zze).zzr();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void zzd(Object obj) {
        if (zzB(obj)) {
            if (obj instanceof zzqm) {
                zzqm zzqmVar = (zzqm) obj;
                zzqmVar.zzA(Integer.MAX_VALUE);
                zzqmVar.zza = 0;
                zzqmVar.zzy();
            }
            int[] iArr = this.zzc;
            for (int i2 = 0; i2 < iArr.length; i2 += 3) {
                int iZzo = zzo(i2);
                int i3 = 1048575 & iZzo;
                int iZzn = zzn(iZzo);
                long j = i3;
                if (iZzn != 9) {
                    if (iZzn != 60 && iZzn != 68) {
                        switch (iZzn) {
                            case 17:
                                if (zzy(obj, i2)) {
                                    zzq(i2).zzd(zzb.getObject(obj, j));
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
                                ((zzqr) zzsw.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzrk) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzC(obj, iArr[i2], i2)) {
                        zzq(i2).zzd(zzb.getObject(obj, j));
                    }
                } else if (zzy(obj, i2)) {
                    zzq(i2).zzd(zzb.getObject(obj, j));
                }
            }
            this.zzi.zza(obj);
            if (this.zzf) {
                this.zzj.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void zze(Object obj, Object obj2) {
        if (!zzB(obj)) {
            zg0.p("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i2 >= iArr.length) {
                break;
            }
            int iZzo = zzo(i2);
            int i3 = 1048575 & iZzo;
            int iZzn = zzn(iZzo);
            int i4 = iArr[i2];
            long j = i3;
            switch (iZzn) {
                case 0:
                    if (zzy(obj2, i2)) {
                        zzsw.zzo(obj, j, zzsw.zza(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 1:
                    if (zzy(obj2, i2)) {
                        zzsw.zzp(obj, j, zzsw.zzb(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 2:
                    if (zzy(obj2, i2)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 3:
                    if (zzy(obj2, i2)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 4:
                    if (zzy(obj2, i2)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 5:
                    if (zzy(obj2, i2)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 6:
                    if (zzy(obj2, i2)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 7:
                    if (zzy(obj2, i2)) {
                        zzsw.zzm(obj, j, zzsw.zzw(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 8:
                    if (zzy(obj2, i2)) {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 9:
                    zzt(obj, obj2, i2);
                    break;
                case 10:
                    if (zzy(obj2, i2)) {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 11:
                    if (zzy(obj2, i2)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 12:
                    if (zzy(obj2, i2)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 13:
                    if (zzy(obj2, i2)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 14:
                    if (zzy(obj2, i2)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 15:
                    if (zzy(obj2, i2)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 16:
                    if (zzy(obj2, i2)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i2);
                    }
                    break;
                case 17:
                    zzt(obj, obj2, i2);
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
                    zzqr zzqrVarZzd = (zzqr) zzsw.zzf(obj, j);
                    zzqr zzqrVar = (zzqr) zzsw.zzf(obj2, j);
                    int size = zzqrVarZzd.size();
                    int size2 = zzqrVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzqrVarZzd.zzc()) {
                            zzqrVarZzd = zzqrVarZzd.zzd(size2 + size);
                        }
                        zzqrVarZzd.addAll(zzqrVar);
                    }
                    if (size > 0) {
                        zzqrVar = zzqrVarZzd;
                    }
                    zzsw.zzs(obj, j, zzqrVar);
                    break;
                case 50:
                    int i5 = zzsc.zza;
                    zzrk zzrkVarZzb = (zzrk) zzsw.zzf(obj, j);
                    zzrk zzrkVar = (zzrk) zzsw.zzf(obj2, j);
                    if (!zzrkVar.isEmpty()) {
                        if (!zzrkVarZzb.zze()) {
                            zzrkVarZzb = zzrkVarZzb.zzb();
                        }
                        zzrkVarZzb.zzd(zzrkVar);
                    }
                    zzsw.zzs(obj, j, zzrkVarZzb);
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
                    if (zzC(obj2, i4, i2)) {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzw(obj, i4, i2);
                    }
                    break;
                case 60:
                    zzu(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzC(obj2, i4, i2)) {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzw(obj, i4, i2);
                    }
                    break;
                case 68:
                    zzu(obj, obj2, i2);
                    break;
            }
            i2 += 3;
        }
        zzsc.zzp(this.zzi, obj, obj2);
        if (this.zzf) {
            zzsc.zzo(this.zzj, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void zzf(Object obj, zztb zztbVar) throws IOException {
        Map.Entry entry;
        int i2;
        zzrt<T> zzrtVar = this;
        if (zzrtVar.zzf) {
            zzqf zzqfVar = ((zzqk) obj).zzb;
            if (zzqfVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzqfVar.zzf().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = zzrtVar.zzc;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < iArr.length) {
            int iZzo = zzrtVar.zzo(i5);
            int iZzn = zzn(iZzo);
            int i7 = iArr[i5];
            if (iZzn <= 17) {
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
            long j = iZzo & i3;
            switch (iZzn) {
                case 0:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzf(i7, zzsw.zza(obj, j));
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 1:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzn(i7, zzsw.zzb(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 2:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzs(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 3:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzJ(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 4:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzq(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 5:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzl(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 6:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzj(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 7:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzb(i7, zzsw.zzw(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 8:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zzE(i7, unsafe.getObject(obj, j), zztbVar);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 9:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzv(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 10:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzd(i7, (zzpm) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 11:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzH(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 12:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzh(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 13:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzx(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 14:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzz(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 15:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzB(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 16:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzD(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 17:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzp(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 18:
                    zzsc.zzr(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 19:
                    zzsc.zzv(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 20:
                    zzsc.zzx(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 21:
                    zzsc.zzD(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 22:
                    zzsc.zzw(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 23:
                    zzsc.zzu(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 24:
                    zzsc.zzt(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 25:
                    zzsc.zzq(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 26:
                    int i10 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    int i11 = zzsc.zza;
                    if (list != null && !list.isEmpty()) {
                        zztbVar.zzG(i10, list);
                    }
                    break;
                case 27:
                    int i12 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzsa zzsaVarZzq = zzrtVar.zzq(i5);
                    int i13 = zzsc.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((zzpw) zztbVar).zzv(i12, list2.get(i14), zzsaVarZzq);
                        }
                    }
                    break;
                case 28:
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzsc.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zztbVar.zze(i15, list3);
                    }
                    break;
                case 29:
                    zzsc.zzC(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 30:
                    zzsc.zzs(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 31:
                    zzsc.zzy(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 32:
                    zzsc.zzz(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 33:
                    zzsc.zzA(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 34:
                    zzsc.zzB(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 35:
                    zzsc.zzr(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 36:
                    zzsc.zzv(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 37:
                    zzsc.zzx(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 38:
                    zzsc.zzD(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 39:
                    zzsc.zzw(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 40:
                    zzsc.zzu(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 41:
                    zzsc.zzt(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 42:
                    zzsc.zzq(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 43:
                    zzsc.zzC(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 44:
                    zzsc.zzs(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 45:
                    zzsc.zzy(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 46:
                    zzsc.zzz(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 47:
                    zzsc.zzA(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 48:
                    zzsc.zzB(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 49:
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzsa zzsaVarZzq2 = zzrtVar.zzq(i5);
                    int i18 = zzsc.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i19 = 0; i19 < list4.size(); i19++) {
                            ((zzpw) zztbVar).zzp(i17, list4.get(i19), zzsaVarZzq2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zztbVar.zzu(i7, ((zzrj) zzrtVar.zzr(i5)).zzc(), (zzrk) object);
                    }
                    break;
                case 51:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzf(i7, zzj(obj, j));
                    }
                    break;
                case 52:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzn(i7, zzk(obj, j));
                    }
                    break;
                case 53:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzs(i7, zzp(obj, j));
                    }
                    break;
                case 54:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzJ(i7, zzp(obj, j));
                    }
                    break;
                case 55:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzq(i7, zzl(obj, j));
                    }
                    break;
                case 56:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzl(i7, zzp(obj, j));
                    }
                    break;
                case 57:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzj(i7, zzl(obj, j));
                    }
                    break;
                case 58:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzb(i7, zzD(obj, j));
                    }
                    break;
                case 59:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zzE(i7, unsafe.getObject(obj, j), zztbVar);
                    }
                    break;
                case 60:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzv(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i5));
                    }
                    break;
                case 61:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzd(i7, (zzpm) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzH(i7, zzl(obj, j));
                    }
                    break;
                case 63:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzh(i7, zzl(obj, j));
                    }
                    break;
                case 64:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzx(i7, zzl(obj, j));
                    }
                    break;
                case 65:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzz(i7, zzp(obj, j));
                    }
                    break;
                case 66:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzB(i7, zzl(obj, j));
                    }
                    break;
                case 67:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzD(i7, zzp(obj, j));
                    }
                    break;
                case 68:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzp(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i5));
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
            zzrtVar = this;
        }
        if (entry != null) {
            throw null;
        }
        zzsq zzsqVar = ((zzqm) obj).zzc;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final boolean zzg(Object obj, Object obj2) {
        boolean zZzE;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzo = zzo(i2);
            long j = iZzo & 1048575;
            switch (zzn(iZzo)) {
                case 0:
                    if (!zzx(obj, obj2, i2) || Double.doubleToLongBits(zzsw.zza(obj, j)) != Double.doubleToLongBits(zzsw.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzx(obj, obj2, i2) || Float.floatToIntBits(zzsw.zzb(obj, j)) != Float.floatToIntBits(zzsw.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzx(obj, obj2, i2) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzx(obj, obj2, i2) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzx(obj, obj2, i2) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzx(obj, obj2, i2) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzx(obj, obj2, i2) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzx(obj, obj2, i2) || zzsw.zzw(obj, j) != zzsw.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzx(obj, obj2, i2) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzx(obj, obj2, i2) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzx(obj, obj2, i2) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzx(obj, obj2, i2) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzx(obj, obj2, i2) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzx(obj, obj2, i2) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzx(obj, obj2, i2) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzx(obj, obj2, i2) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzx(obj, obj2, i2) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzx(obj, obj2, i2) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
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
                    zZzE = zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j));
                    break;
                case 50:
                    zZzE = zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j));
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
                    long jZzm = zzm(i2) & 1048575;
                    if (zzsw.zzc(obj, jZzm) != zzsw.zzc(obj2, jZzm) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzE) {
                return false;
            }
        }
        if (!((zzqm) obj).zzc.equals(((zzqm) obj2).zzc)) {
            return false;
        }
        if (this.zzf) {
            return ((zzqk) obj).zzb.equals(((zzqk) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[LOOP:2: B:53:0x00d5->B:58:0x00e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fc A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final boolean zzh(Object obj) {
        int i2;
        int i3;
        List list;
        zzsa zzsaVarZzq;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.zzh) {
            int[] iArr = this.zzg;
            int[] iArr2 = this.zzc;
            int i8 = iArr[i6];
            int i9 = iArr2[i8];
            int iZzo = zzo(i8);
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
            if ((268435456 & iZzo) != 0 && !zzz(obj, i8, i2, i3, i12)) {
                return false;
            }
            int iZzn = zzn(iZzo);
            if (iZzn == 9 || iZzn == 17) {
                if (zzz(obj, i8, i2, i3, i12) && !zzA(obj, iZzo, zzq(i8))) {
                    return false;
                }
            } else if (iZzn == 27) {
                list = (List) zzsw.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzsaVarZzq = zzq(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zzsaVarZzq.zzh(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iZzn == 60 || iZzn == 68) {
                if (zzC(obj, i9, i8) && !zzA(obj, iZzo, zzq(i8))) {
                    return false;
                }
            } else if (iZzn == 49) {
                list = (List) zzsw.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    zzsaVarZzq = zzq(i8);
                    while (i4 < list.size()) {
                        if (!zzsaVarZzq.zzh(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzn != 50) {
                continue;
            } else {
                zzrk zzrkVar = (zzrk) zzsw.zzf(obj, iZzo & 1048575);
                if (!zzrkVar.isEmpty() && ((zzrj) zzr(i8)).zzc().zzb.zzb() == zzta.MESSAGE) {
                    zzsa zzsaVarZzb = null;
                    for (Object obj2 : zzrkVar.values()) {
                        if (zzsaVarZzb == null) {
                            zzsaVarZzb = zzrx.zza().zzb(obj2.getClass());
                        }
                        if (!zzsaVarZzb.zzh(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i6++;
            i7 = i2;
            i5 = i3;
        }
        return !this.zzf || ((zzqk) obj).zzb.zzj();
    }
}

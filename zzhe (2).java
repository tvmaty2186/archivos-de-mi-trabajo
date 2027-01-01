package com.google.android.gms.internal.play_billing;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.dv9;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.k5c;
import defpackage.my5;
import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhe<T> implements zzhl<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzii.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhb zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzib zzl;
    private final zzfi zzm;

    private zzhe(int[] iArr, Object[] objArr, int i2, int i3, zzhb zzhbVar, boolean z, int[] iArr2, int i4, int i5, zzhg zzhgVar, zzgk zzgkVar, zzib zzibVar, zzfi zzfiVar, zzgw zzgwVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        boolean z2 = false;
        if (zzfiVar != null && (zzhbVar instanceof zzfr)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i4;
        this.zzk = i5;
        this.zzl = zzibVar;
        this.zzm = zzfiVar;
        this.zzg = zzhbVar;
    }

    private static void zzA(Object obj) {
        if (zzL(obj)) {
            return;
        }
        zg0.p("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private final void zzB(Object obj, Object obj2, int i2) {
        if (zzI(obj2, i2)) {
            int iZzs = zzs(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                j2b.h(jl5.f(this.zzc[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzhl zzhlVarZzv = zzv(i2);
            if (!zzI(obj, i2)) {
                if (zzL(object)) {
                    Object objZze = zzhlVarZzv.zze();
                    zzhlVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzhlVarZzv.zze();
                zzhlVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzhlVarZzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i2) {
        int[] iArr = this.zzc;
        int i3 = iArr[i2];
        if (zzM(obj2, i3, i2)) {
            int iZzs = zzs(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                j2b.h(jl5.f(iArr[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzhl zzhlVarZzv = zzv(i2);
            if (!zzM(obj, i3, i2)) {
                if (zzL(object)) {
                    Object objZze = zzhlVarZzv.zze();
                    zzhlVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzE(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzhlVarZzv.zze();
                zzhlVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzhlVarZzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i2) {
        int iZzp = zzp(i2);
        long j = 1048575 & iZzp;
        if (j == 1048575) {
            return;
        }
        zzii.zzq(obj, j, (1 << (iZzp >>> 20)) | zzii.zzc(obj, j));
    }

    private final void zzE(Object obj, int i2, int i3) {
        zzii.zzq(obj, zzp(i3) & 1048575, i2);
    }

    private final void zzF(Object obj, int i2, Object obj2) {
        zzb.putObject(obj, zzs(i2) & 1048575, obj2);
        zzD(obj, i2);
    }

    private final void zzG(Object obj, int i2, int i3, Object obj2) {
        zzb.putObject(obj, zzs(i3) & 1048575, obj2);
        zzE(obj, i2, i3);
    }

    private final boolean zzH(Object obj, Object obj2, int i2) {
        return zzI(obj, i2) == zzI(obj2, i2);
    }

    private final boolean zzI(Object obj, int i2) {
        int iZzp = zzp(i2);
        long j = iZzp & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzp >>> 20)) & zzii.zzc(obj, j)) != 0;
        }
        int iZzs = zzs(i2);
        long j2 = iZzs & 1048575;
        switch (zzr(iZzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzii.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzii.zzb(obj, j2)) != 0;
            case 2:
                return zzii.zzd(obj, j2) != 0;
            case 3:
                return zzii.zzd(obj, j2) != 0;
            case 4:
                return zzii.zzc(obj, j2) != 0;
            case 5:
                return zzii.zzd(obj, j2) != 0;
            case 6:
                return zzii.zzc(obj, j2) != 0;
            case 7:
                return zzii.zzw(obj, j2);
            case 8:
                Object objZzf = zzii.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzev) {
                    return !zzev.zza.equals(objZzf);
                }
                gx8.c();
                return false;
            case 9:
                return zzii.zzf(obj, j2) != null;
            case 10:
                return !zzev.zza.equals(zzii.zzf(obj, j2));
            case 11:
                return zzii.zzc(obj, j2) != 0;
            case 12:
                return zzii.zzc(obj, j2) != 0;
            case 13:
                return zzii.zzc(obj, j2) != 0;
            case 14:
                return zzii.zzd(obj, j2) != 0;
            case 15:
                return zzii.zzc(obj, j2) != 0;
            case 16:
                return zzii.zzd(obj, j2) != 0;
            case 17:
                return zzii.zzf(obj, j2) != null;
            default:
                gx8.c();
                return false;
        }
    }

    private final boolean zzJ(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzI(obj, i2);
        }
        return (i4 & i5) != 0;
    }

    private static boolean zzK(Object obj, int i2, zzhl zzhlVar) {
        return zzhlVar.zzk(zzii.zzf(obj, i2 & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzfu) {
            return ((zzfu) obj).zzF();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i2, int i3) {
        return zzii.zzc(obj, (long) (zzp(i3) & 1048575)) == i2;
    }

    private static boolean zzN(Object obj, long j) {
        return ((Boolean) zzii.zzf(obj, j)).booleanValue();
    }

    private static final int zzO(byte[] bArr, int i2, int i3, zzir zzirVar, Class cls, zzej zzejVar) throws IOException {
        zzir zzirVar2 = zzir.zza;
        switch (zzirVar.ordinal()) {
            case 0:
                int i4 = i2 + 8;
                zzejVar.zzc = Double.valueOf(Double.longBitsToDouble(zzek.zzp(bArr, i2)));
                return i4;
            case 1:
                int i5 = i2 + 4;
                zzejVar.zzc = Float.valueOf(Float.intBitsToFloat(zzek.zzb(bArr, i2)));
                return i5;
            case 2:
            case 3:
                int iZzl = zzek.zzl(bArr, i2, zzejVar);
                zzejVar.zzc = Long.valueOf(zzejVar.zzb);
                return iZzl;
            case 4:
            case 12:
            case 13:
                int iZzi = zzek.zzi(bArr, i2, zzejVar);
                zzejVar.zzc = Integer.valueOf(zzejVar.zza);
                return iZzi;
            case 5:
            case 15:
                int i6 = i2 + 8;
                zzejVar.zzc = Long.valueOf(zzek.zzp(bArr, i2));
                return i6;
            case 6:
            case 14:
                int i7 = i2 + 4;
                zzejVar.zzc = Integer.valueOf(zzek.zzb(bArr, i2));
                return i7;
            case 7:
                int iZzl2 = zzek.zzl(bArr, i2, zzejVar);
                zzejVar.zzc = Boolean.valueOf(zzejVar.zzb != 0);
                return iZzl2;
            case 8:
                return zzek.zzg(bArr, i2, zzejVar);
            case 9:
            default:
                my5.h("unsupported field type.");
                return 0;
            case 10:
                return zzek.zzd(zzhi.zza().zzb(cls), bArr, i2, i3, zzejVar);
            case 11:
                return zzek.zza(bArr, i2, zzejVar);
            case 16:
                int iZzi2 = zzek.zzi(bArr, i2, zzejVar);
                zzejVar.zzc = Integer.valueOf(zzey.zzb(zzejVar.zza));
                return iZzi2;
            case 17:
                int iZzl3 = zzek.zzl(bArr, i2, zzejVar);
                zzejVar.zzc = Long.valueOf(zzey.zzc(zzejVar.zzb));
                return iZzl3;
        }
    }

    private static final void zzP(int i2, Object obj, zzit zzitVar) throws IOException {
        if (obj instanceof String) {
            zzitVar.zzH(i2, (String) obj);
        } else {
            zzitVar.zzd(i2, (zzev) obj);
        }
    }

    public static zzic zzd(Object obj) {
        zzfu zzfuVar = (zzfu) obj;
        zzic zzicVar = zzfuVar.zzc;
        if (zzicVar != zzic.zzc()) {
            return zzicVar;
        }
        zzic zzicVarZzf = zzic.zzf();
        zzfuVar.zzc = zzicVarZzf;
        return zzicVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e2  */
    public static zzhe zzl(Class cls, zzgy zzgyVar, zzhg zzhgVar, zzgk zzgkVar, zzib zzibVar, zzfi zzfiVar, zzgw zzgwVar) {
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
        zzhk zzhkVar;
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
        Field fieldZzz;
        char cCharAt9;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Field fieldZzz2;
        Field fieldZzz3;
        int i31;
        char cCharAt10;
        int i32;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        if (!(zzgyVar instanceof zzhk)) {
            throw null;
        }
        zzhk zzhkVar2 = (zzhk) zzgyVar;
        String strZzd = zzhkVar2.zzd();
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
        Object[] objArrZze = zzhkVar2.zze();
        Class<?> cls2 = zzhkVar2.zza().getClass();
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
                    zzhkVar = zzhkVar2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i33;
                    zzhkVar2 = zzhkVar;
                }
                iCharAt11 = i77 | (cCharAt11 << i79);
                i18 = i33;
            } else {
                zzhkVar = zzhkVar2;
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
                } else if (zzhkVar.zzc() == 1 || i82 != 0) {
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
                    fieldZzz2 = (Field) obj;
                } else {
                    fieldZzz2 = zzz(cls2, (String) obj);
                    objArrZze[i90] = fieldZzz2;
                }
                Object[] objArr3 = objArr2;
                int i92 = i7;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzz2);
                int i93 = i90 + 1;
                Object obj2 = objArrZze[i93];
                if (obj2 instanceof Field) {
                    fieldZzz3 = (Field) obj2;
                } else {
                    fieldZzz3 = zzz(cls2, (String) obj2);
                    objArrZze[i93] = fieldZzz3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzz3);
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
                Field fieldZzz4 = zzz(cls2, (String) objArrZze[i7]);
                i19 = iCharAt10;
                if (i80 == 9 || i80 == 17) {
                    i8 = i8;
                    objArr[k5c.x(i70, 3, 1)] = fieldZzz4.getType();
                } else {
                    if (i80 != 27) {
                        if (i80 == 49) {
                            i28 = i7 + 2;
                            i26 = 3;
                            i27 = 1;
                        } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                            i8 = i8;
                            if (zzhkVar.zzc() == 1 || i82 != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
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
                                fieldZzz = (Field) obj3;
                            } else {
                                fieldZzz = zzz(cls2, (String) obj3);
                                objArrZze[i101] = fieldZzz;
                            }
                            i21 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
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
            zzhkVar2 = zzhkVar;
            i8 = i8;
            objArr2 = objArr;
        }
        return new zzhe(iArr3, objArr2, i3, i5, zzhkVar2.zza(), false, iArr, i6, i66, zzhgVar, zzgkVar, zzibVar, zzfiVar, zzgwVar);
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zzii.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zzii.zzf(obj, j)).floatValue();
    }

    private static int zzo(Object obj, long j) {
        return ((Integer) zzii.zzf(obj, j)).intValue();
    }

    private final int zzp(int i2) {
        return this.zzc[i2 + 2];
    }

    private final int zzq(int i2, int i3) {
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

    private static int zzr(int i2) {
        return (i2 >>> 20) & 255;
    }

    private final int zzs(int i2) {
        return this.zzc[i2 + 1];
    }

    private static long zzt(Object obj, long j) {
        return ((Long) zzii.zzf(obj, j)).longValue();
    }

    private final zzfx zzu(int i2) {
        int i3 = i2 / 3;
        return (zzfx) this.zzd[i3 + i3 + 1];
    }

    private final zzhl zzv(int i2) {
        Object[] objArr = this.zzd;
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzhl zzhlVar = (zzhl) objArr[i4];
        if (zzhlVar != null) {
            return zzhlVar;
        }
        zzhl zzhlVarZzb = zzhi.zza().zzb((Class) objArr[i4 + 1]);
        objArr[i4] = zzhlVarZzb;
        return zzhlVarZzb;
    }

    private final Object zzw(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    private final Object zzx(Object obj, int i2) {
        zzhl zzhlVarZzv = zzv(i2);
        int iZzs = zzs(i2) & 1048575;
        if (!zzI(obj, i2)) {
            return zzhlVarZzv.zze();
        }
        Object object = zzb.getObject(obj, iZzs);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzhlVarZzv.zze();
        if (object != null) {
            zzhlVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzy(Object obj, int i2, int i3) {
        zzhl zzhlVarZzv = zzv(i3);
        if (!zzM(obj, i2, i3)) {
            return zzhlVarZzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i3) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzhlVarZzv.zze();
        if (object != null) {
            zzhlVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzz(Class cls, String str) {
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

    /* JADX WARN: Code duplicated, block: B:194:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final int zza(Object obj) {
        int i2;
        int iZzy;
        int iZzz;
        int iZzi;
        int iZzy2;
        int size;
        int iZzm;
        int iZzy3;
        int iZzy4;
        int iZzy5;
        int iZza;
        int iZzy6;
        int iZzz2;
        zzhe<T> zzheVar = this;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int iC = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = zzheVar.zzc;
            if (i4 >= iArr.length) {
                break;
            }
            int iZzs = zzheVar.zzs(i4);
            int iZzr = zzr(iZzs);
            int i7 = iArr[i4];
            int i8 = iArr[i4 + 2];
            int i9 = i8 & i3;
            if (iZzr <= 17) {
                if (i9 != i6) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            int i10 = iZzs & i3;
            if (iZzr >= zzfn.zzJ.zza()) {
                zzfn.zzW.zza();
            }
            long j = i10;
            switch (iZzr) {
                case 0:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iC = k5c.C(i7 << 3, 8, iC);
                    }
                    break;
                case 1:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iC = k5c.C(i7 << 3, 4, iC);
                    }
                    zzheVar = this;
                    break;
                case 2:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzy = zzfc.zzy(i7 << 3);
                        iZzz = zzfc.zzz(j2);
                        iC += iZzz + iZzy;
                    }
                    zzheVar = this;
                    break;
                case 3:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzy = zzfc.zzy(i7 << 3);
                        iZzz = zzfc.zzz(j3);
                        iC += iZzz + iZzy;
                    }
                    zzheVar = this;
                    break;
                case 4:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzy = zzfc.zzy(i7 << 3);
                        iZzz = zzfc.zzz(j4);
                        iC += iZzz + iZzy;
                    }
                    zzheVar = this;
                    break;
                case 5:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iC = k5c.C(i7 << 3, 8, iC);
                    }
                    zzheVar = this;
                    break;
                case 6:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iC = k5c.C(i7 << 3, 4, iC);
                    }
                    zzheVar = this;
                    break;
                case 7:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iC = k5c.C(i7 << 3, 1, iC);
                    }
                    zzheVar = this;
                    break;
                case 8:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzev) {
                            int iZzy7 = zzfc.zzy(i11);
                            int iZze = ((zzev) object).zze();
                            iC = k5c.D(iZze, iZze, iZzy7, iC);
                        } else {
                            int iZzy8 = zzfc.zzy(i11);
                            int iZzb = zzin.zzb((String) object);
                            iC = k5c.D(iZzb, iZzb, iZzy8, iC);
                        }
                    }
                    zzheVar = this;
                    break;
                case 9:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iZzi = zzhn.zzi(i7, unsafe.getObject(obj, j), zzheVar.zzv(i4));
                        iC += iZzi;
                    }
                    break;
                case 10:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        zzev zzevVar = (zzev) unsafe.getObject(obj, j);
                        int iZzy9 = zzfc.zzy(i7 << 3);
                        int iZze2 = zzevVar.zze();
                        iC = k5c.D(iZze2, iZze2, iZzy9, iC);
                    }
                    zzheVar = this;
                    break;
                case 11:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iC = k5c.C(unsafe.getInt(obj, j), zzfc.zzy(i7 << 3), iC);
                    }
                    zzheVar = this;
                    break;
                case 12:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzy = zzfc.zzy(i7 << 3);
                        iZzz = zzfc.zzz(j5);
                        iC += iZzz + iZzy;
                    }
                    zzheVar = this;
                    break;
                case 13:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iC = k5c.C(i7 << 3, 4, iC);
                    }
                    zzheVar = this;
                    break;
                case 14:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iC = k5c.C(i7 << 3, 8, iC);
                    }
                    zzheVar = this;
                    break;
                case 15:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        iC = k5c.C((i12 >> 31) ^ (i12 + i12), zzfc.zzy(i7 << 3), iC);
                    }
                    zzheVar = this;
                    break;
                case 16:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzy = zzfc.zzy(i7 << 3);
                        iZzz = zzfc.zzz((j6 >> 63) ^ (j6 + j6));
                        iC += iZzz + iZzy;
                    }
                    zzheVar = this;
                    break;
                case 17:
                    if (zzheVar.zzJ(obj, i4, i6, i5, i2)) {
                        iZzi = zzhn.zza(i7, (zzhb) unsafe.getObject(obj, j), zzheVar.zzv(i4));
                        iC += iZzi;
                    }
                    break;
                case 18:
                    iZzi = zzhn.zze(i7, (List) unsafe.getObject(obj, j), false);
                    iC += iZzi;
                    break;
                case 19:
                    iZzi = zzhn.zzc(i7, (List) unsafe.getObject(obj, j), false);
                    iC += iZzi;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i13 = zzhn.zza;
                    if (list.size() == 0) {
                        iZzy2 = 0;
                    } else {
                        iZzy2 = (zzfc.zzy(i7 << 3) * list.size()) + zzhn.zzh(list);
                    }
                    iC += iZzy2;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i14 = zzhn.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzy4 = 0;
                    } else {
                        iZzm = zzhn.zzm(list2);
                        iZzy3 = zzfc.zzy(i7 << 3);
                        iZzy4 = (iZzy3 * size) + iZzm;
                    }
                    iC += iZzy4;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i15 = zzhn.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzy4 = 0;
                    } else {
                        iZzm = zzhn.zzg(list3);
                        iZzy3 = zzfc.zzy(i7 << 3);
                        iZzy4 = (iZzy3 * size) + iZzm;
                    }
                    iC += iZzy4;
                    break;
                case 23:
                    iZzi = zzhn.zze(i7, (List) unsafe.getObject(obj, j), false);
                    iC += iZzi;
                    break;
                case 24:
                    iZzi = zzhn.zzc(i7, (List) unsafe.getObject(obj, j), false);
                    iC += iZzi;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i16 = zzhn.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iZzy2 = 0;
                    } else {
                        iZzy2 = (zzfc.zzy(i7 << 3) + 1) * size2;
                    }
                    iC += iZzy2;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i17 = zzhn.zza;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iZzy4 = 0;
                    } else {
                        iZzy4 = zzfc.zzy(i7 << 3) * size3;
                        if (list5 instanceof zzgj) {
                            zzgj zzgjVar = (zzgj) list5;
                            for (int i18 = 0; i18 < size3; i18++) {
                                Object objZza = zzgjVar.zza();
                                if (objZza instanceof zzev) {
                                    int iZze3 = ((zzev) objZza).zze();
                                    iZzy4 = k5c.C(iZze3, iZze3, iZzy4);
                                } else {
                                    int iZzb2 = zzin.zzb((String) objZza);
                                    iZzy4 = k5c.C(iZzb2, iZzb2, iZzy4);
                                }
                            }
                        } else {
                            for (int i19 = 0; i19 < size3; i19++) {
                                Object obj2 = list5.get(i19);
                                if (obj2 instanceof zzev) {
                                    int iZze4 = ((zzev) obj2).zze();
                                    iZzy4 = k5c.C(iZze4, iZze4, iZzy4);
                                } else {
                                    int iZzb3 = zzin.zzb((String) obj2);
                                    iZzy4 = k5c.C(iZzb3, iZzb3, iZzy4);
                                }
                            }
                        }
                    }
                    iC += iZzy4;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    zzhl zzhlVarZzv = zzheVar.zzv(i4);
                    int i20 = zzhn.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzy5 = 0;
                    } else {
                        iZzy5 = zzfc.zzy(i7 << 3) * size4;
                        for (int i21 = 0; i21 < size4; i21++) {
                            Object obj3 = list6.get(i21);
                            if (obj3 instanceof zzgi) {
                                int iZza2 = ((zzgi) obj3).zza();
                                iZzy5 = k5c.C(iZza2, iZza2, iZzy5);
                            } else {
                                int iZzi2 = ((zzeg) obj3).zzi(zzhlVarZzv);
                                iZzy5 = k5c.C(iZzi2, iZzi2, iZzy5);
                            }
                        }
                    }
                    iC += iZzy5;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i22 = zzhn.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzy4 = 0;
                    } else {
                        iZzy4 = zzfc.zzy(i7 << 3) * size5;
                        for (int i23 = 0; i23 < list7.size(); i23++) {
                            int iZze5 = ((zzev) list7.get(i23)).zze();
                            iZzy4 = k5c.C(iZze5, iZze5, iZzy4);
                        }
                    }
                    iC += iZzy4;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zzhn.zza;
                    size = list8.size();
                    if (size == 0) {
                        iZzy4 = 0;
                    } else {
                        iZzm = zzhn.zzl(list8);
                        iZzy3 = zzfc.zzy(i7 << 3);
                        iZzy4 = (iZzy3 * size) + iZzm;
                    }
                    iC += iZzy4;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zzhn.zza;
                    size = list9.size();
                    if (size == 0) {
                        iZzy4 = 0;
                    } else {
                        iZzm = zzhn.zzb(list9);
                        iZzy3 = zzfc.zzy(i7 << 3);
                        iZzy4 = (iZzy3 * size) + iZzm;
                    }
                    iC += iZzy4;
                    break;
                case 31:
                    iZzi = zzhn.zzc(i7, (List) unsafe.getObject(obj, j), false);
                    iC += iZzi;
                    break;
                case 32:
                    iZzi = zzhn.zze(i7, (List) unsafe.getObject(obj, j), false);
                    iC += iZzi;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i26 = zzhn.zza;
                    size = list10.size();
                    if (size == 0) {
                        iZzy4 = 0;
                    } else {
                        iZzm = zzhn.zzj(list10);
                        iZzy3 = zzfc.zzy(i7 << 3);
                        iZzy4 = (iZzy3 * size) + iZzm;
                    }
                    iC += iZzy4;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i27 = zzhn.zza;
                    size = list11.size();
                    if (size == 0) {
                        iZzy4 = 0;
                    } else {
                        iZzm = zzhn.zzk(list11);
                        iZzy3 = zzfc.zzy(i7 << 3);
                        iZzy4 = (iZzy3 * size) + iZzm;
                    }
                    iC += iZzy4;
                    break;
                case 35:
                    int iZzf = zzhn.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iC = k5c.D(iZzf, zzfc.zzy(i7 << 3), iZzf, iC);
                    }
                    break;
                case 36:
                    int iZzd = zzhn.zzd((List) unsafe.getObject(obj, j));
                    if (iZzd > 0) {
                        iC = k5c.D(iZzd, zzfc.zzy(i7 << 3), iZzd, iC);
                    }
                    break;
                case 37:
                    int iZzh = zzhn.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iC = k5c.D(iZzh, zzfc.zzy(i7 << 3), iZzh, iC);
                    }
                    break;
                case 38:
                    int iZzm2 = zzhn.zzm((List) unsafe.getObject(obj, j));
                    if (iZzm2 > 0) {
                        iC = k5c.D(iZzm2, zzfc.zzy(i7 << 3), iZzm2, iC);
                    }
                    break;
                case 39:
                    int iZzg = zzhn.zzg((List) unsafe.getObject(obj, j));
                    if (iZzg > 0) {
                        iC = k5c.D(iZzg, zzfc.zzy(i7 << 3), iZzg, iC);
                    }
                    break;
                case 40:
                    int iZzf2 = zzhn.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf2 > 0) {
                        iC = k5c.D(iZzf2, zzfc.zzy(i7 << 3), iZzf2, iC);
                    }
                    break;
                case 41:
                    int iZzd2 = zzhn.zzd((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iC = k5c.D(iZzd2, zzfc.zzy(i7 << 3), iZzd2, iC);
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i28 = zzhn.zza;
                    int size6 = list12.size();
                    if (size6 > 0) {
                        iC = k5c.D(size6, zzfc.zzy(i7 << 3), size6, iC);
                    }
                    break;
                case 43:
                    int iZzl = zzhn.zzl((List) unsafe.getObject(obj, j));
                    if (iZzl > 0) {
                        iC = k5c.D(iZzl, zzfc.zzy(i7 << 3), iZzl, iC);
                    }
                    break;
                case 44:
                    int iZzb4 = zzhn.zzb((List) unsafe.getObject(obj, j));
                    if (iZzb4 > 0) {
                        iC = k5c.D(iZzb4, zzfc.zzy(i7 << 3), iZzb4, iC);
                    }
                    break;
                case 45:
                    int iZzd3 = zzhn.zzd((List) unsafe.getObject(obj, j));
                    if (iZzd3 > 0) {
                        iC = k5c.D(iZzd3, zzfc.zzy(i7 << 3), iZzd3, iC);
                    }
                    break;
                case 46:
                    int iZzf3 = zzhn.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf3 > 0) {
                        iC = k5c.D(iZzf3, zzfc.zzy(i7 << 3), iZzf3, iC);
                    }
                    break;
                case 47:
                    int iZzj = zzhn.zzj((List) unsafe.getObject(obj, j));
                    if (iZzj > 0) {
                        iC = k5c.D(iZzj, zzfc.zzy(i7 << 3), iZzj, iC);
                    }
                    break;
                case 48:
                    int iZzk = zzhn.zzk((List) unsafe.getObject(obj, j));
                    if (iZzk > 0) {
                        iC = k5c.D(iZzk, zzfc.zzy(i7 << 3), iZzk, iC);
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    zzhl zzhlVarZzv2 = zzheVar.zzv(i4);
                    int i29 = zzhn.zza;
                    int size7 = list13.size();
                    if (size7 == 0) {
                        iZza = 0;
                    } else {
                        iZza = 0;
                        for (int i30 = 0; i30 < size7; i30++) {
                            iZza += zzhn.zza(i7, (zzhb) list13.get(i30), zzhlVarZzv2);
                        }
                    }
                    iC += iZza;
                    break;
                case 50:
                    zzgv zzgvVar = (zzgv) unsafe.getObject(obj, j);
                    zzgu zzguVar = (zzgu) zzheVar.zzw(i4);
                    if (zzgvVar.isEmpty()) {
                        iZzy4 = 0;
                    } else {
                        iZzy4 = 0;
                        for (Map.Entry entry : zzgvVar.entrySet()) {
                            iZzy4 += zzguVar.zza(i7, entry.getKey(), entry.getValue());
                        }
                    }
                    iC += iZzy4;
                    break;
                case 51:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iC = k5c.C(i7 << 3, 8, iC);
                    }
                    break;
                case 52:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iC = k5c.C(i7 << 3, 4, iC);
                    }
                    break;
                case 53:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        long jZzt = zzt(obj, j);
                        iZzy6 = zzfc.zzy(i7 << 3);
                        iZzz2 = zzfc.zzz(jZzt);
                        iC += iZzz2 + iZzy6;
                    }
                    break;
                case 54:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        long jZzt2 = zzt(obj, j);
                        iZzy6 = zzfc.zzy(i7 << 3);
                        iZzz2 = zzfc.zzz(jZzt2);
                        iC += iZzz2 + iZzy6;
                    }
                    break;
                case 55:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        long jZzo = zzo(obj, j);
                        iZzy6 = zzfc.zzy(i7 << 3);
                        iZzz2 = zzfc.zzz(jZzo);
                        iC += iZzz2 + iZzy6;
                    }
                    break;
                case 56:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iC = k5c.C(i7 << 3, 8, iC);
                    }
                    break;
                case 57:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iC = k5c.C(i7 << 3, 4, iC);
                    }
                    break;
                case 58:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iC = k5c.C(i7 << 3, 1, iC);
                    }
                    break;
                case 59:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        int i31 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzev) {
                            int iZzy10 = zzfc.zzy(i31);
                            int iZze6 = ((zzev) object2).zze();
                            iC = k5c.D(iZze6, iZze6, iZzy10, iC);
                        } else {
                            int iZzy11 = zzfc.zzy(i31);
                            int iZzb5 = zzin.zzb((String) object2);
                            iC = k5c.D(iZzb5, iZzb5, iZzy11, iC);
                        }
                    }
                    break;
                case 60:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iZzi = zzhn.zzi(i7, unsafe.getObject(obj, j), zzheVar.zzv(i4));
                        iC += iZzi;
                    }
                    break;
                case 61:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        zzev zzevVar2 = (zzev) unsafe.getObject(obj, j);
                        int iZzy12 = zzfc.zzy(i7 << 3);
                        int iZze7 = zzevVar2.zze();
                        iC = k5c.D(iZze7, iZze7, iZzy12, iC);
                    }
                    break;
                case 62:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iC = k5c.C(zzo(obj, j), zzfc.zzy(i7 << 3), iC);
                    }
                    break;
                case 63:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        long jZzo2 = zzo(obj, j);
                        iZzy6 = zzfc.zzy(i7 << 3);
                        iZzz2 = zzfc.zzz(jZzo2);
                        iC += iZzz2 + iZzy6;
                    }
                    break;
                case 64:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iC = k5c.C(i7 << 3, 4, iC);
                    }
                    break;
                case 65:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iC = k5c.C(i7 << 3, 8, iC);
                    }
                    break;
                case 66:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        int iZzo = zzo(obj, j);
                        iC = k5c.C((iZzo >> 31) ^ (iZzo + iZzo), zzfc.zzy(i7 << 3), iC);
                    }
                    break;
                case 67:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        long jZzt3 = zzt(obj, j);
                        iZzy6 = zzfc.zzy(i7 << 3);
                        iZzz2 = zzfc.zzz((jZzt3 >> 63) ^ (jZzt3 + jZzt3));
                        iC += iZzz2 + iZzy6;
                    }
                    break;
                case 68:
                    if (zzheVar.zzM(obj, i7, i4)) {
                        iZzi = zzhn.zza(i7, (zzhb) unsafe.getObject(obj, j), zzheVar.zzv(i4));
                        iC += iZzi;
                    }
                    break;
            }
            i4 += 3;
            i3 = 1048575;
        }
        int iZza3 = ((zzfu) obj).zzc.zza() + iC;
        if (!zzheVar.zzh) {
            return iZza3;
        }
        zzht zzhtVar = ((zzfr) obj).zzb.zza;
        int iZzc = zzhtVar.zzc();
        int iZzc2 = 0;
        for (int i32 = 0; i32 < iZzc; i32++) {
            Map.Entry entryZzg = zzhtVar.zzg(i32);
            iZzc2 += zzfm.zzc((zzfl) ((zzhp) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzhtVar.zzd()) {
            iZzc2 += zzfm.zzc((zzfl) entry2.getKey(), entry2.getValue());
        }
        return iZza3 + iZzc2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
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
            int iZzs = zzs(i5);
            int i7 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i8 = iArr[i5];
            long j = i7;
            int iHashCode = 37;
            switch (iZzr) {
                case 0:
                    i2 = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzii.zza(obj, j));
                    byte[] bArr = zzga.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 1:
                    i3 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzii.zzb(obj, j));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzii.zzd(obj, j);
                    byte[] bArr2 = zzga.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 3:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzii.zzd(obj, j);
                    byte[] bArr3 = zzga.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 4:
                    i2 = i6 * 53;
                    iZzc = zzii.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 5:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzii.zzd(obj, j);
                    byte[] bArr4 = zzga.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 6:
                    i2 = i6 * 53;
                    iZzc = zzii.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 7:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzga.zza(zzii.zzw(obj, j));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 8:
                    i3 = i6 * 53;
                    iFloatToIntBits = ((String) zzii.zzf(obj, j)).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objZzf = zzii.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i6 = i4 + iHashCode;
                    break;
                case 10:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzii.zzf(obj, j).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iZzc = zzii.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iZzc = zzii.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iZzc = zzii.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 14:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzii.zzd(obj, j);
                    byte[] bArr5 = zzga.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 15:
                    i2 = i6 * 53;
                    iZzc = zzii.zzc(obj, j);
                    i6 = i2 + iZzc;
                    break;
                case 16:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzii.zzd(obj, j);
                    byte[] bArr6 = zzga.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objZzf2 = zzii.zzf(obj, j);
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
                    iFloatToIntBits = zzii.zzf(obj, j).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 50:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzii.zzf(obj, j).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzga.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 52:
                    if (zzM(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr8 = zzga.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 54:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr9 = zzga.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 55:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzo(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 56:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr10 = zzga.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 57:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzo(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 58:
                    if (zzM(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzga.zza(zzN(obj, j));
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 59:
                    if (zzM(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = ((String) zzii.zzf(obj, j)).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 60:
                    if (zzM(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzii.zzf(obj, j).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (zzM(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzii.zzf(obj, j).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzo(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 63:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzo(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 64:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzo(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 65:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr11 = zzga.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 66:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzo(obj, j);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 67:
                    if (zzM(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr12 = zzga.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 68:
                    if (zzM(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzii.zzf(obj, j).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
            }
            i5 += 3;
        }
        int iHashCode2 = ((zzfu) obj).zzc.hashCode() + (i6 * 53);
        return this.zzh ? (iHashCode2 * 53) + ((zzfr) obj).zzb.zza.hashCode() : iHashCode2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 40001. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzc(java.lang.Object r40, byte[] r41, int r42, int r43, int r44, com.google.android.gms.internal.play_billing.zzej r45) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 4000
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzhe.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.zzej):int");
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final Object zze() {
        return ((zzfu) this.zzg).zzs();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final void zzf(Object obj) {
        if (zzL(obj)) {
            if (obj instanceof zzfu) {
                zzfu zzfuVar = (zzfu) obj;
                zzfuVar.zzC(Integer.MAX_VALUE);
                zzfuVar.zza = 0;
                zzfuVar.zzA();
            }
            int[] iArr = this.zzc;
            for (int i2 = 0; i2 < iArr.length; i2 += 3) {
                int iZzs = zzs(i2);
                int i3 = 1048575 & iZzs;
                int iZzr = zzr(iZzs);
                long j = i3;
                if (iZzr != 9) {
                    if (iZzr != 60 && iZzr != 68) {
                        switch (iZzr) {
                            case 17:
                                if (zzI(obj, i2)) {
                                    zzv(i2).zzf(zzb.getObject(obj, j));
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
                                ((zzfz) zzii.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzgv) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzM(obj, iArr[i2], i2)) {
                        zzv(i2).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzI(obj, i2)) {
                    zzv(i2).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzl.zzb(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i2 >= iArr.length) {
                break;
            }
            int iZzs = zzs(i2);
            int i3 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i4 = iArr[i2];
            long j = i3;
            switch (iZzr) {
                case 0:
                    if (zzI(obj2, i2)) {
                        zzii.zzo(obj, j, zzii.zza(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 1:
                    if (zzI(obj2, i2)) {
                        zzii.zzp(obj, j, zzii.zzb(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 2:
                    if (zzI(obj2, i2)) {
                        zzii.zzr(obj, j, zzii.zzd(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 3:
                    if (zzI(obj2, i2)) {
                        zzii.zzr(obj, j, zzii.zzd(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 4:
                    if (zzI(obj2, i2)) {
                        zzii.zzq(obj, j, zzii.zzc(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 5:
                    if (zzI(obj2, i2)) {
                        zzii.zzr(obj, j, zzii.zzd(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 6:
                    if (zzI(obj2, i2)) {
                        zzii.zzq(obj, j, zzii.zzc(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 7:
                    if (zzI(obj2, i2)) {
                        zzii.zzm(obj, j, zzii.zzw(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 8:
                    if (zzI(obj2, i2)) {
                        zzii.zzs(obj, j, zzii.zzf(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 9:
                    zzB(obj, obj2, i2);
                    break;
                case 10:
                    if (zzI(obj2, i2)) {
                        zzii.zzs(obj, j, zzii.zzf(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 11:
                    if (zzI(obj2, i2)) {
                        zzii.zzq(obj, j, zzii.zzc(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 12:
                    if (zzI(obj2, i2)) {
                        zzii.zzq(obj, j, zzii.zzc(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 13:
                    if (zzI(obj2, i2)) {
                        zzii.zzq(obj, j, zzii.zzc(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 14:
                    if (zzI(obj2, i2)) {
                        zzii.zzr(obj, j, zzii.zzd(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 15:
                    if (zzI(obj2, i2)) {
                        zzii.zzq(obj, j, zzii.zzc(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 16:
                    if (zzI(obj2, i2)) {
                        zzii.zzr(obj, j, zzii.zzd(obj2, j));
                        zzD(obj, i2);
                    }
                    break;
                case 17:
                    zzB(obj, obj2, i2);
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
                    zzfz zzfzVarZzd = (zzfz) zzii.zzf(obj, j);
                    zzfz zzfzVar = (zzfz) zzii.zzf(obj2, j);
                    int size = zzfzVarZzd.size();
                    int size2 = zzfzVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzfzVarZzd.zzc()) {
                            zzfzVarZzd = zzfzVarZzd.zzd(size2 + size);
                        }
                        zzfzVarZzd.addAll(zzfzVar);
                    }
                    if (size > 0) {
                        zzfzVar = zzfzVarZzd;
                    }
                    zzii.zzs(obj, j, zzfzVar);
                    break;
                case 50:
                    int i5 = zzhn.zza;
                    zzii.zzs(obj, j, zzgw.zza(zzii.zzf(obj, j), zzii.zzf(obj2, j)));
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
                    if (zzM(obj2, i4, i2)) {
                        zzii.zzs(obj, j, zzii.zzf(obj2, j));
                        zzE(obj, i4, i2);
                    }
                    break;
                case 60:
                    zzC(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzM(obj2, i4, i2)) {
                        zzii.zzs(obj, j, zzii.zzf(obj2, j));
                        zzE(obj, i4, i2);
                    }
                    break;
                case 68:
                    zzC(obj, obj2, i2);
                    break;
            }
            i2 += 3;
        }
        zzhn.zzq(this.zzl, obj, obj2);
        if (this.zzh) {
            zzhn.zzp(this.zzm, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final void zzh(Object obj, byte[] bArr, int i2, int i3, zzej zzejVar) throws IOException {
        zzc(obj, bArr, i2, i3, 0, zzejVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final void zzi(Object obj, zzit zzitVar) throws IOException {
        Map.Entry entry;
        int i2;
        zzhe<T> zzheVar = this;
        if (zzheVar.zzh) {
            zzfm zzfmVar = ((zzfr) obj).zzb;
            if (zzfmVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzfmVar.zzf().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = zzheVar.zzc;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < iArr.length) {
            int iZzs = zzheVar.zzs(i5);
            int iZzr = zzr(iZzs);
            int i7 = iArr[i5];
            if (iZzr <= 17) {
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
            long j = iZzs & i3;
            switch (iZzr) {
                case 0:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzf(i7, zzii.zza(obj, j));
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 1:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzo(i7, zzii.zzb(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 2:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzt(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 3:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzL(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 4:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzr(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 5:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzm(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 6:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzk(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 7:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzb(i7, zzii.zzw(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 8:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzP(i7, unsafe.getObject(obj, j), zzitVar);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 9:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzw(i7, unsafe.getObject(obj, j), zzheVar.zzv(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 10:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzd(i7, (zzev) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 11:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzJ(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 12:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzi(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 13:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzy(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 14:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzA(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 15:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzC(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 16:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzE(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 17:
                    if (zzheVar.zzJ(obj, i5, i4, i6, i2)) {
                        zzitVar.zzq(i7, unsafe.getObject(obj, j), zzheVar.zzv(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 18:
                    zzhn.zzs(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 19:
                    zzhn.zzw(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 20:
                    zzhn.zzy(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 21:
                    zzhn.zzE(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 22:
                    zzhn.zzx(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 23:
                    zzhn.zzv(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 24:
                    zzhn.zzu(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 25:
                    zzhn.zzr(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 26:
                    int i10 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    int i11 = zzhn.zza;
                    if (list != null && !list.isEmpty()) {
                        zzitVar.zzI(i10, list);
                    }
                    break;
                case 27:
                    int i12 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzhl zzhlVarZzv = zzheVar.zzv(i5);
                    int i13 = zzhn.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((zzfd) zzitVar).zzw(i12, list2.get(i14), zzhlVarZzv);
                        }
                    }
                    break;
                case 28:
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzhn.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzitVar.zze(i15, list3);
                    }
                    break;
                case 29:
                    zzhn.zzD(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 30:
                    zzhn.zzt(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 31:
                    zzhn.zzz(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 32:
                    zzhn.zzA(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 33:
                    zzhn.zzB(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 34:
                    zzhn.zzC(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzheVar = this;
                    break;
                case 35:
                    zzhn.zzs(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 36:
                    zzhn.zzw(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 37:
                    zzhn.zzy(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 38:
                    zzhn.zzE(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 39:
                    zzhn.zzx(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 40:
                    zzhn.zzv(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 41:
                    zzhn.zzu(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 42:
                    zzhn.zzr(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 43:
                    zzhn.zzD(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 44:
                    zzhn.zzt(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 45:
                    zzhn.zzz(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 46:
                    zzhn.zzA(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 47:
                    zzhn.zzB(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 48:
                    zzhn.zzC(iArr[i5], (List) unsafe.getObject(obj, j), zzitVar, true);
                    break;
                case 49:
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzhl zzhlVarZzv2 = zzheVar.zzv(i5);
                    int i18 = zzhn.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i19 = 0; i19 < list4.size(); i19++) {
                            ((zzfd) zzitVar).zzq(i17, list4.get(i19), zzhlVarZzv2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zzitVar.zzv(i7, ((zzgu) zzheVar.zzw(i5)).zzc(), (zzgv) object);
                    }
                    break;
                case 51:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzf(i7, zzm(obj, j));
                    }
                    break;
                case 52:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzo(i7, zzn(obj, j));
                    }
                    break;
                case 53:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzt(i7, zzt(obj, j));
                    }
                    break;
                case 54:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzL(i7, zzt(obj, j));
                    }
                    break;
                case 55:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzr(i7, zzo(obj, j));
                    }
                    break;
                case 56:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzm(i7, zzt(obj, j));
                    }
                    break;
                case 57:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzk(i7, zzo(obj, j));
                    }
                    break;
                case 58:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzb(i7, zzN(obj, j));
                    }
                    break;
                case 59:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzP(i7, unsafe.getObject(obj, j), zzitVar);
                    }
                    break;
                case 60:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzw(i7, unsafe.getObject(obj, j), zzheVar.zzv(i5));
                    }
                    break;
                case 61:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzd(i7, (zzev) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzJ(i7, zzo(obj, j));
                    }
                    break;
                case 63:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzi(i7, zzo(obj, j));
                    }
                    break;
                case 64:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzy(i7, zzo(obj, j));
                    }
                    break;
                case 65:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzA(i7, zzt(obj, j));
                    }
                    break;
                case 66:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzC(i7, zzo(obj, j));
                    }
                    break;
                case 67:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzE(i7, zzt(obj, j));
                    }
                    break;
                case 68:
                    if (zzheVar.zzM(obj, i7, i5)) {
                        zzitVar.zzq(i7, unsafe.getObject(obj, j), zzheVar.zzv(i5));
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
            zzheVar = this;
        }
        if (entry != null) {
            throw null;
        }
        ((zzfu) obj).zzc.zzl(zzitVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzF;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzs = zzs(i2);
            long j = iZzs & 1048575;
            switch (zzr(iZzs)) {
                case 0:
                    if (!zzH(obj, obj2, i2) || Double.doubleToLongBits(zzii.zza(obj, j)) != Double.doubleToLongBits(zzii.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i2) || Float.floatToIntBits(zzii.zzb(obj, j)) != Float.floatToIntBits(zzii.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i2) || zzii.zzd(obj, j) != zzii.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i2) || zzii.zzd(obj, j) != zzii.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i2) || zzii.zzc(obj, j) != zzii.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i2) || zzii.zzd(obj, j) != zzii.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i2) || zzii.zzc(obj, j) != zzii.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i2) || zzii.zzw(obj, j) != zzii.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i2) || !zzhn.zzF(zzii.zzf(obj, j), zzii.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i2) || !zzhn.zzF(zzii.zzf(obj, j), zzii.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i2) || !zzhn.zzF(zzii.zzf(obj, j), zzii.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i2) || zzii.zzc(obj, j) != zzii.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i2) || zzii.zzc(obj, j) != zzii.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i2) || zzii.zzc(obj, j) != zzii.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i2) || zzii.zzd(obj, j) != zzii.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i2) || zzii.zzc(obj, j) != zzii.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i2) || zzii.zzd(obj, j) != zzii.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i2) || !zzhn.zzF(zzii.zzf(obj, j), zzii.zzf(obj2, j))) {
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
                    zZzF = zzhn.zzF(zzii.zzf(obj, j), zzii.zzf(obj2, j));
                    break;
                case 50:
                    zZzF = zzhn.zzF(zzii.zzf(obj, j), zzii.zzf(obj2, j));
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
                    long jZzp = zzp(i2) & 1048575;
                    if (zzii.zzc(obj, jZzp) != zzii.zzc(obj2, jZzp) || !zzhn.zzF(zzii.zzf(obj, j), zzii.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzF) {
                return false;
            }
        }
        if (!((zzfu) obj).zzc.equals(((zzfu) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzfr) obj).zzb.equals(((zzfr) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5 A[LOOP:2: B:52:0x00d4->B:57:0x00e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00fb A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final boolean zzk(Object obj) {
        int i2;
        int i3;
        List list;
        zzhl zzhlVarZzv;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i8 = iArr[i6];
            int i9 = iArr2[i8];
            int iZzs = zzs(i8);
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
            if ((268435456 & iZzs) != 0 && !zzJ(obj, i8, i2, i3, i12)) {
                return false;
            }
            int iZzr = zzr(iZzs);
            if (iZzr == 9 || iZzr == 17) {
                if (zzJ(obj, i8, i2, i3, i12) && !zzK(obj, iZzs, zzv(i8))) {
                    return false;
                }
            } else if (iZzr == 27) {
                list = (List) zzii.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzhlVarZzv = zzv(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zzhlVarZzv.zzk(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iZzr == 60 || iZzr == 68) {
                if (zzM(obj, i9, i8) && !zzK(obj, iZzs, zzv(i8))) {
                    return false;
                }
            } else if (iZzr == 49) {
                list = (List) zzii.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    zzhlVarZzv = zzv(i8);
                    while (i4 < list.size()) {
                        if (!zzhlVarZzv.zzk(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzr != 50) {
                continue;
            } else {
                zzgv zzgvVar = (zzgv) zzii.zzf(obj, iZzs & 1048575);
                if (!zzgvVar.isEmpty() && ((zzgu) zzw(i8)).zzc().zzc.zzb() == zzis.MESSAGE) {
                    zzhl zzhlVarZzb = null;
                    for (Object obj2 : zzgvVar.values()) {
                        if (zzhlVarZzb == null) {
                            zzhlVarZzb = zzhi.zza().zzb(obj2.getClass());
                        }
                        if (!zzhlVarZzb.zzk(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i6++;
            i7 = i2;
            i5 = i3;
        }
        return !this.zzh || ((zzfr) obj).zzb.zzj();
    }
}

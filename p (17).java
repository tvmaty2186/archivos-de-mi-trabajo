package androidx.datastore.preferences.protobuf;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.aa4;
import defpackage.bwa;
import defpackage.cl3;
import defpackage.ed6;
import defpackage.g45;
import defpackage.g66;
import defpackage.gj6;
import defpackage.gx8;
import defpackage.gy;
import defpackage.h45;
import defpackage.ib8;
import defpackage.in7;
import defpackage.jj6;
import defpackage.jl5;
import defpackage.jq5;
import defpackage.js1;
import defpackage.ju5;
import defpackage.jw;
import defpackage.kd4;
import defpackage.lh3;
import defpackage.m53;
import defpackage.my5;
import defpackage.o2;
import defpackage.og8;
import defpackage.oh3;
import defpackage.p69;
import defpackage.r27;
import defpackage.w56;
import defpackage.y02;
import defpackage.yb1;
import defpackage.yva;
import defpackage.z35;
import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements p69 {
    public static final int[] n = new int[0];
    public static final Unsafe o = bwa.j();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final gj6 e;
    public final boolean f;
    public final int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f223i;
    public final r27 j;
    public final ju5 k;
    public final w l;
    public final g66 m;

    public p(int[] iArr, Object[] objArr, int i2, int i3, gj6 gj6Var, int[] iArr2, int i4, int i5, r27 r27Var, ju5 ju5Var, w wVar, oh3 oh3Var, g66 g66Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i2;
        this.d = i3;
        this.f = gj6Var instanceof n;
        this.g = iArr2;
        this.f222h = i4;
        this.f223i = i5;
        this.j = r27Var;
        this.k = ju5Var;
        this.l = wVar;
        this.e = gj6Var;
        this.m = g66Var;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0362  */
    /* JADX WARN: Code duplicated, block: B:181:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c3  */
    public static p B(og8 og8Var, r27 r27Var, ju5 ju5Var, w wVar, oh3 oh3Var, g66 g66Var) {
        int i2;
        int iCharAt;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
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
        Object[] objArr;
        int i17;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        Field fieldN;
        int i23;
        char cCharAt9;
        int i24;
        Field fieldN2;
        Field fieldN3;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        String str = og8Var.b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i2 = i30 + 1;
                if (str.charAt(i30) < 55296) {
                    break;
                }
                i30 = i2;
            }
        } else {
            i2 = 1;
        }
        int i31 = i2 + 1;
        int iCharAt2 = str.charAt(i2);
        if (iCharAt2 >= 55296) {
            int i32 = iCharAt2 & 8191;
            int i33 = 13;
            while (true) {
                i29 = i31 + 1;
                cCharAt13 = str.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i29;
            }
            iCharAt2 = i32 | (cCharAt13 << i33);
            i31 = i29;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            i7 = 0;
            iCharAt = 0;
            i3 = 0;
            i6 = 0;
            i8 = 0;
            iArr = n;
            i5 = 0;
        } else {
            int i34 = i31 + 1;
            int iCharAt3 = str.charAt(i31);
            if (iCharAt3 >= 55296) {
                int i35 = iCharAt3 & 8191;
                int i36 = 13;
                while (true) {
                    i16 = i34 + 1;
                    cCharAt8 = str.charAt(i34);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt8 & 8191) << i36;
                    i36 += 13;
                    i34 = i16;
                }
                iCharAt3 = i35 | (cCharAt8 << i36);
                i34 = i16;
            }
            int i37 = i34 + 1;
            int iCharAt4 = str.charAt(i34);
            if (iCharAt4 >= 55296) {
                int i38 = iCharAt4 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt7 = str.charAt(i37);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt7 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt4 = i38 | (cCharAt7 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt5 = str.charAt(i37);
            if (iCharAt5 >= 55296) {
                int i41 = iCharAt5 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt6 = str.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt5 = i41 | (cCharAt6 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt6 = str.charAt(i40);
            if (iCharAt6 >= 55296) {
                int i44 = iCharAt6 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt5 = str.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt6 = i44 | (cCharAt5 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            iCharAt = str.charAt(i43);
            if (iCharAt >= 55296) {
                int i47 = iCharAt & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt4 = str.charAt(i46);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt4 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt = i47 | (cCharAt4 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            int iCharAt7 = str.charAt(i46);
            if (iCharAt7 >= 55296) {
                int i50 = iCharAt7 & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt3 = str.charAt(i49);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt3 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt7 = i50 | (cCharAt3 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            int iCharAt8 = str.charAt(i49);
            if (iCharAt8 >= 55296) {
                int i53 = iCharAt8 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt2 = str.charAt(i52);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt2 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt8 = i53 | (cCharAt2 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt9 = str.charAt(i52);
            if (iCharAt9 >= 55296) {
                int i56 = iCharAt9 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt = str.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt9 = i56 | (cCharAt << i57);
                i55 = i9;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i58 = (iCharAt3 * 2) + iCharAt4;
            int i59 = iCharAt7;
            i3 = iCharAt5;
            i4 = i59;
            i5 = iCharAt3;
            i31 = i55;
            iArr = iArr2;
            i6 = iCharAt6;
            i7 = i58;
            i8 = iCharAt9;
        }
        Unsafe unsafe = o;
        Object[] objArr2 = og8Var.c;
        Class<?> cls = og8Var.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[iCharAt * 2];
        int i60 = i8 + i4;
        int i61 = i60;
        int i62 = i8;
        int i63 = 0;
        int i64 = 0;
        while (i31 < length) {
            int i65 = i31 + 1;
            int iCharAt10 = str.charAt(i31);
            int i66 = length;
            if (iCharAt10 >= 55296) {
                int i67 = iCharAt10 & 8191;
                int i68 = i65;
                int i69 = 13;
                while (true) {
                    i28 = i68 + 1;
                    cCharAt12 = str.charAt(i68);
                    objArr = objArr2;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i28;
                    objArr2 = objArr;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i17 = i28;
            } else {
                objArr = objArr2;
                i17 = i65;
            }
            int i70 = i17 + 1;
            int iCharAt11 = str.charAt(i17);
            if (iCharAt11 >= 55296) {
                int i71 = iCharAt11 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i26 = i72 + 1;
                    cCharAt11 = str.charAt(i72);
                    i27 = i71;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i71 = i27 | ((cCharAt11 & 8191) << i73);
                    i73 += 13;
                    i72 = i26;
                }
                iCharAt11 = i27 | (cCharAt11 << i73);
                i18 = i26;
            } else {
                i18 = i70;
            }
            int i74 = iCharAt10;
            int i75 = iCharAt11 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i64] = i63;
                i64++;
            }
            int i76 = i5;
            if (i75 >= 51) {
                int i77 = i18 + 1;
                int iCharAt12 = str.charAt(i18);
                char c = 55296;
                if (iCharAt12 >= 55296) {
                    int i78 = iCharAt12 & 8191;
                    int i79 = 13;
                    while (true) {
                        i25 = i77 + 1;
                        cCharAt10 = str.charAt(i77);
                        if (cCharAt10 < c) {
                            break;
                        }
                        i78 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i77 = i25;
                        c = 55296;
                    }
                    iCharAt12 = i78 | (cCharAt10 << i79);
                    i77 = i25;
                }
                int i80 = i75 - 51;
                int i81 = iCharAt12;
                if (i80 == 9 || i80 == 17) {
                    objArr3[jl5.a(i63, 3, 2, 1)] = objArr[i7];
                    i7++;
                } else if (i80 == 12 && (og8Var.a().equals(ProtoSyntax.PROTO2) || (iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0)) {
                    objArr3[jl5.a(i63, 3, 2, 1)] = objArr[i7];
                    i7++;
                }
                int i82 = i81 * 2;
                Object obj = objArr[i82];
                if (obj instanceof Field) {
                    fieldN2 = (Field) obj;
                } else {
                    fieldN2 = N(cls, (String) obj);
                    objArr[i82] = fieldN2;
                }
                int i83 = i60;
                i20 = i7;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldN2);
                int i84 = i82 + 1;
                Object obj2 = objArr[i84];
                if (obj2 instanceof Field) {
                    fieldN3 = (Field) obj2;
                } else {
                    fieldN3 = N(cls, (String) obj2);
                    objArr[i84] = fieldN3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldN3);
                str = str;
                iObjectFieldOffset = iObjectFieldOffset3;
                i63 = i63;
                i21 = i77;
                iObjectFieldOffset2 = iObjectFieldOffset4;
                i19 = i83;
                objArr3 = objArr3;
                i22 = 0;
            } else {
                int i85 = i60;
                int i86 = i7 + 1;
                Field fieldN4 = N(cls, (String) objArr[i7]);
                if (i75 == 9 || i75 == 17) {
                    i19 = i85;
                    objArr3[jl5.a(i63, 3, 2, 1)] = fieldN4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        i19 = i85;
                        i24 = i7 + 2;
                        objArr3[jl5.a(i63, 3, 2, 1)] = objArr[i86];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        i19 = i85;
                        if (og8Var.a() == ProtoSyntax.PROTO2 || (iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                            i24 = i7 + 2;
                            objArr3[jl5.a(i63, 3, 2, 1)] = objArr[i86];
                        }
                    } else {
                        if (i75 == 50) {
                            int i87 = i62 + 1;
                            iArr[i62] = i63;
                            int i88 = (i63 / 3) * 2;
                            int i89 = i7 + 2;
                            objArr3[i88] = objArr[i86];
                            if ((iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                                i20 = i7 + 3;
                                objArr3[i88 + 1] = objArr[i89];
                                i19 = i85;
                                i62 = i87;
                            } else {
                                i20 = i89;
                                i62 = i87;
                                i19 = i85;
                            }
                        } else {
                            i19 = i85;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                        if ((iCharAt11 & 4096) != 0 || i75 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i21 = i18;
                            i22 = 0;
                        } else {
                            i21 = i18 + 1;
                            int iCharAt13 = str.charAt(i18);
                            if (iCharAt13 >= 55296) {
                                int i90 = iCharAt13 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i23 = i21 + 1;
                                    cCharAt9 = str.charAt(i21);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i21 = i23;
                                }
                                iCharAt13 = i90 | (cCharAt9 << i91);
                                i21 = i23;
                            }
                            int i92 = (iCharAt13 / 32) + (i76 * 2);
                            Object obj3 = objArr[i92];
                            if (obj3 instanceof Field) {
                                fieldN = (Field) obj3;
                            } else {
                                fieldN = N(cls, (String) obj3);
                                objArr[i92] = fieldN;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN);
                            i22 = iCharAt13 % 32;
                        }
                        if (i75 >= 18 && i75 <= 49) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                    }
                    i20 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i21 = i18;
                        i22 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i21 = i18;
                        i22 = 0;
                    }
                    if (i75 >= 18) {
                        iArr[i61] = iObjectFieldOffset;
                        i61++;
                    }
                }
                i20 = i86;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i21 = i18;
                    i22 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i21 = i18;
                    i22 = 0;
                }
                if (i75 >= 18) {
                    iArr[i61] = iObjectFieldOffset;
                    i61++;
                }
            }
            int i93 = i63 + 1;
            iArr4[i63] = i74;
            int i94 = i63 + 2;
            int i95 = i63;
            iArr4[i93] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | iObjectFieldOffset;
            i63 = i95 + 3;
            iArr4[i94] = (i22 << 20) | iObjectFieldOffset2;
            objArr3 = objArr3;
            i31 = i21;
            length = i66;
            iArr3 = iArr4;
            objArr2 = objArr;
            i60 = i19;
            i7 = i20;
            i5 = i76;
            str = str;
        }
        gj6 gj6Var = og8Var.a;
        og8Var.a();
        return new p(iArr3, objArr3, i3, i6, gj6Var, iArr, i8, i60, r27Var, ju5Var, wVar, oh3Var, g66Var);
    }

    public static long C(int i2) {
        return i2 & 1048575;
    }

    public static int D(long j, Object obj) {
        return ((Integer) bwa.c.l(j, obj)).intValue();
    }

    public static long E(long j, Object obj) {
        return ((Long) bwa.c.l(j, obj)).longValue();
    }

    public static Field N(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbO = js1.o("Field ", str, " for ");
            sbO.append(cls.getName());
            sbO.append(" not found. Known fields are ");
            m53.k(sbO, Arrays.toString(declaredFields));
            return null;
        }
    }

    public static int T(int i2) {
        return (i2 & 267386880) >>> 20;
    }

    public static void X(int i2, Object obj, aa4 aa4Var) {
        if (!(obj instanceof String)) {
            aa4Var.r(i2, (ByteString) obj);
        } else {
            ((l) aa4Var.b).x(i2, (String) obj);
        }
    }

    public static void l(Object obj) {
        if (u(obj)) {
            return;
        }
        zg0.p(y02.m(obj, "Mutating immutable message: "));
    }

    public static int m(byte[] bArr, int i2, int i3, WireFormat$FieldType wireFormat$FieldType, Class cls, gy gyVar) {
        switch (jj6.a[wireFormat$FieldType.ordinal()]) {
            case 1:
                int iC0 = in7.c0(bArr, i2, gyVar);
                gyVar.c = Boolean.valueOf(gyVar.b != 0);
                return iC0;
            case 2:
                return in7.v(bArr, i2, gyVar);
            case 3:
                gyVar.c = Double.valueOf(in7.x(i2, bArr));
                return i2 + 8;
            case 4:
            case 5:
                gyVar.c = Integer.valueOf(in7.z(i2, bArr));
                return i2 + 4;
            case 6:
            case 7:
                gyVar.c = Long.valueOf(in7.B(i2, bArr));
                return i2 + 8;
            case 8:
                gyVar.c = Float.valueOf(in7.D(i2, bArr));
                return i2 + 4;
            case 9:
            case 10:
            case 11:
                int iA0 = in7.a0(bArr, i2, gyVar);
                gyVar.c = Integer.valueOf(gyVar.a);
                return iA0;
            case 12:
            case 13:
                int iC1 = in7.c0(bArr, i2, gyVar);
                gyVar.c = Long.valueOf(gyVar.b);
                return iC1;
            case 14:
                return in7.H(ib8.c.a(cls), bArr, i2, i3, gyVar);
            case 15:
                int iA1 = in7.a0(bArr, i2, gyVar);
                gyVar.c = Integer.valueOf(yb1.b(gyVar.a));
                return iA1;
            case 16:
                int iC2 = in7.c0(bArr, i2, gyVar);
                gyVar.c = Long.valueOf(yb1.c(gyVar.b));
                return iC2;
            case 17:
                return in7.X(bArr, i2, gyVar);
            default:
                my5.h("unsupported field type.");
                return 0;
        }
    }

    public static x r(Object obj) {
        n nVar = (n) obj;
        x xVar = nVar.unknownFields;
        if (xVar != x.f) {
            return xVar;
        }
        x xVarC = x.c();
        nVar.unknownFields = xVarC;
        return xVarC;
    }

    public static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof n) {
            return ((n) obj).f();
        }
        return true;
    }

    public final Object A(int i2, int i3, Object obj) {
        p69 p69VarQ = q(i3);
        if (!v(i2, i3, obj)) {
            return p69VarQ.c();
        }
        Object object = o.getObject(obj, U(i3) & 1048575);
        if (u(object)) {
            return object;
        }
        n nVarC = p69VarQ.c();
        if (object != null) {
            p69VarQ.a(nVarC, object);
        }
        return nVarC;
    }

    public final int F(Object obj, byte[] bArr, int i2, int i3, int i4, long j, gy gyVar) throws InvalidProtocolBufferException {
        int iM;
        Unsafe unsafe = o;
        Object objP = p(i4);
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((MapFieldLite) object).isMutable()) {
            MapFieldLite mapFieldLiteMutableCopy = MapFieldLite.emptyMapField().mutableCopy();
            g66.a(mapFieldLiteMutableCopy, object);
            unsafe.putObject(obj, j, mapFieldLiteMutableCopy);
            object = mapFieldLiteMutableCopy;
        }
        jw jwVar = ((w56) objP).a;
        MapFieldLite mapFieldLite = (MapFieldLite) object;
        int iA0 = in7.a0(bArr, i2, gyVar);
        int i5 = gyVar.a;
        if (i5 < 0 || i5 > i3 - iA0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i6 = iA0 + i5;
        Object obj2 = jwVar.d;
        Object obj3 = "";
        Object obj4 = obj2;
        while (iA0 < i6) {
            int iZ = iA0 + 1;
            int i7 = bArr[iA0];
            if (i7 < 0) {
                iZ = in7.Z(i7, bArr, iZ, gyVar);
                i7 = gyVar.a;
            }
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i8 != 1) {
                if (i8 == 2 && i9 == ((WireFormat$FieldType) jwVar.c).getWireType()) {
                    iM = m(bArr, iZ, i3, (WireFormat$FieldType) jwVar.c, obj2.getClass(), gyVar);
                    obj4 = gyVar.c;
                    iA0 = iM;
                } else {
                    iA0 = in7.F0(i7, bArr, iZ, i3, gyVar);
                }
            } else if (i9 == ((WireFormat$FieldType) jwVar.b).getWireType()) {
                iM = m(bArr, iZ, i3, (WireFormat$FieldType) jwVar.b, null, gyVar);
                obj3 = gyVar.c;
                iA0 = iM;
            } else {
                iA0 = in7.F0(i7, bArr, iZ, i3, gyVar);
            }
        }
        if (iA0 != i6) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        mapFieldLite.put(obj3, obj4);
        return i6;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13401. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int G(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.gy r32) {
        /*
            Method dump skipped, instruction units count: 1340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.p.G(java.lang.Object, byte[], int, int, int, gy):int");
    }

    public final int H(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, int i9, gy gyVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = o;
        long j2 = this.a[i9 + 2] & 1048575;
        switch (i8) {
            case 51:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(obj, j, Double.valueOf(in7.x(i2, bArr)));
                int i10 = i2 + 8;
                unsafe.putInt(obj, j2, i5);
                return i10;
            case 52:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(obj, j, Float.valueOf(in7.D(i2, bArr)));
                int i11 = i2 + 4;
                unsafe.putInt(obj, j2, i5);
                return i11;
            case 53:
            case 54:
                if (i6 != 0) {
                    return i2;
                }
                int iC0 = in7.c0(bArr, i2, gyVar);
                unsafe.putObject(obj, j, Long.valueOf(gyVar.b));
                unsafe.putInt(obj, j2, i5);
                return iC0;
            case 55:
            case 62:
                if (i6 != 0) {
                    return i2;
                }
                int iA0 = in7.a0(bArr, i2, gyVar);
                unsafe.putObject(obj, j, Integer.valueOf(gyVar.a));
                unsafe.putInt(obj, j2, i5);
                return iA0;
            case 56:
            case 65:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(obj, j, Long.valueOf(in7.B(i2, bArr)));
                int i12 = i2 + 8;
                unsafe.putInt(obj, j2, i5);
                return i12;
            case 57:
            case 64:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(obj, j, Integer.valueOf(in7.z(i2, bArr)));
                int i13 = i2 + 4;
                unsafe.putInt(obj, j2, i5);
                return i13;
            case 58:
                if (i6 != 0) {
                    return i2;
                }
                int iC1 = in7.c0(bArr, i2, gyVar);
                unsafe.putObject(obj, j, Boolean.valueOf(gyVar.b != 0));
                unsafe.putInt(obj, j2, i5);
                return iC1;
            case 59:
                if (i6 != 2) {
                    return i2;
                }
                int iA1 = in7.a0(bArr, i2, gyVar);
                int i14 = gyVar.a;
                if (i14 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i7 & 536870912) != 0) {
                        if (a0.a.b0(0, iA1, iA1 + i14, bArr) != 0) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, iA1, i14, h45.a));
                    iA1 += i14;
                }
                unsafe.putInt(obj, j2, i5);
                return iA1;
            case 60:
                if (i6 != 2) {
                    return i2;
                }
                Object objA = A(i5, i9, obj);
                int iZ0 = in7.z0(objA, q(i9), bArr, i2, i3, gyVar);
                S(i5, obj, objA, i9);
                return iZ0;
            case 61:
                if (i6 != 2) {
                    return i2;
                }
                int iV = in7.v(bArr, i2, gyVar);
                unsafe.putObject(obj, j, gyVar.c);
                unsafe.putInt(obj, j2, i5);
                return iV;
            case 63:
                if (i6 != 0) {
                    return i2;
                }
                int iA2 = in7.a0(bArr, i2, gyVar);
                int i15 = gyVar.a;
                z35 z35VarO = o(i9);
                if (z35VarO != null && !z35VarO.isInRange(i15)) {
                    r(obj).d(i4, Long.valueOf(i15));
                    return iA2;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i15));
                unsafe.putInt(obj, j2, i5);
                return iA2;
            case 66:
                if (i6 != 0) {
                    return i2;
                }
                int iA3 = in7.a0(bArr, i2, gyVar);
                unsafe.putObject(obj, j, Integer.valueOf(yb1.b(gyVar.a)));
                unsafe.putInt(obj, j2, i5);
                return iA3;
            case 67:
                if (i6 != 0) {
                    return i2;
                }
                int iC2 = in7.c0(bArr, i2, gyVar);
                unsafe.putObject(obj, j, Long.valueOf(yb1.c(gyVar.b)));
                unsafe.putInt(obj, j2, i5);
                return iC2;
            case 68:
                if (i6 == 3) {
                    Object objA2 = A(i5, i9, obj);
                    int iY0 = in7.y0(objA2, q(i9), bArr, i2, i3, (i4 & (-8)) | 4, gyVar);
                    S(i5, obj, objA2, i9);
                    return iY0;
                }
                break;
        }
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int I(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, long j2, gy gyVar) throws InvalidProtocolBufferException {
        int iB0;
        Unsafe unsafe = o;
        o2 o2Var = (o2) ((g45) unsafe.getObject(obj, j2));
        boolean zIsModifiable = o2Var.isModifiable();
        o2 o2Var2 = o2Var;
        if (!zIsModifiable) {
            int size = o2Var.size();
            g45 g45VarMutableCopyWithCapacity = o2Var.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, g45VarMutableCopyWithCapacity);
            o2Var2 = g45VarMutableCopyWithCapacity;
        }
        o2 o2Var3 = o2Var2;
        switch (i8) {
            case 18:
            case 35:
                if (i6 == 2) {
                    return in7.K(bArr, i2, o2Var3, gyVar);
                }
                if (i6 == 1) {
                    return in7.y(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 19:
            case 36:
                if (i6 == 2) {
                    return in7.N(bArr, i2, o2Var3, gyVar);
                }
                if (i6 == 5) {
                    return in7.E(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i6 == 2) {
                    return in7.R(bArr, i2, o2Var3, gyVar);
                }
                if (i6 == 0) {
                    return in7.d0(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i6 == 2) {
                    return in7.Q(bArr, i2, o2Var3, gyVar);
                }
                if (i6 == 0) {
                    return in7.b0(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i6 == 2) {
                    return in7.M(bArr, i2, o2Var3, gyVar);
                }
                if (i6 == 1) {
                    return in7.C(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i6 == 2) {
                    return in7.L(bArr, i2, o2Var3, gyVar);
                }
                if (i6 == 5) {
                    return in7.A(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 25:
            case 42:
                if (i6 == 2) {
                    return in7.J(bArr, i2, o2Var3, gyVar);
                }
                if (i6 == 0) {
                    return in7.u(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 26:
                if (i6 == 2) {
                    return (j & 536870912) == 0 ? in7.V(i4, bArr, i2, i3, o2Var3, gyVar) : in7.W(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 27:
                if (i6 == 2) {
                    return in7.I(q(i7), i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 28:
                if (i6 == 2) {
                    return in7.w(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 30:
            case 44:
                if (i6 != 2) {
                    if (i6 == 0) {
                        iB0 = in7.b0(i4, bArr, i2, i3, o2Var3, gyVar);
                    }
                    return i2;
                }
                iB0 = in7.Q(bArr, i2, o2Var3, gyVar);
                v.j(obj, i5, o2Var3, o(i7), null, this.l);
                return iB0;
            case 33:
            case 47:
                if (i6 == 2) {
                    return in7.O(bArr, i2, o2Var3, gyVar);
                }
                if (i6 == 0) {
                    return in7.S(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 34:
            case 48:
                if (i6 == 2) {
                    return in7.P(bArr, i2, o2Var3, gyVar);
                }
                if (i6 == 0) {
                    return in7.T(i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            case 49:
                if (i6 == 3) {
                    return in7.G(q(i7), i4, bArr, i2, i3, o2Var3, gyVar);
                }
                return i2;
            default:
                return i2;
        }
    }

    public final void J(Object obj, long j, i iVar, p69 p69Var, lh3 lh3Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iX;
        this.k.getClass();
        g45 g45VarA = ju5.a(j, obj);
        yb1 yb1Var = iVar.a;
        int i2 = iVar.b;
        if ((i2 & 7) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            n nVarC = p69Var.c();
            iVar.b(nVarC, p69Var, lh3Var);
            p69Var.b(nVarC);
            g45VarA.add(nVarC);
            if (yb1Var.e() || iVar.d != 0) {
                return;
            } else {
                iX = yb1Var.x();
            }
        } while (iX == i2);
        iVar.d = iX;
    }

    public final void K(Object obj, int i2, i iVar, p69 p69Var, lh3 lh3Var) throws InvalidProtocolBufferException {
        int iX;
        this.k.getClass();
        g45 g45VarA = ju5.a(i2 & 1048575, obj);
        yb1 yb1Var = iVar.a;
        int i3 = iVar.b;
        if ((i3 & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            n nVarC = p69Var.c();
            iVar.c(nVarC, p69Var, lh3Var);
            p69Var.b(nVarC);
            g45VarA.add(nVarC);
            if (yb1Var.e() || iVar.d != 0) {
                return;
            } else {
                iX = yb1Var.x();
            }
        } while (iX == i3);
        iVar.d = iX;
    }

    public final void L(int i2, i iVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((536870912 & i2) != 0) {
            iVar.w(2);
            bwa.p(obj, i2 & 1048575, iVar.a.w());
        } else if (!this.f) {
            bwa.p(obj, i2 & 1048575, iVar.e());
        } else {
            iVar.w(2);
            bwa.p(obj, i2 & 1048575, iVar.a.v());
        }
    }

    public final void M(int i2, i iVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        boolean z = (536870912 & i2) != 0;
        ju5 ju5Var = this.k;
        if (z) {
            ju5Var.getClass();
            iVar.s(ju5.a(i2 & 1048575, obj), true);
        } else {
            ju5Var.getClass();
            iVar.s(ju5.a(i2 & 1048575, obj), false);
        }
    }

    public final void O(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        bwa.n((1 << (i3 >>> 20)) | bwa.c.i(j, obj), j, obj);
    }

    public final void P(int i2, int i3, Object obj) {
        bwa.n(i2, this.a[i3 + 2] & 1048575, obj);
    }

    public final int Q(int i2, int i3) {
        int[] iArr = this.a;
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

    public final void R(int i2, Object obj, Object obj2) {
        o.putObject(obj, U(i2) & 1048575, obj2);
        O(i2, obj);
    }

    public final void S(int i2, Object obj, Object obj2, int i3) {
        o.putObject(obj, U(i3) & 1048575, obj2);
        P(i2, i3, obj);
    }

    public final int U(int i2) {
        return this.a[i2 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void V(Object obj, aa4 aa4Var) {
        int i2;
        boolean z;
        p pVar = this;
        int[] iArr = pVar.a;
        int length = iArr.length;
        Unsafe unsafe = o;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iU = pVar.U(i5);
            int i7 = iArr[i5];
            int iT = T(iU);
            if (iT <= 17) {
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
            long j = iU & i3;
            switch (iT) {
                case 0:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        double dG = bwa.c.g(j, obj);
                        l lVar = (l) aa4Var.b;
                        lVar.getClass();
                        lVar.r(i7, Double.doubleToRawLongBits(dG));
                    }
                    break;
                case 1:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        float fH = bwa.c.h(j, obj);
                        l lVar2 = (l) aa4Var.b;
                        lVar2.getClass();
                        lVar2.p(i7, Float.floatToRawIntBits(fH));
                    }
                    pVar = this;
                    break;
                case 2:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).C(i7, unsafe.getLong(obj, j));
                    }
                    pVar = this;
                    break;
                case 3:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).C(i7, unsafe.getLong(obj, j));
                    }
                    pVar = this;
                    break;
                case 4:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).t(i7, unsafe.getInt(obj, j));
                    }
                    pVar = this;
                    break;
                case 5:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).r(i7, unsafe.getLong(obj, j));
                    }
                    pVar = this;
                    break;
                case 6:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).p(i7, unsafe.getInt(obj, j));
                    }
                    pVar = this;
                    break;
                case 7:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).l(i7, bwa.c.d(j, obj));
                    }
                    pVar = this;
                    break;
                case 8:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        X(i7, unsafe.getObject(obj, j), aa4Var);
                    }
                    pVar = this;
                    break;
                case 9:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).v(i7, (gj6) unsafe.getObject(obj, j), pVar.q(i5));
                    }
                    break;
                case 10:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        aa4Var.r(i7, (ByteString) unsafe.getObject(obj, j));
                    }
                    pVar = this;
                    break;
                case 11:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).A(i7, unsafe.getInt(obj, j));
                    }
                    pVar = this;
                    break;
                case 12:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).t(i7, unsafe.getInt(obj, j));
                    }
                    pVar = this;
                    break;
                case 13:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).p(i7, unsafe.getInt(obj, j));
                    }
                    pVar = this;
                    break;
                case 14:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        ((l) aa4Var.b).r(i7, unsafe.getLong(obj, j));
                    }
                    pVar = this;
                    break;
                case 15:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        ((l) aa4Var.b).A(i7, (i10 >> 31) ^ (i10 << 1));
                    }
                    pVar = this;
                    break;
                case 16:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((l) aa4Var.b).C(i7, (j2 >> 63) ^ (j2 << 1));
                    }
                    pVar = this;
                    break;
                case 17:
                    if (pVar.t(obj, i5, i4, i6, i2)) {
                        aa4Var.s(i7, unsafe.getObject(obj, j), pVar.q(i5));
                    }
                    break;
                case 18:
                    v.p(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 19:
                    v.t(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 20:
                    v.w(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 21:
                    v.E(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 22:
                    v.v(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 23:
                    v.s(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 24:
                    v.r(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 25:
                    v.n(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 26:
                    v.C(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var);
                    break;
                case 27:
                    v.x(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, pVar.q(i5));
                    break;
                case 28:
                    v.o(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var);
                    break;
                case 29:
                    z = false;
                    v.D(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 30:
                    z = false;
                    v.q(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 31:
                    z = false;
                    v.y(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 32:
                    z = false;
                    v.z(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 33:
                    z = false;
                    v.A(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 34:
                    z = false;
                    v.B(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, false);
                    break;
                case 35:
                    v.p(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 36:
                    v.t(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 37:
                    v.w(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 38:
                    v.E(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 39:
                    v.v(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 40:
                    v.s(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 41:
                    v.r(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 42:
                    v.n(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 43:
                    v.D(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 44:
                    v.q(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 45:
                    v.y(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 46:
                    v.z(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 47:
                    v.A(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 48:
                    v.B(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, true);
                    break;
                case 49:
                    v.u(iArr[i5], (List) unsafe.getObject(obj, j), aa4Var, pVar.q(i5));
                    break;
                case 50:
                    pVar.W(aa4Var, i7, unsafe.getObject(obj, j), i5);
                    break;
                case 51:
                    if (pVar.v(i7, i5, obj)) {
                        double dDoubleValue = ((Double) bwa.c.l(j, obj)).doubleValue();
                        l lVar3 = (l) aa4Var.b;
                        lVar3.getClass();
                        lVar3.r(i7, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (pVar.v(i7, i5, obj)) {
                        float fFloatValue = ((Float) bwa.c.l(j, obj)).floatValue();
                        l lVar4 = (l) aa4Var.b;
                        lVar4.getClass();
                        lVar4.p(i7, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).C(i7, E(j, obj));
                    }
                    break;
                case 54:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).C(i7, E(j, obj));
                    }
                    break;
                case 55:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).t(i7, D(j, obj));
                    }
                    break;
                case 56:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).r(i7, E(j, obj));
                    }
                    break;
                case 57:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).p(i7, D(j, obj));
                    }
                    break;
                case 58:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).l(i7, ((Boolean) bwa.c.l(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (pVar.v(i7, i5, obj)) {
                        X(i7, unsafe.getObject(obj, j), aa4Var);
                    }
                    break;
                case 60:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).v(i7, (gj6) unsafe.getObject(obj, j), pVar.q(i5));
                    }
                    break;
                case 61:
                    if (pVar.v(i7, i5, obj)) {
                        aa4Var.r(i7, (ByteString) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).A(i7, D(j, obj));
                    }
                    break;
                case 63:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).t(i7, D(j, obj));
                    }
                    break;
                case 64:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).p(i7, D(j, obj));
                    }
                    break;
                case 65:
                    if (pVar.v(i7, i5, obj)) {
                        ((l) aa4Var.b).r(i7, E(j, obj));
                    }
                    break;
                case 66:
                    if (pVar.v(i7, i5, obj)) {
                        int iD = D(j, obj);
                        ((l) aa4Var.b).A(i7, (iD >> 31) ^ (iD << 1));
                    }
                    break;
                case 67:
                    if (pVar.v(i7, i5, obj)) {
                        long jE = E(j, obj);
                        ((l) aa4Var.b).C(i7, (jE << 1) ^ (jE >> 63));
                    }
                    break;
                case 68:
                    if (pVar.v(i7, i5, obj)) {
                        aa4Var.s(i7, unsafe.getObject(obj, j), pVar.q(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        ((y) pVar.l).getClass();
        ((n) obj).unknownFields.e(aa4Var);
    }

    public final void W(aa4 aa4Var, int i2, Object obj, int i3) {
        if (obj != null) {
            Object objP = p(i3);
            this.m.getClass();
            jw jwVar = ((w56) objP).a;
            l lVar = (l) aa4Var.b;
            lVar.getClass();
            Iterator it = ((MapFieldLite) obj).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                lVar.z(i2, 2);
                lVar.B(w56.a(jwVar, entry.getKey(), entry.getValue()));
                Object key = entry.getKey();
                Object value = entry.getValue();
                cl3.b(lVar, (WireFormat$FieldType) jwVar.b, 1, key);
                cl3.b(lVar, (WireFormat$FieldType) jwVar.c, 2, value);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.p69
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                v.k(this.l, obj, obj2);
                return;
            }
            int iU = U(i2);
            long j = 1048575 & iU;
            int i3 = iArr[i2];
            switch (T(iU)) {
                case 0:
                    if (!s(i2, obj2)) {
                        obj3 = obj;
                    } else {
                        yva yvaVar = bwa.c;
                        obj3 = obj;
                        yvaVar.p(obj3, j, yvaVar.g(j, obj2));
                        O(i2, obj3);
                    }
                    break;
                case 1:
                    if (s(i2, obj2)) {
                        yva yvaVar2 = bwa.c;
                        yvaVar2.q(obj, j, yvaVar2.h(j, obj2));
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (s(i2, obj2)) {
                        bwa.o(obj, j, bwa.c.k(j, obj2));
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (s(i2, obj2)) {
                        bwa.o(obj, j, bwa.c.k(j, obj2));
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (s(i2, obj2)) {
                        bwa.n(bwa.c.i(j, obj2), j, obj);
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (s(i2, obj2)) {
                        bwa.o(obj, j, bwa.c.k(j, obj2));
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (s(i2, obj2)) {
                        bwa.n(bwa.c.i(j, obj2), j, obj);
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (s(i2, obj2)) {
                        yva yvaVar3 = bwa.c;
                        yvaVar3.n(obj, j, yvaVar3.d(j, obj2));
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (s(i2, obj2)) {
                        bwa.p(obj, j, bwa.c.l(j, obj2));
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    x(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (s(i2, obj2)) {
                        bwa.p(obj, j, bwa.c.l(j, obj2));
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (s(i2, obj2)) {
                        bwa.n(bwa.c.i(j, obj2), j, obj);
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (s(i2, obj2)) {
                        bwa.n(bwa.c.i(j, obj2), j, obj);
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (s(i2, obj2)) {
                        bwa.n(bwa.c.i(j, obj2), j, obj);
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (s(i2, obj2)) {
                        bwa.o(obj, j, bwa.c.k(j, obj2));
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (s(i2, obj2)) {
                        bwa.n(bwa.c.i(j, obj2), j, obj);
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (s(i2, obj2)) {
                        bwa.o(obj, j, bwa.c.k(j, obj2));
                        O(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    x(i2, obj, obj2);
                    obj3 = obj;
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
                    this.k.getClass();
                    yva yvaVar4 = bwa.c;
                    g45 g45VarMutableCopyWithCapacity = (g45) yvaVar4.l(j, obj);
                    g45 g45Var = (g45) yvaVar4.l(j, obj2);
                    int size = g45VarMutableCopyWithCapacity.size();
                    int size2 = g45Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((o2) g45VarMutableCopyWithCapacity).isModifiable()) {
                            g45VarMutableCopyWithCapacity = g45VarMutableCopyWithCapacity.mutableCopyWithCapacity(size2 + size);
                        }
                        g45VarMutableCopyWithCapacity.addAll(g45Var);
                    }
                    if (size > 0) {
                        g45Var = g45VarMutableCopyWithCapacity;
                    }
                    bwa.p(obj, j, g45Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = v.a;
                    yva yvaVar5 = bwa.c;
                    Object objL = yvaVar5.l(j, obj);
                    Object objL2 = yvaVar5.l(j, obj2);
                    this.m.getClass();
                    bwa.p(obj, j, g66.a(objL, objL2));
                    obj3 = obj;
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
                    if (v(i3, i2, obj2)) {
                        bwa.p(obj, j, bwa.c.l(j, obj2));
                        P(i3, i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    y(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (v(i3, i2, obj2)) {
                        bwa.p(obj, j, bwa.c.l(j, obj2));
                        P(i3, i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    y(i2, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i2 += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0091 A[SYNTHETIC] */
    @Override // defpackage.p69
    public final void b(Object obj) {
        if (u(obj)) {
            if (obj instanceof n) {
                n nVar = (n) obj;
                nVar.j(Integer.MAX_VALUE);
                nVar.memoizedHashCode = 0;
                nVar.g();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iU = U(i2);
                long j = 1048575 & iU;
                int iT = T(iU);
                if (iT != 9) {
                    if (iT != 60 && iT != 68) {
                        switch (iT) {
                            case 17:
                                if (s(i2, obj)) {
                                    q(i2).b(o.getObject(obj, j));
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
                                this.k.getClass();
                                ((o2) ((g45) bwa.c.l(j, obj))).makeImmutable();
                                break;
                            case 50:
                                Unsafe unsafe = o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((MapFieldLite) object).makeImmutable();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (v(iArr[i2], i2, obj)) {
                        q(i2).b(o.getObject(obj, j));
                    }
                } else if (s(i2, obj)) {
                    q(i2).b(o.getObject(obj, j));
                }
            }
            ((y) this.l).getClass();
            x xVar = ((n) obj).unknownFields;
            if (xVar.e) {
                xVar.e = false;
            }
        }
    }

    @Override // defpackage.p69
    public final n c() {
        this.j.getClass();
        return ((n) this.e).h();
    }

    @Override // defpackage.p69
    public final boolean d(Object obj) {
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.f222h) {
            int i7 = this.g[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int iU = U(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = o.getInt(obj, i10);
                }
                i3 = i5;
                i2 = i10;
            } else {
                int i12 = i5;
                i2 = i4;
                i3 = i12;
            }
            if ((268435456 & iU) == 0 || t(obj, i7, i2, i3, i11)) {
                int iT = T(iU);
                if (iT == 9 || iT == 17) {
                    if (t(obj, i7, i2, i3, i11)) {
                        if (!q(i7).d(bwa.c.l(iU & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3;
                } else {
                    if (iT != 27) {
                        if (iT == 60 || iT == 68) {
                            if (v(i8, i7, obj)) {
                                if (!q(i7).d(bwa.c.l(iU & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i6++;
                            i4 = i2;
                            i5 = i3;
                        } else if (iT != 49) {
                            if (iT != 50) {
                                continue;
                            } else {
                                Object objL = bwa.c.l(iU & 1048575, obj);
                                this.m.getClass();
                                MapFieldLite mapFieldLite = (MapFieldLite) objL;
                                if (!mapFieldLite.isEmpty() && ((WireFormat$FieldType) ((w56) p(i7)).a.c).getJavaType() == WireFormat$JavaType.MESSAGE) {
                                    p69 p69VarA = null;
                                    for (Object obj2 : mapFieldLite.values()) {
                                        if (p69VarA == null) {
                                            p69VarA = ib8.c.a(obj2.getClass());
                                        }
                                        if (!p69VarA.d(obj2)) {
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i2;
                            i5 = i3;
                        }
                    }
                    List list = (List) bwa.c.l(iU & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        p69 p69VarQ = q(i7);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (p69VarQ.d(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.p69
    public final void e(Object obj, aa4 aa4Var) {
        aa4Var.getClass();
        l lVar = (l) aa4Var.b;
        if (Writer$FieldOrder.ASCENDING != Writer$FieldOrder.DESCENDING) {
            V(obj, aa4Var);
            return;
        }
        ((y) this.l).getClass();
        ((n) obj).unknownFields.e(aa4Var);
        int[] iArr = this.a;
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iU = U(length);
            int i2 = iArr[length];
            switch (T(iU)) {
                case 0:
                    if (s(length, obj)) {
                        double dG = bwa.c.g(iU & 1048575, obj);
                        lVar.getClass();
                        lVar.r(i2, Double.doubleToRawLongBits(dG));
                    }
                    break;
                case 1:
                    if (s(length, obj)) {
                        float fH = bwa.c.h(iU & 1048575, obj);
                        lVar.getClass();
                        lVar.p(i2, Float.floatToRawIntBits(fH));
                    }
                    break;
                case 2:
                    if (s(length, obj)) {
                        lVar.C(i2, bwa.c.k(iU & 1048575, obj));
                    }
                    break;
                case 3:
                    if (s(length, obj)) {
                        lVar.C(i2, bwa.c.k(iU & 1048575, obj));
                    }
                    break;
                case 4:
                    if (s(length, obj)) {
                        lVar.t(i2, bwa.c.i(iU & 1048575, obj));
                    }
                    break;
                case 5:
                    if (s(length, obj)) {
                        lVar.r(i2, bwa.c.k(iU & 1048575, obj));
                    }
                    break;
                case 6:
                    if (s(length, obj)) {
                        lVar.p(i2, bwa.c.i(iU & 1048575, obj));
                    }
                    break;
                case 7:
                    if (s(length, obj)) {
                        lVar.l(i2, bwa.c.d(iU & 1048575, obj));
                    }
                    break;
                case 8:
                    if (s(length, obj)) {
                        X(i2, bwa.c.l(iU & 1048575, obj), aa4Var);
                    }
                    break;
                case 9:
                    if (s(length, obj)) {
                        lVar.v(i2, (gj6) bwa.c.l(iU & 1048575, obj), q(length));
                    }
                    break;
                case 10:
                    if (s(length, obj)) {
                        aa4Var.r(i2, (ByteString) bwa.c.l(iU & 1048575, obj));
                    }
                    break;
                case 11:
                    if (s(length, obj)) {
                        lVar.A(i2, bwa.c.i(iU & 1048575, obj));
                    }
                    break;
                case 12:
                    if (s(length, obj)) {
                        lVar.t(i2, bwa.c.i(iU & 1048575, obj));
                    }
                    break;
                case 13:
                    if (s(length, obj)) {
                        lVar.p(i2, bwa.c.i(iU & 1048575, obj));
                    }
                    break;
                case 14:
                    if (s(length, obj)) {
                        lVar.r(i2, bwa.c.k(iU & 1048575, obj));
                    }
                    break;
                case 15:
                    if (s(length, obj)) {
                        int i3 = bwa.c.i(iU & 1048575, obj);
                        lVar.A(i2, (i3 >> 31) ^ (i3 << 1));
                    }
                    break;
                case 16:
                    if (s(length, obj)) {
                        long jK = bwa.c.k(iU & 1048575, obj);
                        lVar.C(i2, (jK >> 63) ^ (jK << 1));
                    }
                    break;
                case 17:
                    if (s(length, obj)) {
                        aa4Var.s(i2, bwa.c.l(iU & 1048575, obj), q(length));
                    }
                    break;
                case 18:
                    v.p(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 19:
                    v.t(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 20:
                    v.w(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 21:
                    v.E(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 22:
                    v.v(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 23:
                    v.s(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 24:
                    v.r(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 25:
                    v.n(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 26:
                    v.C(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var);
                    break;
                case 27:
                    v.x(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, q(length));
                    break;
                case 28:
                    v.o(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var);
                    break;
                case 29:
                    v.D(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 30:
                    v.q(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 31:
                    v.y(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 32:
                    v.z(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 33:
                    v.A(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 34:
                    v.B(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, false);
                    break;
                case 35:
                    v.p(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 36:
                    v.t(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 37:
                    v.w(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 38:
                    v.E(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 39:
                    v.v(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 40:
                    v.s(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 41:
                    v.r(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 42:
                    v.n(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 43:
                    v.D(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 44:
                    v.q(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 45:
                    v.y(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 46:
                    v.z(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 47:
                    v.A(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 48:
                    v.B(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, true);
                    break;
                case 49:
                    v.u(iArr[length], (List) bwa.c.l(iU & 1048575, obj), aa4Var, q(length));
                    break;
                case 50:
                    W(aa4Var, i2, bwa.c.l(iU & 1048575, obj), length);
                    break;
                case 51:
                    if (v(i2, length, obj)) {
                        double dDoubleValue = ((Double) bwa.c.l(iU & 1048575, obj)).doubleValue();
                        lVar.getClass();
                        lVar.r(i2, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (v(i2, length, obj)) {
                        float fFloatValue = ((Float) bwa.c.l(iU & 1048575, obj)).floatValue();
                        lVar.getClass();
                        lVar.p(i2, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (v(i2, length, obj)) {
                        lVar.C(i2, E(iU & 1048575, obj));
                    }
                    break;
                case 54:
                    if (v(i2, length, obj)) {
                        lVar.C(i2, E(iU & 1048575, obj));
                    }
                    break;
                case 55:
                    if (v(i2, length, obj)) {
                        lVar.t(i2, D(iU & 1048575, obj));
                    }
                    break;
                case 56:
                    if (v(i2, length, obj)) {
                        lVar.r(i2, E(iU & 1048575, obj));
                    }
                    break;
                case 57:
                    if (v(i2, length, obj)) {
                        lVar.p(i2, D(iU & 1048575, obj));
                    }
                    break;
                case 58:
                    if (v(i2, length, obj)) {
                        lVar.l(i2, ((Boolean) bwa.c.l(iU & 1048575, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (v(i2, length, obj)) {
                        X(i2, bwa.c.l(iU & 1048575, obj), aa4Var);
                    }
                    break;
                case 60:
                    if (v(i2, length, obj)) {
                        lVar.v(i2, (gj6) bwa.c.l(iU & 1048575, obj), q(length));
                    }
                    break;
                case 61:
                    if (v(i2, length, obj)) {
                        aa4Var.r(i2, (ByteString) bwa.c.l(iU & 1048575, obj));
                    }
                    break;
                case 62:
                    if (v(i2, length, obj)) {
                        lVar.A(i2, D(iU & 1048575, obj));
                    }
                    break;
                case 63:
                    if (v(i2, length, obj)) {
                        lVar.t(i2, D(iU & 1048575, obj));
                    }
                    break;
                case 64:
                    if (v(i2, length, obj)) {
                        lVar.p(i2, D(iU & 1048575, obj));
                    }
                    break;
                case 65:
                    if (v(i2, length, obj)) {
                        lVar.r(i2, E(iU & 1048575, obj));
                    }
                    break;
                case 66:
                    if (v(i2, length, obj)) {
                        int iD = D(iU & 1048575, obj);
                        lVar.A(i2, (iD >> 31) ^ (iD << 1));
                    }
                    break;
                case 67:
                    if (v(i2, length, obj)) {
                        long jE = E(iU & 1048575, obj);
                        lVar.C(i2, (jE >> 63) ^ (jE << 1));
                    }
                    break;
                case 68:
                    if (v(i2, length, obj)) {
                        aa4Var.s(i2, bwa.c.l(iU & 1048575, obj), q(length));
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // defpackage.p69
    public final boolean f(n nVar, n nVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            boolean zL = true;
            if (i2 >= length) {
                y yVar = (y) this.l;
                yVar.getClass();
                x xVar = nVar.unknownFields;
                yVar.getClass();
                if (!xVar.equals(nVar2.unknownFields)) {
                    break;
                }
                return true;
            }
            int iU = U(i2);
            long j = iU & 1048575;
            switch (T(iU)) {
                case 0:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar = bwa.c;
                        if (Double.doubleToLongBits(yvaVar.g(j, nVar)) != Double.doubleToLongBits(yvaVar.g(j, nVar2))) {
                            zL = false;
                        }
                    }
                    break;
                case 1:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar2 = bwa.c;
                        if (Float.floatToIntBits(yvaVar2.h(j, nVar)) != Float.floatToIntBits(yvaVar2.h(j, nVar2))) {
                            zL = false;
                        }
                    }
                    break;
                case 2:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar3 = bwa.c;
                        if (yvaVar3.k(j, nVar) != yvaVar3.k(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 3:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar4 = bwa.c;
                        if (yvaVar4.k(j, nVar) != yvaVar4.k(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 4:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar5 = bwa.c;
                        if (yvaVar5.i(j, nVar) != yvaVar5.i(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 5:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar6 = bwa.c;
                        if (yvaVar6.k(j, nVar) != yvaVar6.k(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 6:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar7 = bwa.c;
                        if (yvaVar7.i(j, nVar) != yvaVar7.i(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 7:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar8 = bwa.c;
                        if (yvaVar8.d(j, nVar) != yvaVar8.d(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 8:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar9 = bwa.c;
                        if (!v.l(yvaVar9.l(j, nVar), yvaVar9.l(j, nVar2))) {
                            zL = false;
                        }
                    }
                    break;
                case 9:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar10 = bwa.c;
                        if (!v.l(yvaVar10.l(j, nVar), yvaVar10.l(j, nVar2))) {
                            zL = false;
                        }
                    }
                    break;
                case 10:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar11 = bwa.c;
                        if (!v.l(yvaVar11.l(j, nVar), yvaVar11.l(j, nVar2))) {
                            zL = false;
                        }
                    }
                    break;
                case 11:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar12 = bwa.c;
                        if (yvaVar12.i(j, nVar) != yvaVar12.i(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 12:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar13 = bwa.c;
                        if (yvaVar13.i(j, nVar) != yvaVar13.i(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 13:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar14 = bwa.c;
                        if (yvaVar14.i(j, nVar) != yvaVar14.i(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 14:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar15 = bwa.c;
                        if (yvaVar15.k(j, nVar) != yvaVar15.k(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 15:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar16 = bwa.c;
                        if (yvaVar16.i(j, nVar) != yvaVar16.i(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 16:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar17 = bwa.c;
                        if (yvaVar17.k(j, nVar) != yvaVar17.k(j, nVar2)) {
                            zL = false;
                        }
                    }
                    break;
                case 17:
                    if (!k(nVar, nVar2, i2)) {
                        zL = false;
                    } else {
                        yva yvaVar18 = bwa.c;
                        if (!v.l(yvaVar18.l(j, nVar), yvaVar18.l(j, nVar2))) {
                            zL = false;
                        }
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
                    yva yvaVar19 = bwa.c;
                    zL = v.l(yvaVar19.l(j, nVar), yvaVar19.l(j, nVar2));
                    break;
                case 50:
                    yva yvaVar20 = bwa.c;
                    zL = v.l(yvaVar20.l(j, nVar), yvaVar20.l(j, nVar2));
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
                    long j2 = iArr[i2 + 2] & 1048575;
                    yva yvaVar21 = bwa.c;
                    if (yvaVar21.i(j2, nVar) != yvaVar21.i(j2, nVar2) || !v.l(yvaVar21.l(j, nVar), yvaVar21.l(j, nVar2))) {
                        zL = false;
                    }
                    break;
            }
            if (zL) {
                i2 += 3;
            }
        }
        return false;
    }

    @Override // defpackage.p69
    public final void g(Object obj, byte[] bArr, int i2, int i3, gy gyVar) {
        G(obj, bArr, i2, i3, 0, gyVar);
    }

    /* JADX WARN: Code duplicated, block: B:221:0x07c2 A[Catch: all -> 0x00f6, TryCatch #11 {all -> 0x00f6, blocks: (B:64:0x00e1, B:219:0x07bd, B:221:0x07c2, B:222:0x07c7, B:68:0x00fd, B:69:0x0116, B:70:0x012f, B:71:0x0149, B:72:0x0163, B:74:0x0173, B:77:0x017a, B:79:0x0183, B:80:0x0192, B:81:0x01ab, B:82:0x01bb, B:83:0x01d1, B:84:0x01d9, B:85:0x01f2, B:86:0x020d, B:87:0x0228, B:88:0x0242, B:89:0x025c, B:90:0x0276, B:91:0x0291, B:94:0x02ad, B:109:0x02ef, B:111:0x0301, B:112:0x0314, B:113:0x0327, B:162:0x04ac, B:163:0x04bc, B:166:0x04d5, B:175:0x04f7, B:177:0x04ff, B:178:0x0515, B:179:0x052b, B:180:0x0541, B:181:0x0557, B:182:0x056d, B:183:0x0583, B:184:0x0599, B:185:0x05af, B:186:0x05ca, B:187:0x05e6, B:188:0x0602, B:189:0x061e, B:190:0x063a, B:192:0x0652, B:195:0x0659, B:197:0x0660, B:198:0x066b, B:199:0x0686, B:200:0x069c, B:201:0x06b7, B:202:0x06c5, B:203:0x06e3, B:204:0x0700, B:205:0x071d, B:206:0x0739, B:207:0x0755, B:208:0x0771, B:209:0x0790, B:210:0x07a5, B:214:0x07b0), top: B:252:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:226:0x07d0 A[LOOP:3: B:225:0x07ce->B:226:0x07d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:228:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:233:0x07f7 A[LOOP:2: B:232:0x07f5->B:233:0x07f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:235:0x0808  */
    /* JADX WARN: Code duplicated, block: B:289:0x07cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.p69
    public final void h(Object obj, i iVar, lh3 lh3Var) throws Throwable {
        w wVar;
        Object objN;
        x xVar;
        n nVar;
        w wVar2;
        Object objN2;
        Object obj2;
        i iVar2;
        Object obj3;
        w wVar3;
        p pVar;
        Object objN3;
        i iVar3;
        Object obj4;
        this = this;
        i iVar4 = iVar;
        lh3 lh3Var2 = lh3Var;
        lh3Var2.getClass();
        l(obj);
        w wVar4 = this.l;
        int[] iArr = this.g;
        int i2 = this.f223i;
        int i3 = this.f222h;
        Object objA = null;
        while (true) {
            try {
                int iA = iVar4.a();
                int iQ = (iA < this.c || iA > this.d) ? -1 : this.Q(iA, 0);
                if (iQ >= 0) {
                    wVar2 = wVar4;
                    obj2 = obj;
                    try {
                        int iU = this.U(iQ);
                        try {
                            try {
                                int iT = T(iU);
                                ju5 ju5Var = this.k;
                                switch (iT) {
                                    case 0:
                                        obj3 = obj2;
                                        wVar3 = wVar2;
                                        pVar = this;
                                        i iVar5 = iVar4;
                                        long jC = C(iU);
                                        iVar5.w(1);
                                        try {
                                            iVar2 = iVar;
                                            bwa.c.p(obj3, jC, iVar5.a.k());
                                            pVar.O(iQ, obj3);
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                            iVar2 = iVar;
                                            wVar3.getClass();
                                            if (objA == null) {
                                                objA = wVar3.a(obj3);
                                            }
                                            if (!wVar3.b(0, iVar2, objA)) {
                                                objN3 = objA;
                                                while (i3 < i2) {
                                                    objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                    i3++;
                                                    pVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    xVar = (x) objN3;
                                                    nVar = (n) obj;
                                                    nVar.unknownFields = xVar;
                                                }
                                                return;
                                            }
                                        }
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 1:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC2 = C(iU);
                                        iVar3.w(5);
                                        bwa.c.q(obj2, jC2, iVar3.a.o());
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 2:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC3 = C(iU);
                                        iVar3.w(0);
                                        bwa.o(obj2, jC3, iVar3.a.q());
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 3:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC4 = C(iU);
                                        iVar3.w(0);
                                        bwa.o(obj2, jC4, iVar3.a.z());
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 4:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC5 = C(iU);
                                        iVar3.w(0);
                                        bwa.n(iVar3.a.p(), jC5, obj2);
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 5:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC6 = C(iU);
                                        iVar3.w(1);
                                        bwa.o(obj2, jC6, iVar3.a.n());
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 6:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC7 = C(iU);
                                        iVar3.w(5);
                                        bwa.n(iVar3.a.m(), jC7, obj2);
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 7:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC8 = C(iU);
                                        iVar3.w(0);
                                        bwa.c.n(obj2, jC8, iVar3.a.i());
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 8:
                                        wVar3 = wVar2;
                                        p pVar2 = this;
                                        iVar3 = iVar4;
                                        pVar2.L(iU, iVar3, obj2);
                                        pVar2.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 9:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        p pVar3 = this;
                                        gj6 gj6Var = (gj6) pVar3.z(iQ, obj2);
                                        p69 p69VarQ = pVar3.q(iQ);
                                        iVar3.w(2);
                                        iVar3.c(gj6Var, p69VarQ, lh3Var2);
                                        pVar3.R(iQ, obj2, gj6Var);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 10:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        bwa.p(obj2, C(iU), iVar3.e());
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 11:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC9 = C(iU);
                                        iVar3.w(0);
                                        bwa.n(iVar3.a.y(), jC9, obj2);
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 12:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        p pVar4 = this;
                                        iVar3.w(0);
                                        int iL = iVar3.a.l();
                                        z35 z35VarO = pVar4.o(iQ);
                                        if (z35VarO == null || z35VarO.isInRange(iL)) {
                                            bwa.n(iL, C(iU), obj2);
                                            pVar4.O(iQ, obj2);
                                        } else {
                                            objA = v.m(obj2, iA, iL, objA, wVar3);
                                        }
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 13:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC10 = C(iU);
                                        iVar3.w(5);
                                        bwa.n(iVar3.a.r(), jC10, obj2);
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 14:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC11 = C(iU);
                                        iVar3.w(1);
                                        bwa.o(obj2, jC11, iVar3.a.s());
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 15:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC12 = C(iU);
                                        iVar3.w(0);
                                        bwa.n(iVar3.a.t(), jC12, obj2);
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 16:
                                        wVar3 = wVar2;
                                        iVar3 = iVar4;
                                        long jC13 = C(iU);
                                        iVar3.w(0);
                                        bwa.o(obj2, jC13, iVar3.a.u());
                                        this.O(iQ, obj2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 17:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        p pVar5 = this;
                                        gj6 gj6Var2 = (gj6) pVar5.z(iQ, obj2);
                                        p69 p69VarQ2 = pVar5.q(iQ);
                                        iVar3.w(3);
                                        iVar3.b(gj6Var2, p69VarQ2, lh3Var2);
                                        pVar5.R(iQ, obj2, gj6Var2);
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 18:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        long jC14 = C(iU);
                                        ju5Var.getClass();
                                        iVar3.g(ju5.a(jC14, obj2));
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 19:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        long jC15 = C(iU);
                                        ju5Var.getClass();
                                        iVar3.l(ju5.a(jC15, obj2));
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 20:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        long jC16 = C(iU);
                                        ju5Var.getClass();
                                        iVar3.n(ju5.a(jC16, obj2));
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 21:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        long jC17 = C(iU);
                                        ju5Var.getClass();
                                        iVar3.u(ju5.a(jC17, obj2));
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 22:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        long jC18 = C(iU);
                                        ju5Var.getClass();
                                        iVar3.m(ju5.a(jC18, obj2));
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 23:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        long jC19 = C(iU);
                                        ju5Var.getClass();
                                        iVar3.k(ju5.a(jC19, obj2));
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 24:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        long jC20 = C(iU);
                                        ju5Var.getClass();
                                        iVar3.j(ju5.a(jC20, obj2));
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 25:
                                        iVar3 = iVar4;
                                        wVar3 = wVar2;
                                        long jC21 = C(iU);
                                        ju5Var.getClass();
                                        iVar3.d(ju5.a(jC21, obj2));
                                        iVar2 = iVar3;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 26:
                                        iVar3 = iVar4;
                                        obj3 = obj2;
                                        wVar3 = wVar2;
                                        pVar = this;
                                        try {
                                            pVar.M(iU, iVar3, obj3);
                                            iVar2 = iVar3;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                            iVar2 = iVar3;
                                            wVar3.getClass();
                                            if (objA == null) {
                                                objA = wVar3.a(obj3);
                                            }
                                            if (!wVar3.b(0, iVar2, objA)) {
                                                objN3 = objA;
                                                while (i3 < i2) {
                                                    objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                    i3++;
                                                    pVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    xVar = (x) objN3;
                                                    nVar = (n) obj;
                                                    nVar.unknownFields = xVar;
                                                }
                                                return;
                                            }
                                        }
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 27:
                                        iVar2 = iVar4;
                                        obj3 = obj2;
                                        wVar3 = wVar2;
                                        pVar = this;
                                        try {
                                            try {
                                                this.K(obj3, iU, iVar4, pVar.q(iQ), lh3Var);
                                                iVar3 = iVar4;
                                                iVar2 = iVar3;
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                                pVar = this;
                                                iVar2 = iVar4;
                                                wVar3.getClass();
                                                if (objA == null) {
                                                    objA = wVar3.a(obj3);
                                                }
                                                if (!wVar3.b(0, iVar2, objA)) {
                                                    objN3 = objA;
                                                    while (i3 < i2) {
                                                        objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                        i3++;
                                                        pVar = this;
                                                        obj3 = obj;
                                                    }
                                                    if (objN3 != null) {
                                                        xVar = (x) objN3;
                                                        nVar = (n) obj;
                                                        nVar.unknownFields = xVar;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                wVar = wVar3;
                                                objN = objA;
                                                while (i3 < i2) {
                                                    objN = n(obj, iArr[i3], objN, wVar, obj);
                                                    i3++;
                                                }
                                                if (objN != null) {
                                                    ((y) wVar).getClass();
                                                    ((n) obj).unknownFields = (x) objN;
                                                }
                                                throw th;
                                            }
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                        }
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 28:
                                        iVar2 = iVar4;
                                        wVar3 = wVar2;
                                        long jC22 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.f(ju5.a(jC22, obj2));
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 29:
                                        iVar2 = iVar4;
                                        obj3 = obj2;
                                        wVar3 = wVar2;
                                        pVar = this;
                                        try {
                                            long jC23 = C(iU);
                                            ju5Var.getClass();
                                            iVar2.t(ju5.a(jC23, obj3));
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                            wVar3.getClass();
                                            if (objA == null) {
                                                objA = wVar3.a(obj3);
                                            }
                                            if (!wVar3.b(0, iVar2, objA)) {
                                                objN3 = objA;
                                                while (i3 < i2) {
                                                    objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                    i3++;
                                                    pVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    xVar = (x) objN3;
                                                    nVar = (n) obj;
                                                    nVar.unknownFields = xVar;
                                                }
                                                return;
                                            }
                                        }
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 30:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        pVar = this;
                                        try {
                                            long jC24 = C(iU);
                                            try {
                                                ju5Var.getClass();
                                                g45 g45VarA = ju5.a(jC24, obj2);
                                                iVar2.h(g45VarA);
                                                obj4 = obj2;
                                                Object obj5 = objA;
                                                try {
                                                    objA = v.j(obj4, iA, g45VarA, pVar.o(iQ), obj5, wVar);
                                                    wVar3 = wVar;
                                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                                    objA = obj5;
                                                    wVar3 = wVar;
                                                    obj3 = obj4;
                                                    wVar3.getClass();
                                                    if (objA == null) {
                                                        objA = wVar3.a(obj3);
                                                    }
                                                    if (!wVar3.b(0, iVar2, objA)) {
                                                        objN3 = objA;
                                                        while (i3 < i2) {
                                                            objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                            i3++;
                                                            pVar = this;
                                                            obj3 = obj;
                                                        }
                                                        if (objN3 != null) {
                                                            xVar = (x) objN3;
                                                            nVar = (n) obj;
                                                            nVar.unknownFields = xVar;
                                                        }
                                                        return;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    objA = obj5;
                                                    wVar3 = wVar;
                                                    wVar = wVar3;
                                                    objN = objA;
                                                    while (i3 < i2) {
                                                        objN = n(obj, iArr[i3], objN, wVar, obj);
                                                        i3++;
                                                    }
                                                    if (objN != null) {
                                                        ((y) wVar).getClass();
                                                        ((n) obj).unknownFields = (x) objN;
                                                    }
                                                    throw th;
                                                }
                                                wVar4 = wVar3;
                                                iVar4 = iVar2;
                                                lh3Var2 = lh3Var;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                wVar3 = wVar;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            objN = objA;
                                            while (i3 < i2) {
                                                objN = n(obj, iArr[i3], objN, wVar, obj);
                                                i3++;
                                            }
                                            if (objN != null) {
                                                ((y) wVar).getClass();
                                                ((n) obj).unknownFields = (x) objN;
                                            }
                                            throw th;
                                        }
                                        break;
                                    case 31:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC25 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.o(ju5.a(jC25, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 32:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC26 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.p(ju5.a(jC26, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 33:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC27 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.q(ju5.a(jC27, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 34:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC28 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.r(ju5.a(jC28, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 35:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC29 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.g(ju5.a(jC29, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 36:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC30 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.l(ju5.a(jC30, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 37:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC31 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.n(ju5.a(jC31, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 38:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC32 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.u(ju5.a(jC32, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 39:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC33 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.m(ju5.a(jC33, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 40:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC34 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.k(ju5.a(jC34, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 41:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC35 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.j(ju5.a(jC35, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 42:
                                        iVar2 = iVar4;
                                        wVar = wVar2;
                                        long jC36 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.d(ju5.a(jC36, obj2));
                                        wVar3 = wVar;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 43:
                                        iVar2 = iVar4;
                                        obj3 = obj2;
                                        wVar = wVar2;
                                        pVar = this;
                                        try {
                                            try {
                                                long jC37 = C(iU);
                                                ju5Var.getClass();
                                                iVar2.t(ju5.a(jC37, obj3));
                                                wVar3 = wVar;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                objN = objA;
                                                while (i3 < i2) {
                                                    objN = n(obj, iArr[i3], objN, wVar, obj);
                                                    i3++;
                                                }
                                                if (objN != null) {
                                                    ((y) wVar).getClass();
                                                    ((n) obj).unknownFields = (x) objN;
                                                }
                                                throw th;
                                            }
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                            wVar3 = wVar;
                                            wVar3.getClass();
                                            if (objA == null) {
                                                objA = wVar3.a(obj3);
                                            }
                                            if (!wVar3.b(0, iVar2, objA)) {
                                                objN3 = objA;
                                                while (i3 < i2) {
                                                    objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                    i3++;
                                                    pVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    xVar = (x) objN3;
                                                    nVar = (n) obj;
                                                    nVar.unknownFields = xVar;
                                                }
                                                return;
                                            }
                                        }
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 44:
                                        iVar2 = iVar4;
                                        wVar3 = wVar2;
                                        pVar = this;
                                        try {
                                            long jC38 = C(iU);
                                            try {
                                                ju5Var.getClass();
                                                g45 g45VarA2 = ju5.a(jC38, obj2);
                                                iVar2.h(g45VarA2);
                                                Object obj6 = objA;
                                                wVar4 = wVar3;
                                                try {
                                                    objA = v.j(obj2, iA, g45VarA2, pVar.o(iQ), obj6, wVar4);
                                                    wVar = wVar4;
                                                    wVar3 = wVar;
                                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                                    objA = obj6;
                                                    obj3 = obj2;
                                                    wVar3 = wVar4;
                                                    wVar3.getClass();
                                                    if (objA == null) {
                                                        objA = wVar3.a(obj3);
                                                    }
                                                    if (!wVar3.b(0, iVar2, objA)) {
                                                        objN3 = objA;
                                                        while (i3 < i2) {
                                                            objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                            i3++;
                                                            pVar = this;
                                                            obj3 = obj;
                                                        }
                                                        if (objN3 != null) {
                                                            xVar = (x) objN3;
                                                            nVar = (n) obj;
                                                            nVar.unknownFields = xVar;
                                                        }
                                                        return;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    objA = obj6;
                                                    wVar = wVar4;
                                                    objN = objA;
                                                    while (i3 < i2) {
                                                        objN = n(obj, iArr[i3], objN, wVar, obj);
                                                        i3++;
                                                    }
                                                    if (objN != null) {
                                                        ((y) wVar).getClass();
                                                        ((n) obj).unknownFields = (x) objN;
                                                    }
                                                    throw th;
                                                }
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                                obj3 = obj2;
                                                wVar = wVar3;
                                                wVar3 = wVar;
                                                wVar3.getClass();
                                                if (objA == null) {
                                                    objA = wVar3.a(obj3);
                                                }
                                                if (!wVar3.b(0, iVar2, objA)) {
                                                    objN3 = objA;
                                                    while (i3 < i2) {
                                                        objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                        i3++;
                                                        pVar = this;
                                                        obj3 = obj;
                                                    }
                                                    if (objN3 != null) {
                                                        xVar = (x) objN3;
                                                        nVar = (n) obj;
                                                        nVar.unknownFields = xVar;
                                                    }
                                                    return;
                                                }
                                                wVar4 = wVar3;
                                                iVar4 = iVar2;
                                                lh3Var2 = lh3Var;
                                                break;
                                            }
                                            wVar4 = wVar3;
                                            iVar4 = iVar2;
                                            lh3Var2 = lh3Var;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            wVar = wVar3;
                                            objN = objA;
                                            while (i3 < i2) {
                                                objN = n(obj, iArr[i3], objN, wVar, obj);
                                                i3++;
                                            }
                                            if (objN != null) {
                                                ((y) wVar).getClass();
                                                ((n) obj).unknownFields = (x) objN;
                                            }
                                            throw th;
                                        }
                                        break;
                                    case 45:
                                        iVar2 = iVar4;
                                        wVar3 = wVar2;
                                        obj4 = obj2;
                                        long jC39 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.o(ju5.a(jC39, obj4));
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 46:
                                        iVar2 = iVar4;
                                        wVar3 = wVar2;
                                        obj4 = obj2;
                                        long jC40 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.p(ju5.a(jC40, obj4));
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 47:
                                        iVar2 = iVar4;
                                        wVar3 = wVar2;
                                        obj4 = obj2;
                                        long jC41 = C(iU);
                                        ju5Var.getClass();
                                        iVar2.q(ju5.a(jC41, obj4));
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 48:
                                        iVar2 = iVar4;
                                        wVar3 = wVar2;
                                        pVar = this;
                                        obj4 = obj2;
                                        try {
                                            long jC42 = C(iU);
                                            ju5Var.getClass();
                                            iVar2.r(ju5.a(jC42, obj4));
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                                            obj3 = obj4;
                                            wVar3.getClass();
                                            if (objA == null) {
                                                objA = wVar3.a(obj3);
                                            }
                                            if (!wVar3.b(0, iVar2, objA)) {
                                                objN3 = objA;
                                                while (i3 < i2) {
                                                    objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                    i3++;
                                                    pVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    xVar = (x) objN3;
                                                    nVar = (n) obj;
                                                    nVar.unknownFields = xVar;
                                                }
                                                return;
                                            }
                                        }
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 49:
                                        wVar3 = wVar2;
                                        try {
                                            obj3 = obj;
                                            try {
                                                this.J(obj3, C(iU), iVar, this.q(iQ), lh3Var);
                                                obj4 = obj3;
                                                iVar2 = iVar;
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused11) {
                                                pVar = this;
                                                iVar2 = iVar;
                                                wVar3.getClass();
                                                if (objA == null) {
                                                    objA = wVar3.a(obj3);
                                                }
                                                if (!wVar3.b(0, iVar2, objA)) {
                                                    objN3 = objA;
                                                    while (i3 < i2) {
                                                        objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                        i3++;
                                                        pVar = this;
                                                        obj3 = obj;
                                                    }
                                                    if (objN3 != null) {
                                                        xVar = (x) objN3;
                                                        nVar = (n) obj;
                                                        nVar.unknownFields = xVar;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                wVar = wVar3;
                                                objN = objA;
                                                while (i3 < i2) {
                                                    objN = n(obj, iArr[i3], objN, wVar, obj);
                                                    i3++;
                                                }
                                                if (objN != null) {
                                                    ((y) wVar).getClass();
                                                    ((n) obj).unknownFields = (x) objN;
                                                }
                                                throw th;
                                            }
                                            wVar4 = wVar3;
                                            iVar4 = iVar2;
                                            lh3Var2 = lh3Var;
                                        } catch (Throwable th9) {
                                            th = th9;
                                        }
                                        break;
                                    case 50:
                                        wVar3 = wVar2;
                                        try {
                                            this.w(obj2, iQ, this.p(iQ), lh3Var2, iVar);
                                            iVar2 = iVar;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused12) {
                                            obj3 = obj;
                                            iVar2 = iVar;
                                            pVar = this;
                                            wVar3.getClass();
                                            if (objA == null) {
                                                objA = wVar3.a(obj3);
                                            }
                                            if (!wVar3.b(0, iVar2, objA)) {
                                                objN3 = objA;
                                                while (i3 < i2) {
                                                    objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                    i3++;
                                                    pVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    xVar = (x) objN3;
                                                    nVar = (n) obj;
                                                    nVar.unknownFields = xVar;
                                                }
                                                return;
                                            }
                                        }
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 51:
                                        wVar3 = wVar2;
                                        long jC43 = C(iU);
                                        iVar4.w(1);
                                        bwa.p(obj2, jC43, Double.valueOf(iVar4.a.k()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 52:
                                        wVar3 = wVar2;
                                        long jC44 = C(iU);
                                        iVar4.w(5);
                                        bwa.p(obj2, jC44, Float.valueOf(iVar4.a.o()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 53:
                                        wVar3 = wVar2;
                                        long jC45 = C(iU);
                                        iVar4.w(0);
                                        bwa.p(obj2, jC45, Long.valueOf(iVar4.a.q()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 54:
                                        wVar3 = wVar2;
                                        long jC46 = C(iU);
                                        iVar4.w(0);
                                        bwa.p(obj2, jC46, Long.valueOf(iVar4.a.z()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 55:
                                        wVar3 = wVar2;
                                        long jC47 = C(iU);
                                        iVar4.w(0);
                                        bwa.p(obj2, jC47, Integer.valueOf(iVar4.a.p()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 56:
                                        wVar3 = wVar2;
                                        long jC48 = C(iU);
                                        iVar4.w(1);
                                        bwa.p(obj2, jC48, Long.valueOf(iVar4.a.n()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 57:
                                        wVar3 = wVar2;
                                        long jC49 = C(iU);
                                        iVar4.w(5);
                                        bwa.p(obj2, jC49, Integer.valueOf(iVar4.a.m()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 58:
                                        wVar3 = wVar2;
                                        long jC50 = C(iU);
                                        iVar4.w(0);
                                        bwa.p(obj2, jC50, Boolean.valueOf(iVar4.a.i()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 59:
                                        wVar3 = wVar2;
                                        this.L(iU, iVar4, obj2);
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 60:
                                        wVar3 = wVar2;
                                        gj6 gj6Var3 = (gj6) this.A(iA, iQ, obj2);
                                        p69 p69VarQ3 = this.q(iQ);
                                        iVar4.w(2);
                                        iVar4.c(gj6Var3, p69VarQ3, lh3Var2);
                                        this.S(iA, obj2, gj6Var3, iQ);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 61:
                                        wVar3 = wVar2;
                                        bwa.p(obj2, C(iU), iVar4.e());
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 62:
                                        wVar3 = wVar2;
                                        long jC51 = C(iU);
                                        iVar4.w(0);
                                        bwa.p(obj2, jC51, Integer.valueOf(iVar4.a.y()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 63:
                                        wVar3 = wVar2;
                                        iVar4.w(0);
                                        int iL2 = iVar4.a.l();
                                        z35 z35VarO2 = this.o(iQ);
                                        if (z35VarO2 == null || z35VarO2.isInRange(iL2)) {
                                            bwa.p(obj2, C(iU), Integer.valueOf(iL2));
                                            this.P(iA, iQ, obj2);
                                        } else {
                                            objA = v.m(obj2, iA, iL2, objA, wVar3);
                                        }
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 64:
                                        wVar3 = wVar2;
                                        long jC52 = C(iU);
                                        iVar4.w(5);
                                        bwa.p(obj2, jC52, Integer.valueOf(iVar4.a.r()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 65:
                                        wVar3 = wVar2;
                                        long jC53 = C(iU);
                                        iVar4.w(1);
                                        bwa.p(obj2, jC53, Long.valueOf(iVar4.a.s()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 66:
                                        wVar3 = wVar2;
                                        long jC54 = C(iU);
                                        iVar4.w(0);
                                        bwa.p(obj2, jC54, Integer.valueOf(iVar4.a.t()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 67:
                                        wVar3 = wVar2;
                                        long jC55 = C(iU);
                                        iVar4.w(0);
                                        bwa.p(obj2, jC55, Long.valueOf(iVar4.a.u()));
                                        this.P(iA, iQ, obj2);
                                        iVar2 = iVar4;
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    case 68:
                                        wVar3 = wVar2;
                                        try {
                                            try {
                                                gj6 gj6Var4 = (gj6) this.A(iA, iQ, obj2);
                                                p69 p69VarQ4 = this.q(iQ);
                                                iVar4.w(3);
                                                iVar4.b(gj6Var4, p69VarQ4, lh3Var2);
                                                this.S(iA, obj2, gj6Var4, iQ);
                                                iVar2 = iVar4;
                                            } catch (Throwable th10) {
                                                th = th10;
                                                wVar = wVar3;
                                                objN = objA;
                                                while (i3 < i2) {
                                                    objN = n(obj, iArr[i3], objN, wVar, obj);
                                                    i3++;
                                                }
                                                if (objN != null) {
                                                    ((y) wVar).getClass();
                                                    ((n) obj).unknownFields = (x) objN;
                                                }
                                                throw th;
                                            }
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused13) {
                                            pVar = this;
                                            iVar2 = iVar4;
                                            obj3 = obj2;
                                            wVar3.getClass();
                                            if (objA == null) {
                                                objA = wVar3.a(obj3);
                                            }
                                            if (!wVar3.b(0, iVar2, objA)) {
                                                objN3 = objA;
                                                while (i3 < i2) {
                                                    objN3 = pVar.n(obj3, iArr[i3], objN3, wVar3, obj);
                                                    i3++;
                                                    pVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    xVar = (x) objN3;
                                                    nVar = (n) obj;
                                                    nVar.unknownFields = xVar;
                                                }
                                                return;
                                            }
                                        }
                                        wVar4 = wVar3;
                                        iVar4 = iVar2;
                                        lh3Var2 = lh3Var;
                                        break;
                                    default:
                                        if (objA == null) {
                                            objA = wVar2.a(obj2);
                                        }
                                        try {
                                            if (!wVar2.b(0, iVar4, objA)) {
                                                objN2 = objA;
                                                while (i3 < i2) {
                                                    w wVar5 = wVar2;
                                                    objN2 = this.n(obj, iArr[i3], objN2, wVar5, obj);
                                                    obj2 = obj;
                                                    i3++;
                                                    wVar2 = wVar5;
                                                }
                                                if (objN2 == null) {
                                                    return;
                                                }
                                                xVar = (x) objN2;
                                                nVar = (n) obj2;
                                            } else {
                                                iVar2 = iVar4;
                                                wVar3 = wVar2;
                                                wVar4 = wVar3;
                                                iVar4 = iVar2;
                                                lh3Var2 = lh3Var;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            wVar3 = wVar2;
                                            wVar = wVar3;
                                            objN = objA;
                                            while (i3 < i2) {
                                                objN = n(obj, iArr[i3], objN, wVar, obj);
                                                i3++;
                                            }
                                            if (objN != null) {
                                                ((y) wVar).getClass();
                                                ((n) obj).unknownFields = (x) objN;
                                            }
                                            throw th;
                                        }
                                        break;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                wVar3 = wVar2;
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused14) {
                            iVar2 = iVar4;
                            obj3 = obj2;
                            wVar3 = wVar2;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        wVar = wVar2;
                        objN = objA;
                        while (i3 < i2) {
                            objN = n(obj, iArr[i3], objN, wVar, obj);
                            i3++;
                        }
                        if (objN != null) {
                            ((y) wVar).getClass();
                            ((n) obj).unknownFields = (x) objN;
                        }
                        throw th;
                    }
                } else {
                    if (iA == Integer.MAX_VALUE) {
                        Object objN4 = objA;
                        while (i3 < i2) {
                            w wVar6 = wVar4;
                            objN4 = this.n(obj, iArr[i3], objN4, wVar6, obj);
                            wVar4 = wVar6;
                            i3++;
                            this = this;
                        }
                        if (objN4 != null) {
                            ((y) wVar4).getClass();
                            xVar = (x) objN4;
                            nVar = (n) obj;
                            break;
                        }
                        return;
                    }
                    try {
                        wVar4.getClass();
                        if (objA == null) {
                            objA = wVar4.a(obj);
                        }
                        if (!wVar4.b(0, iVar4, objA)) {
                            objN2 = objA;
                            while (i3 < i2) {
                                w wVar7 = wVar4;
                                objN2 = n(obj, iArr[i3], objN2, wVar7, obj);
                                i3++;
                                wVar4 = wVar7;
                            }
                            obj2 = obj;
                            if (objN2 == null) {
                                return;
                            }
                            xVar = (x) objN2;
                            nVar = (n) obj2;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        wVar2 = wVar4;
                        wVar = wVar2;
                        objN = objA;
                        while (i3 < i2) {
                            objN = n(obj, iArr[i3], objN, wVar, obj);
                            i3++;
                        }
                        if (objN != null) {
                            ((y) wVar).getClass();
                            ((n) obj).unknownFields = (x) objN;
                        }
                        throw th;
                    }
                }
            } catch (Throwable th15) {
                th = th15;
            }
        }
        nVar.unknownFields = xVar;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0385  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c4  */
    @Override // defpackage.p69
    public final int i(n nVar) {
        int i2;
        int iG;
        int iG2;
        int iG3;
        int i3;
        int iG4;
        int i4;
        int iG5;
        int iG6;
        int iC;
        int iG7;
        int iA;
        int iC2;
        int iG8;
        int size;
        int i5;
        int iG9;
        int iG10;
        int size2;
        int iG11;
        int iH;
        int i6;
        int iA2;
        int iG12;
        int iH2;
        p pVar = this;
        n nVar2 = nVar;
        Unsafe unsafe = o;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int iC3 = 0;
        while (true) {
            int[] iArr = pVar.a;
            if (i8 >= iArr.length) {
                ((y) pVar.l).getClass();
                return nVar2.unknownFields.b() + iC3;
            }
            int iU = pVar.U(i8);
            int iT = T(iU);
            int i10 = iArr[i8];
            int i11 = iArr[i8 + 2];
            int i12 = i11 & 1048575;
            if (iT <= 17) {
                if (i12 != i7) {
                    i9 = i12 == 1048575 ? 0 : unsafe.getInt(nVar2, i12);
                    i7 = i12;
                }
                i2 = 1 << (i11 >>> 20);
            } else {
                i2 = 0;
            }
            long j = iU & 1048575;
            if (iT >= FieldType.DOUBLE_LIST_PACKED.id()) {
                FieldType.SINT64_LIST_PACKED.id();
            }
            switch (iT) {
                case 0:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        iG = l.g(i10);
                        iC2 = iG + 8;
                        iC3 += iC2;
                    }
                    break;
                case 1:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        iG2 = l.g(i10);
                        iG6 = iG2 + 4;
                        iC3 += iG6;
                    }
                    pVar = this;
                    nVar2 = nVar;
                    break;
                case 2:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        long j2 = unsafe.getLong(nVar2, j);
                        iG3 = l.g(i10);
                        i3 = l.i(j2);
                        iC3 += i3 + iG3;
                    }
                    pVar = this;
                    break;
                case 3:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        long j3 = unsafe.getLong(nVar2, j);
                        iG3 = l.g(i10);
                        i3 = l.i(j3);
                        iC3 += i3 + iG3;
                    }
                    pVar = this;
                    break;
                case 4:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        int i13 = unsafe.getInt(nVar2, j);
                        iG4 = l.g(i10);
                        i4 = l.i(i13);
                        iC = i4 + iG4;
                        iC3 += iC;
                    }
                    pVar = this;
                    break;
                case 5:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        iG5 = l.g(i10);
                        iG6 = iG5 + 8;
                        iC3 += iG6;
                    }
                    pVar = this;
                    nVar2 = nVar;
                    break;
                case 6:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        iG2 = l.g(i10);
                        iG6 = iG2 + 4;
                        iC3 += iG6;
                    }
                    pVar = this;
                    nVar2 = nVar;
                    break;
                case 7:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        iG6 = l.g(i10) + 1;
                        iC3 += iG6;
                    }
                    pVar = this;
                    nVar2 = nVar;
                    break;
                case 8:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        Object object = unsafe.getObject(nVar2, j);
                        iC3 = (object instanceof ByteString ? l.c(i10, (ByteString) object) : l.f((String) object) + l.g(i10)) + iC3;
                    }
                    pVar = this;
                    break;
                case 9:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        Object object2 = unsafe.getObject(nVar2, j);
                        p69 p69VarQ = pVar.q(i8);
                        Class cls = v.a;
                        int iG13 = l.g(i10);
                        int iA3 = ((a) ((gj6) object2)).a(p69VarQ);
                        iC3 += l.h(iA3) + iA3 + iG13;
                    }
                    break;
                case 10:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        iC = l.c(i10, (ByteString) unsafe.getObject(nVar2, j));
                        iC3 += iC;
                    }
                    pVar = this;
                    break;
                case 11:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        int i14 = unsafe.getInt(nVar2, j);
                        iG4 = l.g(i10);
                        i4 = l.h(i14);
                        iC = i4 + iG4;
                        iC3 += iC;
                    }
                    pVar = this;
                    break;
                case 12:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        int i15 = unsafe.getInt(nVar2, j);
                        iG4 = l.g(i10);
                        i4 = l.i(i15);
                        iC = i4 + iG4;
                        iC3 += iC;
                    }
                    pVar = this;
                    break;
                case 13:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        iG2 = l.g(i10);
                        iG6 = iG2 + 4;
                        iC3 += iG6;
                    }
                    pVar = this;
                    nVar2 = nVar;
                    break;
                case 14:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        iG5 = l.g(i10);
                        iG6 = iG5 + 8;
                        iC3 += iG6;
                    }
                    pVar = this;
                    nVar2 = nVar;
                    break;
                case 15:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        int i16 = unsafe.getInt(nVar2, j);
                        iG4 = l.g(i10);
                        i4 = l.d(i16);
                        iC = i4 + iG4;
                        iC3 += iC;
                    }
                    pVar = this;
                    break;
                case 16:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        long j4 = unsafe.getLong(nVar2, j);
                        iG3 = l.g(i10);
                        i3 = l.e(j4);
                        iC3 += i3 + iG3;
                    }
                    pVar = this;
                    break;
                case 17:
                    if (pVar.t(nVar2, i8, i7, i9, i2)) {
                        gj6 gj6Var = (gj6) unsafe.getObject(nVar2, j);
                        p69 p69VarQ2 = pVar.q(i8);
                        iG7 = l.g(i10) * 2;
                        iA = ((a) gj6Var).a(p69VarQ2);
                        iC2 = iA + iG7;
                        iC3 += iC2;
                    }
                    break;
                case 18:
                    iC2 = v.c(i10, (List) unsafe.getObject(nVar2, j));
                    iC3 += iC2;
                    break;
                case 19:
                    iC2 = v.b(i10, (List) unsafe.getObject(nVar2, j));
                    iC3 += iC2;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(nVar2, j);
                    Class cls2 = v.a;
                    if (list.size() == 0) {
                        iG8 = 0;
                    } else {
                        iG8 = (l.g(i10) * list.size()) + v.e(list);
                    }
                    iC3 += iG8;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(nVar2, j);
                    Class cls3 = v.a;
                    size = list2.size();
                    if (size == 0) {
                        iG8 = 0;
                    } else {
                        i5 = v.i(list2);
                        iG9 = l.g(i10);
                        iG8 = (iG9 * size) + i5;
                    }
                    iC3 += iG8;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(nVar2, j);
                    Class cls4 = v.a;
                    size = list3.size();
                    if (size == 0) {
                        iG8 = 0;
                    } else {
                        i5 = v.d(list3);
                        iG9 = l.g(i10);
                        iG8 = (iG9 * size) + i5;
                    }
                    iC3 += iG8;
                    break;
                case 23:
                    iC2 = v.c(i10, (List) unsafe.getObject(nVar2, j));
                    iC3 += iC2;
                    break;
                case 24:
                    iC2 = v.b(i10, (List) unsafe.getObject(nVar2, j));
                    iC3 += iC2;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(nVar2, j);
                    Class cls5 = v.a;
                    int size3 = list4.size();
                    iC3 += size3 == 0 ? 0 : (l.g(i10) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(nVar2, j);
                    Class cls6 = v.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iG8 = 0;
                    } else {
                        iG8 = l.g(i10) * size4;
                        if (list5 instanceof jq5) {
                            jq5 jq5Var = (jq5) list5;
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object objK = jq5Var.k();
                                if (objK instanceof ByteString) {
                                    int size5 = ((ByteString) objK).size();
                                    iG8 = l.h(size5) + size5 + iG8;
                                } else {
                                    iG8 = l.f((String) objK) + iG8;
                                }
                            }
                        } else {
                            for (int i18 = 0; i18 < size4; i18++) {
                                Object obj = list5.get(i18);
                                if (obj instanceof ByteString) {
                                    int size6 = ((ByteString) obj).size();
                                    iG8 = l.h(size6) + size6 + iG8;
                                } else {
                                    iG8 = l.f((String) obj) + iG8;
                                }
                            }
                        }
                    }
                    iC3 += iG8;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(nVar2, j);
                    p69 p69VarQ3 = pVar.q(i8);
                    Class cls7 = v.a;
                    int size7 = list6.size();
                    if (size7 == 0) {
                        iG10 = 0;
                    } else {
                        iG10 = l.g(i10) * size7;
                        for (int i19 = 0; i19 < size7; i19++) {
                            int iA4 = ((a) ((gj6) list6.get(i19))).a(p69VarQ3);
                            iG10 += l.h(iA4) + iA4;
                        }
                    }
                    iC3 += iG10;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(nVar2, j);
                    Class cls8 = v.a;
                    int size8 = list7.size();
                    if (size8 == 0) {
                        iG8 = 0;
                    } else {
                        iG8 = l.g(i10) * size8;
                        for (int i20 = 0; i20 < list7.size(); i20++) {
                            int size9 = ((ByteString) list7.get(i20)).size();
                            iG8 += l.h(size9) + size9;
                        }
                    }
                    iC3 += iG8;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(nVar2, j);
                    Class cls9 = v.a;
                    size = list8.size();
                    if (size == 0) {
                        iG8 = 0;
                    } else {
                        i5 = v.h(list8);
                        iG9 = l.g(i10);
                        iG8 = (iG9 * size) + i5;
                    }
                    iC3 += iG8;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(nVar2, j);
                    Class cls10 = v.a;
                    size = list9.size();
                    if (size == 0) {
                        iG8 = 0;
                    } else {
                        i5 = v.a(list9);
                        iG9 = l.g(i10);
                        iG8 = (iG9 * size) + i5;
                    }
                    iC3 += iG8;
                    break;
                case 31:
                    iC2 = v.b(i10, (List) unsafe.getObject(nVar2, j));
                    iC3 += iC2;
                    break;
                case 32:
                    iC2 = v.c(i10, (List) unsafe.getObject(nVar2, j));
                    iC3 += iC2;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(nVar2, j);
                    Class cls11 = v.a;
                    size = list10.size();
                    if (size == 0) {
                        iG8 = 0;
                    } else {
                        i5 = v.f(list10);
                        iG9 = l.g(i10);
                        iG8 = (iG9 * size) + i5;
                    }
                    iC3 += iG8;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(nVar2, j);
                    Class cls12 = v.a;
                    size = list11.size();
                    if (size == 0) {
                        iG8 = 0;
                    } else {
                        i5 = v.g(list11);
                        iG9 = l.g(i10);
                        iG8 = (iG9 * size) + i5;
                    }
                    iC3 += iG8;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(nVar2, j);
                    Class cls13 = v.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(nVar2, j);
                    Class cls14 = v.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 37:
                    size2 = v.e((List) unsafe.getObject(nVar2, j));
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 38:
                    size2 = v.i((List) unsafe.getObject(nVar2, j));
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 39:
                    size2 = v.d((List) unsafe.getObject(nVar2, j));
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(nVar2, j);
                    Class cls15 = v.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(nVar2, j);
                    Class cls16 = v.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(nVar2, j);
                    Class cls17 = v.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 43:
                    size2 = v.h((List) unsafe.getObject(nVar2, j));
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 44:
                    size2 = v.a((List) unsafe.getObject(nVar2, j));
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(nVar2, j);
                    Class cls18 = v.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(nVar2, j);
                    Class cls19 = v.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 47:
                    size2 = v.f((List) unsafe.getObject(nVar2, j));
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 48:
                    size2 = v.g((List) unsafe.getObject(nVar2, j));
                    if (size2 > 0) {
                        iG11 = l.g(i10);
                        iH = l.h(size2);
                        i6 = iH + iG11;
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(nVar2, j);
                    p69 p69VarQ4 = pVar.q(i8);
                    Class cls20 = v.a;
                    int size10 = list19.size();
                    if (size10 == 0) {
                        iA2 = 0;
                    } else {
                        iA2 = 0;
                        for (int i21 = 0; i21 < size10; i21++) {
                            iA2 += ((a) ((gj6) list19.get(i21))).a(p69VarQ4) + (l.g(i10) * 2);
                        }
                    }
                    iC3 += iA2;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(nVar2, j);
                    Object objP = pVar.p(i8);
                    pVar.m.getClass();
                    MapFieldLite mapFieldLite = (MapFieldLite) object3;
                    w56 w56Var = (w56) objP;
                    if (mapFieldLite.isEmpty()) {
                        iG10 = 0;
                    } else {
                        iG10 = 0;
                        for (Map.Entry entry : mapFieldLite.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            w56Var.getClass();
                            int iG14 = l.g(i10);
                            int iA5 = w56.a(w56Var.a, key, value);
                            iG10 += l.h(iA5) + iA5 + iG14;
                        }
                    }
                    iC3 += iG10;
                    break;
                case 51:
                    if (pVar.v(i10, i8, nVar2)) {
                        iG = l.g(i10);
                        iC2 = iG + 8;
                        iC3 += iC2;
                    }
                    break;
                case 52:
                    if (pVar.v(i10, i8, nVar2)) {
                        iG12 = l.g(i10);
                        iC2 = iG12 + 4;
                        iC3 += iC2;
                    }
                    break;
                case 53:
                    if (pVar.v(i10, i8, nVar2)) {
                        long jE = E(j, nVar2);
                        size2 = l.g(i10);
                        i6 = l.i(jE);
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 54:
                    if (pVar.v(i10, i8, nVar2)) {
                        long jE2 = E(j, nVar2);
                        size2 = l.g(i10);
                        i6 = l.i(jE2);
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 55:
                    if (pVar.v(i10, i8, nVar2)) {
                        int iD = D(j, nVar2);
                        iG7 = l.g(i10);
                        iA = l.i(iD);
                        iC2 = iA + iG7;
                        iC3 += iC2;
                    }
                    break;
                case 56:
                    if (pVar.v(i10, i8, nVar2)) {
                        iG = l.g(i10);
                        iC2 = iG + 8;
                        iC3 += iC2;
                    }
                    break;
                case 57:
                    if (pVar.v(i10, i8, nVar2)) {
                        iG12 = l.g(i10);
                        iC2 = iG12 + 4;
                        iC3 += iC2;
                    }
                    break;
                case 58:
                    if (pVar.v(i10, i8, nVar2)) {
                        iC2 = l.g(i10) + 1;
                        iC3 += iC2;
                    }
                    break;
                case 59:
                    if (pVar.v(i10, i8, nVar2)) {
                        Object object4 = unsafe.getObject(nVar2, j);
                        iC3 = (object4 instanceof ByteString ? l.c(i10, (ByteString) object4) : l.f((String) object4) + l.g(i10)) + iC3;
                    }
                    break;
                case 60:
                    if (pVar.v(i10, i8, nVar2)) {
                        Object object5 = unsafe.getObject(nVar2, j);
                        p69 p69VarQ5 = pVar.q(i8);
                        Class cls21 = v.a;
                        int iG15 = l.g(i10);
                        int iA6 = ((a) ((gj6) object5)).a(p69VarQ5);
                        iH2 = l.h(iA6) + iA6 + iG15;
                        iC3 += iH2;
                    }
                    break;
                case 61:
                    if (pVar.v(i10, i8, nVar2)) {
                        iC2 = l.c(i10, (ByteString) unsafe.getObject(nVar2, j));
                        iC3 += iC2;
                    }
                    break;
                case 62:
                    if (pVar.v(i10, i8, nVar2)) {
                        int iD2 = D(j, nVar2);
                        iG7 = l.g(i10);
                        iA = l.h(iD2);
                        iC2 = iA + iG7;
                        iC3 += iC2;
                    }
                    break;
                case 63:
                    if (pVar.v(i10, i8, nVar2)) {
                        int iD3 = D(j, nVar2);
                        iG7 = l.g(i10);
                        iA = l.i(iD3);
                        iC2 = iA + iG7;
                        iC3 += iC2;
                    }
                    break;
                case 64:
                    if (pVar.v(i10, i8, nVar2)) {
                        iG12 = l.g(i10);
                        iC2 = iG12 + 4;
                        iC3 += iC2;
                    }
                    break;
                case 65:
                    if (pVar.v(i10, i8, nVar2)) {
                        iG = l.g(i10);
                        iC2 = iG + 8;
                        iC3 += iC2;
                    }
                    break;
                case 66:
                    if (pVar.v(i10, i8, nVar2)) {
                        int iD4 = D(j, nVar2);
                        iG7 = l.g(i10);
                        iA = l.d(iD4);
                        iC2 = iA + iG7;
                        iC3 += iC2;
                    }
                    break;
                case 67:
                    if (pVar.v(i10, i8, nVar2)) {
                        long jE3 = E(j, nVar2);
                        size2 = l.g(i10);
                        i6 = l.e(jE3);
                        iH2 = i6 + size2;
                        iC3 += iH2;
                    }
                    break;
                case 68:
                    if (pVar.v(i10, i8, nVar2)) {
                        iC2 = ((a) ((gj6) unsafe.getObject(nVar2, j))).a(pVar.q(i8)) + (l.g(i10) * 2);
                        iC3 += iC2;
                    }
                    break;
            }
            i8 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.p69
    public final int j(n nVar) {
        int i2;
        int iB;
        int i3;
        int[] iArr = this.a;
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iU = U(i5);
            int i6 = iArr[i5];
            long j = 1048575 & iU;
            int i7 = 1237;
            int iHashCode = 37;
            switch (T(iU)) {
                case 0:
                    i2 = i4 * 53;
                    iB = h45.b(Double.doubleToLongBits(bwa.c.g(j, nVar)));
                    i4 = iB + i2;
                    break;
                case 1:
                    i2 = i4 * 53;
                    iB = Float.floatToIntBits(bwa.c.h(j, nVar));
                    i4 = iB + i2;
                    break;
                case 2:
                    i2 = i4 * 53;
                    iB = h45.b(bwa.c.k(j, nVar));
                    i4 = iB + i2;
                    break;
                case 3:
                    i2 = i4 * 53;
                    iB = h45.b(bwa.c.k(j, nVar));
                    i4 = iB + i2;
                    break;
                case 4:
                    i2 = i4 * 53;
                    iB = bwa.c.i(j, nVar);
                    i4 = iB + i2;
                    break;
                case 5:
                    i2 = i4 * 53;
                    iB = h45.b(bwa.c.k(j, nVar));
                    i4 = iB + i2;
                    break;
                case 6:
                    i2 = i4 * 53;
                    iB = bwa.c.i(j, nVar);
                    i4 = iB + i2;
                    break;
                case 7:
                    i3 = i4 * 53;
                    boolean zD = bwa.c.d(j, nVar);
                    Charset charset = h45.a;
                    if (zD) {
                        i7 = 1231;
                    }
                    i4 = i7 + i3;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iB = ((String) bwa.c.l(j, nVar)).hashCode();
                    i4 = iB + i2;
                    break;
                case 9:
                    Object objL = bwa.c.l(j, nVar);
                    if (objL != null) {
                        iHashCode = objL.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iB = bwa.c.l(j, nVar).hashCode();
                    i4 = iB + i2;
                    break;
                case 11:
                    i2 = i4 * 53;
                    iB = bwa.c.i(j, nVar);
                    i4 = iB + i2;
                    break;
                case 12:
                    i2 = i4 * 53;
                    iB = bwa.c.i(j, nVar);
                    i4 = iB + i2;
                    break;
                case 13:
                    i2 = i4 * 53;
                    iB = bwa.c.i(j, nVar);
                    i4 = iB + i2;
                    break;
                case 14:
                    i2 = i4 * 53;
                    iB = h45.b(bwa.c.k(j, nVar));
                    i4 = iB + i2;
                    break;
                case 15:
                    i2 = i4 * 53;
                    iB = bwa.c.i(j, nVar);
                    i4 = iB + i2;
                    break;
                case 16:
                    i2 = i4 * 53;
                    iB = h45.b(bwa.c.k(j, nVar));
                    i4 = iB + i2;
                    break;
                case 17:
                    Object objL2 = bwa.c.l(j, nVar);
                    if (objL2 != null) {
                        iHashCode = objL2.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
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
                    i2 = i4 * 53;
                    iB = bwa.c.l(j, nVar).hashCode();
                    i4 = iB + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iB = bwa.c.l(j, nVar).hashCode();
                    i4 = iB + i2;
                    break;
                case 51:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = h45.b(Double.doubleToLongBits(((Double) bwa.c.l(j, nVar)).doubleValue()));
                        i4 = iB + i2;
                    }
                    break;
                case 52:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = Float.floatToIntBits(((Float) bwa.c.l(j, nVar)).floatValue());
                        i4 = iB + i2;
                    }
                    break;
                case 53:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = h45.b(E(j, nVar));
                        i4 = iB + i2;
                    }
                    break;
                case 54:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = h45.b(E(j, nVar));
                        i4 = iB + i2;
                    }
                    break;
                case 55:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = D(j, nVar);
                        i4 = iB + i2;
                    }
                    break;
                case 56:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = h45.b(E(j, nVar));
                        i4 = iB + i2;
                    }
                    break;
                case 57:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = D(j, nVar);
                        i4 = iB + i2;
                    }
                    break;
                case 58:
                    if (v(i6, i5, nVar)) {
                        i3 = i4 * 53;
                        boolean zBooleanValue = ((Boolean) bwa.c.l(j, nVar)).booleanValue();
                        Charset charset2 = h45.a;
                        if (zBooleanValue) {
                            i7 = 1231;
                        }
                        i4 = i7 + i3;
                    }
                    break;
                case 59:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = ((String) bwa.c.l(j, nVar)).hashCode();
                        i4 = iB + i2;
                    }
                    break;
                case 60:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = bwa.c.l(j, nVar).hashCode();
                        i4 = iB + i2;
                    }
                    break;
                case 61:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = bwa.c.l(j, nVar).hashCode();
                        i4 = iB + i2;
                    }
                    break;
                case 62:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = D(j, nVar);
                        i4 = iB + i2;
                    }
                    break;
                case 63:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = D(j, nVar);
                        i4 = iB + i2;
                    }
                    break;
                case 64:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = D(j, nVar);
                        i4 = iB + i2;
                    }
                    break;
                case 65:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = h45.b(E(j, nVar));
                        i4 = iB + i2;
                    }
                    break;
                case 66:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = D(j, nVar);
                        i4 = iB + i2;
                    }
                    break;
                case 67:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = h45.b(E(j, nVar));
                        i4 = iB + i2;
                    }
                    break;
                case 68:
                    if (v(i6, i5, nVar)) {
                        i2 = i4 * 53;
                        iB = bwa.c.l(j, nVar).hashCode();
                        i4 = iB + i2;
                    }
                    break;
            }
        }
        ((y) this.l).getClass();
        return nVar.unknownFields.hashCode() + (i4 * 53);
    }

    public final boolean k(n nVar, n nVar2, int i2) {
        return s(i2, nVar) == s(i2, nVar2);
    }

    public final Object n(Object obj, int i2, Object obj2, w wVar, Object obj3) {
        z35 z35VarO;
        int i3 = this.a[i2];
        Object objL = bwa.c.l(U(i2) & 1048575, obj);
        if (objL == null || (z35VarO = o(i2)) == null) {
            return obj2;
        }
        this.m.getClass();
        jw jwVar = ((w56) p(i2)).a;
        Iterator it = ((MapFieldLite) objL).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!z35VarO.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = wVar.a(obj3);
                }
                b bVarNewCodedBuilder = ByteString.newCodedBuilder(w56.a(jwVar, entry.getKey(), entry.getValue()));
                j jVarB = bVarNewCodedBuilder.b();
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    cl3.b(jVarB, (WireFormat$FieldType) jwVar.b, 1, key);
                    cl3.b(jVarB, (WireFormat$FieldType) jwVar.c, 2, value);
                    ByteString byteStringA = bVarNewCodedBuilder.a();
                    ((y) wVar).getClass();
                    ((x) obj2).d((i3 << 3) | 2, byteStringA);
                    it.remove();
                } catch (IOException e) {
                    kd4.k(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    public final z35 o(int i2) {
        return (z35) this.b[jl5.a(i2, 3, 2, 1)];
    }

    public final Object p(int i2) {
        return this.b[(i2 / 3) * 2];
    }

    public final p69 q(int i2) {
        int i3 = (i2 / 3) * 2;
        Object[] objArr = this.b;
        p69 p69Var = (p69) objArr[i3];
        if (p69Var != null) {
            return p69Var;
        }
        p69 p69VarA = ib8.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = p69VarA;
        return p69VarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[RETURN] */
    public final boolean s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = i3 & 1048575;
        if (j != 1048575) {
            if (((1 << (i3 >>> 20)) & bwa.c.i(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iU = U(i2);
        long j2 = iU & 1048575;
        switch (T(iU)) {
            case 0:
                if (Double.doubleToRawLongBits(bwa.c.g(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(bwa.c.h(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (bwa.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (bwa.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (bwa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (bwa.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (bwa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return bwa.c.d(j2, obj);
            case 8:
                Object objL = bwa.c.l(j2, obj);
                if (objL instanceof String) {
                    return !((String) objL).isEmpty();
                }
                if (objL instanceof ByteString) {
                    return !ByteString.EMPTY.equals(objL);
                }
                gx8.c();
                return false;
            case 9:
                if (bwa.c.l(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !ByteString.EMPTY.equals(bwa.c.l(j2, obj));
            case 11:
                if (bwa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (bwa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (bwa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (bwa.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (bwa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (bwa.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (bwa.c.l(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                gx8.c();
                return false;
        }
    }

    public final boolean t(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return s(i2, obj);
        }
        return (i4 & i5) != 0;
    }

    public final boolean v(int i2, int i3, Object obj) {
        return bwa.c.i((long) (this.a[i3 + 2] & 1048575), obj) == i2;
    }

    public final void w(Object obj, int i2, Object obj2, lh3 lh3Var, i iVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        long jU = U(i2) & 1048575;
        Object objL = bwa.c.l(jU, obj);
        g66 g66Var = this.m;
        if (objL == null) {
            g66Var.getClass();
            objL = MapFieldLite.emptyMapField().mutableCopy();
            bwa.p(obj, jU, objL);
        } else {
            g66Var.getClass();
            if (!((MapFieldLite) objL).isMutable()) {
                MapFieldLite mapFieldLiteMutableCopy = MapFieldLite.emptyMapField().mutableCopy();
                g66.a(mapFieldLiteMutableCopy, objL);
                bwa.p(obj, jU, mapFieldLiteMutableCopy);
                objL = mapFieldLiteMutableCopy;
            }
        }
        g66Var.getClass();
        MapFieldLite mapFieldLite = (MapFieldLite) objL;
        jw jwVar = ((w56) obj2).a;
        iVar.w(2);
        yb1 yb1Var = iVar.a;
        int iH = yb1Var.h(yb1Var.y());
        Object obj3 = jwVar.d;
        Object objI = "";
        Object objI2 = obj3;
        while (true) {
            try {
                int iA = iVar.a();
                if (iA == Integer.MAX_VALUE || yb1Var.e()) {
                    break;
                }
                if (iA == 1) {
                    objI = iVar.i((WireFormat$FieldType) jwVar.b, null, null);
                } else if (iA != 2) {
                    try {
                        if (!iVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!iVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objI2 = iVar.i((WireFormat$FieldType) jwVar.c, obj3.getClass(), lh3Var);
                }
            } catch (Throwable th) {
                yb1Var.g(iH);
                throw th;
            }
        }
        mapFieldLite.put(objI, objI2);
        yb1Var.g(iH);
    }

    public final void x(int i2, Object obj, Object obj2) {
        if (s(i2, obj2)) {
            long jU = U(i2) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jU);
            if (object == null) {
                ed6.f(" is present but null: ", "Source subfield ", this.a[i2], obj2);
                return;
            }
            p69 p69VarQ = q(i2);
            if (!s(i2, obj)) {
                if (u(object)) {
                    n nVarC = p69VarQ.c();
                    p69VarQ.a(nVarC, object);
                    unsafe.putObject(obj, jU, nVarC);
                } else {
                    unsafe.putObject(obj, jU, object);
                }
                O(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jU);
            if (!u(object2)) {
                n nVarC2 = p69VarQ.c();
                p69VarQ.a(nVarC2, object2);
                unsafe.putObject(obj, jU, nVarC2);
                object2 = nVarC2;
            }
            p69VarQ.a(object2, object);
        }
    }

    public final void y(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (v(i3, i2, obj2)) {
            long jU = U(i2) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jU);
            if (object == null) {
                ed6.f(" is present but null: ", "Source subfield ", iArr[i2], obj2);
                return;
            }
            p69 p69VarQ = q(i2);
            if (!v(i3, i2, obj)) {
                if (u(object)) {
                    n nVarC = p69VarQ.c();
                    p69VarQ.a(nVarC, object);
                    unsafe.putObject(obj, jU, nVarC);
                } else {
                    unsafe.putObject(obj, jU, object);
                }
                P(i3, i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jU);
            if (!u(object2)) {
                n nVarC2 = p69VarQ.c();
                p69VarQ.a(nVarC2, object2);
                unsafe.putObject(obj, jU, nVarC2);
                object2 = nVarC2;
            }
            p69VarQ.a(object2, object);
        }
    }

    public final Object z(int i2, Object obj) {
        p69 p69VarQ = q(i2);
        long jU = U(i2) & 1048575;
        if (!s(i2, obj)) {
            return p69VarQ.c();
        }
        Object object = o.getObject(obj, jU);
        if (u(object)) {
            return object;
        }
        n nVarC = p69VarQ.c();
        if (object != null) {
            p69VarQ.a(nVarC, object);
        }
        return nVarC;
    }
}

package com.google.protobuf;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.awa;
import defpackage.cj6;
import defpackage.ed6;
import defpackage.f66;
import defpackage.fy;
import defpackage.gx8;
import defpackage.hb8;
import defpackage.iwb;
import defpackage.jl5;
import defpackage.js1;
import defpackage.kd4;
import defpackage.l2c;
import defpackage.m53;
import defpackage.mh3;
import defpackage.my5;
import defpackage.ng8;
import defpackage.nz9;
import defpackage.o69;
import defpackage.q27;
import defpackage.xva;
import defpackage.y02;
import defpackage.zg0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 implements o69 {
    public static final int[] q = new int[0];
    public static final Unsafe r = awa.j();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final MessageLite e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f1101i;
    public final int j;
    public final int k;
    public final q27 l;
    public final f1 m;
    public final k2 n;
    public final mh3 o;
    public final f66 p;

    public m1(int[] iArr, Object[] objArr, int i2, int i3, MessageLite messageLite, boolean z, int[] iArr2, int i4, int i5, q27 q27Var, f1 f1Var, k2 k2Var, mh3 mh3Var, f66 f66Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i2;
        this.d = i3;
        this.g = messageLite instanceof GeneratedMessageLite;
        this.f = mh3Var != null && mh3Var.e(messageLite);
        this.f1100h = z;
        this.f1101i = iArr2;
        this.j = i4;
        this.k = i5;
        this.l = q27Var;
        this.m = f1Var;
        this.n = k2Var;
        this.o = mh3Var;
        this.e = messageLite;
        this.p = f66Var;
    }

    public static m1 B(cj6 cj6Var, q27 q27Var, f1 f1Var, k2 k2Var, mh3 mh3Var, f66 f66Var) {
        int iF;
        int iF2;
        int iL;
        int iNumberOfTrailingZeros;
        if (cj6Var instanceof ng8) {
            return C((ng8) cj6Var, q27Var, f1Var, k2Var, mh3Var, f66Var);
        }
        nz9 nz9Var = (nz9) cj6Var;
        n0[] n0VarArrD = nz9Var.d();
        if (n0VarArrD.length == 0) {
            iF = 0;
            iF2 = 0;
        } else {
            iF = n0VarArrD[0].f();
            iF2 = n0VarArrD[n0VarArrD.length - 1].f();
        }
        int length = n0VarArrD.length;
        int[] iArr = new int[length * 3];
        int i2 = 2;
        Object[] objArr = new Object[length * 2];
        int i3 = 0;
        int i4 = 0;
        for (n0 n0Var : n0VarArrD) {
            if (n0Var.k() == FieldType.MAP) {
                i3++;
            } else if (n0Var.k().id() >= 18 && n0Var.k().id() <= 49) {
                i4++;
            }
        }
        int[] iArr2 = i3 > 0 ? new int[i3] : null;
        int[] iArr3 = i4 > 0 ? new int[i4] : null;
        int[] iArrC = nz9Var.c();
        int[] iArr4 = q;
        if (iArrC == null) {
            iArrC = iArr4;
        }
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i5 < n0VarArrD.length) {
            n0 n0Var2 = n0VarArrD[i5];
            int iF3 = n0Var2.f();
            FieldType fieldTypeK = n0Var2.k();
            int i10 = i2;
            java.lang.reflect.Field fieldE = n0Var2.e();
            nz9 nz9Var2 = nz9Var;
            xva xvaVar = awa.c;
            n0[] n0VarArr = n0VarArrD;
            int i11 = iF;
            int iL2 = (int) xvaVar.l(fieldE);
            int iId = fieldTypeK.id();
            if (fieldTypeK.isList() || fieldTypeK.isMap()) {
                iL2 = iL2;
                iId = iId;
                if (n0Var2.b() == null) {
                    iNumberOfTrailingZeros = 0;
                    iL = 0;
                } else {
                    iL = (int) xvaVar.l(n0Var2.b());
                    iNumberOfTrailingZeros = 0;
                }
            } else {
                java.lang.reflect.Field fieldI = n0Var2.i();
                iL = fieldI == null ? 1048575 : (int) xvaVar.l(fieldI);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(n0Var2.j());
            }
            iArr[i6] = n0Var2.f();
            iArr[i6 + 1] = (n0Var2.l() ? 536870912 : 0) | (n0Var2.m() ? 268435456 : 0) | (iId << 20) | iL2;
            iArr[i6 + 2] = (iNumberOfTrailingZeros << 20) | iL;
            Class clsH = n0Var2.h();
            if (n0Var2.g() != null) {
                int i12 = (i6 / 3) * 2;
                objArr[i12] = n0Var2.g();
                if (clsH != null) {
                    objArr[i12 + 1] = clsH;
                } else if (n0Var2.d() != null) {
                    objArr[i12 + 1] = n0Var2.d();
                }
                i2 = i10;
            } else if (clsH != null) {
                i2 = i10;
                objArr[jl5.a(i6, 3, i2, 1)] = clsH;
            } else {
                i2 = i10;
                if (n0Var2.d() != null) {
                    objArr[jl5.a(i6, 3, i2, 1)] = n0Var2.d();
                }
            }
            if (i7 < iArrC.length && iArrC[i7] == iF3) {
                iArrC[i7] = i6;
                i7++;
            }
            if (n0Var2.k() == FieldType.MAP) {
                iArr2[i8] = i6;
                i8++;
            } else if (n0Var2.k().id() >= 18 && n0Var2.k().id() <= 49) {
                iArr3[i9] = (int) xvaVar.l(n0Var2.e());
                i9++;
            }
            i5++;
            i6 += 3;
            nz9Var = nz9Var2;
            n0VarArrD = n0VarArr;
            iF = i11;
        }
        nz9 nz9Var3 = nz9Var;
        int i13 = iF;
        if (iArr2 == null) {
            iArr2 = iArr4;
        }
        if (iArr3 == null) {
            iArr3 = iArr4;
        }
        int[] iArr5 = new int[iArrC.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrC, 0, iArr5, 0, iArrC.length);
        System.arraycopy(iArr2, 0, iArr5, iArrC.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr5, iArrC.length + iArr2.length, iArr3.length);
        return new m1(iArr, objArr, i13, iF2, nz9Var3.b(), true, iArr5, iArrC.length, iArrC.length + iArr2.length, q27Var, f1Var, k2Var, mh3Var, f66Var);
    }

    /* JADX WARN: Code duplicated, block: B:165:0x034f  */
    /* JADX WARN: Code duplicated, block: B:181:0x039c  */
    /* JADX WARN: Code duplicated, block: B:184:0x03a8  */
    public static m1 C(ng8 ng8Var, q27 q27Var, f1 f1Var, k2 k2Var, mh3 mh3Var, f66 f66Var) {
        int i2;
        int iCharAt;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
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
        int i17;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        int i23;
        java.lang.reflect.Field fieldL;
        char cCharAt9;
        int i24;
        java.lang.reflect.Field fieldL2;
        java.lang.reflect.Field fieldL3;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        String str = ng8Var.b;
        int length = str.length();
        int i29 = 55296;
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
                i28 = i31 + 1;
                cCharAt13 = str.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i28;
            }
            iCharAt2 = i32 | (cCharAt13 << i33);
            i31 = i28;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            i6 = 0;
            iCharAt = 0;
            i3 = 0;
            i5 = 0;
            i8 = 0;
            iArr = q;
            i7 = 0;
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
            i5 = iCharAt6;
            i6 = i58;
            iArr = iArr2;
            i7 = iCharAt3;
            i8 = iCharAt9;
            i31 = i55;
        }
        Unsafe unsafe = r;
        Object[] objArr = ng8Var.c;
        Class<?> cls = ng8Var.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i60 = i8 + i4;
        int i61 = i60;
        int i62 = i8;
        int i63 = 0;
        int i64 = 0;
        while (i31 < length) {
            int i65 = i31 + 1;
            int iCharAt10 = str.charAt(i31);
            if (iCharAt10 >= i29) {
                int i66 = iCharAt10 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i27 = i67 + 1;
                    cCharAt12 = str.charAt(i67);
                    i17 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt12 & 8191) << i68;
                    i68 += 13;
                    i67 = i27;
                    length = i17;
                }
                iCharAt10 = i66 | (cCharAt12 << i68);
                i18 = i27;
            } else {
                i17 = length;
                i18 = i65;
            }
            int i69 = i18 + 1;
            int iCharAt11 = str.charAt(i18);
            int i70 = iCharAt10;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i71 = iCharAt11 & 8191;
                int i72 = 13;
                while (true) {
                    i26 = i69 + 1;
                    cCharAt11 = str.charAt(i69);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i71 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i69 = i26;
                    c = 55296;
                }
                iCharAt11 = i71 | (cCharAt11 << i72);
                i69 = i26;
            }
            int i73 = iCharAt11 & 255;
            int i74 = i7;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i64] = i63;
                i64++;
            }
            int[] iArr4 = iArr3;
            if (i73 >= 51) {
                int i75 = i69 + 1;
                int iCharAt12 = str.charAt(i69);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i76 = iCharAt12 & 8191;
                    int i77 = 13;
                    while (true) {
                        i25 = i75 + 1;
                        cCharAt10 = str.charAt(i75);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i76 |= (cCharAt10 & 8191) << i77;
                        i77 += 13;
                        i75 = i25;
                        c2 = 55296;
                    }
                    iCharAt12 = i76 | (cCharAt10 << i77);
                    i75 = i25;
                }
                int i78 = i73 - 51;
                int i79 = iCharAt12;
                if (i78 == 9 || i78 == 17) {
                    objArr2[jl5.a(i63, 3, 2, 1)] = objArr[i6];
                    i6++;
                } else if (i78 == 12 && (ng8Var.getSyntax().equals(ProtoSyntax.PROTO2) || (iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0)) {
                    objArr2[jl5.a(i63, 3, 2, 1)] = objArr[i6];
                    i6++;
                }
                int i80 = i79 * 2;
                Object obj = objArr[i80];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldL2 = (java.lang.reflect.Field) obj;
                } else {
                    fieldL2 = L(cls, (String) obj);
                    objArr[i80] = fieldL2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldL2);
                int i81 = i80 + 1;
                Object obj2 = objArr[i81];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldL3 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldL3 = L(cls, (String) obj2);
                    objArr[i81] = fieldL3;
                }
                i23 = iObjectFieldOffset3;
                i21 = i75;
                i19 = i60;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldL3);
                i22 = 0;
            } else {
                int i82 = i6 + 1;
                java.lang.reflect.Field fieldL4 = L(cls, (String) objArr[i6]);
                if (i73 == 9 || i73 == 17) {
                    i19 = i60;
                    objArr2[jl5.a(i63, 3, 2, 1)] = fieldL4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i19 = i60;
                        i24 = i6 + 2;
                        objArr2[jl5.a(i63, 3, 2, 1)] = objArr[i82];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        i19 = i60;
                        if (ng8Var.getSyntax() == ProtoSyntax.PROTO2 || (iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                            i24 = i6 + 2;
                            objArr2[jl5.a(i63, 3, 2, 1)] = objArr[i82];
                        }
                    } else {
                        if (i73 == 50) {
                            int i83 = i62 + 1;
                            iArr[i62] = i63;
                            int i84 = (i63 / 3) * 2;
                            int i85 = i6 + 2;
                            objArr2[i84] = objArr[i82];
                            if ((iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                                i20 = i6 + 3;
                                objArr2[i84 + 1] = objArr[i85];
                                i19 = i60;
                                i62 = i83;
                            } else {
                                i20 = i85;
                                i62 = i83;
                                i19 = i60;
                            }
                        } else {
                            i19 = i60;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL4);
                        if ((iCharAt11 & 4096) != 0 || i73 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i21 = i69;
                            i22 = 0;
                        } else {
                            int i86 = i69 + 1;
                            int iCharAt13 = str.charAt(i69);
                            if (iCharAt13 >= 55296) {
                                int i87 = iCharAt13 & 8191;
                                int i88 = 13;
                                while (true) {
                                    i21 = i86 + 1;
                                    cCharAt9 = str.charAt(i86);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i87 |= (cCharAt9 & 8191) << i88;
                                    i88 += 13;
                                    i86 = i21;
                                }
                                iCharAt13 = i87 | (cCharAt9 << i88);
                            } else {
                                i21 = i86;
                            }
                            int i89 = (iCharAt13 / 32) + (i74 * 2);
                            Object obj3 = objArr[i89];
                            if (obj3 instanceof java.lang.reflect.Field) {
                                fieldL = (java.lang.reflect.Field) obj3;
                            } else {
                                fieldL = L(cls, (String) obj3);
                                objArr[i89] = fieldL;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldL);
                            i22 = iCharAt13 % 32;
                        }
                        if (i73 >= 18 && i73 <= 49) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                        i6 = i20;
                        i23 = iObjectFieldOffset;
                    }
                    i20 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i21 = i69;
                        i22 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i21 = i69;
                        i22 = 0;
                    }
                    if (i73 >= 18) {
                        iArr[i61] = iObjectFieldOffset;
                        i61++;
                    }
                    i6 = i20;
                    i23 = iObjectFieldOffset;
                }
                i20 = i82;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i21 = i69;
                    i22 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i21 = i69;
                    i22 = 0;
                }
                if (i73 >= 18) {
                    iArr[i61] = iObjectFieldOffset;
                    i61++;
                }
                i6 = i20;
                i23 = iObjectFieldOffset;
            }
            int i90 = i63 + 1;
            iArr4[i63] = i70;
            int i91 = i63 + 2;
            String str2 = str;
            iArr4[i90] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? Integer.MIN_VALUE : 0) | (i73 << 20) | i23;
            i63 += 3;
            iArr4[i91] = (i22 << 20) | iObjectFieldOffset2;
            str = str2;
            i7 = i74;
            length = i17;
            i60 = i19;
            i31 = i21;
            iArr3 = iArr4;
            i29 = 55296;
        }
        MessageLite messageLite = ng8Var.a;
        ng8Var.getSyntax();
        return new m1(iArr3, objArr2, i3, i5, messageLite, false, iArr, i8, i60, q27Var, f1Var, k2Var, mh3Var, f66Var);
    }

    public static long D(int i2) {
        return i2 & 1048575;
    }

    public static int E(long j, Object obj) {
        return ((Integer) awa.c.k(j, obj)).intValue();
    }

    public static long F(long j, Object obj) {
        return ((Long) awa.c.k(j, obj)).longValue();
    }

    public static java.lang.reflect.Field L(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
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

    public static int R(int i2) {
        return (i2 & 267386880) >>> 20;
    }

    public static void V(int i2, Object obj, iwb iwbVar) throws IOException {
        if (obj instanceof String) {
            ((z) iwbVar).a.writeString(i2, (String) obj);
        } else {
            ((z) iwbVar).a(i2, (ByteString) obj);
        }
    }

    public static void l(Object obj) {
        if (u(obj)) {
            return;
        }
        zg0.p(y02.m(obj, "Mutating immutable message: "));
    }

    public static int m(byte[] bArr, int i2, int i3, WireFormat.FieldType fieldType, Class cls, fy fyVar) throws InvalidProtocolBufferException {
        switch (l1.a[fieldType.ordinal()]) {
            case 1:
                int iT = f.t(bArr, i2, fyVar);
                fyVar.c = Boolean.valueOf(fyVar.b != 0);
                return iT;
            case 2:
                return f.a(bArr, i2, fyVar);
            case 3:
                fyVar.c = Double.valueOf(Double.longBitsToDouble(f.c(i2, bArr)));
                return i2 + 8;
            case 4:
            case 5:
                fyVar.c = Integer.valueOf(f.b(i2, bArr));
                return i2 + 4;
            case 6:
            case 7:
                fyVar.c = Long.valueOf(f.c(i2, bArr));
                return i2 + 8;
            case 8:
                fyVar.c = Float.valueOf(Float.intBitsToFloat(f.b(i2, bArr)));
                return i2 + 4;
            case 9:
            case 10:
            case 11:
                int iR = f.r(bArr, i2, fyVar);
                fyVar.c = Integer.valueOf(fyVar.a);
                return iR;
            case 12:
            case 13:
                int iT2 = f.t(bArr, i2, fyVar);
                fyVar.c = Long.valueOf(fyVar.b);
                return iT2;
            case 14:
                return f.e(hb8.c.a(cls), bArr, i2, i3, fyVar);
            case 15:
                int iR2 = f.r(bArr, i2, fyVar);
                fyVar.c = Integer.valueOf(CodedInputStream.decodeZigZag32(fyVar.a));
                return iR2;
            case 16:
                int iT3 = f.t(bArr, i2, fyVar);
                fyVar.c = Long.valueOf(CodedInputStream.decodeZigZag64(fyVar.b));
                return iT3;
            case 17:
                int iR3 = f.r(bArr, i2, fyVar);
                int i4 = fyVar.a;
                if (i4 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                if (i4 == 0) {
                    fyVar.c = "";
                    return iR3;
                }
                fyVar.c = n2.a.h(iR3, i4, bArr);
                return iR3 + i4;
            default:
                my5.h("unsupported field type.");
                return 0;
        }
    }

    public static UnknownFieldSetLite r(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    public static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    public final Object A(int i2, int i3, Object obj) {
        o69 o69VarQ = q(i3);
        if (!v(i2, i3, obj)) {
            return o69VarQ.c();
        }
        Object object = r.getObject(obj, S(i3) & 1048575);
        if (u(object)) {
            return object;
        }
        Object objC = o69VarQ.c();
        if (object != null) {
            o69VarQ.a(objC, object);
        }
        return objC;
    }

    public final int G(Object obj, byte[] bArr, int i2, int i3, int i4, long j, fy fyVar) throws InvalidProtocolBufferException {
        int iM;
        Unsafe unsafe = r;
        Object objP = p(i4);
        Object object = unsafe.getObject(obj, j);
        this.p.getClass();
        if (!((MapFieldLite) object).isMutable()) {
            MapFieldLite mapFieldLiteMutableCopy = MapFieldLite.emptyMapField().mutableCopy();
            f66.a(mapFieldLiteMutableCopy, object);
            unsafe.putObject(obj, j, mapFieldLiteMutableCopy);
            object = mapFieldLiteMutableCopy;
        }
        j1 metadata = ((MapEntryLite) objP).getMetadata();
        MapFieldLite mapFieldLite = (MapFieldLite) object;
        int iR = f.r(bArr, i2, fyVar);
        int i5 = fyVar.a;
        if (i5 < 0 || i5 > i3 - iR) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i6 = iR + i5;
        Object obj2 = metadata.b;
        Object obj3 = metadata.d;
        Object obj4 = obj2;
        Object obj5 = obj3;
        while (iR < i6) {
            int iQ = iR + 1;
            int i7 = bArr[iR];
            if (i7 < 0) {
                iQ = f.q(i7, bArr, iQ, fyVar);
                i7 = fyVar.a;
            }
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i8 != 1) {
                if (i8 == 2 && i9 == metadata.c.getWireType()) {
                    iM = m(bArr, iQ, i3, metadata.c, obj3.getClass(), fyVar);
                    obj5 = fyVar.c;
                    iR = iM;
                } else {
                    iR = f.w(i7, bArr, iQ, i3, fyVar);
                }
            } else if (i9 == metadata.a.getWireType()) {
                iM = m(bArr, iQ, i3, metadata.a, null, fyVar);
                obj4 = fyVar.c;
                iR = iM;
            } else {
                iR = f.w(i7, bArr, iQ, i3, fyVar);
            }
        }
        if (iR != i6) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        mapFieldLite.put(obj4, obj5);
        return i6;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 22581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int H(java.lang.Object r39, byte[] r40, int r41, int r42, int r43, defpackage.fy r44) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            Method dump skipped, instruction units count: 2258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m1.H(java.lang.Object, byte[], int, int, int, fy):int");
    }

    public final int I(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, int i9, fy fyVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = r;
        long j2 = this.a[i9 + 2] & 1048575;
        switch (i8) {
            case 51:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(f.c(i2, bArr))));
                int i10 = i2 + 8;
                unsafe.putInt(obj, j2, i5);
                return i10;
            case 52:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(f.b(i2, bArr))));
                int i11 = i2 + 4;
                unsafe.putInt(obj, j2, i5);
                return i11;
            case 53:
            case 54:
                if (i6 != 0) {
                    return i2;
                }
                int iT = f.t(bArr, i2, fyVar);
                unsafe.putObject(obj, j, Long.valueOf(fyVar.b));
                unsafe.putInt(obj, j2, i5);
                return iT;
            case 55:
            case 62:
                if (i6 != 0) {
                    return i2;
                }
                int iR = f.r(bArr, i2, fyVar);
                unsafe.putObject(obj, j, Integer.valueOf(fyVar.a));
                unsafe.putInt(obj, j2, i5);
                return iR;
            case 56:
            case 65:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(obj, j, Long.valueOf(f.c(i2, bArr)));
                int i12 = i2 + 8;
                unsafe.putInt(obj, j2, i5);
                return i12;
            case 57:
            case 64:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(obj, j, Integer.valueOf(f.b(i2, bArr)));
                int i13 = i2 + 4;
                unsafe.putInt(obj, j2, i5);
                return i13;
            case 58:
                if (i6 != 0) {
                    return i2;
                }
                int iT2 = f.t(bArr, i2, fyVar);
                unsafe.putObject(obj, j, Boolean.valueOf(fyVar.b != 0));
                unsafe.putInt(obj, j2, i5);
                return iT2;
            case 59:
                if (i6 != 2) {
                    return i2;
                }
                int iR2 = f.r(bArr, i2, fyVar);
                int i14 = fyVar.a;
                if (i14 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i7 & 536870912) != 0) {
                        if (!n2.a.c(iR2, iR2 + i14, bArr)) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, iR2, i14, Internal.UTF_8));
                    iR2 += i14;
                }
                unsafe.putInt(obj, j2, i5);
                return iR2;
            case 60:
                if (i6 != 2) {
                    return i2;
                }
                Object objA = A(i5, i9, obj);
                int iV = f.v(objA, q(i9), bArr, i2, i3, fyVar);
                Q(i5, obj, objA, i9);
                return iV;
            case 61:
                if (i6 != 2) {
                    return i2;
                }
                int iA = f.a(bArr, i2, fyVar);
                unsafe.putObject(obj, j, fyVar.c);
                unsafe.putInt(obj, j2, i5);
                return iA;
            case 63:
                if (i6 != 0) {
                    return i2;
                }
                int iR3 = f.r(bArr, i2, fyVar);
                int i15 = fyVar.a;
                Internal.EnumVerifier enumVerifierO = o(i9);
                if (enumVerifierO != null && !enumVerifierO.isInRange(i15)) {
                    r(obj).storeField(i4, Long.valueOf(i15));
                    return iR3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i15));
                unsafe.putInt(obj, j2, i5);
                return iR3;
            case 66:
                if (i6 != 0) {
                    return i2;
                }
                int iR4 = f.r(bArr, i2, fyVar);
                unsafe.putObject(obj, j, Integer.valueOf(CodedInputStream.decodeZigZag32(fyVar.a)));
                unsafe.putInt(obj, j2, i5);
                return iR4;
            case 67:
                if (i6 != 0) {
                    return i2;
                }
                int iT3 = f.t(bArr, i2, fyVar);
                unsafe.putObject(obj, j, Long.valueOf(CodedInputStream.decodeZigZag64(fyVar.b)));
                unsafe.putInt(obj, j2, i5);
                return iT3;
            case 68:
                if (i6 == 3) {
                    Object objA2 = A(i5, i9, obj);
                    int iU = f.u(objA2, q(i9), bArr, i2, i3, (i4 & (-8)) | 4, fyVar);
                    Q(i5, obj, objA2, i9);
                    return iU;
                }
                break;
        }
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int J(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, long j2, fy fyVar) throws InvalidProtocolBufferException {
        int iS;
        Unsafe unsafe = r;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(obj, j2);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity2.size();
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, protobufListMutableCopyWithCapacity2);
        }
        Internal.ProtobufList protobufList = protobufListMutableCopyWithCapacity2;
        switch (i8) {
            case 18:
            case 35:
                if (i6 == 2) {
                    return f.h(bArr, i2, protobufList, fyVar);
                }
                if (i6 == 1) {
                    a0 a0Var = (a0) protobufList;
                    a0Var.addDouble(Double.longBitsToDouble(f.c(i2, bArr)));
                    int i9 = i2 + 8;
                    while (i9 < i3) {
                        int iR = f.r(bArr, i9, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        a0Var.addDouble(Double.longBitsToDouble(f.c(iR, bArr)));
                        i9 = iR + 8;
                    }
                    return i9;
                }
                return i2;
            case 19:
            case 36:
                if (i6 == 2) {
                    return f.k(bArr, i2, protobufList, fyVar);
                }
                if (i6 == 5) {
                    s0 s0Var = (s0) protobufList;
                    s0Var.addFloat(Float.intBitsToFloat(f.b(i2, bArr)));
                    int i10 = i2 + 4;
                    while (i10 < i3) {
                        int iR2 = f.r(bArr, i10, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        s0Var.addFloat(Float.intBitsToFloat(f.b(iR2, bArr)));
                        i10 = iR2 + 4;
                    }
                    return i10;
                }
                return i2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i6 == 2) {
                    h1 h1Var = (h1) protobufList;
                    int iR3 = f.r(bArr, i2, fyVar);
                    int i11 = fyVar.a + iR3;
                    while (iR3 < i11) {
                        iR3 = f.t(bArr, iR3, fyVar);
                        h1Var.addLong(fyVar.b);
                    }
                    if (iR3 == i11) {
                        return iR3;
                    }
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i6 == 0) {
                    h1 h1Var2 = (h1) protobufList;
                    int iT = f.t(bArr, i2, fyVar);
                    h1Var2.addLong(fyVar.b);
                    while (iT < i3) {
                        int iR4 = f.r(bArr, iT, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        iT = f.t(bArr, iR4, fyVar);
                        h1Var2.addLong(fyVar.b);
                    }
                    return iT;
                }
                return i2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i6 == 2) {
                    return f.n(bArr, i2, protobufList, fyVar);
                }
                if (i6 == 0) {
                    return f.s(i4, bArr, i2, i3, protobufList, fyVar);
                }
                return i2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i6 == 2) {
                    return f.j(bArr, i2, protobufList, fyVar);
                }
                if (i6 == 1) {
                    h1 h1Var3 = (h1) protobufList;
                    h1Var3.addLong(f.c(i2, bArr));
                    int i12 = i2 + 8;
                    while (i12 < i3) {
                        int iR5 = f.r(bArr, i12, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        h1Var3.addLong(f.c(iR5, bArr));
                        i12 = iR5 + 8;
                    }
                    return i12;
                }
                return i2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i6 == 2) {
                    return f.i(bArr, i2, protobufList, fyVar);
                }
                if (i6 == 5) {
                    y0 y0Var = (y0) protobufList;
                    y0Var.addInt(f.b(i2, bArr));
                    int i13 = i2 + 4;
                    while (i13 < i3) {
                        int iR6 = f.r(bArr, i13, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        y0Var.addInt(f.b(iR6, bArr));
                        i13 = iR6 + 4;
                    }
                    return i13;
                }
                return i2;
            case 25:
            case 42:
                if (i6 == 2) {
                    return f.g(bArr, i2, protobufList, fyVar);
                }
                if (i6 == 0) {
                    h hVar = (h) protobufList;
                    int iT2 = f.t(bArr, i2, fyVar);
                    hVar.addBoolean(fyVar.b != 0);
                    while (iT2 < i3) {
                        int iR7 = f.r(bArr, iT2, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        iT2 = f.t(bArr, iR7, fyVar);
                        hVar.addBoolean(fyVar.b != 0);
                    }
                    return iT2;
                }
                return i2;
            case 26:
                if (i6 == 2) {
                    if ((j & 536870912) == 0) {
                        int iR8 = f.r(bArr, i2, fyVar);
                        int i14 = fyVar.a;
                        if (i14 < 0) {
                            throw InvalidProtocolBufferException.negativeSize();
                        }
                        if (i14 == 0) {
                            protobufList.add("");
                        } else {
                            protobufList.add(new String(bArr, iR8, i14, Internal.UTF_8));
                            iR8 += i14;
                        }
                        while (true) {
                            if (iR8 >= i3) {
                                break;
                            }
                            int iR9 = f.r(bArr, iR8, fyVar);
                            if (i4 != fyVar.a) {
                                break;
                            }
                            iR8 = f.r(bArr, iR9, fyVar);
                            int i15 = fyVar.a;
                            if (i15 < 0) {
                                throw InvalidProtocolBufferException.negativeSize();
                            }
                            if (i15 == 0) {
                                protobufList.add("");
                            } else {
                                protobufList.add(new String(bArr, iR8, i15, Internal.UTF_8));
                                iR8 += i15;
                            }
                        }
                        return iR8;
                    }
                    int iR10 = f.r(bArr, i2, fyVar);
                    int i16 = fyVar.a;
                    if (i16 < 0) {
                        throw InvalidProtocolBufferException.negativeSize();
                    }
                    if (i16 == 0) {
                        protobufList.add("");
                    } else {
                        int i17 = iR10 + i16;
                        if (!n2.a.c(iR10, i17, bArr)) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        protobufList.add(new String(bArr, iR10, i16, Internal.UTF_8));
                        iR10 = i17;
                    }
                    while (true) {
                        if (iR10 >= i3) {
                            break;
                        }
                        int iR11 = f.r(bArr, iR10, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        iR10 = f.r(bArr, iR11, fyVar);
                        int i18 = fyVar.a;
                        if (i18 < 0) {
                            throw InvalidProtocolBufferException.negativeSize();
                        }
                        if (i18 == 0) {
                            protobufList.add("");
                        } else {
                            int i19 = iR10 + i18;
                            if (!n2.a.c(iR10, i19, bArr)) {
                                throw InvalidProtocolBufferException.invalidUtf8();
                            }
                            protobufList.add(new String(bArr, iR10, i18, Internal.UTF_8));
                            iR10 = i19;
                        }
                    }
                    return iR10;
                }
                return i2;
            case 27:
                if (i6 == 2) {
                    return f.f(q(i7), i4, bArr, i2, i3, protobufList, fyVar);
                }
                return i2;
            case 28:
                if (i6 == 2) {
                    int iR12 = f.r(bArr, i2, fyVar);
                    int i20 = fyVar.a;
                    if (i20 < 0) {
                        throw InvalidProtocolBufferException.negativeSize();
                    }
                    if (i20 > bArr.length - iR12) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    if (i20 == 0) {
                        protobufList.add(ByteString.EMPTY);
                    } else {
                        protobufList.add(ByteString.copyFrom(bArr, iR12, i20));
                        iR12 += i20;
                    }
                    while (true) {
                        if (iR12 >= i3) {
                            break;
                        }
                        int iR13 = f.r(bArr, iR12, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        iR12 = f.r(bArr, iR13, fyVar);
                        int i21 = fyVar.a;
                        if (i21 < 0) {
                            throw InvalidProtocolBufferException.negativeSize();
                        }
                        if (i21 > bArr.length - iR12) {
                            throw InvalidProtocolBufferException.truncatedMessage();
                        }
                        if (i21 == 0) {
                            protobufList.add(ByteString.EMPTY);
                        } else {
                            protobufList.add(ByteString.copyFrom(bArr, iR12, i21));
                            iR12 += i21;
                        }
                    }
                    return iR12;
                }
                return i2;
            case 30:
            case 44:
                if (i6 != 2) {
                    if (i6 == 0) {
                        iS = f.s(i4, bArr, i2, i3, protobufList, fyVar);
                    }
                    return i2;
                }
                iS = f.n(bArr, i2, protobufList, fyVar);
                z1.k(obj, i5, protobufList, o(i7), null, this.n);
                return iS;
            case 33:
            case 47:
                if (i6 == 2) {
                    return f.l(bArr, i2, protobufList, fyVar);
                }
                if (i6 == 0) {
                    y0 y0Var2 = (y0) protobufList;
                    int iR14 = f.r(bArr, i2, fyVar);
                    y0Var2.addInt(CodedInputStream.decodeZigZag32(fyVar.a));
                    while (iR14 < i3) {
                        int iR15 = f.r(bArr, iR14, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        iR14 = f.r(bArr, iR15, fyVar);
                        y0Var2.addInt(CodedInputStream.decodeZigZag32(fyVar.a));
                    }
                    return iR14;
                }
                return i2;
            case 34:
            case 48:
                if (i6 == 2) {
                    return f.m(bArr, i2, protobufList, fyVar);
                }
                if (i6 == 0) {
                    h1 h1Var4 = (h1) protobufList;
                    int iT3 = f.t(bArr, i2, fyVar);
                    h1Var4.addLong(CodedInputStream.decodeZigZag64(fyVar.b));
                    while (iT3 < i3) {
                        int iR16 = f.r(bArr, iT3, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        iT3 = f.t(bArr, iR16, fyVar);
                        h1Var4.addLong(CodedInputStream.decodeZigZag64(fyVar.b));
                    }
                    return iT3;
                }
                return i2;
            case 49:
                if (i6 == 3) {
                    o69 o69VarQ = q(i7);
                    int i22 = (i4 & (-8)) | 4;
                    int iD = f.d(o69VarQ, bArr, i2, i3, i22, fyVar);
                    int i23 = i22;
                    protobufList.add(fyVar.c);
                    while (iD < i3) {
                        int iR17 = f.r(bArr, iD, fyVar);
                        if (i4 != fyVar.a) {
                            break;
                        }
                        int i24 = i23;
                        iD = f.d(o69VarQ, bArr, iR17, i3, i24, fyVar);
                        protobufList.add(fyVar.c);
                        i23 = i24;
                    }
                    return iD;
                }
                return i2;
            default:
                return i2;
        }
    }

    public final void K(Object obj, int i2, s sVar) {
        if ((536870912 & i2) != 0) {
            awa.q(obj, i2 & 1048575, sVar.Q());
        } else if (this.g) {
            awa.q(obj, i2 & 1048575, sVar.M());
        } else {
            awa.q(obj, i2 & 1048575, sVar.j());
        }
    }

    public final void M(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        awa.o((1 << (i3 >>> 20)) | awa.c.i(j, obj), j, obj);
    }

    public final void N(int i2, int i3, Object obj) {
        awa.o(i2, this.a[i3 + 2] & 1048575, obj);
    }

    public final int O(int i2, int i3) {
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

    public final void P(int i2, Object obj, Object obj2) {
        r.putObject(obj, S(i2) & 1048575, obj2);
        M(i2, obj);
    }

    public final void Q(int i2, Object obj, Object obj2, int i3) {
        r.putObject(obj, S(i3) & 1048575, obj2);
        N(i2, i3, obj);
    }

    public final int S(int i2) {
        return this.a[i2 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public final void T(Object obj, iwb iwbVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2;
        m1 m1Var = this;
        boolean z3 = m1Var.f;
        mh3 mh3Var = m1Var.o;
        if (z3) {
            q0 q0VarC = mh3Var.c(obj);
            if (q0VarC.k()) {
                entry = null;
                it = null;
            } else {
                Iterator itN = q0VarC.n();
                entry = (Map.Entry) itN.next();
                it = itN;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = m1Var.a;
        int length = iArr.length;
        Unsafe unsafe = r;
        int i7 = 0;
        int i8 = 1048575;
        int i9 = 0;
        while (i7 < length) {
            int iS = m1Var.S(i7);
            int i10 = iArr[i7];
            int iR = R(iS);
            Map.Entry entry2 = entry;
            if (iR <= 17) {
                int i11 = iArr[i7 + 2];
                z = true;
                int i12 = i11 & 1048575;
                if (i12 != i8) {
                    i9 = i12 == 1048575 ? 0 : unsafe.getInt(obj, i12);
                    i8 = i12;
                }
                int i13 = 1 << (i11 >>> 20);
                int i14 = i9;
                i4 = i13;
                i3 = i8;
                i2 = i14;
            } else {
                int i15 = i8;
                z = true;
                i2 = i9;
                i3 = i15;
                i4 = 0;
            }
            while (true) {
                i5 = i3;
                if (entry2 == null || mh3Var.a(entry2) > i10) {
                    break;
                }
                mh3Var.h(iwbVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                i3 = i5;
            }
            int i16 = iS & 1048575;
            Iterator it2 = it;
            int[] iArr2 = iArr;
            long j = i16;
            switch (iR) {
                case 0:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeDouble(i10, awa.c.g(j, obj));
                    }
                    break;
                case 1:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeFloat(i10, awa.c.h(j, obj));
                    }
                    m1Var = this;
                    break;
                case 2:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).f(i10, unsafe.getLong(obj, j));
                    }
                    m1Var = this;
                    break;
                case 3:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeUInt64(i10, unsafe.getLong(obj, j));
                    }
                    m1Var = this;
                    break;
                case 4:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).e(i10, unsafe.getInt(obj, j));
                    }
                    m1Var = this;
                    break;
                case 5:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).c(i10, unsafe.getLong(obj, j));
                    }
                    m1Var = this;
                    break;
                case 6:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).b(i10, unsafe.getInt(obj, j));
                    }
                    m1Var = this;
                    break;
                case 7:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeBool(i10, awa.c.e(j, obj));
                    }
                    m1Var = this;
                    break;
                case 8:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        V(i10, unsafe.getObject(obj, j), iwbVar);
                    }
                    m1Var = this;
                    break;
                case 9:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).g(i10, unsafe.getObject(obj, j), m1Var.q(i7));
                    }
                    break;
                case 10:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a(i10, (ByteString) unsafe.getObject(obj, j));
                    }
                    m1Var = this;
                    break;
                case 11:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeUInt32(i10, unsafe.getInt(obj, j));
                    }
                    m1Var = this;
                    break;
                case 12:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeEnum(i10, unsafe.getInt(obj, j));
                    }
                    m1Var = this;
                    break;
                case 13:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeSFixed32(i10, unsafe.getInt(obj, j));
                    }
                    m1Var = this;
                    break;
                case 14:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeSFixed64(i10, unsafe.getLong(obj, j));
                    }
                    m1Var = this;
                    break;
                case 15:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeSInt32(i10, unsafe.getInt(obj, j));
                    }
                    m1Var = this;
                    break;
                case 16:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).a.writeSInt64(i10, unsafe.getLong(obj, j));
                    }
                    m1Var = this;
                    break;
                case 17:
                    i6 = i5;
                    if (m1Var.t(obj, i7, i6, i2, i4)) {
                        ((z) iwbVar).d(i10, unsafe.getObject(obj, j), m1Var.q(i7));
                    }
                    break;
                case 18:
                    z1.q(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 19:
                    z1.u(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 20:
                    z1.x(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 21:
                    z1.F(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 22:
                    z1.w(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 23:
                    z1.t(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 24:
                    z1.s(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 25:
                    z1.o(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 26:
                    z1.D(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar);
                    i6 = i5;
                    break;
                case 27:
                    z1.y(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, m1Var.q(i7));
                    i6 = i5;
                    break;
                case 28:
                    z1.p(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar);
                    i6 = i5;
                    break;
                case 29:
                    z2 = false;
                    z1.E(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 30:
                    z2 = false;
                    z1.r(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 31:
                    z2 = false;
                    z1.z(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 32:
                    z2 = false;
                    z1.A(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 33:
                    z2 = false;
                    z1.B(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 34:
                    z2 = false;
                    z1.C(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, false);
                    i6 = i5;
                    break;
                case 35:
                    z1.q(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 36:
                    z1.u(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 37:
                    z1.x(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 38:
                    z1.F(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 39:
                    z1.w(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 40:
                    z1.t(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 41:
                    z1.s(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 42:
                    z1.o(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 43:
                    z1.E(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 44:
                    z1.r(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 45:
                    z1.z(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 46:
                    z1.A(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 47:
                    z1.B(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 48:
                    z1.C(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, z);
                    i6 = i5;
                    break;
                case 49:
                    z1.v(iArr2[i7], (List) unsafe.getObject(obj, j), iwbVar, m1Var.q(i7));
                    i6 = i5;
                    break;
                case 50:
                    m1Var.U(iwbVar, i10, unsafe.getObject(obj, j), i7);
                    i6 = i5;
                    break;
                case 51:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeDouble(i10, ((Double) awa.c.k(j, obj)).doubleValue());
                    }
                    i6 = i5;
                    break;
                case 52:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeFloat(i10, ((Float) awa.c.k(j, obj)).floatValue());
                    }
                    i6 = i5;
                    break;
                case 53:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).f(i10, F(j, obj));
                    }
                    i6 = i5;
                    break;
                case 54:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeUInt64(i10, F(j, obj));
                    }
                    i6 = i5;
                    break;
                case 55:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).e(i10, E(j, obj));
                    }
                    i6 = i5;
                    break;
                case 56:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).c(i10, F(j, obj));
                    }
                    i6 = i5;
                    break;
                case 57:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).b(i10, E(j, obj));
                    }
                    i6 = i5;
                    break;
                case 58:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeBool(i10, ((Boolean) awa.c.k(j, obj)).booleanValue());
                    }
                    i6 = i5;
                    break;
                case 59:
                    if (m1Var.v(i10, i7, obj)) {
                        V(i10, unsafe.getObject(obj, j), iwbVar);
                    }
                    i6 = i5;
                    break;
                case 60:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).g(i10, unsafe.getObject(obj, j), m1Var.q(i7));
                    }
                    i6 = i5;
                    break;
                case 61:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a(i10, (ByteString) unsafe.getObject(obj, j));
                    }
                    i6 = i5;
                    break;
                case 62:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeUInt32(i10, E(j, obj));
                    }
                    i6 = i5;
                    break;
                case 63:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeEnum(i10, E(j, obj));
                    }
                    i6 = i5;
                    break;
                case 64:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeSFixed32(i10, E(j, obj));
                    }
                    i6 = i5;
                    break;
                case 65:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeSFixed64(i10, F(j, obj));
                    }
                    i6 = i5;
                    break;
                case 66:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeSInt32(i10, E(j, obj));
                    }
                    i6 = i5;
                    break;
                case 67:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).a.writeSInt64(i10, F(j, obj));
                    }
                    i6 = i5;
                    break;
                case 68:
                    if (m1Var.v(i10, i7, obj)) {
                        ((z) iwbVar).d(i10, unsafe.getObject(obj, j), m1Var.q(i7));
                    }
                    i6 = i5;
                    break;
                default:
                    i6 = i5;
                    break;
            }
            i7 += 3;
            i9 = i2;
            it = it2;
            iArr = iArr2;
            i8 = i6;
            entry = entry2;
        }
        Iterator it3 = it;
        while (entry != null) {
            mh3Var.h(iwbVar, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        ((l2) m1Var.n).getClass();
        ((GeneratedMessageLite) obj).unknownFields.writeTo(iwbVar);
    }

    public final void U(iwb iwbVar, int i2, Object obj, int i3) throws IOException {
        if (obj != null) {
            Object objP = p(i3);
            this.p.getClass();
            j1 metadata = ((MapEntryLite) objP).getMetadata();
            MapFieldLite mapFieldLite = (MapFieldLite) obj;
            z zVar = (z) iwbVar;
            CodedOutputStream codedOutputStream = zVar.a;
            CodedOutputStream codedOutputStream2 = zVar.a;
            if (!codedOutputStream.isSerializationDeterministic()) {
                Iterator it = mapFieldLite.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    codedOutputStream.writeTag(i2, 2);
                    codedOutputStream.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
                    MapEntryLite.writeTo(codedOutputStream, metadata, entry.getKey(), entry.getValue());
                }
                return;
            }
            int i4 = 0;
            switch (y.a[metadata.a.ordinal()]) {
                case 1:
                    Boolean bool = Boolean.FALSE;
                    V v = mapFieldLite.get(bool);
                    if (v != 0) {
                        codedOutputStream2.writeTag(i2, 2);
                        codedOutputStream2.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, bool, v));
                        MapEntryLite.writeTo(codedOutputStream2, metadata, bool, v);
                    }
                    Boolean bool2 = Boolean.TRUE;
                    V v2 = mapFieldLite.get(bool2);
                    if (v2 != 0) {
                        codedOutputStream2.writeTag(i2, 2);
                        codedOutputStream2.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, bool2, v2));
                        MapEntryLite.writeTo(codedOutputStream2, metadata, bool2, v2);
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    int size = mapFieldLite.size();
                    int[] iArr = new int[size];
                    Iterator it2 = mapFieldLite.keySet().iterator();
                    int i5 = 0;
                    while (it2.hasNext()) {
                        iArr[i5] = ((Integer) it2.next()).intValue();
                        i5++;
                    }
                    Arrays.sort(iArr);
                    while (i4 < size) {
                        int i6 = iArr[i4];
                        V v3 = mapFieldLite.get(Integer.valueOf(i6));
                        codedOutputStream.writeTag(i2, 2);
                        codedOutputStream.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Integer.valueOf(i6), v3));
                        MapEntryLite.writeTo(codedOutputStream, metadata, Integer.valueOf(i6), v3);
                        i4++;
                    }
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    int size2 = mapFieldLite.size();
                    long[] jArr = new long[size2];
                    Iterator it3 = mapFieldLite.keySet().iterator();
                    int i7 = 0;
                    while (it3.hasNext()) {
                        jArr[i7] = ((Long) it3.next()).longValue();
                        i7++;
                    }
                    Arrays.sort(jArr);
                    while (i4 < size2) {
                        long j = jArr[i4];
                        V v4 = mapFieldLite.get(Long.valueOf(j));
                        codedOutputStream.writeTag(i2, 2);
                        codedOutputStream.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Long.valueOf(j), v4));
                        MapEntryLite.writeTo(codedOutputStream, metadata, Long.valueOf(j), v4);
                        i4++;
                    }
                    break;
                case 12:
                    int size3 = mapFieldLite.size();
                    String[] strArr = new String[size3];
                    Iterator it4 = mapFieldLite.keySet().iterator();
                    int i8 = 0;
                    while (it4.hasNext()) {
                        strArr[i8] = (String) it4.next();
                        i8++;
                    }
                    Arrays.sort(strArr);
                    while (i4 < size3) {
                        String str = strArr[i4];
                        V v5 = mapFieldLite.get(str);
                        codedOutputStream.writeTag(i2, 2);
                        codedOutputStream.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, str, v5));
                        MapEntryLite.writeTo(codedOutputStream, metadata, str, v5);
                        i4++;
                    }
                    break;
                default:
                    l2c.h(metadata.a, "does not support key type: ");
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.o69
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                break;
            }
            int iS = S(i2);
            long j = 1048575 & iS;
            int i3 = iArr[i2];
            switch (R(iS)) {
                case 0:
                    if (!s(i2, obj2)) {
                        obj3 = obj;
                    } else {
                        xva xvaVar = awa.c;
                        obj3 = obj;
                        xvaVar.p(obj3, j, xvaVar.g(j, obj2));
                        M(i2, obj3);
                    }
                    break;
                case 1:
                    if (s(i2, obj2)) {
                        xva xvaVar2 = awa.c;
                        xvaVar2.q(obj, j, xvaVar2.h(j, obj2));
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (s(i2, obj2)) {
                        awa.p(obj, j, awa.c.j(j, obj2));
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (s(i2, obj2)) {
                        awa.p(obj, j, awa.c.j(j, obj2));
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (s(i2, obj2)) {
                        awa.o(awa.c.i(j, obj2), j, obj);
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (s(i2, obj2)) {
                        awa.p(obj, j, awa.c.j(j, obj2));
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (s(i2, obj2)) {
                        awa.o(awa.c.i(j, obj2), j, obj);
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (s(i2, obj2)) {
                        xva xvaVar3 = awa.c;
                        xvaVar3.m(obj, j, xvaVar3.e(j, obj2));
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (s(i2, obj2)) {
                        awa.q(obj, j, awa.c.k(j, obj2));
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    x(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (s(i2, obj2)) {
                        awa.q(obj, j, awa.c.k(j, obj2));
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (s(i2, obj2)) {
                        awa.o(awa.c.i(j, obj2), j, obj);
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (s(i2, obj2)) {
                        awa.o(awa.c.i(j, obj2), j, obj);
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (s(i2, obj2)) {
                        awa.o(awa.c.i(j, obj2), j, obj);
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (s(i2, obj2)) {
                        awa.p(obj, j, awa.c.j(j, obj2));
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (s(i2, obj2)) {
                        awa.o(awa.c.i(j, obj2), j, obj);
                        M(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (s(i2, obj2)) {
                        awa.p(obj, j, awa.c.j(j, obj2));
                        M(i2, obj);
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
                    this.m.b(obj, j, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = z1.a;
                    xva xvaVar4 = awa.c;
                    Object objK = xvaVar4.k(j, obj);
                    Object objK2 = xvaVar4.k(j, obj2);
                    this.p.getClass();
                    awa.q(obj, j, f66.a(objK, objK2));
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
                        awa.q(obj, j, awa.c.k(j, obj2));
                        N(i3, i2, obj);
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
                        awa.q(obj, j, awa.c.k(j, obj2));
                        N(i3, i2, obj);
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
        Object obj4 = obj;
        z1.l(this.n, obj4, obj2);
        if (this.f) {
            mh3 mh3Var = this.o;
            q0 q0VarC = mh3Var.c(obj2);
            if (q0VarC.k()) {
                return;
            }
            mh3Var.d(obj4).p(q0VarC);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[SYNTHETIC] */
    @Override // defpackage.o69
    public final void b(Object obj) {
        if (u(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.clearMemoizedSerializedSize();
                generatedMessageLite.clearMemoizedHashCode();
                generatedMessageLite.markImmutable();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iS = S(i2);
                long j = 1048575 & iS;
                int iR = R(iS);
                if (iR != 9) {
                    if (iR != 60 && iR != 68) {
                        switch (iR) {
                            case 17:
                                if (s(i2, obj)) {
                                    q(i2).b(r.getObject(obj, j));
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
                                this.m.a(j, obj);
                                break;
                            case 50:
                                Unsafe unsafe = r;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.p.getClass();
                                    ((MapFieldLite) object).makeImmutable();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (v(iArr[i2], i2, obj)) {
                        q(i2).b(r.getObject(obj, j));
                    }
                } else if (s(i2, obj)) {
                    q(i2).b(r.getObject(obj, j));
                }
            }
            ((l2) this.n).getClass();
            ((GeneratedMessageLite) obj).unknownFields.makeImmutable();
            if (this.f) {
                this.o.f(obj);
            }
        }
    }

    @Override // defpackage.o69
    public final Object c() {
        this.l.getClass();
        return ((GeneratedMessageLite) this.e).newMutableInstance();
    }

    @Override // defpackage.o69
    public final boolean d(Object obj) {
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.j) {
            int i7 = this.f1101i[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int iS = S(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = r.getInt(obj, i10);
                }
                i3 = i5;
                i2 = i10;
            } else {
                int i12 = i5;
                i2 = i4;
                i3 = i12;
            }
            if ((268435456 & iS) == 0 || t(obj, i7, i2, i3, i11)) {
                int iR = R(iS);
                if (iR == 9 || iR == 17) {
                    if (!t(obj, i7, i2, i3, i11)) {
                        continue;
                    } else if (!q(i7).d(awa.c.k(iS & 1048575, obj))) {
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3;
                } else {
                    if (iR != 27) {
                        if (iR == 60 || iR == 68) {
                            if (!v(i8, i7, obj)) {
                                continue;
                            } else if (!q(i7).d(awa.c.k(iS & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i2;
                            i5 = i3;
                        } else if (iR != 49) {
                            if (iR != 50) {
                                continue;
                            } else {
                                Object objK = awa.c.k(iS & 1048575, obj);
                                this.p.getClass();
                                MapFieldLite mapFieldLite = (MapFieldLite) objK;
                                if (!mapFieldLite.isEmpty() && ((MapEntryLite) p(i7)).getMetadata().c.getJavaType() == WireFormat.JavaType.MESSAGE) {
                                    o69 o69VarA = null;
                                    for (Object obj2 : mapFieldLite.values()) {
                                        if (o69VarA == null) {
                                            o69VarA = hb8.c.a(obj2.getClass());
                                        }
                                        if (!o69VarA.d(obj2)) {
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i2;
                            i5 = i3;
                        }
                    }
                    List list = (List) awa.c.k(iS & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        o69 o69VarQ = q(i7);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (o69VarQ.d(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3;
                }
            }
        }
        return !this.f || this.o.c(obj).l();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    @Override // defpackage.o69
    public final void e(MessageLite messageLite, iwb iwbVar) throws IOException {
        Iterator itF;
        Map.Entry entry;
        ((z) iwbVar).getClass();
        if (Writer$FieldOrder.ASCENDING != Writer$FieldOrder.DESCENDING) {
            T(messageLite, iwbVar);
            return;
        }
        ((l2) this.n).getClass();
        ((GeneratedMessageLite) messageLite).unknownFields.writeTo(iwbVar);
        boolean z = this.f;
        mh3 mh3Var = this.o;
        if (z) {
            q0 q0VarC = mh3Var.c(messageLite);
            if (q0VarC.k()) {
                itF = null;
                entry = null;
            } else {
                itF = q0VarC.f();
                entry = (Map.Entry) itF.next();
            }
        } else {
            itF = null;
            entry = null;
        }
        int[] iArr = this.a;
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iS = S(length);
            int i2 = iArr[length];
            while (entry != null && mh3Var.a(entry) > i2) {
                mh3Var.h(iwbVar, entry);
                entry = itF.hasNext() ? (Map.Entry) itF.next() : null;
            }
            switch (R(iS)) {
                case 0:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeDouble(i2, awa.c.g(iS & 1048575, messageLite));
                    }
                    break;
                case 1:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeFloat(i2, awa.c.h(iS & 1048575, messageLite));
                    }
                    break;
                case 2:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).f(i2, awa.c.j(iS & 1048575, messageLite));
                    }
                    break;
                case 3:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeUInt64(i2, awa.c.j(iS & 1048575, messageLite));
                    }
                    break;
                case 4:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).e(i2, awa.c.i(iS & 1048575, messageLite));
                    }
                    break;
                case 5:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).c(i2, awa.c.j(iS & 1048575, messageLite));
                    }
                    break;
                case 6:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).b(i2, awa.c.i(iS & 1048575, messageLite));
                    }
                    break;
                case 7:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeBool(i2, awa.c.e(iS & 1048575, messageLite));
                    }
                    break;
                case 8:
                    if (s(length, messageLite)) {
                        V(i2, awa.c.k(iS & 1048575, messageLite), iwbVar);
                    }
                    break;
                case 9:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).g(i2, awa.c.k(iS & 1048575, messageLite), q(length));
                    }
                    break;
                case 10:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a(i2, (ByteString) awa.c.k(iS & 1048575, messageLite));
                    }
                    break;
                case 11:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeUInt32(i2, awa.c.i(iS & 1048575, messageLite));
                    }
                    break;
                case 12:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeEnum(i2, awa.c.i(iS & 1048575, messageLite));
                    }
                    break;
                case 13:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeSFixed32(i2, awa.c.i(iS & 1048575, messageLite));
                    }
                    break;
                case 14:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeSFixed64(i2, awa.c.j(iS & 1048575, messageLite));
                    }
                    break;
                case 15:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeSInt32(i2, awa.c.i(iS & 1048575, messageLite));
                    }
                    break;
                case 16:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).a.writeSInt64(i2, awa.c.j(iS & 1048575, messageLite));
                    }
                    break;
                case 17:
                    if (s(length, messageLite)) {
                        ((z) iwbVar).d(i2, awa.c.k(iS & 1048575, messageLite), q(length));
                    }
                    break;
                case 18:
                    z1.q(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 19:
                    z1.u(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 20:
                    z1.x(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 21:
                    z1.F(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 22:
                    z1.w(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 23:
                    z1.t(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 24:
                    z1.s(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 25:
                    z1.o(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 26:
                    z1.D(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar);
                    break;
                case 27:
                    z1.y(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, q(length));
                    break;
                case 28:
                    z1.p(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar);
                    break;
                case 29:
                    z1.E(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 30:
                    z1.r(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 31:
                    z1.z(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 32:
                    z1.A(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 33:
                    z1.B(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 34:
                    z1.C(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, false);
                    break;
                case 35:
                    z1.q(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 36:
                    z1.u(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 37:
                    z1.x(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 38:
                    z1.F(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 39:
                    z1.w(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 40:
                    z1.t(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 41:
                    z1.s(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 42:
                    z1.o(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 43:
                    z1.E(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 44:
                    z1.r(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 45:
                    z1.z(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 46:
                    z1.A(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 47:
                    z1.B(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 48:
                    z1.C(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, true);
                    break;
                case 49:
                    z1.v(iArr[length], (List) awa.c.k(iS & 1048575, messageLite), iwbVar, q(length));
                    break;
                case 50:
                    U(iwbVar, i2, awa.c.k(iS & 1048575, messageLite), length);
                    break;
                case 51:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeDouble(i2, ((Double) awa.c.k(iS & 1048575, messageLite)).doubleValue());
                    }
                    break;
                case 52:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeFloat(i2, ((Float) awa.c.k(iS & 1048575, messageLite)).floatValue());
                    }
                    break;
                case 53:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).f(i2, F(iS & 1048575, messageLite));
                    }
                    break;
                case 54:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeUInt64(i2, F(iS & 1048575, messageLite));
                    }
                    break;
                case 55:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).e(i2, E(iS & 1048575, messageLite));
                    }
                    break;
                case 56:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).c(i2, F(iS & 1048575, messageLite));
                    }
                    break;
                case 57:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).b(i2, E(iS & 1048575, messageLite));
                    }
                    break;
                case 58:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeBool(i2, ((Boolean) awa.c.k(iS & 1048575, messageLite)).booleanValue());
                    }
                    break;
                case 59:
                    if (v(i2, length, messageLite)) {
                        V(i2, awa.c.k(iS & 1048575, messageLite), iwbVar);
                    }
                    break;
                case 60:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).g(i2, awa.c.k(iS & 1048575, messageLite), q(length));
                    }
                    break;
                case 61:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a(i2, (ByteString) awa.c.k(iS & 1048575, messageLite));
                    }
                    break;
                case 62:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeUInt32(i2, E(iS & 1048575, messageLite));
                    }
                    break;
                case 63:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeEnum(i2, E(iS & 1048575, messageLite));
                    }
                    break;
                case 64:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeSFixed32(i2, E(iS & 1048575, messageLite));
                    }
                    break;
                case 65:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeSFixed64(i2, F(iS & 1048575, messageLite));
                    }
                    break;
                case 66:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeSInt32(i2, E(iS & 1048575, messageLite));
                    }
                    break;
                case 67:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).a.writeSInt64(i2, F(iS & 1048575, messageLite));
                    }
                    break;
                case 68:
                    if (v(i2, length, messageLite)) {
                        ((z) iwbVar).d(i2, awa.c.k(iS & 1048575, messageLite), q(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            mh3Var.h(iwbVar, entry);
            entry = itF.hasNext() ? (Map.Entry) itF.next() : null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:317:0x06b1 A[PHI: r0 r1
      0x06b1: PHI (r0v6 com.google.protobuf.m1) = 
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v30 com.google.protobuf.m1)
      (r0v36 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
      (r0v1 com.google.protobuf.m1)
     binds: [B:21:0x0055, B:315:0x06a7, B:281:0x0601, B:267:0x05bd, B:259:0x0598, B:252:0x0572, B:167:0x0383, B:162:0x0363, B:157:0x0343, B:152:0x0327, B:147:0x030b, B:142:0x02ef, B:137:0x02cf, B:132:0x02af, B:127:0x0291, B:122:0x0276, B:117:0x025b, B:112:0x023c, B:107:0x021d, B:101:0x01fd, B:83:0x017f, B:80:0x0172, B:77:0x0162, B:74:0x0152, B:71:0x0142, B:68:0x0136, B:65:0x012a, B:62:0x011d, B:55:0x00fd, B:49:0x00d9, B:46:0x00c8, B:43:0x00b9, B:40:0x00aa, B:37:0x009f, B:34:0x0094, B:31:0x0085, B:28:0x0076, B:24:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x06b1: PHI (r1v2 com.google.protobuf.AbstractMessageLite) = 
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v3 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
      (r1v1 com.google.protobuf.AbstractMessageLite)
     binds: [B:21:0x0055, B:315:0x06a7, B:281:0x0601, B:267:0x05bd, B:259:0x0598, B:252:0x0572, B:167:0x0383, B:162:0x0363, B:157:0x0343, B:152:0x0327, B:147:0x030b, B:142:0x02ef, B:137:0x02cf, B:132:0x02af, B:127:0x0291, B:122:0x0276, B:117:0x025b, B:112:0x023c, B:107:0x021d, B:101:0x01fd, B:83:0x017f, B:80:0x0172, B:77:0x0162, B:74:0x0152, B:71:0x0142, B:68:0x0136, B:65:0x012a, B:62:0x011d, B:55:0x00fd, B:49:0x00d9, B:46:0x00c8, B:43:0x00b9, B:40:0x00aa, B:37:0x009f, B:34:0x0094, B:31:0x0085, B:28:0x0076, B:24:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x01a0  */
    @Override // defpackage.o69
    public final int f(AbstractMessageLite abstractMessageLite) {
        int i2;
        int iComputeDoubleSize;
        int iComputeFloatSize;
        int iComputeInt64Size;
        int iComputeTagSize;
        int size;
        int i3;
        int iComputeTagSize2;
        int iComputeTagSize3;
        int size2;
        int iComputeTagSize4;
        int iComputeUInt32SizeNoTag;
        int iComputeGroupSize;
        m1 m1Var = this;
        AbstractMessageLite abstractMessageLite2 = abstractMessageLite;
        Unsafe unsafe = r;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int iComputeBytesSize = 0;
        int i7 = 1048575;
        while (true) {
            int[] iArr = m1Var.a;
            if (i5 >= iArr.length) {
                break;
            }
            int iS = m1Var.S(i5);
            int iR = R(iS);
            int i8 = iArr[i5];
            int i9 = iArr[i5 + 2];
            int i10 = i9 & i4;
            if (iR <= 17) {
                if (i10 != i7) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(abstractMessageLite2, i10);
                    i7 = i10;
                }
                i2 = 1 << (i9 >>> 20);
            } else {
                i2 = 0;
            }
            int i11 = iComputeBytesSize;
            long j = iS & i4;
            if (iR < FieldType.DOUBLE_LIST_PACKED.id() || iR > FieldType.SINT64_LIST_PACKED.id()) {
                i10 = 0;
            }
            boolean z = m1Var.f1100h;
            switch (iR) {
                case 0:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(i8, 0.0d);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 1:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeFloatSize = CodedOutputStream.computeFloatSize(i8, 0.0f);
                        iComputeBytesSize = iComputeFloatSize + i11;
                        m1Var = this;
                        abstractMessageLite2 = abstractMessageLite;
                    }
                    m1Var = this;
                    abstractMessageLite2 = abstractMessageLite;
                    iComputeBytesSize = i11;
                    break;
                case 2:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeInt64Size = CodedOutputStream.computeInt64Size(i8, unsafe.getLong(abstractMessageLite2, j));
                        iComputeBytesSize = iComputeInt64Size + i11;
                        m1Var = this;
                    }
                    m1Var = this;
                    iComputeBytesSize = i11;
                    break;
                case 3:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeInt64Size = CodedOutputStream.computeUInt64Size(i8, unsafe.getLong(abstractMessageLite2, j));
                        iComputeBytesSize = iComputeInt64Size + i11;
                        m1Var = this;
                    }
                    m1Var = this;
                    iComputeBytesSize = i11;
                    break;
                case 4:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeInt64Size = CodedOutputStream.computeInt32Size(i8, unsafe.getInt(abstractMessageLite2, j));
                        iComputeBytesSize = iComputeInt64Size + i11;
                        m1Var = this;
                    }
                    m1Var = this;
                    iComputeBytesSize = i11;
                    break;
                case 5:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeFloatSize = CodedOutputStream.computeFixed64Size(i8, 0L);
                        iComputeBytesSize = iComputeFloatSize + i11;
                        m1Var = this;
                        abstractMessageLite2 = abstractMessageLite;
                    }
                    m1Var = this;
                    abstractMessageLite2 = abstractMessageLite;
                    iComputeBytesSize = i11;
                    break;
                case 6:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeFloatSize = CodedOutputStream.computeFixed32Size(i8, 0);
                        iComputeBytesSize = iComputeFloatSize + i11;
                        m1Var = this;
                        abstractMessageLite2 = abstractMessageLite;
                    }
                    m1Var = this;
                    abstractMessageLite2 = abstractMessageLite;
                    iComputeBytesSize = i11;
                    break;
                case 7:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeFloatSize = CodedOutputStream.computeBoolSize(i8, true);
                        iComputeBytesSize = iComputeFloatSize + i11;
                        m1Var = this;
                        abstractMessageLite2 = abstractMessageLite;
                    }
                    m1Var = this;
                    abstractMessageLite2 = abstractMessageLite;
                    iComputeBytesSize = i11;
                    break;
                case 8:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        Object object = unsafe.getObject(abstractMessageLite2, j);
                        iComputeBytesSize = (object instanceof ByteString ? CodedOutputStream.computeBytesSize(i8, (ByteString) object) : CodedOutputStream.computeStringSize(i8, (String) object)) + i11;
                        m1Var = this;
                    }
                    m1Var = this;
                    iComputeBytesSize = i11;
                    break;
                case 9:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        Object object2 = unsafe.getObject(abstractMessageLite2, j);
                        o69 o69VarQ = m1Var.q(i5);
                        Class cls = z1.a;
                        iComputeDoubleSize = object2 instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSize(i8, (LazyFieldLite) object2) : CodedOutputStream.computeMessageSize(i8, (MessageLite) object2, o69VarQ);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 10:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeInt64Size = CodedOutputStream.computeBytesSize(i8, (ByteString) unsafe.getObject(abstractMessageLite2, j));
                        iComputeBytesSize = iComputeInt64Size + i11;
                        m1Var = this;
                    }
                    m1Var = this;
                    iComputeBytesSize = i11;
                    break;
                case 11:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeInt64Size = CodedOutputStream.computeUInt32Size(i8, unsafe.getInt(abstractMessageLite2, j));
                        iComputeBytesSize = iComputeInt64Size + i11;
                        m1Var = this;
                    }
                    m1Var = this;
                    iComputeBytesSize = i11;
                    break;
                case 12:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeInt64Size = CodedOutputStream.computeEnumSize(i8, unsafe.getInt(abstractMessageLite2, j));
                        iComputeBytesSize = iComputeInt64Size + i11;
                        m1Var = this;
                    }
                    m1Var = this;
                    iComputeBytesSize = i11;
                    break;
                case 13:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeFloatSize = CodedOutputStream.computeSFixed32Size(i8, 0);
                        iComputeBytesSize = iComputeFloatSize + i11;
                        m1Var = this;
                        abstractMessageLite2 = abstractMessageLite;
                    }
                    m1Var = this;
                    abstractMessageLite2 = abstractMessageLite;
                    iComputeBytesSize = i11;
                    break;
                case 14:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeFloatSize = CodedOutputStream.computeSFixed64Size(i8, 0L);
                        iComputeBytesSize = iComputeFloatSize + i11;
                        m1Var = this;
                        abstractMessageLite2 = abstractMessageLite;
                    }
                    m1Var = this;
                    abstractMessageLite2 = abstractMessageLite;
                    iComputeBytesSize = i11;
                    break;
                case 15:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeInt64Size = CodedOutputStream.computeSInt32Size(i8, unsafe.getInt(abstractMessageLite2, j));
                        iComputeBytesSize = iComputeInt64Size + i11;
                        m1Var = this;
                    }
                    m1Var = this;
                    iComputeBytesSize = i11;
                    break;
                case 16:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeInt64Size = CodedOutputStream.computeSInt64Size(i8, unsafe.getLong(abstractMessageLite2, j));
                        iComputeBytesSize = iComputeInt64Size + i11;
                        m1Var = this;
                    }
                    m1Var = this;
                    iComputeBytesSize = i11;
                    break;
                case 17:
                    if (m1Var.t(abstractMessageLite2, i5, i7, i6, i2)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(i8, (MessageLite) unsafe.getObject(abstractMessageLite2, j), m1Var.q(i5));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 18:
                    iComputeDoubleSize = z1.c(i8, (List) unsafe.getObject(abstractMessageLite2, j));
                    iComputeBytesSize = iComputeDoubleSize + i11;
                    break;
                case 19:
                    iComputeDoubleSize = z1.b(i8, (List) unsafe.getObject(abstractMessageLite2, j));
                    iComputeBytesSize = iComputeDoubleSize + i11;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls2 = z1.a;
                    if (list.size() == 0) {
                        iComputeTagSize = 0;
                    } else {
                        iComputeTagSize = (CodedOutputStream.computeTagSize(i8) * list.size()) + z1.e(list);
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls3 = z1.a;
                    size = list2.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i3 = z1.i(list2);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i8);
                        iComputeTagSize = (iComputeTagSize2 * size) + i3;
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls4 = z1.a;
                    size = list3.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i3 = z1.d(list3);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i8);
                        iComputeTagSize = (iComputeTagSize2 * size) + i3;
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 23:
                    iComputeDoubleSize = z1.c(i8, (List) unsafe.getObject(abstractMessageLite2, j));
                    iComputeBytesSize = iComputeDoubleSize + i11;
                    break;
                case 24:
                    iComputeDoubleSize = z1.b(i8, (List) unsafe.getObject(abstractMessageLite2, j));
                    iComputeBytesSize = iComputeDoubleSize + i11;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls5 = z1.a;
                    int size3 = list4.size();
                    iComputeBytesSize = i11 + (size3 == 0 ? 0 : CodedOutputStream.computeBoolSize(i8, true) * size3);
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls6 = z1.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iComputeTagSize = 0;
                    } else {
                        iComputeTagSize = CodedOutputStream.computeTagSize(i8) * size4;
                        if (list5 instanceof LazyStringList) {
                            LazyStringList lazyStringList = (LazyStringList) list5;
                            for (int i12 = 0; i12 < size4; i12++) {
                                Object raw = lazyStringList.getRaw(i12);
                                iComputeTagSize = (raw instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) raw) : CodedOutputStream.computeStringSizeNoTag((String) raw)) + iComputeTagSize;
                            }
                        } else {
                            for (int i13 = 0; i13 < size4; i13++) {
                                Object obj = list5.get(i13);
                                iComputeTagSize = (obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeStringSizeNoTag((String) obj)) + iComputeTagSize;
                            }
                        }
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractMessageLite2, j);
                    o69 o69VarQ2 = m1Var.q(i5);
                    Class cls7 = z1.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iComputeTagSize3 = 0;
                    } else {
                        iComputeTagSize3 = CodedOutputStream.computeTagSize(i8) * size5;
                        for (int i14 = 0; i14 < size5; i14++) {
                            Object obj2 = list6.get(i14);
                            iComputeTagSize3 = (obj2 instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSizeNoTag((LazyFieldLite) obj2) : CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj2, o69VarQ2)) + iComputeTagSize3;
                        }
                    }
                    iComputeBytesSize = i11 + iComputeTagSize3;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls8 = z1.a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iComputeTagSize = 0;
                    } else {
                        iComputeTagSize = CodedOutputStream.computeTagSize(i8) * size6;
                        for (int i15 = 0; i15 < list7.size(); i15++) {
                            iComputeTagSize += CodedOutputStream.computeBytesSizeNoTag((ByteString) list7.get(i15));
                        }
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls9 = z1.a;
                    size = list8.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i3 = z1.h(list8);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i8);
                        iComputeTagSize = (iComputeTagSize2 * size) + i3;
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls10 = z1.a;
                    size = list9.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i3 = z1.a(list9);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i8);
                        iComputeTagSize = (iComputeTagSize2 * size) + i3;
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 31:
                    iComputeDoubleSize = z1.b(i8, (List) unsafe.getObject(abstractMessageLite2, j));
                    iComputeBytesSize = iComputeDoubleSize + i11;
                    break;
                case 32:
                    iComputeDoubleSize = z1.c(i8, (List) unsafe.getObject(abstractMessageLite2, j));
                    iComputeBytesSize = iComputeDoubleSize + i11;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls11 = z1.a;
                    size = list10.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i3 = z1.f(list10);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i8);
                        iComputeTagSize = (iComputeTagSize2 * size) + i3;
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls12 = z1.a;
                    size = list11.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i3 = z1.g(list11);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i8);
                        iComputeTagSize = (iComputeTagSize2 * size) + i3;
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls13 = z1.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls14 = z1.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 37:
                    size2 = z1.e((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 38:
                    size2 = z1.i((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 39:
                    size2 = z1.d((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls15 = z1.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls16 = z1.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls17 = z1.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 43:
                    size2 = z1.h((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 44:
                    size2 = z1.a((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls18 = z1.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls19 = z1.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 47:
                    size2 = z1.f((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 48:
                    size2 = z1.g((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        if (z) {
                            unsafe.putInt(abstractMessageLite2, i10, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i8);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractMessageLite2, j);
                    o69 o69VarQ3 = m1Var.q(i5);
                    Class cls20 = z1.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iComputeGroupSize = 0;
                    } else {
                        iComputeGroupSize = 0;
                        for (int i16 = 0; i16 < size7; i16++) {
                            iComputeGroupSize += CodedOutputStream.computeGroupSize(i8, (MessageLite) list19.get(i16), o69VarQ3);
                        }
                    }
                    iComputeBytesSize = i11 + iComputeGroupSize;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractMessageLite2, j);
                    Object objP = m1Var.p(i5);
                    m1Var.p.getClass();
                    MapFieldLite mapFieldLite = (MapFieldLite) object3;
                    MapEntryLite mapEntryLite = (MapEntryLite) objP;
                    if (mapFieldLite.isEmpty()) {
                        iComputeTagSize = 0;
                    } else {
                        iComputeTagSize = 0;
                        for (Map.Entry entry : mapFieldLite.entrySet()) {
                            iComputeTagSize += mapEntryLite.computeMessageSize(i8, entry.getKey(), entry.getValue());
                        }
                    }
                    iComputeBytesSize = i11 + iComputeTagSize;
                    break;
                case 51:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(i8, 0.0d);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 52:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(i8, 0.0f);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 53:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(i8, F(j, abstractMessageLite2));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 54:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(i8, F(j, abstractMessageLite2));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 55:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(i8, E(j, abstractMessageLite2));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 56:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(i8, 0L);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 57:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(i8, 0);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 58:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(i8, true);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 59:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        Object object4 = unsafe.getObject(abstractMessageLite2, j);
                        iComputeBytesSize = (object4 instanceof ByteString ? CodedOutputStream.computeBytesSize(i8, (ByteString) object4) : CodedOutputStream.computeStringSize(i8, (String) object4)) + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 60:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        Object object5 = unsafe.getObject(abstractMessageLite2, j);
                        o69 o69VarQ4 = m1Var.q(i5);
                        Class cls21 = z1.a;
                        iComputeDoubleSize = object5 instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSize(i8, (LazyFieldLite) object5) : CodedOutputStream.computeMessageSize(i8, (MessageLite) object5, o69VarQ4);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 61:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(i8, (ByteString) unsafe.getObject(abstractMessageLite2, j));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 62:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(i8, E(j, abstractMessageLite2));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 63:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(i8, E(j, abstractMessageLite2));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 64:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(i8, 0);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 65:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(i8, 0L);
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 66:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(i8, E(j, abstractMessageLite2));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 67:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(i8, F(j, abstractMessageLite2));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                case 68:
                    if (m1Var.v(i8, i5, abstractMessageLite2)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(i8, (MessageLite) unsafe.getObject(abstractMessageLite2, j), m1Var.q(i5));
                        iComputeBytesSize = iComputeDoubleSize + i11;
                    } else {
                        iComputeBytesSize = i11;
                    }
                    break;
                default:
                    iComputeBytesSize = i11;
                    break;
            }
            i5 += 3;
            i4 = 1048575;
        }
        ((l2) m1Var.n).getClass();
        int serializedSize = ((GeneratedMessageLite) abstractMessageLite2).unknownFields.getSerializedSize() + iComputeBytesSize;
        return m1Var.f ? m1Var.o.c(abstractMessageLite2).j() + serializedSize : serializedSize;
    }

    @Override // defpackage.o69
    public final int g(GeneratedMessageLite generatedMessageLite) {
        int i2;
        int iHashLong;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iS = S(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iS;
            int iHashCode = 37;
            switch (R(iS)) {
                case 0:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(awa.c.g(j, generatedMessageLite)));
                    i3 = iHashLong + i2;
                    break;
                case 1:
                    i2 = i3 * 53;
                    iHashLong = Float.floatToIntBits(awa.c.h(j, generatedMessageLite));
                    i3 = iHashLong + i2;
                    break;
                case 2:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(awa.c.j(j, generatedMessageLite));
                    i3 = iHashLong + i2;
                    break;
                case 3:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(awa.c.j(j, generatedMessageLite));
                    i3 = iHashLong + i2;
                    break;
                case 4:
                    i2 = i3 * 53;
                    iHashLong = awa.c.i(j, generatedMessageLite);
                    i3 = iHashLong + i2;
                    break;
                case 5:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(awa.c.j(j, generatedMessageLite));
                    i3 = iHashLong + i2;
                    break;
                case 6:
                    i2 = i3 * 53;
                    iHashLong = awa.c.i(j, generatedMessageLite);
                    i3 = iHashLong + i2;
                    break;
                case 7:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashBoolean(awa.c.e(j, generatedMessageLite));
                    i3 = iHashLong + i2;
                    break;
                case 8:
                    i2 = i3 * 53;
                    iHashLong = ((String) awa.c.k(j, generatedMessageLite)).hashCode();
                    i3 = iHashLong + i2;
                    break;
                case 9:
                    Object objK = awa.c.k(j, generatedMessageLite);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i3 * 53;
                    iHashLong = awa.c.k(j, generatedMessageLite).hashCode();
                    i3 = iHashLong + i2;
                    break;
                case 11:
                    i2 = i3 * 53;
                    iHashLong = awa.c.i(j, generatedMessageLite);
                    i3 = iHashLong + i2;
                    break;
                case 12:
                    i2 = i3 * 53;
                    iHashLong = awa.c.i(j, generatedMessageLite);
                    i3 = iHashLong + i2;
                    break;
                case 13:
                    i2 = i3 * 53;
                    iHashLong = awa.c.i(j, generatedMessageLite);
                    i3 = iHashLong + i2;
                    break;
                case 14:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(awa.c.j(j, generatedMessageLite));
                    i3 = iHashLong + i2;
                    break;
                case 15:
                    i2 = i3 * 53;
                    iHashLong = awa.c.i(j, generatedMessageLite);
                    i3 = iHashLong + i2;
                    break;
                case 16:
                    i2 = i3 * 53;
                    iHashLong = Internal.hashLong(awa.c.j(j, generatedMessageLite));
                    i3 = iHashLong + i2;
                    break;
                case 17:
                    Object objK2 = awa.c.k(j, generatedMessageLite);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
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
                    i2 = i3 * 53;
                    iHashLong = awa.c.k(j, generatedMessageLite).hashCode();
                    i3 = iHashLong + i2;
                    break;
                case 50:
                    i2 = i3 * 53;
                    iHashLong = awa.c.k(j, generatedMessageLite).hashCode();
                    i3 = iHashLong + i2;
                    break;
                case 51:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(((Double) awa.c.k(j, generatedMessageLite)).doubleValue()));
                        i3 = iHashLong + i2;
                    }
                    break;
                case 52:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = Float.floatToIntBits(((Float) awa.c.k(j, generatedMessageLite)).floatValue());
                        i3 = iHashLong + i2;
                    }
                    break;
                case 53:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i3 = iHashLong + i2;
                    }
                    break;
                case 54:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i3 = iHashLong + i2;
                    }
                    break;
                case 55:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i3 = iHashLong + i2;
                    }
                    break;
                case 56:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i3 = iHashLong + i2;
                    }
                    break;
                case 57:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i3 = iHashLong + i2;
                    }
                    break;
                case 58:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashBoolean(((Boolean) awa.c.k(j, generatedMessageLite)).booleanValue());
                        i3 = iHashLong + i2;
                    }
                    break;
                case 59:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = ((String) awa.c.k(j, generatedMessageLite)).hashCode();
                        i3 = iHashLong + i2;
                    }
                    break;
                case 60:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = awa.c.k(j, generatedMessageLite).hashCode();
                        i3 = iHashLong + i2;
                    }
                    break;
                case 61:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = awa.c.k(j, generatedMessageLite).hashCode();
                        i3 = iHashLong + i2;
                    }
                    break;
                case 62:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i3 = iHashLong + i2;
                    }
                    break;
                case 63:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i3 = iHashLong + i2;
                    }
                    break;
                case 64:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i3 = iHashLong + i2;
                    }
                    break;
                case 65:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i3 = iHashLong + i2;
                    }
                    break;
                case 66:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i3 = iHashLong + i2;
                    }
                    break;
                case 67:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i3 = iHashLong + i2;
                    }
                    break;
                case 68:
                    if (v(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        iHashLong = awa.c.k(j, generatedMessageLite).hashCode();
                        i3 = iHashLong + i2;
                    }
                    break;
            }
        }
        ((l2) this.n).getClass();
        int iHashCode2 = generatedMessageLite.unknownFields.hashCode() + (i3 * 53);
        if (!this.f) {
            return iHashCode2;
        }
        return this.o.c(generatedMessageLite).hashCode() + (iHashCode2 * 53);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 23621. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.o69
    public final void h(java.lang.Object r20, com.google.protobuf.s r21, com.google.protobuf.ExtensionRegistryLite r22) {
        /*
            Method dump skipped, instruction units count: 2362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m1.h(java.lang.Object, com.google.protobuf.s, com.google.protobuf.ExtensionRegistryLite):void");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // defpackage.o69
    public final boolean i(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            boolean zM = true;
            if (i2 >= length) {
                l2 l2Var = (l2) this.n;
                l2Var.getClass();
                UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
                l2Var.getClass();
                if (!unknownFieldSetLite.equals(generatedMessageLite2.unknownFields)) {
                    break;
                }
                if (!this.f) {
                    return true;
                }
                mh3 mh3Var = this.o;
                return mh3Var.c(generatedMessageLite).equals(mh3Var.c(generatedMessageLite2));
            }
            int iS = S(i2);
            long j = iS & 1048575;
            switch (R(iS)) {
                case 0:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar = awa.c;
                        if (Double.doubleToLongBits(xvaVar.g(j, generatedMessageLite)) != Double.doubleToLongBits(xvaVar.g(j, generatedMessageLite2))) {
                            zM = false;
                        }
                    }
                    break;
                case 1:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar2 = awa.c;
                        if (Float.floatToIntBits(xvaVar2.h(j, generatedMessageLite)) != Float.floatToIntBits(xvaVar2.h(j, generatedMessageLite2))) {
                            zM = false;
                        }
                    }
                    break;
                case 2:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar3 = awa.c;
                        if (xvaVar3.j(j, generatedMessageLite) != xvaVar3.j(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 3:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar4 = awa.c;
                        if (xvaVar4.j(j, generatedMessageLite) != xvaVar4.j(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 4:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar5 = awa.c;
                        if (xvaVar5.i(j, generatedMessageLite) != xvaVar5.i(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 5:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar6 = awa.c;
                        if (xvaVar6.j(j, generatedMessageLite) != xvaVar6.j(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 6:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar7 = awa.c;
                        if (xvaVar7.i(j, generatedMessageLite) != xvaVar7.i(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 7:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar8 = awa.c;
                        if (xvaVar8.e(j, generatedMessageLite) != xvaVar8.e(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 8:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar9 = awa.c;
                        if (!z1.m(xvaVar9.k(j, generatedMessageLite), xvaVar9.k(j, generatedMessageLite2))) {
                            zM = false;
                        }
                    }
                    break;
                case 9:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar10 = awa.c;
                        if (!z1.m(xvaVar10.k(j, generatedMessageLite), xvaVar10.k(j, generatedMessageLite2))) {
                            zM = false;
                        }
                    }
                    break;
                case 10:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar11 = awa.c;
                        if (!z1.m(xvaVar11.k(j, generatedMessageLite), xvaVar11.k(j, generatedMessageLite2))) {
                            zM = false;
                        }
                    }
                    break;
                case 11:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar12 = awa.c;
                        if (xvaVar12.i(j, generatedMessageLite) != xvaVar12.i(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 12:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar13 = awa.c;
                        if (xvaVar13.i(j, generatedMessageLite) != xvaVar13.i(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 13:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar14 = awa.c;
                        if (xvaVar14.i(j, generatedMessageLite) != xvaVar14.i(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 14:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar15 = awa.c;
                        if (xvaVar15.j(j, generatedMessageLite) != xvaVar15.j(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 15:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar16 = awa.c;
                        if (xvaVar16.i(j, generatedMessageLite) != xvaVar16.i(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 16:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar17 = awa.c;
                        if (xvaVar17.j(j, generatedMessageLite) != xvaVar17.j(j, generatedMessageLite2)) {
                            zM = false;
                        }
                    }
                    break;
                case 17:
                    if (!k(generatedMessageLite, generatedMessageLite2, i2)) {
                        zM = false;
                    } else {
                        xva xvaVar18 = awa.c;
                        if (!z1.m(xvaVar18.k(j, generatedMessageLite), xvaVar18.k(j, generatedMessageLite2))) {
                            zM = false;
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
                    xva xvaVar19 = awa.c;
                    zM = z1.m(xvaVar19.k(j, generatedMessageLite), xvaVar19.k(j, generatedMessageLite2));
                    break;
                case 50:
                    xva xvaVar20 = awa.c;
                    zM = z1.m(xvaVar20.k(j, generatedMessageLite), xvaVar20.k(j, generatedMessageLite2));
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
                    xva xvaVar21 = awa.c;
                    if (xvaVar21.i(j2, generatedMessageLite) != xvaVar21.i(j2, generatedMessageLite2) || !z1.m(xvaVar21.k(j, generatedMessageLite), xvaVar21.k(j, generatedMessageLite2))) {
                        zM = false;
                    }
                    break;
            }
            if (zM) {
                i2 += 3;
            }
        }
        return false;
    }

    @Override // defpackage.o69
    public final void j(Object obj, byte[] bArr, int i2, int i3, fy fyVar) throws InvalidProtocolBufferException {
        H(obj, bArr, i2, i3, 0, fyVar);
    }

    public final boolean k(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2, int i2) {
        return s(i2, generatedMessageLite) == s(i2, generatedMessageLite2);
    }

    public final Object n(Object obj, int i2, Object obj2, k2 k2Var, Object obj3) {
        Internal.EnumVerifier enumVerifierO;
        int i3 = this.a[i2];
        Object objK = awa.c.k(S(i2) & 1048575, obj);
        if (objK == null || (enumVerifierO = o(i2)) == null) {
            return obj2;
        }
        this.p.getClass();
        j1 metadata = ((MapEntryLite) p(i2)).getMetadata();
        Iterator it = ((MapFieldLite) objK).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!enumVerifierO.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = k2Var.a(obj3);
                }
                l lVarNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
                try {
                    MapEntryLite.writeTo(lVarNewCodedBuilder.b(), metadata, entry.getKey(), entry.getValue());
                    ByteString byteStringA = lVarNewCodedBuilder.a();
                    ((l2) k2Var).getClass();
                    ((UnknownFieldSetLite) obj2).storeField(WireFormat.makeTag(i3, 2), byteStringA);
                    it.remove();
                } catch (IOException e) {
                    kd4.k(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    public final Internal.EnumVerifier o(int i2) {
        return (Internal.EnumVerifier) this.b[jl5.a(i2, 3, 2, 1)];
    }

    public final Object p(int i2) {
        return this.b[(i2 / 3) * 2];
    }

    public final o69 q(int i2) {
        int i3 = (i2 / 3) * 2;
        Object[] objArr = this.b;
        o69 o69Var = (o69) objArr[i3];
        if (o69Var != null) {
            return o69Var;
        }
        o69 o69VarA = hb8.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = o69VarA;
        return o69VarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[RETURN] */
    public final boolean s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = i3 & 1048575;
        if (j != 1048575) {
            if (((1 << (i3 >>> 20)) & awa.c.i(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iS = S(i2);
        long j2 = iS & 1048575;
        switch (R(iS)) {
            case 0:
                if (Double.doubleToRawLongBits(awa.c.g(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(awa.c.h(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (awa.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (awa.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (awa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (awa.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (awa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return awa.c.e(j2, obj);
            case 8:
                Object objK = awa.c.k(j2, obj);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof ByteString) {
                    return !ByteString.EMPTY.equals(objK);
                }
                gx8.c();
                return false;
            case 9:
                if (awa.c.k(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !ByteString.EMPTY.equals(awa.c.k(j2, obj));
            case 11:
                if (awa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (awa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (awa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (awa.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (awa.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (awa.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (awa.c.k(j2, obj) != null) {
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
        return awa.c.i((long) (this.a[i3 + 2] & 1048575), obj) == i2;
    }

    public final void w(Object obj, int i2, Object obj2, ExtensionRegistryLite extensionRegistryLite, s sVar) throws InvalidProtocolBufferException {
        long jS = S(i2) & 1048575;
        Object objK = awa.c.k(jS, obj);
        f66 f66Var = this.p;
        if (objK == null) {
            f66Var.getClass();
            objK = MapFieldLite.emptyMapField().mutableCopy();
            awa.q(obj, jS, objK);
        } else {
            f66Var.getClass();
            if (!((MapFieldLite) objK).isMutable()) {
                MapFieldLite mapFieldLiteMutableCopy = MapFieldLite.emptyMapField().mutableCopy();
                f66.a(mapFieldLiteMutableCopy, objK);
                awa.q(obj, jS, mapFieldLiteMutableCopy);
                objK = mapFieldLiteMutableCopy;
            }
        }
        f66Var.getClass();
        sVar.B((MapFieldLite) objK, ((MapEntryLite) obj2).getMetadata(), extensionRegistryLite);
    }

    public final void x(int i2, Object obj, Object obj2) {
        if (s(i2, obj2)) {
            long jS = S(i2) & 1048575;
            Unsafe unsafe = r;
            Object object = unsafe.getObject(obj2, jS);
            if (object == null) {
                ed6.f(" is present but null: ", "Source subfield ", this.a[i2], obj2);
                return;
            }
            o69 o69VarQ = q(i2);
            if (!s(i2, obj)) {
                if (u(object)) {
                    Object objC = o69VarQ.c();
                    o69VarQ.a(objC, object);
                    unsafe.putObject(obj, jS, objC);
                } else {
                    unsafe.putObject(obj, jS, object);
                }
                M(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jS);
            if (!u(object2)) {
                Object objC2 = o69VarQ.c();
                o69VarQ.a(objC2, object2);
                unsafe.putObject(obj, jS, objC2);
                object2 = objC2;
            }
            o69VarQ.a(object2, object);
        }
    }

    public final void y(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (v(i3, i2, obj2)) {
            long jS = S(i2) & 1048575;
            Unsafe unsafe = r;
            Object object = unsafe.getObject(obj2, jS);
            if (object == null) {
                ed6.f(" is present but null: ", "Source subfield ", iArr[i2], obj2);
                return;
            }
            o69 o69VarQ = q(i2);
            if (!v(i3, i2, obj)) {
                if (u(object)) {
                    Object objC = o69VarQ.c();
                    o69VarQ.a(objC, object);
                    unsafe.putObject(obj, jS, objC);
                } else {
                    unsafe.putObject(obj, jS, object);
                }
                N(i3, i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jS);
            if (!u(object2)) {
                Object objC2 = o69VarQ.c();
                o69VarQ.a(objC2, object2);
                unsafe.putObject(obj, jS, objC2);
                object2 = objC2;
            }
            o69VarQ.a(object2, object);
        }
    }

    public final Object z(int i2, Object obj) {
        o69 o69VarQ = q(i2);
        long jS = S(i2) & 1048575;
        if (!s(i2, obj)) {
            return o69VarQ.c();
        }
        Object object = r.getObject(obj, jS);
        if (u(object)) {
            return object;
        }
        Object objC = o69VarQ.c();
        if (object != null) {
            o69VarQ.a(objC, object);
        }
        return objC;
    }
}

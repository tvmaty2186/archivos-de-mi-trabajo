package org.brotli.dec;

import defpackage.e94;
import defpackage.in7;
import defpackage.j2b;
import defpackage.jia;
import defpackage.kn2;
import defpackage.mq5;
import defpackage.qhc;
import defpackage.tv;
import defpackage.wj1;
import defpackage.zu9;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class c {
    public static final int[] a = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    public static final int[] b = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
    public static final int[] c = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};
    public static final int[] d = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    public static void a(zu9 zu9Var, int i2) {
        int i3;
        a aVar = zu9Var.c;
        int[] iArr = zu9Var.p;
        int i4 = i2 * 2;
        a.b(aVar);
        int i5 = i2 * 1080;
        int iF = f(zu9Var.e, i5, aVar);
        int[] iArr2 = zu9Var.n;
        int[] iArr3 = zu9Var.f;
        a.b(aVar);
        int iF2 = f(iArr3, i5, aVar);
        iArr2[i2] = a.d(aVar, tv.f[iF2]) + tv.e[iF2];
        if (iF == 1) {
            i3 = iArr[i4 + 1] + 1;
        } else {
            i3 = iF == 0 ? iArr[i4] : iF - 2;
        }
        int i6 = zu9Var.o[i2];
        if (i3 >= i6) {
            i3 -= i6;
        }
        int i7 = i4 + 1;
        iArr[i4] = iArr[i7];
        iArr[i7] = i3;
    }

    public static int b(int i2, byte[] bArr, a aVar) {
        int iD;
        a.e(aVar);
        if (a.d(aVar, 1) != 0) {
            int iD2 = a.d(aVar, 3);
            iD = iD2 == 0 ? 1 : a.d(aVar, iD2) + (1 << iD2);
        } else {
            iD = 0;
        }
        int i3 = iD + 1;
        if (i3 == 1) {
            int i4 = 0;
            while (i4 < i2) {
                int iMin = Math.min(i4 + 1024, i2) - i4;
                System.arraycopy(qhc.d, 0, bArr, i4, iMin);
                i4 += iMin;
            }
        } else {
            int iD3 = a.d(aVar, 1) == 1 ? a.d(aVar, 4) + 1 : 0;
            int[] iArr = new int[1080];
            e(i3 + iD3, iArr, 0, aVar);
            int i5 = 0;
            while (i5 < i2) {
                a.e(aVar);
                a.b(aVar);
                int iF = f(iArr, 0, aVar);
                if (iF == 0) {
                    bArr[i5] = 0;
                } else if (iF <= iD3) {
                    for (int iD4 = a.d(aVar, iF) + (1 << iF); iD4 != 0; iD4--) {
                        if (i5 >= i2) {
                            d.a("Corrupted context map");
                            return 0;
                        }
                        bArr[i5] = 0;
                        i5++;
                    }
                } else {
                    bArr[i5] = (byte) (iF - iD3);
                }
                i5++;
            }
            if (a.d(aVar, 1) == 1) {
                int[] iArr2 = new int[256];
                for (int i6 = 0; i6 < 256; i6++) {
                    iArr2[i6] = i6;
                }
                for (int i7 = 0; i7 < i2; i7++) {
                    int i8 = bArr[i7] & 255;
                    int i9 = iArr2[i8];
                    bArr[i7] = (byte) i9;
                    if (i8 != 0) {
                        while (i8 > 0) {
                            iArr2[i8] = iArr2[i8 - 1];
                            i8--;
                        }
                        iArr2[0] = i9;
                    }
                }
            }
        }
        return i3;
    }

    public static void c(zu9 zu9Var) {
        a(zu9Var, 0);
        int i2 = zu9Var.p[1];
        int i3 = i2 << 6;
        zu9Var.A = i3;
        zu9Var.v = ((int[]) zu9Var.k.d)[zu9Var.z[i3] & 255];
        byte b2 = zu9Var.y[i2];
        int[] iArr = in7.b;
        zu9Var.C = iArr[b2];
        zu9Var.D = iArr[b2 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:155:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:156:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:161:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:165:0x0435 A[LOOP:7: B:165:0x0435->B:174:0x047e, LOOP_START, PHI: r8
      0x0435: PHI (r8v113 char) = (r8v70 char), (r8v121 char) binds: [B:164:0x0433, B:174:0x047e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x043b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0442  */
    /* JADX WARN: Code duplicated, block: B:174:0x047e A[LOOP:7: B:165:0x0435->B:174:0x047e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x0480  */
    /* JADX WARN: Code duplicated, block: B:178:0x0498  */
    /* JADX WARN: Code duplicated, block: B:180:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:184:0x04f7 A[LOOP:8: B:176:0x0492->B:184:0x04f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:188:0x0503  */
    /* JADX WARN: Code duplicated, block: B:190:0x050c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0511  */
    /* JADX WARN: Code duplicated, block: B:193:0x0515  */
    /* JADX WARN: Code duplicated, block: B:195:0x051d  */
    /* JADX WARN: Code duplicated, block: B:198:0x0542  */
    /* JADX WARN: Code duplicated, block: B:199:0x0544  */
    /* JADX WARN: Code duplicated, block: B:202:0x0557  */
    /* JADX WARN: Code duplicated, block: B:205:0x0585  */
    /* JADX WARN: Code duplicated, block: B:206:0x0596  */
    /* JADX WARN: Code duplicated, block: B:209:0x059c  */
    /* JADX WARN: Code duplicated, block: B:211:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:214:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:217:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:218:0x05b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:222:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:225:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:234:0x060b  */
    /* JADX WARN: Code duplicated, block: B:239:0x063a  */
    /* JADX WARN: Code duplicated, block: B:397:0x0643 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x063f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0603 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:? A[LOOP:6: B:232:0x0605->B:419:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x046d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x047b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x04e8 A[SYNTHETIC] */
    public static void d(zu9 zu9Var) {
        int i2;
        int i3;
        int i4;
        int iD;
        int i5;
        char c2;
        int i6;
        int i7;
        int iF;
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iF2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26 = zu9Var.a;
        int[] iArr2 = zu9Var.p;
        wj1 wj1Var = zu9Var.m;
        wj1 wj1Var2 = zu9Var.k;
        wj1 wj1Var3 = zu9Var.l;
        a aVar = zu9Var.c;
        int[] iArr3 = zu9Var.n;
        if (i26 == 0) {
            j2b.h("Can't decompress until initialized");
            return;
        }
        if (i26 == 11) {
            j2b.h("Can't decompress after close");
            return;
        }
        int i27 = 1;
        int i28 = zu9Var.P - 1;
        byte[] bArr = zu9Var.d;
        while (true) {
            int i29 = zu9Var.a;
            int i30 = i27;
            if (i29 == 10) {
                if (i29 == 10) {
                    if (zu9Var.g < 0) {
                        d.a("Invalid metablock length");
                        return;
                    }
                    int i31 = (64 - aVar.g) & 7;
                    if (i31 == 0 || a.d(aVar, i31) == 0) {
                        a.a(aVar, true);
                        return;
                    } else {
                        d.a("Corrupted padding bits");
                        return;
                    }
                }
                return;
            }
            if (i29 != 12) {
                switch (i29) {
                    case 1:
                        if (zu9Var.g < 0) {
                            d.a("Invalid metablock length");
                            return;
                        }
                        if (zu9Var.f4772h) {
                            zu9Var.b = 10;
                            zu9Var.X = zu9Var.r;
                            zu9Var.W = 0;
                            zu9Var.a = 12;
                        } else {
                            wj1Var2.c = null;
                            wj1Var2.d = null;
                            wj1Var3.c = null;
                            wj1Var3.d = null;
                            wj1Var.c = null;
                            wj1Var.d = null;
                            a.e(aVar);
                            boolean z = a.d(aVar, 1) == 1;
                            zu9Var.f4772h = z;
                            zu9Var.g = 0;
                            zu9Var.f4773i = false;
                            zu9Var.j = false;
                            if (!z || a.d(aVar, 1) == 0) {
                                int iD2 = a.d(aVar, 2) + 4;
                                if (iD2 == 7) {
                                    zu9Var.j = true;
                                    if (a.d(aVar, 1) != 0) {
                                        d.a("Corrupted reserved bit");
                                        return;
                                    }
                                    int iD3 = a.d(aVar, 2);
                                    if (iD3 != 0) {
                                        int i32 = 0;
                                        while (true) {
                                            if (i32 >= iD3) {
                                                break;
                                            }
                                            int iD4 = a.d(aVar, 8);
                                            if (iD4 == 0 && i32 + 1 == iD3 && iD3 > 1) {
                                                d.a("Exuberant nibble");
                                                return;
                                            } else {
                                                zu9Var.g = (iD4 << (i32 * 8)) | zu9Var.g;
                                                i32++;
                                            }
                                        }
                                    }
                                } else {
                                    int i33 = 0;
                                    while (true) {
                                        if (i33 >= iD2) {
                                            break;
                                        }
                                        int iD5 = a.d(aVar, 4);
                                        if (iD5 == 0 && i33 + 1 == iD2 && iD2 > 4) {
                                            d.a("Exuberant nibble");
                                            return;
                                        } else {
                                            zu9Var.g = (iD5 << (i33 * 4)) | zu9Var.g;
                                            i33++;
                                        }
                                    }
                                }
                                zu9Var.g++;
                                if (!zu9Var.f4772h) {
                                    zu9Var.f4773i = a.d(aVar, 1) == 1;
                                }
                            }
                            if (zu9Var.g != 0 || zu9Var.j) {
                                if (zu9Var.f4773i || zu9Var.j) {
                                    int i34 = (64 - aVar.g) & 7;
                                    if (i34 != 0 && a.d(aVar, i34) != 0) {
                                        d.a("Corrupted padding bits");
                                        return;
                                    }
                                    zu9Var.a = zu9Var.j ? 4 : 5;
                                } else {
                                    zu9Var.a = 2;
                                }
                                if (!zu9Var.j) {
                                    long j = zu9Var.Q + ((long) zu9Var.g);
                                    zu9Var.Q = j;
                                    int i35 = zu9Var.P;
                                    int i36 = zu9Var.O;
                                    if (i35 < i36) {
                                        if (i36 > j) {
                                            int length = ((int) j) + zu9Var.R.length;
                                            while (true) {
                                                int i37 = i36 >> 1;
                                                if (i37 <= length) {
                                                    break;
                                                } else {
                                                    i36 = i37;
                                                }
                                            }
                                            if (!zu9Var.f4772h && i36 < 16384 && zu9Var.O >= 16384) {
                                                i36 = 16384;
                                            }
                                        }
                                        int i38 = zu9Var.P;
                                        if (i36 > i38) {
                                            byte[] bArr2 = new byte[i36 + 37];
                                            byte[] bArr3 = zu9Var.d;
                                            if (bArr3 != null) {
                                                System.arraycopy(bArr3, 0, bArr2, 0, i38);
                                            } else {
                                                byte[] bArr4 = zu9Var.R;
                                                if (bArr4.length != 0) {
                                                    int length2 = bArr4.length;
                                                    int i39 = zu9Var.N;
                                                    if (length2 > i39) {
                                                        int i40 = length2 - i39;
                                                        length2 = i39;
                                                        i2 = i40;
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                    System.arraycopy(bArr4, i2, bArr2, 0, length2);
                                                    zu9Var.r = length2;
                                                    zu9Var.S = length2;
                                                }
                                            }
                                            zu9Var.d = bArr2;
                                            zu9Var.P = i36;
                                        }
                                    }
                                }
                            }
                        }
                        i28 = zu9Var.P - 1;
                        bArr = zu9Var.d;
                        i27 = 1;
                        break;
                        break;
                    case 2:
                        int i41 = i30;
                        int[] iArr4 = zu9Var.f;
                        int[] iArr5 = zu9Var.o;
                        int i42 = 0;
                        while (i42 < 3) {
                            if (a.d(aVar, i41) != 0) {
                                int iD6 = a.d(aVar, 3);
                                iD = iD6 == 0 ? i41 : a.d(aVar, iD6) + (i41 << iD6);
                            } else {
                                iD = 0;
                            }
                            iArr5[i42] = iD + 1;
                            iArr3[i42] = 268435456;
                            int i43 = iArr5[i42];
                            if (i43 > i41) {
                                int i44 = i42 * 1080;
                                e(i43 + 2, zu9Var.e, i44, aVar);
                                e(26, iArr4, i44, aVar);
                                a.b(aVar);
                                int iF3 = f(iArr4, i44, aVar);
                                iArr3[i42] = a.d(aVar, tv.f[iF3]) + tv.e[iF3];
                            }
                            i42++;
                            i41 = 1;
                        }
                        a.e(aVar);
                        zu9Var.J = a.d(aVar, 2);
                        int iD7 = a.d(aVar, 4);
                        int i45 = zu9Var.J;
                        int i46 = (iD7 << i45) + 16;
                        zu9Var.H = i46;
                        zu9Var.I = (1 << i45) - 1;
                        int i47 = i46 + (48 << i45);
                        char c3 = 0;
                        zu9Var.y = new byte[iArr5[0]];
                        int i48 = 0;
                        while (true) {
                            i3 = iArr5[c3];
                            if (i48 >= i3) {
                                break;
                            }
                            int iMin = Math.min(i48 + 96, i3);
                            while (i48 < iMin) {
                                zu9Var.y[i48] = (byte) (a.d(aVar, 2) << 1);
                                i48++;
                            }
                            a.e(aVar);
                            c3 = 0;
                        }
                        int i49 = i3 << 6;
                        byte[] bArr5 = new byte[i49];
                        zu9Var.z = bArr5;
                        int iB = b(i49, bArr5, aVar);
                        zu9Var.u = true;
                        for (int i50 = 0; i50 < (iArr5[0] << 6); i50++) {
                            if (zu9Var.z[i50] != (i50 >> 6)) {
                                zu9Var.u = false;
                                break;
                            }
                        }
                        int i51 = iArr5[2] << 2;
                        byte[] bArr6 = new byte[i51];
                        zu9Var.G = bArr6;
                        int iB2 = b(i51, bArr6, aVar);
                        wj1Var2.b = 256;
                        wj1Var2.c = new int[iB * 1080];
                        wj1Var2.d = new int[iB];
                        int i52 = iArr5[1];
                        wj1Var3.b = 704;
                        wj1Var3.c = new int[i52 * 1080];
                        wj1Var3.d = new int[i52];
                        wj1Var.b = i47;
                        wj1Var.c = new int[iB2 * 1080];
                        wj1Var.d = new int[iB2];
                        wj1.e(wj1Var2, aVar);
                        wj1.e(wj1Var3, aVar);
                        wj1.e(wj1Var, aVar);
                        zu9Var.A = 0;
                        zu9Var.B = 0;
                        int[] iArr6 = in7.b;
                        byte b2 = zu9Var.y[0];
                        zu9Var.C = iArr6[b2];
                        i4 = 1;
                        zu9Var.D = iArr6[b2 + 1];
                        zu9Var.v = ((int[]) wj1Var2.d)[0];
                        zu9Var.E = ((int[]) wj1Var3.d)[0];
                        iArr2[4] = 1;
                        iArr2[2] = 1;
                        iArr2[0] = 1;
                        iArr2[5] = 0;
                        iArr2[3] = 0;
                        iArr2[1] = 0;
                        zu9Var.a = 3;
                        if (zu9Var.g <= 0) {
                            a.e(aVar);
                            if (iArr3[i4] == 0) {
                                a(zu9Var, i4);
                                zu9Var.E = ((int[]) wj1Var3.d)[iArr2[3]];
                            }
                            iArr3[i4] = iArr3[i4] - i4;
                            a.b(aVar);
                            int iF4 = f((int[]) wj1Var3.c, zu9Var.E, aVar);
                            i5 = iF4 >>> 6;
                            zu9Var.F = 0;
                            if (i5 >= 2) {
                                i5 -= 2;
                                zu9Var.F = -1;
                            }
                            int i53 = tv.k[i5] + ((iF4 >>> 3) & 7);
                            int i54 = tv.l[i5] + (iF4 & 7);
                            zu9Var.x = a.d(aVar, tv.f4233h[i53]) + tv.g[i53];
                            zu9Var.L = a.d(aVar, tv.j[i54]) + tv.f4234i[i54];
                            c2 = 0;
                            zu9Var.w = 0;
                            zu9Var.a = 6;
                            if (!zu9Var.u) {
                                int i55 = zu9Var.r;
                                i6 = bArr[(i55 - 1) & i28] & 255;
                                i7 = bArr[(i55 - 2) & i28] & 255;
                                while (true) {
                                    if (zu9Var.w < zu9Var.x) {
                                        a.e(aVar);
                                        if (iArr3[0] == 0) {
                                            c(zu9Var);
                                        }
                                        byte[] bArr7 = zu9Var.z;
                                        int i56 = zu9Var.A;
                                        int[] iArr7 = in7.a;
                                        int i57 = bArr7[i56 + (iArr7[zu9Var.D + i7] | iArr7[zu9Var.C + i6])] & 255;
                                        iArr3[0] = iArr3[0] - 1;
                                        a.b(aVar);
                                        iF = f((int[]) wj1Var2.c, ((int[]) wj1Var2.d)[i57], aVar);
                                        i8 = zu9Var.r;
                                        bArr[i8] = (byte) iF;
                                        zu9Var.w++;
                                        zu9Var.r = i8 + 1;
                                        if (i8 == i28) {
                                            i9 = 6;
                                            zu9Var.b = 6;
                                            zu9Var.X = zu9Var.P;
                                            zu9Var.W = 0;
                                            zu9Var.a = 12;
                                            break;
                                        }
                                        int i58 = i6;
                                        i6 = iF;
                                        i7 = i58;
                                    }
                                }
                                if (zu9Var.a == i9) {
                                    i10 = zu9Var.g - zu9Var.x;
                                    zu9Var.g = i10;
                                    if (i10 <= 0) {
                                        if (zu9Var.F < 0) {
                                            a.e(aVar);
                                            if (iArr3[2] == 0) {
                                                a(zu9Var, 2);
                                                zu9Var.B = iArr2[5] << 2;
                                            }
                                            iArr3[2] = iArr3[2] - 1;
                                            a.b(aVar);
                                            int[] iArr8 = (int[]) wj1Var.c;
                                            int[] iArr9 = (int[]) wj1Var.d;
                                            byte[] bArr8 = zu9Var.G;
                                            int i59 = zu9Var.B;
                                            i17 = zu9Var.L;
                                            if (i17 > 4) {
                                                i18 = 3;
                                            } else {
                                                i18 = i17 - 2;
                                            }
                                            iF2 = f(iArr8, iArr9[bArr8[i59 + i18] & 255], aVar);
                                            zu9Var.F = iF2;
                                            i19 = zu9Var.H;
                                            if (iF2 >= i19) {
                                                int i60 = iF2 - i19;
                                                int i61 = zu9Var.I & i60;
                                                int i62 = i60 >>> zu9Var.J;
                                                zu9Var.F = i62;
                                                int i63 = (i62 >>> 1) + 1;
                                                zu9Var.F = i19 + i61 + ((a.d(aVar, i63) + ((((i62 & 1) + 2) << i63) - 4)) << zu9Var.J);
                                            }
                                        }
                                        i11 = zu9Var.F;
                                        iArr = zu9Var.q;
                                        i12 = zu9Var.t;
                                        if (i11 < 16) {
                                            i13 = iArr[(b[i11] + i12) & 3] + c[i11];
                                        } else {
                                            i13 = i11 - 15;
                                        }
                                        zu9Var.K = i13;
                                        if (i13 >= 0) {
                                            d.a("Negative distance");
                                            return;
                                        }
                                        i14 = zu9Var.s;
                                        i15 = zu9Var.N;
                                        if (i14 != i15 || (i16 = zu9Var.r) >= i15) {
                                            zu9Var.s = i15;
                                        } else {
                                            zu9Var.s = i16;
                                        }
                                        zu9Var.M = zu9Var.r;
                                        if (i13 > zu9Var.s) {
                                            if (i11 > 0) {
                                                iArr[i12 & 3] = i13;
                                                zu9Var.t = i12 + 1;
                                            }
                                            if (zu9Var.L <= zu9Var.g) {
                                                d.a("Invalid backward reference");
                                                return;
                                            }
                                            zu9Var.w = 0;
                                            zu9Var.a = 7;
                                            int i64 = zu9Var.r;
                                            i21 = (i64 - zu9Var.K) & i28;
                                            i22 = zu9Var.L - zu9Var.w;
                                            if (i21 + i22 < i28 || i64 + i22 >= i28) {
                                                while (true) {
                                                    i23 = zu9Var.w;
                                                    if (i23 < zu9Var.L) {
                                                        i24 = zu9Var.r;
                                                        bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                        zu9Var.g--;
                                                        zu9Var.w = i23 + 1;
                                                        zu9Var.r = i24 + 1;
                                                        if (i24 == i28) {
                                                            i25 = 7;
                                                            zu9Var.b = 7;
                                                            zu9Var.X = zu9Var.P;
                                                            zu9Var.W = 0;
                                                            zu9Var.a = 12;
                                                            break;
                                                        }
                                                    }
                                                }
                                                if (zu9Var.a == i25) {
                                                    zu9Var.a = 3;
                                                }
                                            } else {
                                                int i65 = 0;
                                                while (i65 < i22) {
                                                    bArr[i64] = bArr[i21];
                                                    i65++;
                                                    i64++;
                                                    i21++;
                                                }
                                                zu9Var.w += i22;
                                                zu9Var.g -= i22;
                                                zu9Var.r += i22;
                                            }
                                            i25 = 7;
                                            if (zu9Var.a == i25) {
                                                zu9Var.a = 3;
                                            }
                                        } else {
                                            zu9Var.a = 9;
                                        }
                                    } else {
                                        zu9Var.a = 3;
                                    }
                                }
                            } else {
                                while (zu9Var.w < zu9Var.x) {
                                    a.e(aVar);
                                    if (iArr3[c2] == 0) {
                                        c(zu9Var);
                                    }
                                    iArr3[c2] = iArr3[c2] - 1;
                                    a.b(aVar);
                                    bArr[zu9Var.r] = (byte) f((int[]) wj1Var2.c, zu9Var.v, aVar);
                                    zu9Var.w++;
                                    i20 = zu9Var.r;
                                    zu9Var.r = i20 + 1;
                                    if (i20 == i28) {
                                        zu9Var.b = 6;
                                        zu9Var.X = zu9Var.P;
                                        zu9Var.W = 0;
                                        zu9Var.a = 12;
                                        break;
                                    }
                                    c2 = 0;
                                }
                            }
                            i9 = 6;
                            if (zu9Var.a == i9) {
                                i10 = zu9Var.g - zu9Var.x;
                                zu9Var.g = i10;
                                if (i10 <= 0) {
                                    if (zu9Var.F < 0) {
                                        a.e(aVar);
                                        if (iArr3[2] == 0) {
                                            a(zu9Var, 2);
                                            zu9Var.B = iArr2[5] << 2;
                                        }
                                        iArr3[2] = iArr3[2] - 1;
                                        a.b(aVar);
                                        int[] iArr10 = (int[]) wj1Var.c;
                                        int[] iArr11 = (int[]) wj1Var.d;
                                        byte[] bArr9 = zu9Var.G;
                                        int i510 = zu9Var.B;
                                        i17 = zu9Var.L;
                                        if (i17 > 4) {
                                            i18 = 3;
                                        } else {
                                            i18 = i17 - 2;
                                        }
                                        iF2 = f(iArr10, iArr11[bArr9[i510 + i18] & 255], aVar);
                                        zu9Var.F = iF2;
                                        i19 = zu9Var.H;
                                        if (iF2 >= i19) {
                                            int i66 = iF2 - i19;
                                            int i67 = zu9Var.I & i66;
                                            int i68 = i66 >>> zu9Var.J;
                                            zu9Var.F = i68;
                                            int i69 = (i68 >>> 1) + 1;
                                            zu9Var.F = i19 + i67 + ((a.d(aVar, i69) + ((((i68 & 1) + 2) << i69) - 4)) << zu9Var.J);
                                        }
                                    }
                                    i11 = zu9Var.F;
                                    iArr = zu9Var.q;
                                    i12 = zu9Var.t;
                                    if (i11 < 16) {
                                        i13 = iArr[(b[i11] + i12) & 3] + c[i11];
                                    } else {
                                        i13 = i11 - 15;
                                    }
                                    zu9Var.K = i13;
                                    if (i13 >= 0) {
                                        d.a("Negative distance");
                                        return;
                                    }
                                    i14 = zu9Var.s;
                                    i15 = zu9Var.N;
                                    if (i14 != i15) {
                                        zu9Var.s = i15;
                                    } else {
                                        zu9Var.s = i15;
                                    }
                                    zu9Var.M = zu9Var.r;
                                    if (i13 > zu9Var.s) {
                                        if (i11 > 0) {
                                            iArr[i12 & 3] = i13;
                                            zu9Var.t = i12 + 1;
                                        }
                                        if (zu9Var.L <= zu9Var.g) {
                                            d.a("Invalid backward reference");
                                            return;
                                        }
                                        zu9Var.w = 0;
                                        zu9Var.a = 7;
                                        int i610 = zu9Var.r;
                                        i21 = (i610 - zu9Var.K) & i28;
                                        i22 = zu9Var.L - zu9Var.w;
                                        if (i21 + i22 < i28) {
                                            while (true) {
                                                i23 = zu9Var.w;
                                                if (i23 < zu9Var.L) {
                                                    i24 = zu9Var.r;
                                                    bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                    zu9Var.g--;
                                                    zu9Var.w = i23 + 1;
                                                    zu9Var.r = i24 + 1;
                                                    if (i24 == i28) {
                                                        i25 = 7;
                                                        zu9Var.b = 7;
                                                        zu9Var.X = zu9Var.P;
                                                        zu9Var.W = 0;
                                                        zu9Var.a = 12;
                                                        break;
                                                    }
                                                } else {
                                                    i25 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i23 = zu9Var.w;
                                                if (i23 < zu9Var.L) {
                                                    i24 = zu9Var.r;
                                                    bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                    zu9Var.g--;
                                                    zu9Var.w = i23 + 1;
                                                    zu9Var.r = i24 + 1;
                                                    if (i24 == i28) {
                                                        i25 = 7;
                                                        zu9Var.b = 7;
                                                        zu9Var.X = zu9Var.P;
                                                        zu9Var.W = 0;
                                                        zu9Var.a = 12;
                                                        break;
                                                    }
                                                } else {
                                                    i25 = 7;
                                                }
                                            }
                                        }
                                        if (zu9Var.a == i25) {
                                            zu9Var.a = 3;
                                        }
                                    } else {
                                        zu9Var.a = 9;
                                    }
                                } else {
                                    zu9Var.a = 3;
                                }
                            }
                        } else {
                            zu9Var.a = i4;
                        }
                        break;
                    case 3:
                        i4 = i30;
                        if (zu9Var.g <= 0) {
                            a.e(aVar);
                            if (iArr3[i4] == 0) {
                                a(zu9Var, i4);
                                zu9Var.E = ((int[]) wj1Var3.d)[iArr2[3]];
                            }
                            iArr3[i4] = iArr3[i4] - i4;
                            a.b(aVar);
                            int iF5 = f((int[]) wj1Var3.c, zu9Var.E, aVar);
                            i5 = iF5 >>> 6;
                            zu9Var.F = 0;
                            if (i5 >= 2) {
                                i5 -= 2;
                                zu9Var.F = -1;
                            }
                            int i511 = tv.k[i5] + ((iF5 >>> 3) & 7);
                            int i512 = tv.l[i5] + (iF5 & 7);
                            zu9Var.x = a.d(aVar, tv.f4233h[i511]) + tv.g[i511];
                            zu9Var.L = a.d(aVar, tv.j[i512]) + tv.f4234i[i512];
                            c2 = 0;
                            zu9Var.w = 0;
                            zu9Var.a = 6;
                            if (!zu9Var.u) {
                                int i513 = zu9Var.r;
                                i6 = bArr[(i513 - 1) & i28] & 255;
                                i7 = bArr[(i513 - 2) & i28] & 255;
                                while (true) {
                                    if (zu9Var.w < zu9Var.x) {
                                        a.e(aVar);
                                        if (iArr3[0] == 0) {
                                            c(zu9Var);
                                        }
                                        byte[] bArr10 = zu9Var.z;
                                        int i514 = zu9Var.A;
                                        int[] iArr12 = in7.a;
                                        int i515 = bArr10[i514 + (iArr12[zu9Var.D + i7] | iArr12[zu9Var.C + i6])] & 255;
                                        iArr3[0] = iArr3[0] - 1;
                                        a.b(aVar);
                                        iF = f((int[]) wj1Var2.c, ((int[]) wj1Var2.d)[i515], aVar);
                                        i8 = zu9Var.r;
                                        bArr[i8] = (byte) iF;
                                        zu9Var.w++;
                                        zu9Var.r = i8 + 1;
                                        if (i8 == i28) {
                                            i9 = 6;
                                            zu9Var.b = 6;
                                            zu9Var.X = zu9Var.P;
                                            zu9Var.W = 0;
                                            zu9Var.a = 12;
                                            break;
                                        }
                                        int i516 = i6;
                                        i6 = iF;
                                        i7 = i516;
                                    }
                                }
                                if (zu9Var.a == i9) {
                                    i10 = zu9Var.g - zu9Var.x;
                                    zu9Var.g = i10;
                                    if (i10 <= 0) {
                                        if (zu9Var.F < 0) {
                                            a.e(aVar);
                                            if (iArr3[2] == 0) {
                                                a(zu9Var, 2);
                                                zu9Var.B = iArr2[5] << 2;
                                            }
                                            iArr3[2] = iArr3[2] - 1;
                                            a.b(aVar);
                                            int[] iArr13 = (int[]) wj1Var.c;
                                            int[] iArr14 = (int[]) wj1Var.d;
                                            byte[] bArr11 = zu9Var.G;
                                            int i517 = zu9Var.B;
                                            i17 = zu9Var.L;
                                            if (i17 > 4) {
                                                i18 = 3;
                                            } else {
                                                i18 = i17 - 2;
                                            }
                                            iF2 = f(iArr13, iArr14[bArr11[i517 + i18] & 255], aVar);
                                            zu9Var.F = iF2;
                                            i19 = zu9Var.H;
                                            if (iF2 >= i19) {
                                                int i611 = iF2 - i19;
                                                int i612 = zu9Var.I & i611;
                                                int i613 = i611 >>> zu9Var.J;
                                                zu9Var.F = i613;
                                                int i614 = (i613 >>> 1) + 1;
                                                zu9Var.F = i19 + i612 + ((a.d(aVar, i614) + ((((i613 & 1) + 2) << i614) - 4)) << zu9Var.J);
                                            }
                                        }
                                        i11 = zu9Var.F;
                                        iArr = zu9Var.q;
                                        i12 = zu9Var.t;
                                        if (i11 < 16) {
                                            i13 = iArr[(b[i11] + i12) & 3] + c[i11];
                                        } else {
                                            i13 = i11 - 15;
                                        }
                                        zu9Var.K = i13;
                                        if (i13 >= 0) {
                                            d.a("Negative distance");
                                            return;
                                        }
                                        i14 = zu9Var.s;
                                        i15 = zu9Var.N;
                                        if (i14 != i15) {
                                            zu9Var.s = i15;
                                        } else {
                                            zu9Var.s = i15;
                                        }
                                        zu9Var.M = zu9Var.r;
                                        if (i13 > zu9Var.s) {
                                            if (i11 > 0) {
                                                iArr[i12 & 3] = i13;
                                                zu9Var.t = i12 + 1;
                                            }
                                            if (zu9Var.L <= zu9Var.g) {
                                                d.a("Invalid backward reference");
                                                return;
                                            }
                                            zu9Var.w = 0;
                                            zu9Var.a = 7;
                                            int i615 = zu9Var.r;
                                            i21 = (i615 - zu9Var.K) & i28;
                                            i22 = zu9Var.L - zu9Var.w;
                                            if (i21 + i22 < i28) {
                                                while (true) {
                                                    i23 = zu9Var.w;
                                                    if (i23 < zu9Var.L) {
                                                        i24 = zu9Var.r;
                                                        bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                        zu9Var.g--;
                                                        zu9Var.w = i23 + 1;
                                                        zu9Var.r = i24 + 1;
                                                        if (i24 == i28) {
                                                            i25 = 7;
                                                            zu9Var.b = 7;
                                                            zu9Var.X = zu9Var.P;
                                                            zu9Var.W = 0;
                                                            zu9Var.a = 12;
                                                            break;
                                                        }
                                                    } else {
                                                        i25 = 7;
                                                    }
                                                }
                                            } else {
                                                while (true) {
                                                    i23 = zu9Var.w;
                                                    if (i23 < zu9Var.L) {
                                                        i24 = zu9Var.r;
                                                        bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                        zu9Var.g--;
                                                        zu9Var.w = i23 + 1;
                                                        zu9Var.r = i24 + 1;
                                                        if (i24 == i28) {
                                                            i25 = 7;
                                                            zu9Var.b = 7;
                                                            zu9Var.X = zu9Var.P;
                                                            zu9Var.W = 0;
                                                            zu9Var.a = 12;
                                                            break;
                                                        }
                                                    } else {
                                                        i25 = 7;
                                                    }
                                                }
                                            }
                                            if (zu9Var.a == i25) {
                                                zu9Var.a = 3;
                                            }
                                        } else {
                                            zu9Var.a = 9;
                                        }
                                    } else {
                                        zu9Var.a = 3;
                                    }
                                }
                            } else {
                                while (zu9Var.w < zu9Var.x) {
                                    a.e(aVar);
                                    if (iArr3[c2] == 0) {
                                        c(zu9Var);
                                    }
                                    iArr3[c2] = iArr3[c2] - 1;
                                    a.b(aVar);
                                    bArr[zu9Var.r] = (byte) f((int[]) wj1Var2.c, zu9Var.v, aVar);
                                    zu9Var.w++;
                                    i20 = zu9Var.r;
                                    zu9Var.r = i20 + 1;
                                    if (i20 == i28) {
                                        zu9Var.b = 6;
                                        zu9Var.X = zu9Var.P;
                                        zu9Var.W = 0;
                                        zu9Var.a = 12;
                                        break;
                                    }
                                    c2 = 0;
                                }
                            }
                            i9 = 6;
                            if (zu9Var.a == i9) {
                                i10 = zu9Var.g - zu9Var.x;
                                zu9Var.g = i10;
                                if (i10 <= 0) {
                                    if (zu9Var.F < 0) {
                                        a.e(aVar);
                                        if (iArr3[2] == 0) {
                                            a(zu9Var, 2);
                                            zu9Var.B = iArr2[5] << 2;
                                        }
                                        iArr3[2] = iArr3[2] - 1;
                                        a.b(aVar);
                                        int[] iArr15 = (int[]) wj1Var.c;
                                        int[] iArr16 = (int[]) wj1Var.d;
                                        byte[] bArr12 = zu9Var.G;
                                        int i518 = zu9Var.B;
                                        i17 = zu9Var.L;
                                        if (i17 > 4) {
                                            i18 = 3;
                                        } else {
                                            i18 = i17 - 2;
                                        }
                                        iF2 = f(iArr15, iArr16[bArr12[i518 + i18] & 255], aVar);
                                        zu9Var.F = iF2;
                                        i19 = zu9Var.H;
                                        if (iF2 >= i19) {
                                            int i616 = iF2 - i19;
                                            int i617 = zu9Var.I & i616;
                                            int i618 = i616 >>> zu9Var.J;
                                            zu9Var.F = i618;
                                            int i619 = (i618 >>> 1) + 1;
                                            zu9Var.F = i19 + i617 + ((a.d(aVar, i619) + ((((i618 & 1) + 2) << i619) - 4)) << zu9Var.J);
                                        }
                                    }
                                    i11 = zu9Var.F;
                                    iArr = zu9Var.q;
                                    i12 = zu9Var.t;
                                    if (i11 < 16) {
                                        i13 = iArr[(b[i11] + i12) & 3] + c[i11];
                                    } else {
                                        i13 = i11 - 15;
                                    }
                                    zu9Var.K = i13;
                                    if (i13 >= 0) {
                                        d.a("Negative distance");
                                        return;
                                    }
                                    i14 = zu9Var.s;
                                    i15 = zu9Var.N;
                                    if (i14 != i15) {
                                        zu9Var.s = i15;
                                    } else {
                                        zu9Var.s = i15;
                                    }
                                    zu9Var.M = zu9Var.r;
                                    if (i13 > zu9Var.s) {
                                        if (i11 > 0) {
                                            iArr[i12 & 3] = i13;
                                            zu9Var.t = i12 + 1;
                                        }
                                        if (zu9Var.L <= zu9Var.g) {
                                            d.a("Invalid backward reference");
                                            return;
                                        }
                                        zu9Var.w = 0;
                                        zu9Var.a = 7;
                                        int i6110 = zu9Var.r;
                                        i21 = (i6110 - zu9Var.K) & i28;
                                        i22 = zu9Var.L - zu9Var.w;
                                        if (i21 + i22 < i28) {
                                            while (true) {
                                                i23 = zu9Var.w;
                                                if (i23 < zu9Var.L) {
                                                    i24 = zu9Var.r;
                                                    bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                    zu9Var.g--;
                                                    zu9Var.w = i23 + 1;
                                                    zu9Var.r = i24 + 1;
                                                    if (i24 == i28) {
                                                        i25 = 7;
                                                        zu9Var.b = 7;
                                                        zu9Var.X = zu9Var.P;
                                                        zu9Var.W = 0;
                                                        zu9Var.a = 12;
                                                        break;
                                                    }
                                                } else {
                                                    i25 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i23 = zu9Var.w;
                                                if (i23 < zu9Var.L) {
                                                    i24 = zu9Var.r;
                                                    bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                    zu9Var.g--;
                                                    zu9Var.w = i23 + 1;
                                                    zu9Var.r = i24 + 1;
                                                    if (i24 == i28) {
                                                        i25 = 7;
                                                        zu9Var.b = 7;
                                                        zu9Var.X = zu9Var.P;
                                                        zu9Var.W = 0;
                                                        zu9Var.a = 12;
                                                        break;
                                                    }
                                                } else {
                                                    i25 = 7;
                                                }
                                            }
                                        }
                                        if (zu9Var.a == i25) {
                                            zu9Var.a = 3;
                                        }
                                    } else {
                                        zu9Var.a = 9;
                                    }
                                } else {
                                    zu9Var.a = 3;
                                }
                            }
                        } else {
                            zu9Var.a = i4;
                        }
                        break;
                    case 4:
                        bArr = bArr;
                        while (zu9Var.g > 0) {
                            a.e(aVar);
                            a.d(aVar, 8);
                            zu9Var.g--;
                        }
                        zu9Var.a = 1;
                        break;
                    case 5:
                        byte[] bArr13 = zu9Var.d;
                        int i70 = zu9Var.g;
                        if (i70 > 0) {
                            int iMin2 = Math.min(zu9Var.P - zu9Var.r, i70);
                            int i71 = zu9Var.r;
                            if ((aVar.g & 7) != 0) {
                                d.a("Unaligned copyBytes");
                                return;
                            }
                            int i72 = iMin2;
                            while (true) {
                                int i73 = aVar.g;
                                if (i73 == 64 || i72 == 0) {
                                    break;
                                }
                                bArr13[i71] = (byte) (aVar.f >>> i73);
                                aVar.g = i73 + 8;
                                i72--;
                                i71++;
                                bArr = bArr;
                            }
                            bArr = bArr;
                            if (i72 != 0) {
                                int iMin3 = Math.min(a.c(aVar), i72 >> 2);
                                if (iMin3 > 0) {
                                    int i74 = iMin3 << 2;
                                    System.arraycopy(aVar.a, aVar.f3839h << 2, bArr13, i71, i74);
                                    i71 += i74;
                                    i72 -= i74;
                                    aVar.f3839h += iMin3;
                                }
                                if (i72 != 0) {
                                    if (a.c(aVar) > 0) {
                                        a.b(aVar);
                                        while (i72 != 0) {
                                            long j2 = aVar.f;
                                            int i75 = aVar.g;
                                            bArr13[i71] = (byte) (j2 >>> i75);
                                            aVar.g = i75 + 8;
                                            i72--;
                                            i71++;
                                        }
                                        a.a(aVar, false);
                                    } else {
                                        while (i72 > 0) {
                                            try {
                                                int i76 = aVar.d.read(bArr13, i71, i72);
                                                if (i76 == -1) {
                                                    throw new BrotliRuntimeException("Unexpected end of input");
                                                }
                                                i71 += i76;
                                                i72 -= i76;
                                            } catch (IOException e) {
                                                throw new BrotliRuntimeException("Failed to read input", e);
                                            }
                                        }
                                    }
                                }
                            }
                            zu9Var.g -= iMin2;
                            int i77 = zu9Var.r + iMin2;
                            zu9Var.r = i77;
                            int i78 = zu9Var.P;
                            if (i77 == i78) {
                                zu9Var.b = 5;
                                zu9Var.X = i78;
                                zu9Var.W = 0;
                                zu9Var.a = 12;
                            } else {
                                if (aVar.g == 64) {
                                    a.e(aVar);
                                    a.a(aVar, false);
                                    a.b(aVar);
                                    a.b(aVar);
                                }
                                zu9Var.a = 1;
                            }
                        } else {
                            if (aVar.g == 64) {
                                a.e(aVar);
                                a.a(aVar, false);
                                a.b(aVar);
                                a.b(aVar);
                            }
                            zu9Var.a = i30;
                            bArr = bArr;
                        }
                        break;
                    case 6:
                        bArr = bArr;
                        c2 = 0;
                        if (!zu9Var.u) {
                            int i519 = zu9Var.r;
                            i6 = bArr[(i519 - 1) & i28] & 255;
                            i7 = bArr[(i519 - 2) & i28] & 255;
                            while (true) {
                                if (zu9Var.w < zu9Var.x) {
                                    a.e(aVar);
                                    if (iArr3[0] == 0) {
                                        c(zu9Var);
                                    }
                                    byte[] bArr14 = zu9Var.z;
                                    int i5110 = zu9Var.A;
                                    int[] iArr17 = in7.a;
                                    int i5111 = bArr14[i5110 + (iArr17[zu9Var.D + i7] | iArr17[zu9Var.C + i6])] & 255;
                                    iArr3[0] = iArr3[0] - 1;
                                    a.b(aVar);
                                    iF = f((int[]) wj1Var2.c, ((int[]) wj1Var2.d)[i5111], aVar);
                                    i8 = zu9Var.r;
                                    bArr[i8] = (byte) iF;
                                    zu9Var.w++;
                                    zu9Var.r = i8 + 1;
                                    if (i8 == i28) {
                                        i9 = 6;
                                        zu9Var.b = 6;
                                        zu9Var.X = zu9Var.P;
                                        zu9Var.W = 0;
                                        zu9Var.a = 12;
                                        break;
                                    }
                                    int i5112 = i6;
                                    i6 = iF;
                                    i7 = i5112;
                                }
                            }
                            if (zu9Var.a == i9) {
                                i10 = zu9Var.g - zu9Var.x;
                                zu9Var.g = i10;
                                if (i10 <= 0) {
                                    if (zu9Var.F < 0) {
                                        a.e(aVar);
                                        if (iArr3[2] == 0) {
                                            a(zu9Var, 2);
                                            zu9Var.B = iArr2[5] << 2;
                                        }
                                        iArr3[2] = iArr3[2] - 1;
                                        a.b(aVar);
                                        int[] iArr18 = (int[]) wj1Var.c;
                                        int[] iArr19 = (int[]) wj1Var.d;
                                        byte[] bArr15 = zu9Var.G;
                                        int i5113 = zu9Var.B;
                                        i17 = zu9Var.L;
                                        if (i17 > 4) {
                                            i18 = 3;
                                        } else {
                                            i18 = i17 - 2;
                                        }
                                        iF2 = f(iArr18, iArr19[bArr15[i5113 + i18] & 255], aVar);
                                        zu9Var.F = iF2;
                                        i19 = zu9Var.H;
                                        if (iF2 >= i19) {
                                            int i6111 = iF2 - i19;
                                            int i6112 = zu9Var.I & i6111;
                                            int i6113 = i6111 >>> zu9Var.J;
                                            zu9Var.F = i6113;
                                            int i6114 = (i6113 >>> 1) + 1;
                                            zu9Var.F = i19 + i6112 + ((a.d(aVar, i6114) + ((((i6113 & 1) + 2) << i6114) - 4)) << zu9Var.J);
                                        }
                                    }
                                    i11 = zu9Var.F;
                                    iArr = zu9Var.q;
                                    i12 = zu9Var.t;
                                    if (i11 < 16) {
                                        i13 = iArr[(b[i11] + i12) & 3] + c[i11];
                                    } else {
                                        i13 = i11 - 15;
                                    }
                                    zu9Var.K = i13;
                                    if (i13 >= 0) {
                                        d.a("Negative distance");
                                        return;
                                    }
                                    i14 = zu9Var.s;
                                    i15 = zu9Var.N;
                                    if (i14 != i15) {
                                        zu9Var.s = i15;
                                    } else {
                                        zu9Var.s = i15;
                                    }
                                    zu9Var.M = zu9Var.r;
                                    if (i13 > zu9Var.s) {
                                        if (i11 > 0) {
                                            iArr[i12 & 3] = i13;
                                            zu9Var.t = i12 + 1;
                                        }
                                        if (zu9Var.L <= zu9Var.g) {
                                            d.a("Invalid backward reference");
                                            return;
                                        }
                                        zu9Var.w = 0;
                                        zu9Var.a = 7;
                                        int i6115 = zu9Var.r;
                                        i21 = (i6115 - zu9Var.K) & i28;
                                        i22 = zu9Var.L - zu9Var.w;
                                        if (i21 + i22 < i28) {
                                            while (true) {
                                                i23 = zu9Var.w;
                                                if (i23 < zu9Var.L) {
                                                    i24 = zu9Var.r;
                                                    bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                    zu9Var.g--;
                                                    zu9Var.w = i23 + 1;
                                                    zu9Var.r = i24 + 1;
                                                    if (i24 == i28) {
                                                        i25 = 7;
                                                        zu9Var.b = 7;
                                                        zu9Var.X = zu9Var.P;
                                                        zu9Var.W = 0;
                                                        zu9Var.a = 12;
                                                        break;
                                                    }
                                                } else {
                                                    i25 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i23 = zu9Var.w;
                                                if (i23 < zu9Var.L) {
                                                    i24 = zu9Var.r;
                                                    bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                    zu9Var.g--;
                                                    zu9Var.w = i23 + 1;
                                                    zu9Var.r = i24 + 1;
                                                    if (i24 == i28) {
                                                        i25 = 7;
                                                        zu9Var.b = 7;
                                                        zu9Var.X = zu9Var.P;
                                                        zu9Var.W = 0;
                                                        zu9Var.a = 12;
                                                        break;
                                                    }
                                                } else {
                                                    i25 = 7;
                                                }
                                            }
                                        }
                                        if (zu9Var.a == i25) {
                                            zu9Var.a = 3;
                                        }
                                    } else {
                                        zu9Var.a = 9;
                                    }
                                } else {
                                    zu9Var.a = 3;
                                }
                            }
                        } else {
                            while (zu9Var.w < zu9Var.x) {
                                a.e(aVar);
                                if (iArr3[c2] == 0) {
                                    c(zu9Var);
                                }
                                iArr3[c2] = iArr3[c2] - 1;
                                a.b(aVar);
                                bArr[zu9Var.r] = (byte) f((int[]) wj1Var2.c, zu9Var.v, aVar);
                                zu9Var.w++;
                                i20 = zu9Var.r;
                                zu9Var.r = i20 + 1;
                                if (i20 == i28) {
                                    zu9Var.b = 6;
                                    zu9Var.X = zu9Var.P;
                                    zu9Var.W = 0;
                                    zu9Var.a = 12;
                                    break;
                                }
                                c2 = 0;
                            }
                        }
                        i9 = 6;
                        if (zu9Var.a == i9) {
                            i10 = zu9Var.g - zu9Var.x;
                            zu9Var.g = i10;
                            if (i10 <= 0) {
                                if (zu9Var.F < 0) {
                                    a.e(aVar);
                                    if (iArr3[2] == 0) {
                                        a(zu9Var, 2);
                                        zu9Var.B = iArr2[5] << 2;
                                    }
                                    iArr3[2] = iArr3[2] - 1;
                                    a.b(aVar);
                                    int[] iArr110 = (int[]) wj1Var.c;
                                    int[] iArr111 = (int[]) wj1Var.d;
                                    byte[] bArr16 = zu9Var.G;
                                    int i5114 = zu9Var.B;
                                    i17 = zu9Var.L;
                                    if (i17 > 4) {
                                        i18 = 3;
                                    } else {
                                        i18 = i17 - 2;
                                    }
                                    iF2 = f(iArr110, iArr111[bArr16[i5114 + i18] & 255], aVar);
                                    zu9Var.F = iF2;
                                    i19 = zu9Var.H;
                                    if (iF2 >= i19) {
                                        int i6116 = iF2 - i19;
                                        int i6117 = zu9Var.I & i6116;
                                        int i6118 = i6116 >>> zu9Var.J;
                                        zu9Var.F = i6118;
                                        int i6119 = (i6118 >>> 1) + 1;
                                        zu9Var.F = i19 + i6117 + ((a.d(aVar, i6119) + ((((i6118 & 1) + 2) << i6119) - 4)) << zu9Var.J);
                                    }
                                }
                                i11 = zu9Var.F;
                                iArr = zu9Var.q;
                                i12 = zu9Var.t;
                                if (i11 < 16) {
                                    i13 = iArr[(b[i11] + i12) & 3] + c[i11];
                                } else {
                                    i13 = i11 - 15;
                                }
                                zu9Var.K = i13;
                                if (i13 >= 0) {
                                    d.a("Negative distance");
                                    return;
                                }
                                i14 = zu9Var.s;
                                i15 = zu9Var.N;
                                if (i14 != i15) {
                                    zu9Var.s = i15;
                                } else {
                                    zu9Var.s = i15;
                                }
                                zu9Var.M = zu9Var.r;
                                if (i13 > zu9Var.s) {
                                    if (i11 > 0) {
                                        iArr[i12 & 3] = i13;
                                        zu9Var.t = i12 + 1;
                                    }
                                    if (zu9Var.L <= zu9Var.g) {
                                        d.a("Invalid backward reference");
                                        return;
                                    }
                                    zu9Var.w = 0;
                                    zu9Var.a = 7;
                                    int i61110 = zu9Var.r;
                                    i21 = (i61110 - zu9Var.K) & i28;
                                    i22 = zu9Var.L - zu9Var.w;
                                    if (i21 + i22 < i28) {
                                        while (true) {
                                            i23 = zu9Var.w;
                                            if (i23 < zu9Var.L) {
                                                i24 = zu9Var.r;
                                                bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                zu9Var.g--;
                                                zu9Var.w = i23 + 1;
                                                zu9Var.r = i24 + 1;
                                                if (i24 == i28) {
                                                    i25 = 7;
                                                    zu9Var.b = 7;
                                                    zu9Var.X = zu9Var.P;
                                                    zu9Var.W = 0;
                                                    zu9Var.a = 12;
                                                    break;
                                                }
                                            } else {
                                                i25 = 7;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i23 = zu9Var.w;
                                            if (i23 < zu9Var.L) {
                                                i24 = zu9Var.r;
                                                bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                                zu9Var.g--;
                                                zu9Var.w = i23 + 1;
                                                zu9Var.r = i24 + 1;
                                                if (i24 == i28) {
                                                    i25 = 7;
                                                    zu9Var.b = 7;
                                                    zu9Var.X = zu9Var.P;
                                                    zu9Var.W = 0;
                                                    zu9Var.a = 12;
                                                    break;
                                                }
                                            } else {
                                                i25 = 7;
                                            }
                                        }
                                    }
                                    if (zu9Var.a == i25) {
                                        zu9Var.a = 3;
                                    }
                                } else {
                                    zu9Var.a = 9;
                                }
                            } else {
                                zu9Var.a = 3;
                            }
                        }
                        break;
                    case 7:
                        bArr = bArr;
                        int i61111 = zu9Var.r;
                        i21 = (i61111 - zu9Var.K) & i28;
                        i22 = zu9Var.L - zu9Var.w;
                        if (i21 + i22 < i28) {
                            while (true) {
                                i23 = zu9Var.w;
                                if (i23 < zu9Var.L) {
                                    i24 = zu9Var.r;
                                    bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                    zu9Var.g--;
                                    zu9Var.w = i23 + 1;
                                    zu9Var.r = i24 + 1;
                                    if (i24 == i28) {
                                        i25 = 7;
                                        zu9Var.b = 7;
                                        zu9Var.X = zu9Var.P;
                                        zu9Var.W = 0;
                                        zu9Var.a = 12;
                                        break;
                                    }
                                } else {
                                    i25 = 7;
                                }
                            }
                        } else {
                            while (true) {
                                i23 = zu9Var.w;
                                if (i23 < zu9Var.L) {
                                    i24 = zu9Var.r;
                                    bArr[i24] = bArr[(i24 - zu9Var.K) & i28];
                                    zu9Var.g--;
                                    zu9Var.w = i23 + 1;
                                    zu9Var.r = i24 + 1;
                                    if (i24 == i28) {
                                        i25 = 7;
                                        zu9Var.b = 7;
                                        zu9Var.X = zu9Var.P;
                                        zu9Var.W = 0;
                                        zu9Var.a = 12;
                                        break;
                                    }
                                } else {
                                    i25 = 7;
                                }
                            }
                        }
                        if (zu9Var.a == i25) {
                            zu9Var.a = 3;
                        }
                        break;
                    case 8:
                        int i79 = zu9Var.P;
                        System.arraycopy(bArr, i79, bArr, 0, zu9Var.M - i79);
                        zu9Var.a = 3;
                        bArr = bArr;
                        break;
                    case 9:
                        int i80 = zu9Var.L;
                        if (i80 < 4 || i80 > 24) {
                            d.a("Invalid backward reference");
                            return;
                        }
                        int i81 = mq5.d[i80];
                        int i82 = (zu9Var.K - zu9Var.s) - 1;
                        int i83 = mq5.e[i80];
                        int i84 = i82 & ((i30 << i83) - 1);
                        int i85 = i82 >>> i83;
                        int i86 = (i84 * i80) + i81;
                        jia[] jiaVarArr = jia.d;
                        if (i85 >= jiaVarArr.length) {
                            d.a("Invalid backward reference");
                            return;
                        }
                        int i87 = zu9Var.M;
                        byte[] bArr17 = kn2.a;
                        jia jiaVar = jiaVarArr[i85];
                        int i88 = i87;
                        for (byte b3 : jiaVar.a) {
                            bArr[i88] = b3;
                            i88++;
                        }
                        int i89 = jiaVar.b;
                        int i90 = i89 >= 12 ? i89 - 11 : 0;
                        if (i90 > i80) {
                            i90 = i80;
                        }
                        int i91 = i86 + i90;
                        int i92 = (i80 - i90) - (i89 <= 9 ? i89 : 0);
                        int i93 = i92;
                        while (i93 > 0) {
                            bArr[i88] = bArr17[i91];
                            i93--;
                            i88++;
                            i91++;
                        }
                        if (i89 == 11 || i89 == 10) {
                            int i94 = i88 - i92;
                            if (i89 == 10) {
                                i92 = i30;
                            }
                            while (i92 > 0) {
                                byte b4 = bArr[i94];
                                int i95 = b4 & 255;
                                if (i95 < 192) {
                                    if (i95 >= 97 && i95 <= 122) {
                                        bArr[i94] = (byte) (b4 ^ 32);
                                    }
                                    i94++;
                                    i92--;
                                } else if (i95 < 224) {
                                    int i96 = i94 + 1;
                                    bArr[i96] = (byte) (bArr[i96] ^ 32);
                                    i94 += 2;
                                    i92 -= 2;
                                } else {
                                    int i97 = i94 + 2;
                                    bArr[i97] = (byte) (bArr[i97] ^ 5);
                                    i94 += 3;
                                    i92 -= 3;
                                }
                            }
                        }
                        byte[] bArr18 = jiaVar.c;
                        for (byte b5 : bArr18) {
                            bArr[i88] = b5;
                            i88++;
                        }
                        int i98 = i88 - i87;
                        int i99 = zu9Var.M + i98;
                        zu9Var.M = i99;
                        zu9Var.r += i98;
                        zu9Var.g -= i98;
                        int i100 = zu9Var.P;
                        if (i99 >= i100) {
                            zu9Var.b = 8;
                            zu9Var.X = i100;
                            zu9Var.W = 0;
                            zu9Var.a = 12;
                        } else {
                            zu9Var.a = 3;
                        }
                        bArr = bArr;
                        break;
                        break;
                    default:
                        throw new BrotliRuntimeException("Unexpected state " + zu9Var.a);
                }
            } else {
                bArr = bArr;
                int i101 = zu9Var.S;
                if (i101 != 0) {
                    zu9Var.W += i101;
                    zu9Var.S = 0;
                }
                int iMin4 = Math.min(zu9Var.U - zu9Var.V, zu9Var.X - zu9Var.W);
                if (iMin4 != 0) {
                    System.arraycopy(zu9Var.d, zu9Var.W, zu9Var.Y, zu9Var.T + zu9Var.V, iMin4);
                    zu9Var.V += iMin4;
                    zu9Var.W += iMin4;
                }
                if (zu9Var.V >= zu9Var.U) {
                    return;
                }
                int i102 = zu9Var.r;
                int i103 = zu9Var.N;
                if (i102 >= i103) {
                    zu9Var.s = i103;
                }
                zu9Var.r = i102 & i28;
                zu9Var.a = zu9Var.b;
            }
            bArr = bArr;
            i27 = 1;
        }
    }

    public static void e(int i2, int[] iArr, int i3, a aVar) {
        int i4;
        int i5;
        int i6;
        a.e(aVar);
        int[] iArr2 = new int[i2];
        int iD = a.d(aVar, 2);
        char c2 = 3;
        boolean z = false;
        boolean z2 = true;
        if (iD == 1) {
            int i7 = i2 - 1;
            int[] iArr3 = new int[4];
            int iD2 = a.d(aVar, 2) + 1;
            int i8 = 0;
            while (i7 != 0) {
                i7 >>= 1;
                i8++;
            }
            for (int i9 = 0; i9 < iD2; i9++) {
                int iD3 = a.d(aVar, i8) % i2;
                iArr3[i9] = iD3;
                iArr2[iD3] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (iD2 != 1) {
                if (iD2 == 2) {
                    int i10 = iArr3[0];
                    int i11 = iArr3[1];
                    z = i10 != i11;
                    iArr2[i11] = 1;
                } else if (iD2 != 3) {
                    int i12 = iArr3[0];
                    int i13 = iArr3[1];
                    boolean z3 = (i12 == i13 || i12 == (i5 = iArr3[2]) || i12 == (i6 = iArr3[3]) || i13 == i5 || i13 == i6 || i5 == i6) ? false : true;
                    if (a.d(aVar, 1) == 1) {
                        iArr2[iArr3[2]] = 3;
                        iArr2[iArr3[3]] = 3;
                    } else {
                        iArr2[iArr3[0]] = 2;
                    }
                    z2 = z3;
                } else {
                    int i14 = iArr3[0];
                    int i15 = iArr3[1];
                    if (i14 != i15 && i14 != (i4 = iArr3[2]) && i15 != i4) {
                        z = true;
                    }
                }
                z2 = z;
            }
        } else {
            int[] iArr4 = new int[18];
            int i16 = 0;
            int i17 = 32;
            while (iD < 18 && i17 > 0) {
                int i18 = a[iD];
                a.b(aVar);
                long j = aVar.f;
                char c3 = c2;
                int i19 = aVar.g;
                int i20 = d[((int) (j >>> i19)) & 15];
                aVar.g = i19 + (i20 >> 16);
                int i21 = i20 & 65535;
                iArr4[i18] = i21;
                if (i21 != 0) {
                    i17 -= 32 >> i21;
                    i16++;
                }
                iD++;
                c2 = c3;
            }
            if (i16 != 1 && i17 != 0) {
                z2 = false;
            }
            int[] iArr5 = new int[32];
            e94.j(0, 5, 18, iArr5, iArr4);
            int i22 = 8;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            int i26 = 32768;
            while (i23 < i2 && i26 > 0) {
                a.e(aVar);
                a.b(aVar);
                long j2 = aVar.f;
                int i27 = aVar.g;
                int i28 = iArr5[((int) (j2 >>> i27)) & 31];
                aVar.g = i27 + (i28 >> 16);
                int i29 = i28 & 65535;
                if (i29 < 16) {
                    int i30 = i23 + 1;
                    iArr2[i23] = i29;
                    if (i29 != 0) {
                        i26 -= 32768 >> i29;
                        i22 = i29;
                    }
                    i23 = i30;
                    i25 = 0;
                } else {
                    int i31 = i29 - 14;
                    int i32 = i29 == 16 ? i22 : 0;
                    if (i24 != i32) {
                        i24 = i32;
                        i25 = 0;
                    }
                    int iD4 = a.d(aVar, i31) + 3 + (i25 > 0 ? (i25 - 2) << i31 : i25);
                    int i33 = iD4 - i25;
                    if (i23 + i33 > i2) {
                        d.a("symbol + repeatDelta > numSymbols");
                        return;
                    }
                    int i34 = 0;
                    while (i34 < i33) {
                        iArr2[i23] = i24;
                        i34++;
                        i23++;
                    }
                    if (i24 != 0) {
                        i26 -= i33 << (15 - i24);
                    }
                    i25 = iD4;
                }
            }
            if (i26 != 0) {
                d.a("Unused space");
                return;
            }
            int i35 = i2 - i23;
            int i36 = 0;
            while (i36 < i35) {
                int iMin = Math.min(i36 + 1024, i35) - i36;
                System.arraycopy(qhc.e, 0, iArr2, i23 + i36, iMin);
                i36 += iMin;
            }
        }
        if (z2) {
            e94.j(i3, 8, i2, iArr, iArr2);
        } else {
            d.a("Can't readHuffmanCode");
        }
    }

    public static int f(int[] iArr, int i2, a aVar) {
        long j = aVar.f;
        int i3 = aVar.g;
        int i4 = (int) (j >>> i3);
        int i5 = i2 + (i4 & 255);
        int i6 = iArr[i5];
        int i7 = i6 >> 16;
        int i8 = i6 & 65535;
        if (i7 <= 8) {
            aVar.g = i3 + i7;
            return i8;
        }
        int i9 = iArr[i5 + i8 + ((i4 & ((1 << i7) - 1)) >>> 8)];
        aVar.g = (i9 >> 16) + 8 + i3;
        return i9 & 65535;
    }
}

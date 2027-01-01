package defpackage;

import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pr4 extends ofa {
    public static final kd4 k = new kd4(10);
    public final nr4 j;

    public pr4(nr4 nr4Var) {
        this.j = nr4Var;
    }

    public static Charset A0(int i2) {
        if (i2 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i2 != 2) {
            return i2 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    public static String B0(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static int C0(int i2, int i3, byte[] bArr) {
        int iD0 = D0(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return iD0;
        }
        while (iD0 < bArr.length - 1) {
            if ((iD0 - i2) % 2 == 0 && bArr[iD0 + 1] == 0) {
                return iD0;
            }
            iD0 = D0(bArr, iD0 + 1);
        }
        return bArr.length;
    }

    public static int D0(byte[] bArr, int i2) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return bArr.length;
    }

    public static int E0(int i2, gl7 gl7Var) {
        byte[] bArr = gl7Var.a;
        int i3 = gl7Var.b;
        int i4 = i3;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= i3 + i2) {
                return i2;
            }
            if ((bArr[i4] & 255) == 255 && bArr[i5] == 0) {
                System.arraycopy(bArr, i4 + 2, bArr, i5, (i2 - (i4 - i3)) - 2);
                i2--;
            }
            i4 = i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a A[PHI: r3
      0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean F0(gl7 gl7Var, int i2, int i3, boolean z) {
        int iW;
        long jW;
        int iZ;
        int i4;
        int i5 = gl7Var.b;
        while (true) {
            try {
                boolean z2 = true;
                if (gl7Var.a() < i3) {
                    gl7Var.F(i5);
                    return true;
                }
                if (i2 >= 3) {
                    iW = gl7Var.g();
                    jW = gl7Var.v();
                    iZ = gl7Var.z();
                } else {
                    iW = gl7Var.w();
                    jW = gl7Var.w();
                    iZ = 0;
                }
                if (iW == 0 && jW == 0 && iZ == 0) {
                    gl7Var.F(i5);
                    return true;
                }
                if (i2 == 4 && !z) {
                    if ((8421504 & jW) != 0) {
                        gl7Var.F(i5);
                        return false;
                    }
                    jW = (((jW >> 24) & 255) << 21) | (jW & 255) | (((jW >> 8) & 255) << 7) | (((jW >> 16) & 255) << 14);
                }
                if (i2 == 4) {
                    i4 = (iZ & 64) != 0 ? 1 : 0;
                    if ((iZ & 1) == 0) {
                        z2 = false;
                    }
                } else if (i2 == 3) {
                    i4 = (iZ & 32) != 0 ? 1 : 0;
                    if ((iZ & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i4 = 0;
                    z2 = false;
                }
                if (z2) {
                    i4 += 4;
                }
                if (jW < i4) {
                    gl7Var.F(i5);
                    return false;
                }
                if (gl7Var.a() < jW) {
                    gl7Var.F(i5);
                    return false;
                }
                gl7Var.G((int) jW);
            } catch (Throwable th) {
                gl7Var.F(i5);
                throw th;
            }
        }
    }

    public static sp l0(gl7 gl7Var, int i2, int i3) {
        int iD0;
        String strConcat;
        int iT = gl7Var.t();
        Charset charsetA0 = A0(iT);
        int i4 = i2 - 1;
        byte[] bArr = new byte[i4];
        gl7Var.e(bArr, 0, i4);
        if (i3 == 2) {
            strConcat = "image/" + ofa.d0(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iD0 = 2;
        } else {
            iD0 = D0(bArr, 0);
            String strD0 = ofa.d0(new String(bArr, 0, iD0, StandardCharsets.ISO_8859_1));
            strConcat = strD0.indexOf(47) == -1 ? "image/".concat(strD0) : strD0;
        }
        int i5 = bArr[iD0 + 1] & 255;
        int i6 = iD0 + 2;
        int iC0 = C0(i6, iT, bArr);
        String str = new String(bArr, i6, iC0 - i6, charsetA0);
        int iZ0 = z0(iT) + iC0;
        return new sp(strConcat, str, i5, i4 <= iZ0 ? jya.c : Arrays.copyOfRange(bArr, iZ0, i4));
    }

    public static v41 m0(gl7 gl7Var, int i2, int i3, boolean z, int i4, nr4 nr4Var) throws Throwable {
        int i5 = gl7Var.b;
        int iD0 = D0(gl7Var.a, i5);
        String str = new String(gl7Var.a, i5, iD0 - i5, StandardCharsets.ISO_8859_1);
        gl7Var.F(iD0 + 1);
        int iG = gl7Var.g();
        int iG2 = gl7Var.g();
        long jV = gl7Var.v();
        if (jV == 4294967295L) {
            jV = -1;
        }
        long jV2 = gl7Var.v();
        long j = jV2 == 4294967295L ? -1L : jV2;
        ArrayList arrayList = new ArrayList();
        int i6 = i5 + i2;
        while (gl7Var.b < i6) {
            rr4 rr4VarP0 = p0(i3, gl7Var, z, i4, nr4Var);
            if (rr4VarP0 != null) {
                arrayList.add(rr4VarP0);
            }
        }
        return new v41(str, iG, iG2, jV, j, (rr4[]) arrayList.toArray(new rr4[0]));
    }

    public static w41 n0(gl7 gl7Var, int i2, int i3, boolean z, int i4, nr4 nr4Var) throws Throwable {
        int i5 = gl7Var.b;
        int iD0 = D0(gl7Var.a, i5);
        String str = new String(gl7Var.a, i5, iD0 - i5, StandardCharsets.ISO_8859_1);
        gl7Var.F(iD0 + 1);
        int iT = gl7Var.t();
        boolean z2 = (iT & 2) != 0;
        boolean z3 = (iT & 1) != 0;
        int iT2 = gl7Var.t();
        String[] strArr = new String[iT2];
        for (int i6 = 0; i6 < iT2; i6++) {
            int i7 = gl7Var.b;
            int iD1 = D0(gl7Var.a, i7);
            strArr[i6] = new String(gl7Var.a, i7, iD1 - i7, StandardCharsets.ISO_8859_1);
            gl7Var.F(iD1 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i8 = i5 + i2;
        while (gl7Var.b < i8) {
            rr4 rr4VarP0 = p0(i3, gl7Var, z, i4, nr4Var);
            if (rr4VarP0 != null) {
                arrayList.add(rr4VarP0);
            }
        }
        return new w41(str, z2, z3, strArr, (rr4[]) arrayList.toArray(new rr4[0]));
    }

    public static ph1 o0(int i2, gl7 gl7Var) {
        if (i2 < 4) {
            return null;
        }
        int iT = gl7Var.t();
        Charset charsetA0 = A0(iT);
        byte[] bArr = new byte[3];
        gl7Var.e(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        gl7Var.e(bArr2, 0, i3);
        int iC0 = C0(0, iT, bArr2);
        String str2 = new String(bArr2, 0, iC0, charsetA0);
        int iZ0 = z0(iT) + iC0;
        return new ph1(str, str2, t0(bArr2, iZ0, C0(iZ0, iT, bArr2), charsetA0));
    }

    /* JADX WARN: Code duplicated, block: B:194:0x023b  */
    /* JADX WARN: Instruction removed from duplicated block: B:194:0x023b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [rr4] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [gl7] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [gl7] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [gl7] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static rr4 p0(int i2, gl7 gl7Var, boolean z, int i3, nr4 nr4Var) throws Throwable {
        int iX;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ?? r8;
        Throwable th;
        ?? r2;
        int i4;
        ?? r9;
        ?? r3;
        ?? r12;
        ?? r10;
        tj6 gl0Var;
        int i5 = i2;
        gl7 gl7Var2 = gl7Var;
        int iT = gl7Var2.t();
        int iT2 = gl7Var2.t();
        int iT3 = gl7Var2.t();
        int iT4 = i5 >= 3 ? gl7Var2.t() : 0;
        if (i5 == 4) {
            iX = gl7Var2.x();
            if (!z) {
                iX = (((iX >> 24) & 255) << 21) | (iX & 255) | (((iX >> 8) & 255) << 7) | (((iX >> 16) & 255) << 14);
            }
        } else {
            iX = i5 == 3 ? gl7Var2.x() : gl7Var2.w();
        }
        iT3 = iX;
        int iZ = i5 >= 3 ? gl7Var2.z() : 0;
        if (iT == 0 && iT2 == 0 && iT3 == 0 && iT4 == 0 && iT3 == 0 && iZ == 0) {
            gl7Var2.F(gl7Var2.c);
            return null;
        }
        int i6 = gl7Var2.b + iT3;
        if (i6 > gl7Var2.c) {
            te6.J0("Frame size exceeds remaining tag data");
            gl7Var2.F(gl7Var2.c);
            return null;
        }
        if (nr4Var == null) {
            r1 = iT2;
        } else if (!nr4Var.evaluate(i5, iT, iT2, iT3, iT4)) {
            i5 = i5;
            r1 = iT2;
            gl7Var2.F(i6);
            return null;
        }
        i5 = i5;
        r1 = iT2;
        if (i5 == 3) {
            z2 = (iZ & 128) != 0;
            z3 = (iZ & 64) != 0;
            z6 = false;
            z5 = (iZ & 32) != 0;
            z4 = z2;
        } else if (i5 == 4) {
            boolean z7 = (iZ & 64) != 0;
            boolean z8 = (iZ & 8) != 0;
            boolean z9 = (iZ & 4) != 0;
            z6 = (iZ & 2) != 0;
            z4 = (iZ & 1) != 0;
            boolean z10 = z9;
            z5 = z7;
            z2 = z8;
            z3 = z10;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z2 || z3) {
            te6.J0("Skipping unsupported compressed or encrypted frame");
            gl7Var2.F(i6);
            return null;
        }
        if (z5) {
            iT3--;
            gl7Var2.G(1);
        }
        if (z4) {
            iT3 -= 4;
            gl7Var2.G(4);
        }
        if (z6) {
            iT3 = E0(iT3, gl7Var2);
        }
        try {
            try {
                if (iT == 84 && r1 == 88 && iT3 == 88 && (i5 == 2 || iT4 == 88)) {
                    gl0Var = w0(iT3, gl7Var2);
                } else if (iT == 84) {
                    gl0Var = u0(iT3, gl7Var2, B0(i5, iT, r1, iT3, iT4));
                } else if (iT == 87 && r1 == 88 && iT3 == 88 && (i5 == 2 || iT4 == 88)) {
                    gl0Var = y0(iT3, gl7Var2);
                } else if (iT == 87) {
                    gl0Var = x0(iT3, gl7Var2, B0(i5, iT, r1, iT3, iT4));
                } else {
                    if (iT != 80 || r1 != 82 || iT3 != 73 || iT4 != 86) {
                        if (iT == 71 && r1 == 69 && iT3 == 79 && (iT4 == 66 || i5 == 2)) {
                            gl0Var = q0(iT3, gl7Var2);
                        } else {
                            th = null;
                            try {
                                if (i5 != 2 ? iT == 65 && r1 == 80 && iT3 == 73 && iT4 == 67 : iT == 80 && r1 == 73 && iT3 == 67) {
                                    gl0Var = l0(gl7Var2, iT3, i5);
                                } else {
                                    if (iT != 67 || r1 != 79 || iT3 != 77 || (iT4 != 77 && i5 != 2)) {
                                        if (iT == 67 && r1 == 72 && iT3 == 65 && iT4 == 80) {
                                            r1 = r1;
                                            iT3 = iT3;
                                            iT3 = iT3;
                                            i4 = iT4;
                                            try {
                                                gl0Var = m0(gl7Var2, iT3, i5, z, i3, nr4Var);
                                                i5 = i2;
                                                r1 = gl7Var;
                                            } catch (Exception e) {
                                                e = e;
                                                i5 = i2;
                                                r3 = gl7Var;
                                                r9 = r1;
                                                r3.F(i6);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (OutOfMemoryError e2) {
                                                e = e2;
                                                i5 = i2;
                                                r3 = gl7Var;
                                                r9 = r1;
                                                r3.F(i6);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r2 = gl7Var;
                                                r2.F(i6);
                                                throw th;
                                            }
                                        } else {
                                            r1 = r1;
                                            iT3 = iT3;
                                            iT3 = iT3;
                                            i4 = iT4;
                                            try {
                                                if (iT == 67 && r1 == 84 && iT3 == 79 && i4 == 67) {
                                                    i5 = i2;
                                                    gl7 gl7Var3 = gl7Var;
                                                    gl0Var = n0(gl7Var3, iT3, i5, z, i3, nr4Var);
                                                    r1 = gl7Var3;
                                                } else {
                                                    i5 = i2;
                                                    gl7 gl7Var4 = gl7Var;
                                                    if (iT == 77 && r1 == 76 && iT3 == 76 && i4 == 84) {
                                                        gl0Var = r0(iT3, gl7Var4);
                                                        r1 = gl7Var4;
                                                    } else {
                                                        String strB0 = B0(i5, iT, r1, iT3, i4);
                                                        byte[] bArr = new byte[iT3];
                                                        gl7Var4.e(bArr, 0, iT3);
                                                        gl0Var = new gl0(strB0, bArr);
                                                        r1 = gl7Var4;
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                r3 = r1;
                                                r9 = r1;
                                                r3.F(i6);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (OutOfMemoryError e4) {
                                                e = e4;
                                                r3 = r1;
                                                r9 = r1;
                                                r3.F(i6);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r2 = r1;
                                                r2.F(i6);
                                                throw th;
                                            }
                                        }
                                        if (r12 == 0) {
                                            te6.K0("Failed to decode frame: id=" + B0(i5, iT, r10, iT3, i4) + ", frameSize=" + iT3, e);
                                        }
                                        return r12;
                                    }
                                    gl0Var = o0(iT3, gl7Var2);
                                }
                                r1 = gl7Var2;
                                iT3 = iT3;
                                r1 = r1;
                                i4 = iT4;
                            } catch (Exception e5) {
                                e = e5;
                                r8 = r1;
                                iT3 = iT3;
                                i4 = iT4;
                                r3 = gl7Var2;
                                r9 = r8;
                                r3.F(i6);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    te6.K0("Failed to decode frame: id=" + B0(i5, iT, r10, iT3, i4) + ", frameSize=" + iT3, e);
                                }
                                return r12;
                            } catch (OutOfMemoryError e6) {
                                e = e6;
                                r8 = r1;
                                iT3 = iT3;
                                i4 = iT4;
                                r3 = gl7Var2;
                                r9 = r8;
                                r3.F(i6);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    te6.K0("Failed to decode frame: id=" + B0(i5, iT, r10, iT3, i4) + ", frameSize=" + iT3, e);
                                }
                                return r12;
                            }
                        }
                        r1.F(i6);
                        r12 = gl0Var;
                        e = th;
                        r10 = r1;
                        if (r12 == 0) {
                            te6.K0("Failed to decode frame: id=" + B0(i5, iT, r10, iT3, i4) + ", frameSize=" + iT3, e);
                        }
                        return r12;
                    }
                    gl0Var = s0(iT3, gl7Var2);
                }
                r1 = gl7Var2;
                iT3 = iT3;
                th = null;
                r1 = r1;
                i4 = iT4;
                r1.F(i6);
                r12 = gl0Var;
                e = th;
                r10 = r1;
            } catch (Throwable th4) {
                th = th4;
                r2 = gl7Var2;
            }
        } catch (Exception e7) {
            e = e7;
            r8 = r1;
            iT3 = iT3;
            th = null;
            i4 = iT4;
            r3 = gl7Var2;
            r9 = r8;
            r3.F(i6);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                te6.K0("Failed to decode frame: id=" + B0(i5, iT, r10, iT3, i4) + ", frameSize=" + iT3, e);
            }
            return r12;
        } catch (OutOfMemoryError e8) {
            e = e8;
            r8 = r1;
            iT3 = iT3;
            th = null;
            i4 = iT4;
            r3 = gl7Var2;
            r9 = r8;
            r3.F(i6);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                te6.K0("Failed to decode frame: id=" + B0(i5, iT, r10, iT3, i4) + ", frameSize=" + iT3, e);
            }
            return r12;
        }
        if (r12 == 0) {
            te6.K0("Failed to decode frame: id=" + B0(i5, iT, r10, iT3, i4) + ", frameSize=" + iT3, e);
        }
        return r12;
    }

    public static l74 q0(int i2, gl7 gl7Var) {
        int iT = gl7Var.t();
        Charset charsetA0 = A0(iT);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        gl7Var.e(bArr, 0, i3);
        int iD0 = D0(bArr, 0);
        String strP = rk6.p(new String(bArr, 0, iD0, StandardCharsets.ISO_8859_1));
        int i4 = iD0 + 1;
        int iC0 = C0(i4, iT, bArr);
        String strT0 = t0(bArr, i4, iC0, charsetA0);
        int iZ0 = z0(iT) + iC0;
        int iC1 = C0(iZ0, iT, bArr);
        String strT1 = t0(bArr, iZ0, iC1, charsetA0);
        int iZ1 = z0(iT) + iC1;
        return new l74(strP, strT0, strT1, i3 <= iZ1 ? jya.c : Arrays.copyOfRange(bArr, iZ1, i3));
    }

    public static il6 r0(int i2, gl7 gl7Var) {
        int iZ = gl7Var.z();
        int iW = gl7Var.w();
        int iW2 = gl7Var.w();
        int iT = gl7Var.t();
        int iT2 = gl7Var.t();
        b31 b31Var = new b31(2);
        b31Var.o(gl7Var);
        int i3 = ((i2 - 10) * 8) / (iT + iT2);
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = b31Var.i(iT);
            int i6 = b31Var.i(iT2);
            iArr[i4] = i5;
            iArr2[i4] = i6;
        }
        return new il6(iZ, iW, iW2, iArr, iArr2);
    }

    public static b78 s0(int i2, gl7 gl7Var) {
        byte[] bArr = new byte[i2];
        gl7Var.e(bArr, 0, i2);
        int iD0 = D0(bArr, 0);
        String str = new String(bArr, 0, iD0, StandardCharsets.ISO_8859_1);
        int i3 = iD0 + 1;
        return new b78(str, i2 <= i3 ? jya.c : Arrays.copyOfRange(bArr, i3, i2));
    }

    public static String t0(byte[] bArr, int i2, int i3, Charset charset) {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, charset);
    }

    public static baa u0(int i2, gl7 gl7Var, String str) {
        if (i2 < 1) {
            return null;
        }
        int iT = gl7Var.t();
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        gl7Var.e(bArr, 0, i3);
        return new baa(str, null, v0(iT, 0, bArr));
    }

    public static ImmutableList v0(int i2, int i3, byte[] bArr) {
        if (i3 >= bArr.length) {
            return ImmutableList.of("");
        }
        ev4 ev4VarBuilder = ImmutableList.builder();
        int iC0 = C0(i3, i2, bArr);
        while (i3 < iC0) {
            ev4VarBuilder.d(new String(bArr, i3, iC0 - i3, A0(i2)));
            i3 = z0(i2) + iC0;
            iC0 = C0(i3, i2, bArr);
        }
        ImmutableList immutableListB = ev4VarBuilder.b();
        return immutableListB.isEmpty() ? ImmutableList.of("") : immutableListB;
    }

    public static baa w0(int i2, gl7 gl7Var) {
        if (i2 < 1) {
            return null;
        }
        int iT = gl7Var.t();
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        gl7Var.e(bArr, 0, i3);
        int iC0 = C0(0, iT, bArr);
        return new baa("TXXX", new String(bArr, 0, iC0, A0(iT)), v0(iT, z0(iT) + iC0, bArr));
    }

    public static vwa x0(int i2, gl7 gl7Var, String str) {
        byte[] bArr = new byte[i2];
        gl7Var.e(bArr, 0, i2);
        return new vwa(str, null, new String(bArr, 0, D0(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    public static vwa y0(int i2, gl7 gl7Var) {
        if (i2 < 1) {
            return null;
        }
        int iT = gl7Var.t();
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        gl7Var.e(bArr, 0, i3);
        int iC0 = C0(0, iT, bArr);
        String str = new String(bArr, 0, iC0, A0(iT));
        int iZ0 = z0(iT) + iC0;
        return new vwa("WXXX", str, t0(bArr, iZ0, D0(bArr, iZ0), StandardCharsets.ISO_8859_1));
    }

    public static int z0(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    @Override // defpackage.ofa
    public final uj6 h(yj6 yj6Var, ByteBuffer byteBuffer) {
        return k0(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5 A[SYNTHETIC] */
    public final uj6 k0(int i2, byte[] bArr) {
        boolean z;
        l41 l41Var;
        int i3;
        int i4;
        int iE0;
        rr4 rr4VarP0;
        ArrayList arrayList = new ArrayList();
        gl7 gl7Var = new gl7(bArr, i2);
        boolean z2 = false;
        if (gl7Var.a() < 10) {
            te6.J0("Data too short to be an ID3 tag");
        } else {
            int iW = gl7Var.w();
            if (iW == 4801587) {
                int iT = gl7Var.t();
                gl7Var.G(1);
                int iT2 = gl7Var.t();
                int iS = gl7Var.s();
                if (iT != 2) {
                    if (iT == 3) {
                        if ((iT2 & 64) != 0) {
                            int iG = gl7Var.g();
                            gl7Var.G(iG);
                            iS -= iG + 4;
                        }
                    } else if (iT == 4) {
                        if ((iT2 & 64) != 0) {
                            int iS2 = gl7Var.s();
                            gl7Var.G(iS2 - 4);
                            iS -= iS2;
                        }
                        if ((iT2 & 16) != 0) {
                            iS -= 10;
                        }
                    } else {
                        ij6.t(iT, "Skipped ID3 tag with unsupported majorVersion=");
                    }
                    if (iT < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    l41Var = new l41(iT, z, iS);
                } else if ((iT2 & 64) != 0) {
                    te6.J0("Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iT < 4 || (iT2 & 128) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    l41Var = new l41(iT, z, iS);
                }
                if (l41Var == null) {
                    return null;
                }
                i3 = l41Var.a;
                int i5 = gl7Var.b;
                i4 = i3 == 2 ? 6 : 10;
                iE0 = l41Var.c;
                if (l41Var.b) {
                    iE0 = E0(iE0, gl7Var);
                }
                gl7Var.E(i5 + iE0);
                if (!F0(gl7Var, i3, i4, false)) {
                    if (i3 == 4 || !F0(gl7Var, 4, i4, true)) {
                        ij6.t(i3, "Failed to validate ID3 tag with majorVersion=");
                        return null;
                    }
                    z2 = true;
                }
                while (gl7Var.a() >= i4) {
                    rr4VarP0 = p0(i3, gl7Var, z2, i4, this.j);
                    if (rr4VarP0 != null) {
                        arrayList.add(rr4VarP0);
                    }
                }
                return new uj6(arrayList);
            }
            te6.J0("Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iW))));
        }
        l41Var = null;
        if (l41Var == null) {
            return null;
        }
        i3 = l41Var.a;
        int i6 = gl7Var.b;
        if (i3 == 2) {
        }
        iE0 = l41Var.c;
        if (l41Var.b) {
            iE0 = E0(iE0, gl7Var);
        }
        gl7Var.E(i6 + iE0);
        if (!F0(gl7Var, i3, i4, false)) {
            if (i3 == 4) {
            }
            ij6.t(i3, "Failed to validate ID3 tag with majorVersion=");
            return null;
        }
        while (gl7Var.a() >= i4) {
            rr4VarP0 = p0(i3, gl7Var, z2, i4, this.j);
            if (rr4VarP0 != null) {
                arrayList.add(rr4VarP0);
            }
        }
        return new uj6(arrayList);
    }
}

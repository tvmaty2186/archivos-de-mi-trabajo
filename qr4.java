package defpackage;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qr4 extends jna {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final kd4 f3988i = new kd4(11);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final or4 f3989h;

    public qr4(or4 or4Var) {
        this.f3989h = or4Var;
    }

    public static int A0(int i2, hl7 hl7Var) {
        byte[] bArr = hl7Var.a;
        int i3 = hl7Var.b;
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
    public static boolean B0(hl7 hl7Var, int i2, int i3, boolean z) {
        int iS;
        long jS;
        int iV;
        int i4;
        int i5 = hl7Var.b;
        while (true) {
            try {
                boolean z2 = true;
                if (hl7Var.a() < i3) {
                    hl7Var.A(i5);
                    return true;
                }
                if (i2 >= 3) {
                    iS = hl7Var.d();
                    jS = hl7Var.r();
                    iV = hl7Var.v();
                } else {
                    iS = hl7Var.s();
                    jS = hl7Var.s();
                    iV = 0;
                }
                if (iS == 0 && jS == 0 && iV == 0) {
                    hl7Var.A(i5);
                    return true;
                }
                if (i2 == 4 && !z) {
                    if ((8421504 & jS) != 0) {
                        hl7Var.A(i5);
                        return false;
                    }
                    jS = (((jS >> 24) & 255) << 21) | (jS & 255) | (((jS >> 8) & 255) << 7) | (((jS >> 16) & 255) << 14);
                }
                if (i2 == 4) {
                    i4 = (iV & 64) != 0 ? 1 : 0;
                    if ((iV & 1) == 0) {
                        z2 = false;
                    }
                } else if (i2 == 3) {
                    i4 = (iV & 32) != 0 ? 1 : 0;
                    if ((iV & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i4 = 0;
                    z2 = false;
                }
                if (z2) {
                    i4 += 4;
                }
                if (jS < i4) {
                    hl7Var.A(i5);
                    return false;
                }
                if (hl7Var.a() < jS) {
                    hl7Var.A(i5);
                    return false;
                }
                hl7Var.B((int) jS);
            } catch (Throwable th) {
                hl7Var.A(i5);
                throw th;
            }
        }
    }

    public static ApicFrame i0(hl7 hl7Var, int i2, int i3) {
        int iZ0;
        String strD0;
        int iQ = hl7Var.q();
        String strW0 = w0(iQ);
        int i4 = i2 - 1;
        byte[] bArr = new byte[i4];
        hl7Var.c(bArr, 0, i4);
        if (i3 == 2) {
            strD0 = "image/" + ofa.d0(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(strD0)) {
                strD0 = "image/jpeg";
            }
            iZ0 = 2;
        } else {
            iZ0 = z0(bArr, 0);
            strD0 = ofa.d0(new String(bArr, 0, iZ0, "ISO-8859-1"));
            if (strD0.indexOf(47) == -1) {
                strD0 = "image/".concat(strD0);
            }
        }
        int i5 = bArr[iZ0 + 1] & 255;
        int i6 = iZ0 + 2;
        int iY0 = y0(bArr, i6, iQ);
        String str = new String(bArr, i6, iY0 - i6, strW0);
        int iV0 = v0(iQ) + iY0;
        return new ApicFrame(strD0, str, i5, i4 <= iV0 ? iya.f : Arrays.copyOfRange(bArr, iV0, i4));
    }

    public static ChapterFrame j0(hl7 hl7Var, int i2, int i3, boolean z, int i4, or4 or4Var) throws Throwable {
        int i5 = hl7Var.b;
        int iZ0 = z0(hl7Var.a, i5);
        String str = new String(hl7Var.a, i5, iZ0 - i5, "ISO-8859-1");
        hl7Var.A(iZ0 + 1);
        int iD = hl7Var.d();
        int iD2 = hl7Var.d();
        long jR = hl7Var.r();
        if (jR == 4294967295L) {
            jR = -1;
        }
        long jR2 = hl7Var.r();
        long j = jR2 == 4294967295L ? -1L : jR2;
        ArrayList arrayList = new ArrayList();
        int i6 = i5 + i2;
        while (hl7Var.b < i6) {
            Id3Frame id3FrameM0 = m0(i3, hl7Var, z, i4, or4Var);
            if (id3FrameM0 != null) {
                arrayList.add(id3FrameM0);
            }
        }
        return new ChapterFrame(str, iD, iD2, jR, j, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static ChapterTocFrame k0(hl7 hl7Var, int i2, int i3, boolean z, int i4, or4 or4Var) throws Throwable {
        int i5 = hl7Var.b;
        int iZ0 = z0(hl7Var.a, i5);
        String str = new String(hl7Var.a, i5, iZ0 - i5, "ISO-8859-1");
        hl7Var.A(iZ0 + 1);
        int iQ = hl7Var.q();
        boolean z2 = (iQ & 2) != 0;
        boolean z3 = (iQ & 1) != 0;
        int iQ2 = hl7Var.q();
        String[] strArr = new String[iQ2];
        for (int i6 = 0; i6 < iQ2; i6++) {
            int i7 = hl7Var.b;
            int iZ1 = z0(hl7Var.a, i7);
            strArr[i6] = new String(hl7Var.a, i7, iZ1 - i7, "ISO-8859-1");
            hl7Var.A(iZ1 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i8 = i5 + i2;
        while (hl7Var.b < i8) {
            Id3Frame id3FrameM0 = m0(i3, hl7Var, z, i4, or4Var);
            if (id3FrameM0 != null) {
                arrayList.add(id3FrameM0);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static CommentFrame l0(int i2, hl7 hl7Var) {
        if (i2 < 4) {
            return null;
        }
        int iQ = hl7Var.q();
        String strW0 = w0(iQ);
        byte[] bArr = new byte[3];
        hl7Var.c(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        hl7Var.c(bArr2, 0, i3);
        int iY0 = y0(bArr2, 0, iQ);
        String str2 = new String(bArr2, 0, iY0, strW0);
        int iV0 = v0(iQ) + iY0;
        return new CommentFrame(str, str2, q0(bArr2, iV0, y0(bArr2, iV0, iQ), strW0));
    }

    /* JADX WARN: Code duplicated, block: B:174:0x020d A[Catch: all -> 0x01e7, UnsupportedEncodingException -> 0x0217, TRY_LEAVE, TryCatch #3 {UnsupportedEncodingException -> 0x0217, blocks: (B:174:0x020d, B:162:0x01e2, B:171:0x01f7, B:172:0x01fc), top: B:187:0x0101 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9, types: [com.google.android.exoplayer2.metadata.id3.Id3Frame] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [hl7] */
    /* JADX WARN: Type inference failed for: r1v13, types: [hl7] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [hl7] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r22v0, types: [or4] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    public static Id3Frame m0(int i2, hl7 hl7Var, boolean z, int i3, or4 or4Var) throws Throwable {
        int iT;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ?? r16;
        ?? r1;
        int i5;
        ?? r9;
        hl7 hl7Var2;
        Id3Frame binaryFrame;
        ?? r10;
        int i6 = i2;
        int iQ = hl7Var.q();
        int iQ2 = hl7Var.q();
        ?? Q = hl7Var.q();
        int iQ3 = i6 >= 3 ? hl7Var.q() : 0;
        if (i6 == 4) {
            iT = hl7Var.t();
            if (!z) {
                iT = (((iT >> 24) & 255) << 21) | (iT & 255) | (((iT >> 8) & 255) << 7) | (((iT >> 16) & 255) << 14);
            }
        } else {
            iT = i6 == 3 ? hl7Var.t() : hl7Var.s();
        }
        int iA0 = iT;
        int iV = i6 >= 3 ? hl7Var.v() : 0;
        if (iQ == 0 && iQ2 == 0 && Q == 0 && iQ3 == 0 && iA0 == 0 && iV == 0) {
            hl7Var.A(hl7Var.c);
            return null;
        }
        int i7 = hl7Var.b + iA0;
        if (i7 > hl7Var.c) {
            hw6.u0();
            hl7Var.A(hl7Var.c);
            return null;
        }
        if (or4Var != 0) {
            i4 = iQ2;
            if (!or4Var.evaluate(i6, iQ, iQ2, Q, iQ3)) {
                i6 = i6;
                hl7Var.A(i7);
                return null;
            }
        } else {
            i4 = iQ2;
        }
        i6 = i6;
        if (i6 == 3) {
            boolean z6 = (iV & 128) != 0;
            boolean z7 = (iV & 64) != 0;
            r16 = 0;
            z5 = (iV & 32) != 0;
            z4 = z6;
            z2 = z6;
            z3 = z7;
        } else if (i6 == 4) {
            boolean z8 = (iV & 64) != 0;
            boolean z9 = (iV & 8) != 0;
            boolean z10 = (iV & 4) != 0;
            boolean z11 = (iV & 2) != 0;
            boolean z12 = z10;
            z5 = z8;
            z2 = z9;
            z3 = z12;
            z4 = (iV & 1) != 0;
            r16 = z11;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            r16 = 0;
        }
        if (z2 || z3) {
            hw6.u0();
            hl7Var.A(i7);
            return null;
        }
        if (z5) {
            iA0--;
            hl7Var.B(1);
        }
        if (z4) {
            iA0 -= 4;
            hl7Var.B(4);
        }
        if (r16 != 0) {
            iA0 = A0(iA0, hl7Var);
        }
        try {
            try {
                try {
                    try {
                        if (iQ == 84 && i4 == 88 && Q == 88 && (i6 == 2 || iQ3 == 88)) {
                            binaryFrame = s0(iA0, hl7Var);
                        } else if (iQ == 84) {
                            binaryFrame = r0(iA0, hl7Var, x0(i6, iQ, i4, Q, iQ3));
                        } else if (iQ == 87 && i4 == 88 && Q == 88 && (i6 == 2 || iQ3 == 88)) {
                            binaryFrame = u0(iA0, hl7Var);
                        } else if (iQ == 87) {
                            binaryFrame = t0(iA0, hl7Var, x0(i6, iQ, i4, Q, iQ3));
                        } else {
                            if (iQ != 80 || i4 != 82 || Q != 73 || iQ3 != 86) {
                                if (iQ == 71 && i4 == 69 && Q == 79 && (iQ3 == 66 || i6 == 2)) {
                                    binaryFrame = n0(iA0, hl7Var);
                                } else {
                                    r16 = 0;
                                    try {
                                        if (i6 != 2 ? iQ == 65 && i4 == 80 && Q == 73 && iQ3 == 67 : iQ == 80 && i4 == 73 && Q == 67) {
                                            binaryFrame = i0(hl7Var, iA0, i6);
                                        } else if (iQ == 67 && i4 == 79 && Q == 77 && (iQ3 == 77 || i6 == 2)) {
                                            binaryFrame = l0(iA0, hl7Var);
                                        } else if (iQ == 67 && i4 == 72 && Q == 65 && iQ3 == 80) {
                                            int i8 = iA0;
                                            i5 = iQ3;
                                            r10 = Q;
                                            try {
                                                binaryFrame = j0(hl7Var, i8, i6, z, i3, or4Var);
                                                i6 = i2;
                                                Q = hl7Var;
                                                r16 = r16;
                                            } catch (UnsupportedEncodingException unused) {
                                                Q = hl7Var;
                                                hw6.u0();
                                                Q.A(i7);
                                                return r16;
                                            } catch (Throwable th) {
                                                th = th;
                                                r1 = hl7Var;
                                                r1.A(i7);
                                                throw th;
                                            }
                                        } else {
                                            int i9 = iA0;
                                            i5 = iQ3;
                                            r9 = Q;
                                            if (iQ == 67 && i4 == 84 && r9 == 79 && i5 == 67) {
                                                i6 = i2;
                                                hl7 hl7Var3 = hl7Var;
                                                binaryFrame = k0(hl7Var3, i9, i6, z, i3, or4Var);
                                                Q = hl7Var3;
                                                r10 = r9;
                                                r16 = r16;
                                            } else {
                                                i6 = i2;
                                                hl7Var2 = hl7Var;
                                                if (iQ == 77 && i4 == 76 && r9 == 76 && i5 == 84) {
                                                    binaryFrame = o0(i9, hl7Var2);
                                                } else {
                                                    String strX0 = x0(i6, iQ, i4, r9 == true ? 1 : 0, i5);
                                                    byte[] bArr = new byte[i9];
                                                    hl7Var2.c(bArr, 0, i9);
                                                    binaryFrame = new BinaryFrame(strX0, bArr);
                                                    Q = hl7Var2;
                                                    r10 = r9;
                                                    r16 = r16;
                                                }
                                            }
                                        }
                                        r10 = Q;
                                        i5 = iQ3;
                                        Q = hl7Var;
                                        r16 = r16;
                                    } catch (UnsupportedEncodingException unused2) {
                                        Q = hl7Var;
                                    }
                                }
                                if (binaryFrame == null) {
                                    Q = hl7Var2;
                                    r10 = r9;
                                    r16 = r16;
                                    x0(i6, iQ, i4, r10, i5);
                                    hw6.u0();
                                }
                                Q = hl7Var2;
                                r10 = r9;
                                r16 = r16;
                                Q.A(i7);
                                return binaryFrame;
                            }
                            binaryFrame = p0(iA0, hl7Var);
                        }
                        r10 = Q;
                        i5 = iQ3;
                        Q = hl7Var;
                        r16 = 0;
                        if (binaryFrame == null) {
                            Q = hl7Var2;
                            r10 = r9;
                            r16 = r16;
                            x0(i6, iQ, i4, r10, i5);
                            hw6.u0();
                        }
                        Q = hl7Var2;
                        r10 = r9;
                        r16 = r16;
                        Q.A(i7);
                        return binaryFrame;
                    } catch (UnsupportedEncodingException unused3) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r1 = hl7Var;
                }
            } catch (Throwable th3) {
                th = th3;
                r1 = Q;
            }
        } catch (UnsupportedEncodingException unused4) {
            Q = hl7Var;
            r16 = 0;
        }
    }

    public static GeobFrame n0(int i2, hl7 hl7Var) {
        int iQ = hl7Var.q();
        String strW0 = w0(iQ);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        hl7Var.c(bArr, 0, i3);
        int iZ0 = z0(bArr, 0);
        String str = new String(bArr, 0, iZ0, "ISO-8859-1");
        int i4 = iZ0 + 1;
        int iY0 = y0(bArr, i4, iQ);
        String strQ0 = q0(bArr, i4, iY0, strW0);
        int iV0 = v0(iQ) + iY0;
        int iY1 = y0(bArr, iV0, iQ);
        String strQ1 = q0(bArr, iV0, iY1, strW0);
        int iV1 = v0(iQ) + iY1;
        return new GeobFrame(str, strQ0, strQ1, i3 <= iV1 ? iya.f : Arrays.copyOfRange(bArr, iV1, i3));
    }

    public static MlltFrame o0(int i2, hl7 hl7Var) {
        int iV = hl7Var.v();
        int iS = hl7Var.s();
        int iS2 = hl7Var.s();
        int iQ = hl7Var.q();
        int iQ2 = hl7Var.q();
        b31 b31Var = new b31(3);
        b31Var.p(hl7Var.a, hl7Var.c);
        b31Var.q(hl7Var.b * 8);
        int i3 = ((i2 - 10) * 8) / (iQ + iQ2);
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = b31Var.i(iQ);
            int i6 = b31Var.i(iQ2);
            iArr[i4] = i5;
            iArr2[i4] = i6;
        }
        return new MlltFrame(iV, iS, iS2, iArr, iArr2);
    }

    public static PrivFrame p0(int i2, hl7 hl7Var) {
        byte[] bArr = new byte[i2];
        hl7Var.c(bArr, 0, i2);
        int iZ0 = z0(bArr, 0);
        String str = new String(bArr, 0, iZ0, "ISO-8859-1");
        int i3 = iZ0 + 1;
        return new PrivFrame(str, i2 <= i3 ? iya.f : Arrays.copyOfRange(bArr, i3, i2));
    }

    public static String q0(byte[] bArr, int i2, int i3, String str) {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, str);
    }

    public static TextInformationFrame r0(int i2, hl7 hl7Var, String str) {
        if (i2 < 1) {
            return null;
        }
        int iQ = hl7Var.q();
        String strW0 = w0(iQ);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        hl7Var.c(bArr, 0, i3);
        return new TextInformationFrame(str, null, new String(bArr, 0, y0(bArr, 0, iQ), strW0));
    }

    public static TextInformationFrame s0(int i2, hl7 hl7Var) {
        if (i2 < 1) {
            return null;
        }
        int iQ = hl7Var.q();
        String strW0 = w0(iQ);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        hl7Var.c(bArr, 0, i3);
        int iY0 = y0(bArr, 0, iQ);
        String str = new String(bArr, 0, iY0, strW0);
        int iV0 = v0(iQ) + iY0;
        return new TextInformationFrame("TXXX", str, q0(bArr, iV0, y0(bArr, iV0, iQ), strW0));
    }

    public static UrlLinkFrame t0(int i2, hl7 hl7Var, String str) {
        byte[] bArr = new byte[i2];
        hl7Var.c(bArr, 0, i2);
        return new UrlLinkFrame(str, null, new String(bArr, 0, z0(bArr, 0), "ISO-8859-1"));
    }

    public static UrlLinkFrame u0(int i2, hl7 hl7Var) {
        if (i2 < 1) {
            return null;
        }
        int iQ = hl7Var.q();
        String strW0 = w0(iQ);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        hl7Var.c(bArr, 0, i3);
        int iY0 = y0(bArr, 0, iQ);
        String str = new String(bArr, 0, iY0, strW0);
        int iV0 = v0(iQ) + iY0;
        return new UrlLinkFrame("WXXX", str, q0(bArr, iV0, z0(bArr, iV0), "ISO-8859-1"));
    }

    public static int v0(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    public static String w0(int i2) {
        if (i2 == 1) {
            return C.UTF16_NAME;
        }
        if (i2 != 2) {
            return i2 != 3 ? "ISO-8859-1" : C.UTF8_NAME;
        }
        return "UTF-16BE";
    }

    public static String x0(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static int y0(byte[] bArr, int i2, int i3) {
        int iZ0 = z0(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return iZ0;
        }
        while (iZ0 < bArr.length - 1) {
            if ((iZ0 - i2) % 2 == 0 && bArr[iZ0 + 1] == 0) {
                return iZ0;
            }
            iZ0 = z0(bArr, iZ0 + 1);
        }
        return bArr.length;
    }

    public static int z0(byte[] bArr, int i2) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return bArr.length;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[SYNTHETIC] */
    public final Metadata h0(int i2, byte[] bArr) {
        boolean z;
        l41 l41Var;
        int i3;
        int i4;
        int iA0;
        Id3Frame id3FrameM0;
        ArrayList arrayList = new ArrayList();
        hl7 hl7Var = new hl7(bArr, i2);
        boolean z2 = false;
        if (hl7Var.a() < 10) {
            hw6.u0();
        } else {
            int iS = hl7Var.s();
            if (iS == 4801587) {
                int iQ = hl7Var.q();
                hl7Var.B(1);
                int iQ2 = hl7Var.q();
                int iP = hl7Var.p();
                if (iQ != 2) {
                    if (iQ == 3) {
                        if ((iQ2 & 64) != 0) {
                            int iD = hl7Var.d();
                            hl7Var.B(iD);
                            iP -= iD + 4;
                        }
                    } else if (iQ == 4) {
                        if ((iQ2 & 64) != 0) {
                            int iP2 = hl7Var.p();
                            hl7Var.B(iP2 - 4);
                            iP -= iP2;
                        }
                        if ((iQ2 & 16) != 0) {
                            iP -= 10;
                        }
                    } else {
                        hw6.u0();
                    }
                    if (iQ < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    l41Var = new l41(iQ, z, iP);
                } else if ((iQ2 & 64) != 0) {
                    hw6.u0();
                } else {
                    if (iQ < 4 || (iQ2 & 128) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    l41Var = new l41(iQ, z, iP);
                }
                if (l41Var == null) {
                    return null;
                }
                i3 = l41Var.a;
                int i5 = hl7Var.b;
                i4 = i3 == 2 ? 6 : 10;
                iA0 = l41Var.c;
                if (l41Var.b) {
                    iA0 = A0(iA0, hl7Var);
                }
                hl7Var.z(i5 + iA0);
                if (!B0(hl7Var, i3, i4, false)) {
                    if (i3 == 4 || !B0(hl7Var, 4, i4, true)) {
                        hw6.u0();
                        return null;
                    }
                    z2 = true;
                }
                while (hl7Var.a() >= i4) {
                    id3FrameM0 = m0(i3, hl7Var, z2, i4, this.f3989h);
                    if (id3FrameM0 != null) {
                        arrayList.add(id3FrameM0);
                    }
                }
                return new Metadata(arrayList);
            }
            "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iS)));
            hw6.u0();
        }
        l41Var = null;
        if (l41Var == null) {
            return null;
        }
        i3 = l41Var.a;
        int i6 = hl7Var.b;
        if (i3 == 2) {
        }
        iA0 = l41Var.c;
        if (l41Var.b) {
            iA0 = A0(iA0, hl7Var);
        }
        hl7Var.z(i6 + iA0);
        if (!B0(hl7Var, i3, i4, false)) {
            if (i3 == 4) {
            }
            hw6.u0();
            return null;
        }
        while (hl7Var.a() >= i4) {
            id3FrameM0 = m0(i3, hl7Var, z2, i4, this.f3989h);
            if (id3FrameM0 != null) {
                arrayList.add(id3FrameM0);
            }
        }
        return new Metadata(arrayList);
    }

    @Override // defpackage.jna
    public final Metadata p(zj6 zj6Var, ByteBuffer byteBuffer) {
        return h0(byteBuffer.limit(), byteBuffer.array());
    }
}

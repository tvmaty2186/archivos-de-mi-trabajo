package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.applovin.shadow.okio.Utf8;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import com.facebook.ads.androidx.media3.extractor.metadata.emsg.EventMessage;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class P7 implements InterfaceC1452Yv {
    public static byte[] A0e;
    public static String[] A0f = {"sO39cWCOFCUi2", "3J13aAXeHBslCaHm4OiPxJcF4UiPBDWP", "7JGaZC3prhWZ5I2IpDwO5CcmXcw6ZOCb", "9P68A5ff2eKCf", "o9carFUVPOdFKZpiuc1", "inzJrXFaWAK4fUb0mTW", "qp89PgUGoSE", ""};
    public static final InterfaceC1456Yz A0g;
    public static final VC A0h;
    public static final byte[] A0i;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public SparseArray<C1537at> A0D;
    public C1153Mk A0E;
    public InterfaceC1453Yw A0F;
    public C1537at A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public ZP[] A0K;
    public ZP[] A0L;
    public final int A0M;
    public final DrmInitData A0N;
    public final C1153Mk A0O;
    public final C1153Mk A0P;
    public final C1153Mk A0Q;
    public final C1153Mk A0R;
    public final C1153Mk A0S;
    public final C1161Ms A0T;
    public final ZP A0U;
    public final C1469Zm A0V;
    public final C1554bA A0W;
    public final ArrayDeque<PF> A0X;
    public final ArrayDeque<C1536as> A0Y;
    public final List<VC> A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final byte[] A0d;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A00(C1537at c1537at, int i2, long j, int i3, C1153Mk c1153Mk, int i4) {
        int iA0C;
        int i5 = i4;
        long j2 = j;
        c1153Mk.A0f(8);
        int iA02 = AbstractC1524ag.A02(c1153Mk.A0C());
        C1554bA c1554bA = c1537at.A05;
        C1556bC c1556bC = c1537at.A07;
        C1531an c1531an = c1556bC.A06;
        c1556bC.A0C[i2] = c1153Mk.A0L();
        c1556bC.A0E[i2] = c1556bC.A04;
        if ((iA02 & 1) != 0) {
            long[] jArr = c1556bC.A0E;
            jArr[i2] = jArr[i2] + ((long) c1153Mk.A0C());
        }
        boolean z = (iA02 & 4) != 0;
        int iA0L = c1531an.A01;
        if (z) {
            iA0L = c1153Mk.A0L();
        }
        boolean z2 = (iA02 & 256) != 0;
        boolean z3 = (iA02 & 512) != 0;
        boolean z4 = (iA02 & 1024) != 0;
        boolean z5 = (iA02 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0;
        long j3 = 0;
        if (c1554bA.A08 != null && c1554bA.A08.length == 1 && c1554bA.A08[0] == 0) {
            j3 = c1554bA.A09[0];
        }
        int[] iArr = c1556bC.A0B;
        long[] jArr2 = c1556bC.A0D;
        boolean[] zArr = c1556bC.A0G;
        boolean z6 = c1554bA.A03 == 2 && (i3 & 1) != 0;
        int i6 = i5 + c1556bC.A0C[i2];
        long j4 = c1554bA.A06;
        if (i2 > 0) {
            j2 = c1556bC.A05;
        }
        while (i5 < i6) {
            int iA0L2 = z2 ? c1153Mk.A0L() : c1531an.A00;
            int iA0L3 = z3 ? c1153Mk.A0L() : c1531an.A03;
            if (i5 == 0 && z) {
                iA0C = iA0L;
            } else {
                iA0C = z4 ? c1153Mk.A0C() : c1531an.A01;
            }
            if (A0f[1].charAt(30) == 'd') {
                throw new RuntimeException();
            }
            String[] strArr = A0f;
            strArr[6] = "7ekXoexQQmy";
            strArr[5] = "InaD67iDP2cJ4lebIla";
            jArr2[i5] = N1.A0U((((long) (z5 ? c1153Mk.A0C() : 0)) + j2) - j3, 1000000L, j4);
            zArr[i5] = ((iA0C >> 16) & 1) == 0 && (!z6 || i5 == 0);
            iArr[i5] = iA0L3;
            j2 += (long) iA0L2;
            i5++;
        }
        c1556bC.A05 = j2;
        return i6;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Long, QJ> A04(C1153Mk c1153Mk, long j) throws L9 {
        long jA0R;
        long jA0R2;
        c1153Mk.A0f(8);
        int iA03 = AbstractC1524ag.A03(c1153Mk.A0C());
        c1153Mk.A0g(4);
        long jA0Q = c1153Mk.A0Q();
        if (iA03 == 0) {
            jA0R = c1153Mk.A0Q();
            jA0R2 = j + c1153Mk.A0Q();
        } else {
            jA0R = c1153Mk.A0R();
            jA0R2 = j + c1153Mk.A0R();
        }
        long jA0U = N1.A0U(jA0R, 1000000L, jA0Q);
        c1153Mk.A0g(2);
        int iA0M = c1153Mk.A0M();
        int[] iArr = new int[iA0M];
        long[] jArr = new long[iA0M];
        long[] jArr2 = new long[iA0M];
        long[] jArr3 = new long[iA0M];
        long jA0U2 = jA0U;
        for (int i2 = 0; i2 < iA0M; i2++) {
            int iA0C = c1153Mk.A0C();
            if ((Integer.MIN_VALUE & iA0C) != 0) {
                throw new L9(A0B(634, 28, 9));
            }
            long jA0Q2 = c1153Mk.A0Q();
            iArr[i2] = Integer.MAX_VALUE & iA0C;
            jArr[i2] = jA0R2;
            jArr3[i2] = jA0U2;
            jA0R += jA0Q2;
            jA0U2 = N1.A0U(jA0R, 1000000L, jA0Q);
            jArr2[i2] = jA0U2 - jArr3[i2];
            c1153Mk.A0g(4);
            jA0R2 += (long) iArr[i2];
        }
        return Pair.create(Long.valueOf(jA0U), new QJ(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1537at A09(C1153Mk c1153Mk, SparseArray<C1537at> sparseArray, boolean z) {
        c1153Mk.A0f(8);
        int iA02 = AbstractC1524ag.A02(c1153Mk.A0C());
        C1537at c1537atA08 = A08(sparseArray, c1153Mk.A0C(), z);
        if (c1537atA08 == null) {
            String[] strArr = A0f;
            if (strArr[6].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A0f[4] = "fC";
            return null;
        }
        int i2 = iA02 & 1;
        if (A0f[2].charAt(15) == 'A') {
            throw new RuntimeException();
        }
        A0f[2] = "nHd2GKC6avBKXDLVsIU0TahN3dA1C9n2";
        if (i2 != 0) {
            long jA0R = c1153Mk.A0R();
            c1537atA08.A07.A04 = jA0R;
            c1537atA08.A07.A03 = jA0R;
        }
        C1531an c1531an = c1537atA08.A04;
        c1537atA08.A07.A06 = new C1531an((iA02 & 2) != 0 ? c1153Mk.A0L() - 1 : c1531an.A02, (iA02 & 8) != 0 ? c1153Mk.A0L() : c1531an.A00, (iA02 & 16) != 0 ? c1153Mk.A0L() : c1531an.A03, (iA02 & 32) != 0 ? c1153Mk.A0L() : c1531an.A01);
        return c1537atA08;
    }

    public static String A0B(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0e, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A0e = new byte[]{-51, -63, -89, -38, -43, -45, -122, -39, -49, -32, -53, -122, -46, -53, -39, -39, -122, -38, -50, -57, -44, -122, -50, -53, -57, -54, -53, -40, -122, -46, -53, -44, -51, -38, -50, -122, -114, -37, -44, -39, -37, -42, -42, -43, -40, -38, -53, -54, -113, -108, -40, 1, 7, 5, 12, -77, -10, 2, 8, 1, 7, -77, -4, 1, -77, 6, -11, -6, 3, -77, -76, -48, -77, -60, -77, -69, 8, 1, 6, 8, 3, 3, 2, 5, 7, -8, -9, -68, -63, -49, -8, -2, -4, 3, -86, -19, -7, -1, -8, -2, -86, -13, -8, -86, -3, -15, -6, -18, -86, -85, -57, -86, -69, -86, -78, -1, -8, -3, -1, -6, -6, -7, -4, -2, -17, -18, -77, -72, 28, 72, 55, 61, 67, 59, 68, 74, 59, 58, 35, 70, 10, 27, 78, 74, 72, 55, 57, 74, 69, 72, -32, -2, 5, 6, 9, 0, 5, -2, -73, 5, -4, -2, -8, 11, 0, 13, -4, -73, 6, -3, -3, 10, -4, 11, -73, 11, 6, -73, 10, -8, 4, 7, 3, -4, -73, -5, -8, 11, -8, -59, -71, -34, -26, -47, -36, -39, -44, -112, -66, -79, -68, -112, -36, -43, -34, -41, -28, -40, -46, -21, -25, -20, -90, -25, -6, -11, -13, -90, -22, -21, -20, -17, -12, -21, -7, -90, -21, -2, -6, -21, -12, -22, -21, -22, -90, -25, -6, -11, -13, -90, -7, -17, 0, -21, -90, -82, -5, -12, -7, -5, -10, -10, -11, -8, -6, -21, -22, -81, -76, 36, 61, 57, 62, -8, 57, 76, 71, 69, -8, 79, 65, 76, 64, -8, 68, 61, 70, Utf8.REPLACEMENT_BYTE, 76, 64, -8, 22, -8, 10, 9, 12, 15, 12, 16, 11, 14, 12, 15, -8, 0, 77, 70, 75, 77, 72, 72, 71, 74, 76, 61, 60, 1, 6, 32, 57, 66, 59, 72, 60, -12, 65, 61, 71, 65, 53, 72, 55, 60, 14, -12, -6, 17, 17, 30, 16, 31, -53, 31, 26, -53, 16, 25, 14, 29, 36, 27, 31, 20, 26, 25, -53, 15, 12, 31, 12, -53, 34, 12, 30, -53, 25, 16, 18, 12, 31, 20, 33, 16, -39, -19, 4, 4, 17, 3, 18, -66, 18, 13, -66, 3, 12, 2, -66, 13, 4, -66, 11, 2, -1, 18, -66, 21, -1, 17, -66, 12, 3, 5, -1, 18, 7, 20, 3, -52, -73, -34, -51, -38, -38, -47, -52, -47, -42, -49, -120, -68, -38, -55, -53, -45, -83, -42, -53, -38, -31, -40, -36, -47, -41, -42, -86, -41, -32, -120, -40, -55, -38, -55, -43, -51, -36, -51, -38, -37, -120, -47, -37, -120, -35, -42, -37, -35, -40, -40, -41, -38, -36, -51, -52, -106, -32, -8, -10, -3, -3, -14, -15, -83, -3, 0, 0, -11, -83, -18, 1, -4, -6, -83, -75, -13, -18, -10, -7, -14, -15, -83, 1, -4, -83, -14, 5, 1, -1, -18, -16, 1, -83, 2, 2, -10, -15, -74, -13, 11, 9, 16, 16, 9, 14, 7, -64, 1, 20, 15, 13, -64, 23, 9, 20, 8, -64, 12, 5, 14, 7, 20, 8, -64, -34, -64, -46, -47, -44, -41, -44, -40, -45, -42, -44, -41, -64, -56, 21, 14, 19, 21, 16, 16, 15, 18, 20, 5, 4, -55, -50, -27, -3, -5, 2, 2, -5, 0, -7, -78, 7, 0, 5, 7, 2, 2, 1, 4, 6, -9, -10, -78, -9, -1, 5, -7, -78, 8, -9, 4, 5, -5, 1, 0, -52, -78, -37, -12, -21, -2, -10, -21, -23, -6, -21, -22, -90, -13, -11, -11, -4, -90, -24, -11, -2, -76, -5, 20, 11, 30, 22, 11, 9, 26, 11, 10, -58, 25, 7, 15, 21, -58, 11, 20, 26, 24, 31, -58, 9, 21, 27, 20, 26, -32, -58, -72, -47, -53, -60, -47, -57, -49, -56, -57, -125, -52, -47, -57, -52, -43, -56, -58, -41, -125, -43, -56, -55, -56, -43, -56, -47, -58, -56, -28, -17, 0, -9, -17, -16, -6, -13, -82, -6, -13, -4, -11, 2, -10, -82, -14, -13, 1, -15, 0, -9, -2, 2, -9, -3, -4, -82, -9, -4, -82, 1, -11, -2, -14, -82, -12, -3, 3, -4, -14, -82, -74, 3, -4, 1, 3, -2, -2, -3, 0, 2, -13, -14, -73, 53, 68, 68, 64, 61, 55, 53, 72, 61, 67, 66, 3, 76, 1, 57, 65, 71, 59, 6, 21, 21, 17, 14, 8, 6, 25, 14, 20, 19, -44, 29, -46, 18, 21, -39, -46, 27, 25, 25, -6, -19, -24, -23, -13, -77, -20, -23, -6, -25, -1, -14, -19, -18, -8, -72, -10, -7, -67};
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0164  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0I(C1153Mk c1153Mk, Uri uri) {
        String str;
        String str2;
        long jA0U;
        long jA0Q;
        if (this.A0L == null || this.A0L.length == 0) {
            return;
        }
        c1153Mk.A0f(8);
        int iA03 = AbstractC1524ag.A03(c1153Mk.A0C());
        long jA0U2 = C.TIME_UNSET;
        long jA05 = C.TIME_UNSET;
        switch (iA03) {
            case 0:
                str = (String) AbstractC1131Ln.A01(c1153Mk.A0U());
                str2 = (String) AbstractC1131Ln.A01(c1153Mk.A0U());
                long jA0Q2 = c1153Mk.A0Q();
                jA0U2 = N1.A0U(c1153Mk.A0Q(), 1000000L, jA0Q2);
                if (this.A0C != C.TIME_UNSET) {
                    jA05 = this.A0C + jA0U2;
                }
                jA0U = N1.A0U(c1153Mk.A0Q(), 1000L, jA0Q2);
                jA0Q = c1153Mk.A0Q();
                break;
            case 1:
                long jA0Q3 = c1153Mk.A0Q();
                jA05 = N1.A0U(c1153Mk.A0R(), 1000000L, jA0Q3);
                jA0U = N1.A0U(c1153Mk.A0Q(), 1000L, jA0Q3);
                jA0Q = c1153Mk.A0Q();
                str = (String) AbstractC1131Ln.A01(c1153Mk.A0U());
                str2 = (String) AbstractC1131Ln.A01(c1153Mk.A0U());
                break;
            default:
                MV.A07(A0B(128, 22, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), A0B(550, 35, 56) + iA03);
                return;
        }
        byte[] bArr = new byte[c1153Mk.A07()];
        c1153Mk.A0k(bArr, 0, c1153Mk.A07());
        int i2 = 0;
        C1153Mk c1153Mk2 = new C1153Mk(this.A0V.A01(new EventMessage(str, str2, jA0U, jA0Q, bArr)));
        int iA07 = c1153Mk2.A07();
        ZP[] zpArr = this.A0L;
        int length = zpArr.length;
        int i3 = 0;
        while (i3 < length) {
            ZP zp = zpArr[i3];
            c1153Mk2.A0f(i2);
            zp.ALz(uri);
            zp.AK9(c1153Mk2, iA07);
            i3++;
            i2 = 0;
        }
        if (jA05 == C.TIME_UNSET) {
            this.A0Y.addLast(new C1536as(jA0U2, iA07));
            this.A03 += iA07;
            return;
        }
        C1161Ms c1161Ms = this.A0T;
        if (A0f[1].charAt(30) == 'd') {
            throw new RuntimeException();
        }
        String[] strArr = A0f;
        strArr[6] = "uaMSplb4u0m";
        strArr[5] = "HaGtuqQyLFEkuZ0tf4T";
        if (c1161Ms != null) {
            jA05 = this.A0T.A05(jA05);
        }
        if (this.A0b) {
            long j = this.A0A;
            String[] strArr2 = A0f;
            if (strArr2[3].length() != strArr2[0].length()) {
                A0f[4] = "tNv1kdHelC6xYU53lDYUVckkyBjgFP";
                if (j != C.TIME_UNSET) {
                    jA05 = this.A0A;
                }
            } else {
                String[] strArr3 = A0f;
                strArr3[3] = "xakMNbTBAGyrm";
                strArr3[0] = "M4LbGO3NwDTbj";
                if (j != C.TIME_UNSET) {
                    jA05 = this.A0A;
                }
            }
        }
        for (ZP zp2 : this.A0L) {
            zp2.AKC(jA05, 1, iA07, 0, null);
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0J(C1153Mk c1153Mk, C1153Mk c1153Mk2, String str, C1556bC c1556bC) throws L9 {
        c1153Mk.A0f(8);
        int iA0C = c1153Mk.A0C();
        if (c1153Mk.A0C() != 1936025959) {
            return;
        }
        if (AbstractC1524ag.A03(iA0C) == 1) {
            c1153Mk.A0g(4);
        }
        if (c1153Mk.A0C() != 1) {
            throw new L9(A0B(50, 39, 57));
        }
        c1153Mk2.A0f(8);
        int iA0C2 = c1153Mk2.A0C();
        if (c1153Mk2.A0C() != 1936025959) {
            return;
        }
        int iA03 = AbstractC1524ag.A03(iA0C2);
        if (iA03 == 1) {
            if (c1153Mk2.A0Q() == 0) {
                throw new L9(A0B(EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_PRESENTING_VALUE, 55, 52));
            }
        } else if (iA03 >= 2) {
            c1153Mk2.A0g(4);
        }
        if (c1153Mk2.A0Q() != 1) {
            throw new L9(A0B(89, 39, 48));
        }
        c1153Mk2.A0g(1);
        int iA0I = c1153Mk2.A0I();
        int i2 = (iA0I & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        int i3 = iA0I & 15;
        boolean z = c1153Mk2.A0I() == 1;
        if (z) {
            int iA0I2 = c1153Mk2.A0I();
            byte[] bArr = new byte[16];
            c1153Mk2.A0k(bArr, 0, bArr.length);
            byte[] bArr2 = null;
            if (iA0I2 == 0) {
                int iA0I3 = c1153Mk2.A0I();
                bArr2 = new byte[iA0I3];
                c1153Mk2.A0k(bArr2, 0, iA0I3);
                if (A0f[1].charAt(30) == 'd') {
                    throw new RuntimeException();
                }
                A0f[4] = "YdJdxJABJdh7NTrpeOaKq84AE";
            }
            c1556bC.A08 = true;
            c1556bC.A07 = new C1555bB(z, str, iA0I2, bArr, i2, i3, bArr2);
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0R(PF pf) throws L9 {
        AbstractC1131Ln.A0A(this.A0W == null, A0B(585, 20, 44));
        DrmInitData drmInitDataA05 = A05(pf.A02);
        PF pf2 = (PF) AbstractC1131Ln.A01(pf.A02(1836475768));
        SparseArray<C1531an> sparseArray = new SparseArray<>();
        long jA01 = C.TIME_UNSET;
        int size = pf2.A02.size();
        for (int i2 = 0; i2 < size; i2++) {
            PE pe = pf2.A02.get(i2);
            if (((AbstractC1524ag) pe).A00 == 1953654136) {
                Pair<Integer, C1531an> pairA03 = A03(pe.A00);
                sparseArray.put(((Integer) pairA03.first).intValue(), (C1531an) pairA03.second);
            } else {
                int i3 = ((AbstractC1524ag) pe).A00;
                if (A0f[7].length() == 31) {
                    throw new RuntimeException();
                }
                String[] strArr = A0f;
                strArr[6] = "fQX4JDEh8CS";
                strArr[5] = "Ov1Rr2UIae6mGCP9QAH";
                if (i3 == 1835362404) {
                    jA01 = A01(pe.A00);
                }
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = pf.A01.size();
        for (int i4 = 0; i4 < size2; i4++) {
            PF pf3 = pf.A01.get(i4);
            if (((AbstractC1524ag) pf3).A00 == 1953653099) {
                C1554bA c1554bAA0A = A0A(AbstractC1530am.A0J(pf3, pf.A03(1836476516), jA01, drmInitDataA05, (this.A0M & 16) != 0, false));
                if (c1554bAA0A != null) {
                    sparseArray2.put(c1554bAA0A.A00, c1554bAA0A);
                }
            }
        }
        int size3 = sparseArray2.size();
        if (this.A0D.size() != 0) {
            AbstractC1131Ln.A08(this.A0D.size() == size3);
            for (int i5 = 0; i5 < size3; i5++) {
                C1554bA c1554bA = (C1554bA) sparseArray2.valueAt(i5);
                this.A0D.get(c1554bA.A00).A08(c1554bA, A06(sparseArray, c1554bA.A00));
            }
            return;
        }
        for (int i6 = 0; i6 < size3; i6++) {
            C1554bA c1554bA2 = (C1554bA) sparseArray2.valueAt(i6);
            C1537at c1537at = new C1537at(this.A0F.ALm(i6, c1554bA2.A03));
            c1537at.A08(c1554bA2, A06(sparseArray, c1554bA2.A00));
            this.A0D.put(c1554bA2.A00, c1537at);
            this.A08 = Math.max(this.A08, c1554bA2.A04);
        }
        A0D();
        this.A0F.A6x();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0T(PF pf, SparseArray<C1537at> sparseArray, int i2, byte[] bArr, boolean z) throws L9 {
        C1537at c1537atA09 = A09(pf.A03(1952868452).A00, sparseArray, z);
        if (c1537atA09 == null) {
            return;
        }
        C1556bC c1556bC = c1537atA09.A07;
        long jA02 = c1556bC.A05;
        c1537atA09.A05();
        if (pf.A03(1952867444) != null) {
            int i3 = i2 & 2;
            if (A0f[1].charAt(30) == 'd') {
                throw new RuntimeException();
            }
            A0f[1] = "uRSWbeSjKMEIQgyI5DdsOQiwalwAUF0L";
            if (i3 == 0) {
                PE peA03 = pf.A03(1952867444);
                if (A0f[1].charAt(30) == 'd') {
                    throw new RuntimeException();
                }
                A0f[7] = "f0B6k98tpHqAKr9nqIJq26FbSaXaG";
                jA02 = A02(peA03.A00);
            }
        }
        A0U(pf, c1537atA09, jA02, i2);
        C1555bB c1555bBA00 = c1537atA09.A05.A00(c1556bC.A06.A02);
        PE peA04 = pf.A03(1935763834);
        if (peA04 != null) {
            A0W(c1555bBA00, peA04.A00, c1556bC);
        }
        PE peA05 = pf.A03(1935763823);
        if (peA05 != null) {
            A0K(peA05.A00, c1556bC);
        }
        PE peA06 = pf.A03(1936027235);
        if (peA06 != null) {
            A0L(peA06.A00, c1556bC);
        }
        PE peA07 = pf.A03(1935828848);
        PE peA08 = pf.A03(1936158820);
        if (peA07 != null && peA08 != null) {
            A0J(peA07.A00, peA08.A00, c1555bBA00 != null ? c1555bBA00.A02 : null, c1556bC);
        }
        int size = pf.A02.size();
        for (int i4 = 0; i4 < size; i4++) {
            PE pe = pf.A02.get(i4);
            if (((AbstractC1524ag) pe).A00 == 1970628964) {
                A0M(pe.A00, c1556bC, bArr);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0W(C1555bB c1555bB, C1153Mk c1153Mk, C1556bC c1556bC) throws L9 {
        int i2 = c1555bB.A00;
        c1153Mk.A0f(8);
        if ((AbstractC1524ag.A02(c1153Mk.A0C()) & 1) == 1) {
            c1153Mk.A0g(8);
        }
        int iA0I = c1153Mk.A0I();
        int iA0L = c1153Mk.A0L();
        if (iA0L != c1556bC.A00) {
            throw new L9(A0B(308, 17, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE) + iA0L + A0B(0, 2, 71) + c1556bC.A00);
        }
        int i3 = 0;
        if (iA0I == 0) {
            boolean[] zArr = c1556bC.A0F;
            for (int i4 = 0; i4 < iA0L; i4++) {
                int iA0I2 = c1153Mk.A0I();
                i3 += iA0I2;
                zArr[i4] = iA0I2 > i2;
            }
        } else {
            i3 = 0 + (iA0I * iA0L);
            Arrays.fill(c1556bC.A0F, 0, iA0L, iA0I > i2);
        }
        c1556bC.A02(i3);
    }

    static {
        A0E();
        A0g = new InterfaceC1456Yz() { // from class: com.facebook.ads.redexgen.X.PB
            @Override // com.facebook.ads.redexgen.X.InterfaceC1456Yz
            public final InterfaceC1452Yv[] A5w() {
                return P7.A0b();
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1456Yz
            public final /* synthetic */ InterfaceC1452Yv[] A5x(Uri uri, Map map) {
                return AbstractC1455Yy.A01(this, uri, map);
            }
        };
        A0i = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        A0h = new C1098Ke().A11(A0B(717, 18, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)).A14();
    }

    public P7() {
        this(0);
    }

    public P7(int i2) {
        this(i2, null);
    }

    public P7(int i2, C1161Ms c1161Ms) {
        this(i2, c1161Ms, null, null);
    }

    public P7(int i2, C1161Ms c1161Ms, C1554bA c1554bA, DrmInitData drmInitData) {
        this(i2, c1161Ms, c1554bA, drmInitData, Collections.emptyList());
    }

    public P7(int i2, C1161Ms c1161Ms, C1554bA c1554bA, DrmInitData drmInitData, List<VC> list) {
        this(i2, c1161Ms, c1554bA, drmInitData, list, null, false, false, false);
    }

    public P7(int i2, C1161Ms c1161Ms, C1554bA c1554bA, DrmInitData drmInitData, List<VC> list, ZP zp, boolean z, boolean z2, boolean z3) {
        this.A0A = C.TIME_UNSET;
        this.A0M = (c1554bA != null ? 8 : 0) | i2;
        this.A0T = c1161Ms;
        this.A0W = c1554bA;
        this.A0N = drmInitData;
        this.A0Z = Collections.unmodifiableList(list);
        this.A0U = zp;
        this.A0c = z;
        this.A0b = z2;
        this.A0a = z3;
        this.A0V = new C1469Zm();
        this.A0O = new C1153Mk(16);
        this.A0R = new C1153Mk(ZE.A03);
        this.A0Q = new C1153Mk(5);
        this.A0P = new C1153Mk();
        this.A0d = new byte[16];
        this.A0S = new C1153Mk(this.A0d);
        this.A0X = new ArrayDeque<>();
        this.A0Y = new ArrayDeque<>();
        this.A0D = new SparseArray<>();
        this.A08 = C.TIME_UNSET;
        this.A0B = C.TIME_UNSET;
        this.A0C = C.TIME_UNSET;
        A0C();
    }

    public static long A01(C1153Mk c1153Mk) {
        c1153Mk.A0f(8);
        int fullAtom = c1153Mk.A0C();
        return AbstractC1524ag.A03(fullAtom) == 0 ? c1153Mk.A0Q() : c1153Mk.A0R();
    }

    public static long A02(C1153Mk c1153Mk) {
        c1153Mk.A0f(8);
        int fullAtom = c1153Mk.A0C();
        int version = AbstractC1524ag.A03(fullAtom);
        return version == 1 ? c1153Mk.A0R() : c1153Mk.A0Q();
    }

    public static Pair<Integer, C1531an> A03(C1153Mk c1153Mk) {
        c1153Mk.A0f(12);
        int defaultSampleDescriptionIndex = c1153Mk.A0C();
        int trackId = c1153Mk.A0L();
        int defaultSampleFlags = c1153Mk.A0L();
        int defaultSampleSize = c1153Mk.A0L();
        int defaultSampleDuration = c1153Mk.A0C();
        return Pair.create(Integer.valueOf(defaultSampleDescriptionIndex), new C1531an(trackId - 1, defaultSampleFlags, defaultSampleSize, defaultSampleDuration));
    }

    public static DrmInitData A05(List<PE> list) {
        ArrayList arrayList = null;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            PE pe = list.get(i2);
            int leafChildrenSize = ((AbstractC1524ag) pe).A00;
            if (leafChildrenSize == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = pe.A00.A00;
                UUID uuidA02 = AbstractC1547b3.A02(bArr);
                if (uuidA02 == null) {
                    String strA0B = A0B(128, 22, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                    int leafChildrenSize2 = A0f[7].length();
                    if (leafChildrenSize2 == 31) {
                        throw new RuntimeException();
                    }
                    A0f[1] = "lUOMyA0IdltJAYAt2Kxw3ZV9qw5fH3Ns";
                    MV.A07(strA0B, A0B(455, 42, 51));
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidA02, A0B(766, 9, 47), bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private C1531an A06(SparseArray<C1531an> sparseArray, int i2) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (C1531an) AbstractC1131Ln.A01(sparseArray.get(i2));
    }

    public static C1537at A07(SparseArray<C1537at> sparseArray) {
        C1537at c1537at = null;
        long j = Long.MAX_VALUE;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1537at c1537atValueAt = sparseArray.valueAt(i2);
            int i3 = c1537atValueAt.A02;
            int i4 = c1537atValueAt.A07.A01;
            if (A0f[2].charAt(15) == 'A') {
                throw new RuntimeException();
            }
            A0f[4] = "qad58z6";
            if (i3 != i4) {
                long nextTrackRunOffset = c1537atValueAt.A07.A0E[c1537atValueAt.A02];
                if (nextTrackRunOffset < j) {
                    c1537at = c1537atValueAt;
                    j = nextTrackRunOffset;
                }
            }
        }
        return c1537at;
    }

    public static C1537at A08(SparseArray<C1537at> sparseArray, int i2, boolean z) {
        if (sparseArray.size() == 1 && !z) {
            C1537at c1537atValueAt = sparseArray.valueAt(0);
            if (A0f[4].length() == 12) {
                throw new RuntimeException();
            }
            A0f[7] = "YVo7s93wer1GpxY";
            return c1537atValueAt;
        }
        return sparseArray.get(i2);
    }

    private final C1554bA A0A(C1554bA c1554bA) {
        return c1554bA;
    }

    private void A0C() {
        this.A02 = 0;
        this.A00 = 0;
    }

    private void A0D() {
        if (this.A0L == null) {
            this.A0L = new ZP[2];
            int i2 = 0;
            if (this.A0U != null) {
                this.A0L[0] = this.A0U;
                i2 = 0 + 1;
            }
            int emsgTrackOutputCount = this.A0M;
            if ((emsgTrackOutputCount & 4) != 0) {
                this.A0L[i2] = this.A0F.ALm(this.A0D.size(), 5);
                i2++;
            }
            this.A0L = (ZP[]) Arrays.copyOf(this.A0L, i2);
            for (ZP zp : this.A0L) {
                zp.A7E(A0h);
            }
        }
        if (this.A0K == null) {
            this.A0K = new ZP[this.A0Z.size()];
            for (int i3 = 0; i3 < i; i3++) {
                InterfaceC1453Yw interfaceC1453Yw = this.A0F;
                int i4 = this.A0D.size();
                ZP output = interfaceC1453Yw.ALm(i4 + 1 + i3, 3);
                output.A7E(this.A0Z.get(i3));
                this.A0K[i3] = output;
            }
        }
    }

    private void A0F(long j) {
        while (!this.A0Y.isEmpty()) {
            C1536as c1536asRemoveFirst = this.A0Y.removeFirst();
            this.A03 -= c1536asRemoveFirst.A00;
            long jA05 = j + c1536asRemoveFirst.A01;
            if (this.A0T != null) {
                jA05 = this.A0T.A05(jA05);
            }
            for (ZP zp : this.A0L) {
                zp.AKC(jA05, 1, c1536asRemoveFirst.A00, this.A03, null);
            }
        }
    }

    private void A0G(long j) throws L9 {
        while (!this.A0X.isEmpty() && this.A0X.peek().A00 == j) {
            A0P(this.A0X.pop());
        }
        A0C();
    }

    public static void A0H(C1153Mk c1153Mk, int i2, C1556bC c1556bC) throws L9 {
        c1153Mk.A0f(i2 + 8);
        int fullAtom = c1153Mk.A0C();
        int flags = AbstractC1524ag.A02(fullAtom);
        int fullAtom2 = flags & 1;
        if (fullAtom2 == 0) {
            int fullAtom3 = flags & 2;
            boolean z = fullAtom3 != 0;
            int sampleCount = c1153Mk.A0L();
            int fullAtom4 = c1556bC.A00;
            if (sampleCount == fullAtom4) {
                Arrays.fill(c1556bC.A0F, 0, sampleCount, z);
                int fullAtom5 = c1153Mk.A07();
                c1556bC.A02(fullAtom5);
                c1556bC.A04(c1153Mk);
                return;
            }
            StringBuilder sbAppend = new StringBuilder().append(A0B(308, 17, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)).append(sampleCount).append(A0B(0, 2, 71));
            int fullAtom6 = c1556bC.A00;
            throw new L9(sbAppend.append(fullAtom6).toString());
        }
        throw new L9(A0B(399, 56, 14));
    }

    public static void A0K(C1153Mk c1153Mk, C1556bC c1556bC) throws L9 {
        c1153Mk.A0f(8);
        int flags = c1153Mk.A0C();
        int fullAtom = AbstractC1524ag.A02(flags) & 1;
        if (fullAtom == 1) {
            c1153Mk.A0g(8);
        }
        int iA0L = c1153Mk.A0L();
        if (iA0L == 1) {
            int entryCount = AbstractC1524ag.A03(flags);
            c1556bC.A03 += entryCount == 0 ? c1153Mk.A0Q() : c1153Mk.A0R();
            return;
        }
        throw new L9(A0B(EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE, 29, 76) + iA0L);
    }

    public static void A0L(C1153Mk c1153Mk, C1556bC c1556bC) throws L9 {
        A0H(c1153Mk, 0, c1556bC);
    }

    public static void A0M(C1153Mk c1153Mk, C1556bC c1556bC, byte[] bArr) throws L9 {
        c1153Mk.A0f(8);
        c1153Mk.A0k(bArr, 0, 16);
        if (!Arrays.equals(bArr, A0i)) {
            return;
        }
        A0H(c1153Mk, 16, c1556bC);
    }

    private void A0N(Q9 q9) throws IOException {
        int i2 = ((int) this.A07) - this.A00;
        if (this.A0E != null) {
            q9.readFully(this.A0E.A00, 8, i2);
            A0V(new PE(this.A01, this.A0E), q9);
        } else {
            q9.ALL(i2);
        }
        A0G(q9.A9Q());
    }

    private void A0O(Q9 q9) throws IOException {
        C1537at c1537atValueAt = null;
        long j = Long.MAX_VALUE;
        int size = this.A0D.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1537at nextTrackBundle = this.A0D.valueAt(i2);
            C1556bC c1556bC = nextTrackBundle.A07;
            if (c1556bC.A0A) {
                long nextDataOffset = c1556bC.A03;
                if (nextDataOffset < j) {
                    j = c1556bC.A03;
                    c1537atValueAt = this.A0D.valueAt(i2);
                }
            }
        }
        if (c1537atValueAt == null) {
            this.A02 = 3;
            return;
        }
        int trackBundlesSize = (int) (j - q9.A9Q());
        if (A0f[7].length() == 31) {
            throw new RuntimeException();
        }
        String[] strArr = A0f;
        strArr[6] = "WaEfqTf7lJ3";
        strArr[5] = "i667FprRZ32RzmMbwXp";
        if (trackBundlesSize >= 0) {
            q9.ALL(trackBundlesSize);
            c1537atValueAt.A07.A05(q9);
            return;
        }
        throw new L9(A0B(325, 39, 81));
    }

    private void A0P(PF pf) throws L9 {
        if (((AbstractC1524ag) pf).A00 == 1836019574) {
            A0R(pf);
        } else if (((AbstractC1524ag) pf).A00 == 1836019558) {
            A0Q(pf);
        } else {
            if (this.A0X.isEmpty()) {
                return;
            }
            this.A0X.peek().A04(pf);
        }
    }

    private void A0Q(PF pf) throws L9 {
        A0S(pf, this.A0D, this.A0M, this.A0d, this.A0c);
        DrmInitData drmInitDataA05 = this.A0N != null ? null : A05(pf.A02);
        if (drmInitDataA05 != null) {
            int i2 = this.A0D.size();
            for (int trackCount = 0; trackCount < i2; trackCount++) {
                this.A0D.valueAt(trackCount).A07(drmInitDataA05);
            }
        }
        if (this.A0B != C.TIME_UNSET) {
            int size = this.A0D.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.A0D.valueAt(i3).A06(this.A0B);
            }
            this.A0B = C.TIME_UNSET;
        }
    }

    public static void A0S(PF pf, SparseArray<C1537at> sparseArray, int i2, byte[] bArr, boolean z) throws L9 {
        int size = pf.A01.size();
        for (int i3 = 0; i3 < size; i3++) {
            PF child = pf.A01.get(i3);
            int i4 = ((AbstractC1524ag) child).A00;
            if (i4 == 1953653094) {
                boolean z2 = true;
                if (size <= 1 || !z) {
                    z2 = false;
                }
                A0T(child, sparseArray, i2, bArr, z2);
            }
        }
    }

    public static void A0U(PF pf, C1537at c1537at, long j, int i2) {
        int i3 = 0;
        int i4 = 0;
        List<PE> list = pf.A02;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            PE pe = list.get(i5);
            if (((AbstractC1524ag) pe).A00 == 1953658222) {
                C1153Mk trunData = pe.A00;
                trunData.A0f(12);
                int iA0L = trunData.A0L();
                if (iA0L > 0) {
                    i4 += iA0L;
                    i3++;
                }
            }
        }
        c1537at.A02 = 0;
        c1537at.A00 = 0;
        c1537at.A01 = 0;
        c1537at.A07.A03(i3, i4);
        int i6 = 0;
        int trunStartPosition = 0;
        for (int i7 = 0; i7 < size; i7++) {
            PE pe2 = list.get(i7);
            if (((AbstractC1524ag) pe2).A00 == 1953658222) {
                trunStartPosition = A00(c1537at, i6, j, i2, pe2.A00, trunStartPosition);
                i6++;
            }
        }
    }

    private void A0V(PE pe, Q9 q9) throws L9 {
        if (!this.A0X.isEmpty()) {
            this.A0X.peek().A05(pe);
            return;
        }
        if (((AbstractC1524ag) pe).A00 == 1936286840) {
            Pair<Long, QJ> pairA04 = A04(pe.A00, q9.A9Q());
            this.A0C = ((Long) pairA04.first).longValue();
            this.A0F.AKP((ZK) pairA04.second);
            this.A0H = true;
            return;
        }
        if (((AbstractC1524ag) pe).A00 != 1701671783) {
            return;
        }
        Uri uriAA2 = q9.AA2();
        if (A0f[1].charAt(30) == 'd') {
            throw new RuntimeException();
        }
        A0f[2] = "EoUeegSjtsb9A8KxNI9aHg5JKd4u1HQf";
        if (uriAA2 == null) {
            return;
        }
        A0I(pe.A00, uriAA2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c A[RETURN, SYNTHETIC] */
    public static boolean A0X(int i2) {
        if (i2 != 1836019574 && i2 != 1953653099 && i2 != 1835297121 && i2 != 1835626086 && i2 != 1937007212) {
            String[] strArr = A0f;
            if (strArr[3].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            A0f[4] = "qWu6Abm6zk5quImHXptRALDqTyy37";
            if (i2 != 1836019558 && i2 != 1953653094) {
                String[] strArr2 = A0f;
                if (strArr2[3].length() != strArr2[0].length()) {
                    String[] strArr3 = A0f;
                    strArr3[6] = "OYxmD55PyL2";
                    strArr3[5] = "3gtT7uOFI9qfp6Jo1gk";
                    if (i2 != 1836475768) {
                        if (i2 == 1701082227) {
                            return false;
                        }
                    }
                } else {
                    A0f[7] = "87MBvorHkhCKG";
                    if (i2 != 1836475768) {
                        if (i2 == 1701082227) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static boolean A0Y(int i2) {
        if (i2 != 1751411826) {
            String[] strArr = A0f;
            if (strArr[6].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A0f[7] = "K2";
            if (i2 != 1835296868 && i2 != 1836476516 && i2 != 1936286840 && i2 != 1937011556 && i2 != 1952867444 && i2 != 1952868452 && i2 != 1953196132 && i2 != 1953654136 && i2 != 1953658222 && i2 != 1886614376 && i2 != 1935763834 && i2 != 1935763823 && i2 != 1936027235 && i2 != 1970628964 && i2 != 1935828848) {
                if (A0f[4].length() == 12) {
                    throw new RuntimeException();
                }
                A0f[2] = "DRbPOE4BxMlpEg4M5HTO53suvI6PJn0X";
                if (i2 != 1936158820 && i2 != 1701606260 && i2 != 1835362404) {
                    if (A0f[1].charAt(30) == 'd') {
                        throw new RuntimeException();
                    }
                    A0f[4] = "xNtFSaBpX";
                    if (i2 != 1701671783) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0164, code lost:
    
        if (r2 <= 2147483647L) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0166, code lost:
    
        r10.A0E = null;
        r10.A02 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0174, code lost:
    
        if (r2 <= 2147483647L) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a6, code lost:
    
        throw new com.facebook.ads.redexgen.X.L9(A0B(497, 53, 70));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean A0Z(com.facebook.ads.redexgen.X.Q9 r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.P7.A0Z(com.facebook.ads.redexgen.X.Q9):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean A0a(Q9 q9) throws IOException {
        int iAK7;
        int i2 = 4;
        int i3 = 1;
        int i4 = 0;
        if (this.A02 == 3) {
            C1537at c1537at = this.A0G;
            String[] strArr = A0f;
            if (strArr[3].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            A0f[7] = "59HqU3sUJrIiXa";
            if (c1537at == null) {
                C1537at c1537atA07 = A07(this.A0D);
                if (c1537atA07 == null) {
                    int iA9Q = (int) (this.A09 - q9.A9Q());
                    if (iA9Q >= 0) {
                        q9.ALL(iA9Q);
                        A0C();
                        return false;
                    }
                    throw new L9(A0B(364, 35, 68));
                }
                int iA9Q2 = (int) (c1537atA07.A07.A0E[c1537atA07.A02] - q9.A9Q());
                if (iA9Q2 < 0) {
                    MV.A07(A0B(128, 22, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), A0B(150, 40, 61));
                    iA9Q2 = 0;
                }
                q9.ALL(iA9Q2);
                this.A0G = c1537atA07;
            }
            this.A06 = this.A0G.A07.A0B[this.A0G.A01];
            if (this.A0G.A01 < this.A0G.A03) {
                q9.ALL(this.A06);
                this.A0G.A02();
                if (!this.A0G.A09()) {
                    this.A0G = null;
                }
                this.A02 = 3;
                return true;
            }
            if (this.A0G.A05.A02 == 1) {
                this.A06 -= 8;
                q9.ALL(8);
            }
            this.A04 = this.A0G.A04();
            this.A06 += this.A04;
            this.A02 = 4;
            this.A05 = 0;
        }
        C1556bC c1556bC = this.A0G.A07;
        C1554bA c1554bA = this.A0G.A05;
        ZP zp = this.A0G.A06;
        int i5 = this.A0G.A01;
        long jA00 = c1556bC.A00(i5);
        if (this.A0T != null) {
            jA00 = this.A0T.A05(jA00);
        }
        if (c1554bA.A01 != 0) {
            byte[] bArr = this.A0Q.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i6 = c1554bA.A01 + 1;
            int i7 = 4 - c1554bA.A01;
            while (this.A04 < this.A06) {
                if (this.A05 == 0) {
                    q9.readFully(bArr, i7, i6);
                    this.A0Q.A0f(i4);
                    int iA0C = this.A0Q.A0C();
                    if (iA0C >= i3) {
                        this.A05 = iA0C - 1;
                        this.A0R.A0f(i4);
                        zp.AK9(this.A0R, i2);
                        zp.AK9(this.A0Q, i3);
                        this.A0J = this.A0K.length > 0 && ZE.A0I(c1554bA.A07.A0W, bArr[i2]);
                        this.A04 += 5;
                        this.A06 += i7;
                        i3 = 1;
                    } else {
                        throw new L9(A0B(190, 18, 22));
                    }
                } else {
                    if (this.A0J) {
                        this.A0P.A0d(this.A05);
                        q9.readFully(this.A0P.A00, i4, this.A05);
                        zp.AK9(this.A0P, this.A05);
                        iAK7 = this.A05;
                        int iA02 = ZE.A02(this.A0P.A00, this.A0P.A0A());
                        this.A0P.A0f(A0B(756, 10, 42).equals(c1554bA.A07.A0W) ? 1 : 0);
                        this.A0P.A0e(iA02);
                        AbstractC1584be.A03(jA00, this.A0P, this.A0K);
                    } else {
                        iAK7 = zp.AK7(q9, this.A05, false);
                    }
                    this.A04 += iAK7;
                    this.A05 -= iAK7;
                    i2 = 4;
                    i3 = 1;
                    i4 = 0;
                }
            }
        } else {
            if (this.A0I) {
                AbstractC1438Yg.A07(this.A06, this.A0S);
                int iA0A = this.A0S.A0A();
                zp.AK9(this.A0S, iA0A);
                this.A06 += iA0A;
                this.A04 += iA0A;
                this.A0I = false;
            }
            while (this.A04 < this.A06) {
                this.A04 += zp.AK7(q9, this.A06 - this.A04, false);
            }
        }
        boolean z = c1556bC.A0G[i5];
        ZN zn = null;
        C1555bB c1555bBA00 = this.A0G.A00();
        ?? r11 = z;
        if (c1555bBA00 != null) {
            int i8 = (z ? 1 : 0) | 1073741824;
            zn = c1555bBA00.A01;
            r11 = i8;
        }
        int i9 = r11;
        if (this.A0G != null && this.A0G.A05 != null && this.A0G.A05.A07 != null && this.A0G.A05.A07.A0W == A0B(735, 21, 75)) {
            i9 = r11;
            i9 = r11;
            i9 = r11;
            i9 = (r11 == true ? 1 : 0) | true;
        }
        i9 = r11;
        i9 = r11;
        i9 = r11;
        i9 = r11;
        i9 = r11;
        i9 = r11;
        long j = jA00;
        zp.AKC(jA00, i9, this.A06, 0, zn);
        this.A0A = j;
        A0F(j);
        if (!this.A0G.A09()) {
            this.A0G = null;
        }
        this.A02 = 3;
        return true;
    }

    public static /* synthetic */ InterfaceC1452Yv[] A0b() {
        return new InterfaceC1452Yv[]{new P7()};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final void AAq(InterfaceC1453Yw interfaceC1453Yw) {
        this.A0F = interfaceC1453Yw;
        if (this.A0W != null) {
            C1537at c1537at = new C1537at(interfaceC1453Yw.ALm(0, this.A0W.A03));
            c1537at.A08(this.A0W, new C1531an(0, 0, 0, 0));
            this.A0D.put(0, c1537at);
            A0D();
            this.A0F.A6x();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final int AIY(Q9 q9, ZH zh) throws IOException {
        while (true) {
            switch (this.A02) {
                case 0:
                    if (!A0Z(q9)) {
                        return -1;
                    }
                    break;
                    break;
                case 1:
                    A0N(q9);
                    break;
                case 2:
                    A0O(q9);
                    break;
                default:
                    if (A0a(q9)) {
                        return 0;
                    }
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final void AIp() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final void AKO(long j, long j2) {
        int size = this.A0D.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.A0D.valueAt(i2).A05();
        }
        this.A0Y.clear();
        this.A03 = 0;
        this.A0B = j2;
        this.A0X.clear();
        this.A0I = false;
        A0C();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final boolean ALN(Q9 q9) throws IOException {
        return AbstractC1552b8.A01(q9);
    }
}

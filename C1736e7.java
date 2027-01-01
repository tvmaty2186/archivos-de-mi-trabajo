package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.e7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1736e7 {
    public static byte[] A0V;
    public static String[] A0W = {"CNW8uQwJK", "6Hk6Q2vWLsdusv9B44NMGeheYytPD5NJ", "6E8NDelRXI5gw1kg3KUx4q3ivzTvhhTL", "ZjydJJ6bPML2iabWeztXE7Wx", "GFiGlJkqxkVd1xCWEJa2gUKMyWl5cPPd", "vTfColNhMTcD9KiBdKSfst9tt8SccEWm", "wjZWolD5xHVGDgAyEauoDZuBzrtHhQqJ", "EptiUqty2vHcl9g"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final long A0A;
    public final long A0B;
    public final long A0C;
    public final long A0D;
    public final long A0E;
    public final long A0F;
    public final C1734e5 A0G;
    public final C1735e6 A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final Map<String, String> A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0V, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            byte b = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 14);
            if (A0W[4].charAt(1) != 'F') {
                throw new RuntimeException();
            }
            A0W[4] = "AFp2eXAuxRsvaGoV4w54vO9wfi1ysfK0";
            bArrCopyOfRange[i5] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0V = new byte[]{115, 127};
    }

    static {
        A01();
    }

    public C1736e7() {
        this(A00(0, 0, 40), -1L, false, -1, -1, -1, -1, false, false, -1, -1L, new C1735e6(), false, -1, -1, -1L, -1L, -1, null, -1, null, null, C1734e5.A02, -1, false, A00(0, 0, 40), A00(0, 0, 40), A00(0, 0, 40), null, -1L, -1L);
    }

    public C1736e7(C1736e7 c1736e7) {
        this(c1736e7, c1736e7.A0M);
    }

    public C1736e7(C1736e7 c1736e7, String str) {
        this(c1736e7.A0L, c1736e7.A0A, c1736e7.A0S, c1736e7.A08, c1736e7.A07, c1736e7.A00, c1736e7.A09, c1736e7.A0U, c1736e7.A0R, c1736e7.A05, c1736e7.A0C, c1736e7.A0H, c1736e7.A0T, c1736e7.A06, c1736e7.A02, c1736e7.A0E, c1736e7.A0B, c1736e7.A01, c1736e7.A0P, c1736e7.A04, c1736e7.A0J, c1736e7.A0I, c1736e7.A0G, c1736e7.A03, c1736e7.A0Q, c1736e7.A0N, c1736e7.A0K, c1736e7.A0O, str, -1L, -1L);
    }

    public C1736e7(String str, long j, boolean z, int i2, int i3, int i4, int i5, boolean z2, boolean z3, int i6, long j2, C1735e6 c1735e6, boolean z4, int i7, int i8, long j3, long j4, int i9, Map<String, String> map, int i10, String str2, String str3, C1734e5 c1734e5, int i11, boolean z5, String str4, String str5, String str6, String str7, long j5, long j6) {
        this.A0P = new HashMap();
        this.A0L = str;
        this.A0A = j;
        this.A0S = z;
        this.A08 = i2;
        this.A07 = i3;
        this.A00 = i4;
        this.A09 = i5;
        this.A0U = z2;
        this.A0R = z3;
        this.A05 = i6;
        this.A0C = j2;
        this.A0H = c1735e6;
        this.A0T = z4;
        this.A06 = i7;
        this.A02 = i8;
        this.A0E = j3;
        this.A0B = j4;
        this.A01 = i9;
        this.A04 = i10;
        this.A0I = str3;
        this.A0J = str2;
        if (map != null) {
            this.A0P.putAll(map);
        }
        this.A0G = c1734e5;
        this.A03 = i11;
        this.A0Q = z5;
        this.A0N = str4;
        this.A0K = str5;
        this.A0O = str6;
        this.A0M = str7;
        this.A0F = j5;
        this.A0D = j6;
    }

    public final String toString() {
        StringBuilder sbAppend = new StringBuilder().append(this.A0L);
        String strA00 = A00(0, 2, 81);
        return sbAppend.append(strA00).append(this.A0A).append(strA00).append(this.A0S).append(strA00).append(this.A08).append(strA00).append(this.A07).append(strA00).append(this.A00).append(strA00).append(this.A09).append(strA00).append(this.A0U).append(strA00).append(this.A0R).append(strA00).append(this.A05).append(strA00).append(this.A0E).append(strA00).append(this.A0B).append(strA00).append(this.A01).append(strA00).append(this.A04).append(strA00).append(this.A06).append(strA00).append(this.A02).append(strA00).append(this.A03).append(strA00).append(this.A0Q).append(strA00).append(this.A0N).toString();
    }
}

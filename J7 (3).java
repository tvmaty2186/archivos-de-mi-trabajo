package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.ads.internal.androidx.support.v7.widget.LinearLayoutManager$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class J7 extends AbstractC2029iw implements InterfaceC2041j8 {
    public static byte[] A0F;
    public static String[] A0G = {"VKH6HNPW", "5SG7ZkmA1SrYT5HpW6e3lHPIEdQjCnoY", "GUFAcNFlkHbDslOxTlAKu2zM5da70L8W", "8EarDdUd0wjX", "ogiAdIZLqFL2ODTGKcli7xbzAuQZVFku", "k0c9canuweazyFazM74f3pFcokchiBr", "yJQv9VjGutzUoxdr6", "vBYUiSK7FkagYmvZS"};
    public int A00;
    public int A01;
    public int A02;
    public LinearLayoutManager$SavedState A03;
    public AbstractC2013ig A04;
    public boolean A05;
    public int A06;
    public C2010ib A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final C2008iZ A0D;
    public final C2009ia A0E;

    public static String A0f(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0h() {
        A0F = new byte[]{30, 25, 1, 22, 27, 30, 19, 87, 24, 5, 30, 18, 25, 3, 22, 3, 30, 24, 25, 77};
    }

    static {
        A0h();
    }

    public J7(Context context) {
        this(context, 1, false);
    }

    public J7(Context context, int i2, boolean z) {
        this.A0A = false;
        this.A05 = false;
        this.A0C = false;
        this.A0B = true;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A03 = null;
        this.A0D = new C2008iZ(this);
        this.A0E = new C2009ia();
        this.A06 = 2;
        A3F(i2);
        A0t(z);
        A2q(true);
    }

    private final int A0I(int i2, C2037j4 c2037j4, C2044jB c2044jB) {
        if (A1T() == 0 || i2 == 0) {
            return 0;
        }
        this.A07.A0B = true;
        A3E();
        int absDy = i2 > 0 ? 1 : -1;
        int consumed = Math.abs(i2);
        A0k(absDy, consumed, true, c2044jB);
        int i3 = this.A07.A07;
        int layoutDirection = A0L(c2037j4, this.A07, c2044jB, false);
        int i4 = i3 + layoutDirection;
        if (i4 < 0) {
            return 0;
        }
        int absDy2 = consumed > i4 ? absDy * i4 : i2;
        int layoutDirection2 = -absDy2;
        this.A04.A0K(layoutDirection2);
        this.A07.A04 = absDy2;
        return absDy2;
    }

    private int A0J(int i2, C2037j4 c2037j4, C2044jB c2044jB, boolean z) {
        int gap = this.A04.A07() - i2;
        if (gap > 0) {
            int i3 = -A0I(-gap, c2037j4, c2044jB);
            int i4 = i2 + i3;
            if (z) {
                int gap2 = this.A04.A07();
                if (A0G[0].length() == 7) {
                    throw new RuntimeException();
                }
                A0G[0] = "DiKLRwr5Jced9h1IWYQQBSe";
                int gap3 = gap2 - i4;
                if (gap3 > 0) {
                    this.A04.A0K(gap3);
                    return gap3 + i3;
                }
            }
            return i3;
        }
        return 0;
    }

    private int A0K(int i2, C2037j4 c2037j4, C2044jB c2044jB, boolean z) {
        int iA0B;
        int gap = i2 - this.A04.A0B();
        if (gap > 0) {
            int i3 = -A0I(gap, c2037j4, c2044jB);
            int i4 = i2 + i3;
            if (z && (iA0B = i4 - this.A04.A0B()) > 0) {
                this.A04.A0K(-iA0B);
                return i3 - iA0B;
            }
            return i3;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0033 A[EDGE_INSN: B:47:0x0033->B:16:0x0033 BREAK  A[LOOP:0: B:9:0x001d->B:48:0x001d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x001d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x001d A[SYNTHETIC] */
    private final int A0L(C2037j4 c2037j4, C2010ib c2010ib, C2044jB c2044jB, boolean z) {
        boolean z2;
        int remainingSpace;
        int i2 = c2010ib.A00;
        int start = c2010ib.A07;
        if (start != Integer.MIN_VALUE) {
            int start2 = c2010ib.A00;
            if (start2 < 0) {
                int i3 = c2010ib.A07;
                int start3 = c2010ib.A00;
                c2010ib.A07 = i3 + start3;
            }
            A0q(c2037j4, c2010ib);
        }
        int i4 = c2010ib.A00;
        int start4 = c2010ib.A02;
        int i5 = i4 + start4;
        C2009ia layoutChunkResult = this.A0E;
        while (true) {
            if ((!c2010ib.A09 && i5 <= 0) || !c2010ib.A05(c2044jB)) {
                break;
            }
            layoutChunkResult.A00();
            A3I(c2037j4, c2044jB, c2010ib, layoutChunkResult);
            if (layoutChunkResult.A01) {
                break;
            }
            int i6 = c2010ib.A06;
            int remainingSpace2 = layoutChunkResult.A00;
            int start5 = c2010ib.A05;
            c2010ib.A06 = i6 + (remainingSpace2 * start5);
            if (!layoutChunkResult.A03 || this.A07.A08 != null || !c2044jB.A07()) {
                int remainingSpace3 = c2010ib.A00;
                int start6 = layoutChunkResult.A00;
                c2010ib.A00 = remainingSpace3 - start6;
                int start7 = layoutChunkResult.A00;
                i5 -= start7;
            }
            int start8 = c2010ib.A07;
            if (start8 != Integer.MIN_VALUE) {
                int remainingSpace4 = c2010ib.A07;
                int start9 = layoutChunkResult.A00;
                c2010ib.A07 = remainingSpace4 + start9;
                int start10 = c2010ib.A00;
                if (start10 < 0) {
                    int i7 = c2010ib.A07;
                    int i8 = c2010ib.A00;
                    int remainingSpace5 = A0G[0].length();
                    if (remainingSpace5 != 7) {
                        A0G[5] = "4Yaap7YPoeEmBfNVznjneaOXF1T3Chf";
                        c2010ib.A07 = i7 + i8;
                    }
                }
                A0q(c2037j4, c2010ib);
                if (z) {
                    z2 = layoutChunkResult.A02;
                    remainingSpace = A0G[0].length();
                    if (remainingSpace != 7) {
                        A0G[1] = "BoRZmQ3r1kYFEVrzuprqJgVQBsgHE2ov";
                        if (z2) {
                            break;
                        }
                    }
                }
            } else if (z) {
                z2 = layoutChunkResult.A02;
                remainingSpace = A0G[0].length();
                if (remainingSpace != 7) {
                    A0G[1] = "BoRZmQ3r1kYFEVrzuprqJgVQBsgHE2ov";
                    if (z2) {
                        break;
                        break;
                    }
                }
            }
            throw new RuntimeException();
        }
        int start11 = c2010ib.A00;
        return i2 - start11;
    }

    private int A0M(C2044jB c2044jB) {
        if (A1T() != 0) {
            A3E();
            return AbstractC2048jF.A00(c2044jB, this.A04, A0d(!this.A0B, true), A0c(!this.A0B, true), this, this.A0B);
        }
        if (A0G[5].length() != 31) {
            throw new RuntimeException();
        }
        A0G[5] = "JS1EmTokFkofHdCiZDqGUekHou375gK";
        return 0;
    }

    private int A0N(C2044jB c2044jB) {
        if (A1T() == 0) {
            return 0;
        }
        A3E();
        return AbstractC2048jF.A02(c2044jB, this.A04, A0d(!this.A0B, true), A0c(!this.A0B, true), this, this.A0B, this.A05);
    }

    private int A0O(C2044jB c2044jB) {
        if (A1T() != 0) {
            A3E();
            return AbstractC2048jF.A01(c2044jB, this.A04, A0d(!this.A0B, true), A0c(!this.A0B, true), this, this.A0B);
        }
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0G;
        strArr2[2] = "SnDsIEYZVkVP365fclIsQ2wSHS1GnuqA";
        strArr2[4] = "cd1sjhoNq3y2dBxKlbos6To2J3BafTHs";
        return 0;
    }

    private final int A0P(C2044jB c2044jB) {
        if (c2044jB.A06()) {
            return this.A04.A0C();
        }
        return 0;
    }

    private View A0Q() {
        return A0U(0, A1T());
    }

    private View A0R() {
        return A0U(A1T() - 1, -1);
    }

    private View A0S() {
        return A20(this.A05 ? 0 : A1T() - 1);
    }

    private View A0T() {
        return A20(this.A05 ? A1T() - 1 : 0);
    }

    private final View A0U(int i2, int i3) {
        int next;
        int acceptableBoundsFlag;
        int preferredBoundsFlag;
        A3E();
        if (i3 > i2) {
            next = 1;
        } else {
            next = i3 < i2 ? -1 : 0;
        }
        if (next == 0) {
            View viewA20 = A20(i2);
            String[] strArr = A0G;
            String str = strArr[6];
            String str2 = strArr[7];
            int length = str.length();
            int next2 = str2.length();
            if (length != next2) {
                throw new RuntimeException();
            }
            A0G[5] = "tEP4S10y6AtQbDA9ff3H424KLTnX0k7";
            return viewA20;
        }
        int preferredBoundsFlag2 = this.A04.A0G(A20(i2));
        int next3 = this.A04.A0B();
        if (preferredBoundsFlag2 < next3) {
            acceptableBoundsFlag = 16644;
            preferredBoundsFlag = 16388;
        } else {
            acceptableBoundsFlag = 4161;
            preferredBoundsFlag = 4097;
        }
        int next4 = this.A00;
        if (next4 == 0) {
            return super.A04.A00(i2, i3, acceptableBoundsFlag, preferredBoundsFlag);
        }
        return super.A05.A00(i2, i3, acceptableBoundsFlag, preferredBoundsFlag);
    }

    private final View A0V(int i2, int i3, boolean z, boolean z2) {
        int i4;
        A3E();
        int i5 = 0;
        if (z) {
            i4 = 24579;
        } else {
            i4 = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        }
        if (z2) {
            i5 = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        }
        int i6 = this.A00;
        int acceptableBoundsFlag = A0G[1].charAt(30);
        if (acceptableBoundsFlag != 111) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[2] = "NnwW0AnvRBQDKBAe7Vp9NN4SqY6y39Zg";
        strArr[4] = "snWQRfIRwdJNOSPMdDWVpUmegwlUrdsl";
        if (i6 == 0) {
            return super.A04.A00(i2, i3, i4, i5);
        }
        return super.A05.A00(i2, i3, i4, i5);
    }

    private View A0W(C2037j4 c2037j4, C2044jB c2044jB) {
        return A3D(c2037j4, c2044jB, 0, A1T(), c2044jB.A03());
    }

    private View A0X(C2037j4 c2037j4, C2044jB c2044jB) {
        return A3D(c2037j4, c2044jB, A1T() - 1, -1, c2044jB.A03());
    }

    private View A0Y(C2037j4 c2037j4, C2044jB c2044jB) {
        return this.A05 ? A0Q() : A0R();
    }

    private View A0Z(C2037j4 c2037j4, C2044jB c2044jB) {
        return this.A05 ? A0R() : A0Q();
    }

    private View A0a(C2037j4 c2037j4, C2044jB c2044jB) {
        return this.A05 ? A0W(c2037j4, c2044jB) : A0X(c2037j4, c2044jB);
    }

    private View A0b(C2037j4 c2037j4, C2044jB c2044jB) {
        return this.A05 ? A0X(c2037j4, c2044jB) : A0W(c2037j4, c2044jB);
    }

    private View A0c(boolean z, boolean z2) {
        if (this.A05) {
            return A0V(0, A1T(), z, z2);
        }
        return A0V(A1T() - 1, -1, z, z2);
    }

    private View A0d(boolean z, boolean z2) {
        if (this.A05) {
            return A0V(A1T() - 1, -1, z, z2);
        }
        return A0V(0, A1T(), z, z2);
    }

    private final C2010ib A0e() {
        return new C2010ib();
    }

    private void A0g() {
        if (this.A00 == 1 || !A3K()) {
            this.A05 = this.A0A;
            return;
        }
        boolean z = !this.A0A;
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0G;
        strArr2[6] = "rvopS3hSB7itRsuyG";
        strArr2[7] = "9RTUShXs4ZXrU4n03";
        this.A05 = z;
    }

    private void A0i(int i2, int i3) {
        this.A07.A00 = this.A04.A07() - i3;
        this.A07.A03 = this.A05 ? -1 : 1;
        this.A07.A01 = i2;
        this.A07.A05 = 1;
        this.A07.A06 = i3;
        this.A07.A07 = Integer.MIN_VALUE;
    }

    private void A0j(int i2, int i3) {
        this.A07.A00 = i3 - this.A04.A0B();
        this.A07.A01 = i2;
        this.A07.A03 = this.A05 ? 1 : -1;
        this.A07.A05 = -1;
        this.A07.A06 = i3;
        this.A07.A07 = Integer.MIN_VALUE;
    }

    private void A0k(int i2, int i3, boolean z, C2044jB c2044jB) {
        int iA0B;
        this.A07.A09 = A0u();
        this.A07.A02 = A0P(c2044jB);
        this.A07.A05 = i2;
        int i4 = -1;
        if (i2 == 1) {
            this.A07.A02 += this.A04.A08();
            View viewA0S = A0S();
            C2010ib c2010ib = this.A07;
            if (!this.A05) {
                i4 = 1;
            }
            c2010ib.A03 = i4;
            this.A07.A01 = A1o(viewA0S) + this.A07.A03;
            this.A07.A06 = this.A04.A0D(viewA0S);
            iA0B = this.A04.A0D(viewA0S) - this.A04.A07();
        } else {
            View viewA0T = A0T();
            this.A07.A02 += this.A04.A0B();
            this.A07.A03 = this.A05 ? 1 : -1;
            this.A07.A01 = A1o(viewA0T) + this.A07.A03;
            this.A07.A06 = this.A04.A0G(viewA0T);
            iA0B = (-this.A04.A0G(viewA0T)) + this.A04.A0B();
        }
        this.A07.A00 = i3;
        if (z) {
            C2010ib c2010ib2 = this.A07;
            int scrollingOffset = c2010ib2.A00;
            c2010ib2.A00 = scrollingOffset - iA0B;
        }
        this.A07.A07 = iA0B;
        if (A0G[0].length() == 7) {
            throw new RuntimeException();
        }
        A0G[1] = "rmKnvh8FAT7bzRdUkYGsCRYa1fX1DRoz";
    }

    private void A0l(C2008iZ c2008iZ) {
        A0i(c2008iZ.A01, c2008iZ.A00);
    }

    private void A0m(C2008iZ c2008iZ) {
        A0j(c2008iZ.A01, c2008iZ.A00);
    }

    private void A0n(C2037j4 c2037j4, int i2) {
        int iA1T = A1T();
        if (i2 < 0) {
            return;
        }
        int iA06 = this.A04.A06() - i2;
        if (this.A05) {
            for (int i3 = 0; i3 < iA1T; i3++) {
                View viewA20 = A20(i3);
                int childCount = this.A04.A0G(viewA20);
                if (childCount >= iA06) {
                    int childCount2 = this.A04.A0I(viewA20);
                    if (childCount2 >= iA06) {
                    }
                }
                A0p(c2037j4, 0, i3);
                return;
            }
            return;
        }
        for (int i4 = iA1T - 1; i4 >= 0; i4--) {
            View viewA21 = A20(i4);
            int childCount3 = this.A04.A0G(viewA21);
            if (childCount3 >= iA06) {
                int childCount4 = this.A04.A0I(viewA21);
                if (childCount4 >= iA06) {
                }
            }
            int childCount5 = iA1T - 1;
            A0p(c2037j4, childCount5, i4);
            return;
        }
    }

    private void A0o(C2037j4 c2037j4, int i2) {
        if (i2 < 0) {
            return;
        }
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        A0G[0] = "66";
        int iA1T = A1T();
        if (this.A05) {
            for (int i3 = iA1T - 1; i3 >= 0; i3--) {
                View viewA20 = A20(i3);
                int limit = this.A04.A0D(viewA20);
                if (limit <= i2) {
                    AbstractC2013ig abstractC2013ig = this.A04;
                    String[] strArr2 = A0G;
                    String str = strArr2[6];
                    String str2 = strArr2[7];
                    int childCount = str.length();
                    int limit2 = str2.length();
                    if (childCount != limit2) {
                        int limit3 = abstractC2013ig.A0H(viewA20);
                        if (limit3 <= i2) {
                        }
                    } else {
                        A0G[3] = "uDZbJl3GZvnd0";
                        int limit4 = abstractC2013ig.A0H(viewA20);
                        if (limit4 <= i2) {
                        }
                    }
                }
                int limit5 = iA1T - 1;
                A0p(c2037j4, limit5, i3);
                return;
            }
            return;
        }
        for (int i4 = 0; i4 < iA1T; i4++) {
            View viewA21 = A20(i4);
            int iA0D = this.A04.A0D(viewA21);
            int childCount2 = A0G[3].length();
            if (childCount2 == 28) {
                throw new RuntimeException();
            }
            A0G[1] = "ET87P0AumYMcjI6vylu4qFXoEmTHeXod";
            if (iA0D <= i2) {
                int limit6 = this.A04.A0H(viewA21);
                if (limit6 <= i2) {
                }
            }
            A0p(c2037j4, 0, i4);
            return;
        }
    }

    private void A0p(C2037j4 c2037j4, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        if (i3 > i2) {
            for (int i4 = i3 - 1; i4 >= i2; i4--) {
                A2H(i4, c2037j4);
            }
            return;
        }
        while (i2 > i3) {
            A2H(i2, c2037j4);
            i2--;
        }
    }

    private void A0q(C2037j4 c2037j4, C2010ib c2010ib) {
        if (!c2010ib.A0B || c2010ib.A09) {
            return;
        }
        int i2 = c2010ib.A05;
        String[] strArr = A0G;
        if (strArr[6].length() == strArr[7].length()) {
            String[] strArr2 = A0G;
            strArr2[2] = "M7iaeQoExhHh03f7x1XNzmreS2Lq1zJK";
            strArr2[4] = "3weclwG7n9RXAySrMV3Jn51LrKgutG4n";
            if (i2 == -1) {
                int i3 = c2010ib.A07;
                if (A0G[1].charAt(30) == 'o') {
                    A0G[3] = "CiNTyTfZO3PW6tP";
                    A0n(c2037j4, i3);
                    return;
                }
            } else {
                A0o(c2037j4, c2010ib.A07);
                return;
            }
        }
        throw new RuntimeException();
    }

    private void A0r(C2037j4 c2037j4, C2044jB c2044jB, int scrapExtraEnd, int scrapExtraEnd2) {
        if (!c2044jB.A08() || A1T() == 0 || c2044jB.A07() || !A2x()) {
            return;
        }
        int iA0E = 0;
        int scrapExtraStart = 0;
        List<AbstractC2047jE> listA0K = c2037j4.A0K();
        int i2 = listA0K.size();
        int iA1o = A1o(A20(0));
        for (int scrapSize = 0; scrapSize < i2; scrapSize++) {
            AbstractC2047jE abstractC2047jE = listA0K.get(scrapSize);
            if (!abstractC2047jE.A0n()) {
                int direction = 1;
                if ((abstractC2047jE.A0T() < iA1o) != this.A05) {
                    direction = -1;
                }
                if (direction == -1) {
                    iA0E += this.A04.A0E(abstractC2047jE.A0H);
                } else {
                    scrapExtraStart += this.A04.A0E(abstractC2047jE.A0H);
                }
            }
        }
        this.A07.A08 = listA0K;
        if (iA0E > 0) {
            A0j(A1o(A0T()), scrapExtraEnd);
            this.A07.A02 = iA0E;
            this.A07.A00 = 0;
            this.A07.A04();
            A0L(c2037j4, this.A07, c2044jB, false);
        }
        if (scrapExtraStart > 0) {
            A0i(A1o(A0S()), scrapExtraEnd2);
            this.A07.A02 = scrapExtraStart;
            this.A07.A00 = 0;
            this.A07.A04();
            A0L(c2037j4, this.A07, c2044jB, false);
        }
        this.A07.A08 = null;
    }

    private void A0s(C2037j4 c2037j4, C2044jB c2044jB, C2008iZ c2008iZ) {
        if (A0w(c2044jB, c2008iZ)) {
            return;
        }
        boolean zA0v = A0v(c2037j4, c2044jB, c2008iZ);
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        A0G[3] = "XDJ2jDWhUW9a7iN";
        if (zA0v) {
            return;
        }
        c2008iZ.A02();
        c2008iZ.A01 = this.A0C ? c2044jB.A03() - 1 : 0;
    }

    private final void A0t(boolean z) {
        A2p(null);
        if (z == this.A0A) {
            return;
        }
        this.A0A = z;
        A28();
    }

    private final boolean A0u() {
        return this.A04.A09() == 0 && this.A04.A06() == 0;
    }

    private boolean A0v(C2037j4 c2037j4, C2044jB c2044jB, C2008iZ c2008iZ) {
        View viewA0b;
        int iA0B;
        if (A1T() == 0) {
            return false;
        }
        View viewA1y = A1y();
        if (viewA1y != null && c2008iZ.A06(viewA1y, c2044jB)) {
            c2008iZ.A05(viewA1y);
            return true;
        }
        if (this.A08 != this.A0C) {
            return false;
        }
        if (c2008iZ.A02) {
            viewA0b = A0a(c2037j4, c2044jB);
        } else {
            viewA0b = A0b(c2037j4, c2044jB);
        }
        if (viewA0b == null) {
            return false;
        }
        c2008iZ.A04(viewA0b);
        if (!c2044jB.A07() && A2x()) {
            if (this.A04.A0G(viewA0b) >= this.A04.A07() || this.A04.A0D(viewA0b) < this.A04.A0B()) {
                if (c2008iZ.A02) {
                    iA0B = this.A04.A07();
                } else {
                    iA0B = this.A04.A0B();
                }
                c2008iZ.A00 = iA0B;
            }
        }
        return true;
    }

    private boolean A0w(C2044jB c2044jB, C2008iZ c2008iZ) {
        int startGap;
        if (c2044jB.A07() || this.A01 == -1) {
            return false;
        }
        if (this.A01 < 0 || this.A01 >= c2044jB.A03()) {
            this.A01 = -1;
            this.A02 = Integer.MIN_VALUE;
            return false;
        }
        c2008iZ.A01 = this.A01;
        if (this.A03 != null && this.A03.A01()) {
            c2008iZ.A02 = this.A03.A02;
            if (c2008iZ.A02) {
                c2008iZ.A00 = this.A04.A07() - this.A03.A00;
            } else {
                c2008iZ.A00 = this.A04.A0B() + this.A03.A00;
            }
            return true;
        }
        if (this.A02 == Integer.MIN_VALUE) {
            View viewA1z = A1z(this.A01);
            if (viewA1z != null) {
                if (this.A04.A0E(viewA1z) > this.A04.A0C()) {
                    c2008iZ.A02();
                    return true;
                }
                if (this.A04.A0G(viewA1z) - this.A04.A0B() < 0) {
                    c2008iZ.A00 = this.A04.A0B();
                    c2008iZ.A02 = false;
                    return true;
                }
                int endGap = this.A04.A07() - this.A04.A0D(viewA1z);
                if (endGap < 0) {
                    c2008iZ.A00 = this.A04.A07();
                    c2008iZ.A02 = true;
                    return true;
                }
                if (c2008iZ.A02) {
                    int startGap2 = this.A04.A0D(viewA1z);
                    AbstractC2013ig abstractC2013ig = this.A04;
                    String[] strArr = A0G;
                    String str = strArr[2];
                    String str2 = strArr[4];
                    int endGap2 = str.charAt(4);
                    if (endGap2 == str2.charAt(4)) {
                        throw new RuntimeException();
                    }
                    A0G[3] = "ZbIhQvVoqDIGDPkO0OlvW9zioDplzu";
                    startGap = startGap2 + abstractC2013ig.A05();
                } else {
                    startGap = this.A04.A0G(viewA1z);
                }
                c2008iZ.A00 = startGap;
            } else {
                if (A1T() > 0) {
                    View child = A20(0);
                    boolean z = this.A01 < A1o(child);
                    boolean z2 = this.A05;
                    if (A0G[1].charAt(30) != 'o') {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0G;
                    strArr2[2] = "1tNDA9T9nSDYektAgKE77gOe81bMFJSk";
                    strArr2[4] = "TZYqXNdWGZVKxzfIQyf7YZEk7yb7IRTm";
                    c2008iZ.A02 = z == z2;
                }
                c2008iZ.A02();
            }
            return true;
        }
        c2008iZ.A02 = this.A05;
        if (this.A05) {
            c2008iZ.A00 = this.A04.A07() - this.A02;
        } else {
            c2008iZ.A00 = this.A04.A0B() + this.A02;
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public int A1g(int i2, C2037j4 c2037j4, C2044jB c2044jB) {
        if (this.A00 == 1) {
            return 0;
        }
        return A0I(i2, c2037j4, c2044jB);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public int A1h(int i2, C2037j4 c2037j4, C2044jB c2044jB) {
        if (this.A00 == 0) {
            return 0;
        }
        int iA0I = A0I(i2, c2037j4, c2044jB);
        String[] strArr = A0G;
        if (strArr[6].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A0G[3] = "CDnF1shpb";
        return iA0I;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final int A1r(C2044jB c2044jB) {
        return A0M(c2044jB);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final int A1s(C2044jB c2044jB) {
        return A0N(c2044jB);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final int A1t(C2044jB c2044jB) {
        return A0O(c2044jB);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final int A1u(C2044jB c2044jB) {
        return A0M(c2044jB);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final int A1v(C2044jB c2044jB) {
        return A0N(c2044jB);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final int A1w(C2044jB c2044jB) {
        return A0O(c2044jB);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final Parcelable A1x() {
        if (this.A03 != null) {
            return new WrappedParcelable(new LinearLayoutManager$SavedState(this.A03));
        }
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = new LinearLayoutManager$SavedState();
        if (A1T() > 0) {
            A3E();
            boolean didLayoutFromEnd = this.A08 ^ this.A05;
            linearLayoutManager$SavedState.A02 = didLayoutFromEnd;
            if (didLayoutFromEnd) {
                View refChild = A0S();
                linearLayoutManager$SavedState.A00 = this.A04.A07() - this.A04.A0D(refChild);
                linearLayoutManager$SavedState.A01 = A1o(refChild);
            } else {
                View viewA0T = A0T();
                linearLayoutManager$SavedState.A01 = A1o(viewA0T);
                linearLayoutManager$SavedState.A00 = this.A04.A0G(viewA0T) - this.A04.A0B();
            }
        } else {
            linearLayoutManager$SavedState.A00();
        }
        return new WrappedParcelable(linearLayoutManager$SavedState);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final View A1z(int i2) {
        int firstChild = A1T();
        if (firstChild == 0) {
            return null;
        }
        int childCount = i2 - A1o(A20(0));
        if (childCount >= 0 && childCount < firstChild) {
            View viewA20 = A20(childCount);
            if (A1o(viewA20) == i2) {
                return viewA20;
            }
        }
        return super.A1z(i2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public View A23(View view, int i2, C2037j4 c2037j4, C2044jB c2044jB) {
        int iA3C;
        View viewA0Y;
        View nextCandidate;
        A0g();
        if (A1T() == 0 || (iA3C = A3C(i2)) == Integer.MIN_VALUE) {
            return null;
        }
        A3E();
        A3E();
        int layoutDir = this.A04.A0C();
        A0k(iA3C, (int) (layoutDir * 0.33333334f), false, c2044jB);
        this.A07.A07 = Integer.MIN_VALUE;
        this.A07.A0B = false;
        A0L(c2037j4, this.A07, c2044jB, true);
        if (iA3C == -1) {
            viewA0Y = A0Z(c2037j4, c2044jB);
        } else {
            viewA0Y = A0Y(c2037j4, c2044jB);
        }
        if (iA3C == -1) {
            nextCandidate = A0T();
        } else {
            nextCandidate = A0S();
        }
        boolean zHasFocusable = nextCandidate.hasFocusable();
        if (A0G[0].length() == 7) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[2] = "JGtMOr7ZHjmwUVfbInfaZmEhr0nxGN38";
        strArr[4] = "jCrgpf8bwQbyd1C9u6FfAt5OnK6gBhSa";
        if (zHasFocusable) {
            if (viewA0Y == null) {
                return null;
            }
            return nextCandidate;
        }
        return viewA0Y;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public C2030ix A24() {
        return new C2030ix(-2, -2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public void A2B(int i2) {
        this.A01 = i2;
        this.A02 = Integer.MIN_VALUE;
        if (this.A03 != null) {
            this.A03.A00();
        }
        A28();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final void A2F(int i2, int i3, C2044jB c2044jB, InterfaceC2027iu interfaceC2027iu) {
        if (this.A00 != 0) {
            i2 = i3;
        }
        int delta = A1T();
        if (delta == 0 || i2 == 0) {
            return;
        }
        A3E();
        int i4 = i2 > 0 ? 1 : -1;
        int delta2 = Math.abs(i2);
        A0k(i4, delta2, true, c2044jB);
        A3J(c2044jB, this.A07, interfaceC2027iu);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final void A2G(int i2, InterfaceC2027iu interfaceC2027iu) {
        boolean z;
        int direction;
        if (this.A03 != null && this.A03.A01()) {
            z = this.A03.A02;
            direction = this.A03.A01;
        } else {
            A0g();
            z = this.A05;
            int i3 = this.A01;
            String[] strArr = A0G;
            if (strArr[6].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A0G[1] = "j12HxmlCdcFNOCf90EDMVBFIs8rsuaoM";
            if (i3 == -1) {
                direction = z ? i2 - 1 : 0;
            } else {
                direction = this.A01;
            }
        }
        int i4 = z ? -1 : 1;
        for (int i5 = 0; i5 < this.A06 && direction >= 0 && direction < i2; i5++) {
            interfaceC2027iu.A4S(direction, 0);
            direction += i4;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final void A2J(Parcelable parcelable) {
        if (!(parcelable instanceof WrappedParcelable)) {
            return;
        }
        ClassLoader classLoader = getClass().getClassLoader();
        if (A0G[1].charAt(30) == 'o') {
            A0G[1] = "tHEWx5U9TGfOm0s3U2zrO5nR7UMaVIoI";
            if (classLoader == null) {
                return;
            }
            if (A0G[5].length() == 31) {
                A0G[3] = "tm";
                Parcelable state = ((WrappedParcelable) parcelable).unwrap(classLoader);
                if (state instanceof LinearLayoutManager$SavedState) {
                    this.A03 = (LinearLayoutManager$SavedState) state;
                    A28();
                    return;
                }
                return;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final void A2U(AccessibilityEvent accessibilityEvent) {
        super.A2U(accessibilityEvent);
        if (A1T() > 0) {
            accessibilityEvent.setFromIndex(A39());
            int iA3A = A3A();
            if (A0G[3].length() == 28) {
                throw new RuntimeException();
            }
            A0G[3] = "9E5bhv9RVKulu";
            accessibilityEvent.setToIndex(iA3A);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x020c  */
    /* JADX WARN: Code duplicated, block: B:80:0x020f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0220  */
    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public void A2Z(C2037j4 c2037j4, C2044jB c2044jB) {
        int i2;
        int extra;
        int fixOffset;
        View viewA1z;
        int extra2;
        int extra3;
        String[] strArr;
        int startOffset = -1;
        if ((this.A03 != null || this.A01 != -1) && c2044jB.A03() == 0) {
            A2Y(c2037j4);
            return;
        }
        if (this.A03 != null && this.A03.A01()) {
            this.A01 = this.A03.A01;
        }
        A3E();
        this.A07.A0B = false;
        A0g();
        View viewA1y = A1y();
        if (!this.A0D.A03 || this.A01 != -1 || this.A03 != null) {
            this.A0D.A03();
            this.A0D.A02 = this.A05 ^ this.A0C;
            A0s(c2037j4, c2044jB, this.A0D);
            C2008iZ c2008iZ = this.A0D;
            if (A0G[3].length() == 28) {
                throw new RuntimeException();
            }
            A0G[0] = "pP9DXN24lJAGcvrzmJLzNvbz";
            c2008iZ.A03 = true;
        } else if (viewA1y != null && (this.A04.A0G(viewA1y) >= this.A04.A07() || this.A04.A0D(viewA1y) <= this.A04.A0B())) {
            this.A0D.A05(viewA1y);
        }
        int extraForEnd = A0P(c2044jB);
        if (this.A07.A04 >= 0) {
            i2 = 0;
        } else {
            i2 = extraForEnd;
            extraForEnd = 0;
        }
        int iA0B = i2 + this.A04.A0B();
        int extraForEnd2 = extraForEnd + this.A04.A08();
        if (c2044jB.A07()) {
            int extra4 = this.A01;
            String[] strArr2 = A0G;
            if (strArr2[6].length() != strArr2[7].length()) {
                A0G[1] = "HnPzY03honFOjhYT25K5WFAFMhFIclok";
                if (extra4 != -1) {
                    if (this.A02 != Integer.MIN_VALUE && (viewA1z = A1z(this.A01)) != null) {
                        if (this.A05) {
                            extra3 = this.A04.A07() - this.A04.A0D(viewA1z);
                            strArr = A0G;
                            if (strArr[2].charAt(4) != strArr[4].charAt(4)) {
                                A0G[5] = "r3FnQil1r32czyLALUutLd0XCkxYZ4G";
                                extra2 = extra3 - this.A02;
                            } else {
                                String[] strArr3 = A0G;
                                strArr3[2] = "sdmiyO1ExKOYMO2wbr6XNnW0K6t4WoaH";
                                strArr3[4] = "ty9AfnxQn4ghzZPCSImQPyrccPhuEwJu";
                                extra2 = extra3 - this.A02;
                            }
                        } else {
                            extra2 = this.A02 - (this.A04.A0G(viewA1z) - this.A04.A0B());
                        }
                        if (extra2 > 0) {
                            iA0B += extra2;
                        } else {
                            extraForEnd2 -= extra2;
                        }
                    }
                }
            } else {
                String[] strArr4 = A0G;
                strArr4[2] = "wwbDuuRcKwQkcLvBFtW9wuMbOUuGYFzY";
                strArr4[4] = "YequbpJjhMyIl9uyXvP2gytASLo9xZ7L";
                if (extra4 != -1) {
                    if (this.A02 != Integer.MIN_VALUE) {
                        if (this.A05) {
                            extra3 = this.A04.A07() - this.A04.A0D(viewA1z);
                            strArr = A0G;
                            if (strArr[2].charAt(4) != strArr[4].charAt(4)) {
                                A0G[5] = "r3FnQil1r32czyLALUutLd0XCkxYZ4G";
                                extra2 = extra3 - this.A02;
                            } else {
                                String[] strArr5 = A0G;
                                strArr5[2] = "sdmiyO1ExKOYMO2wbr6XNnW0K6t4WoaH";
                                strArr5[4] = "ty9AfnxQn4ghzZPCSImQPyrccPhuEwJu";
                                extra2 = extra3 - this.A02;
                            }
                        } else {
                            extra2 = this.A02 - (this.A04.A0G(viewA1z) - this.A04.A0B());
                        }
                        if (extra2 > 0) {
                            iA0B += extra2;
                        } else {
                            extraForEnd2 -= extra2;
                        }
                    }
                }
            }
        }
        if (this.A0D.A02) {
            if (this.A05) {
                startOffset = 1;
            }
        } else if (!this.A05) {
            startOffset = 1;
        }
        A3H(c2037j4, c2044jB, this.A0D, startOffset);
        A2X(c2037j4);
        this.A07.A09 = A0u();
        this.A07.A0A = c2044jB.A07();
        if (this.A0D.A02) {
            A0m(this.A0D);
            this.A07.A02 = iA0B;
            A0L(c2037j4, this.A07, c2044jB, false);
            fixOffset = this.A07.A06;
            int i3 = this.A07.A01;
            if (this.A07.A00 > 0) {
                extraForEnd2 += this.A07.A00;
            }
            A0l(this.A0D);
            this.A07.A02 = extraForEnd2;
            this.A07.A01 += this.A07.A03;
            A0L(c2037j4, this.A07, c2044jB, false);
            extra = this.A07.A06;
            if (this.A07.A00 > 0) {
                int i4 = this.A07.A00;
                A0j(i3, fixOffset);
                this.A07.A02 = i4;
                A0L(c2037j4, this.A07, c2044jB, false);
                fixOffset = this.A07.A06;
            }
        } else {
            A0l(this.A0D);
            this.A07.A02 = extraForEnd2;
            A0L(c2037j4, this.A07, c2044jB, false);
            extra = this.A07.A06;
            int fixOffset2 = this.A07.A01;
            if (this.A07.A00 > 0) {
                iA0B += this.A07.A00;
            }
            A0m(this.A0D);
            this.A07.A02 = iA0B;
            this.A07.A01 += this.A07.A03;
            A0L(c2037j4, this.A07, c2044jB, false);
            fixOffset = this.A07.A06;
            if (this.A07.A00 > 0) {
                int i5 = this.A07.A00;
                A0i(fixOffset2, extra);
                this.A07.A02 = i5;
                A0L(c2037j4, this.A07, c2044jB, false);
                extra = this.A07.A06;
            }
        }
        if (A1T() > 0) {
            if (this.A05 ^ this.A0C) {
                int iA0J = A0J(extra, c2037j4, c2044jB, true);
                int fixOffset3 = fixOffset + iA0J;
                int extra5 = extra + iA0J;
                int iA0K = A0K(fixOffset3, c2037j4, c2044jB, false);
                fixOffset = fixOffset3 + iA0K;
                extra = extra5 + iA0K;
            } else {
                int iA0K2 = A0K(fixOffset, c2037j4, c2044jB, true);
                int fixOffset4 = fixOffset + iA0K2;
                int extra6 = extra + iA0K2;
                int iA0J2 = A0J(extra6, c2037j4, c2044jB, false);
                fixOffset = fixOffset4 + iA0J2;
                extra = extra6 + iA0J2;
            }
        }
        A0r(c2037j4, c2044jB, fixOffset, extra);
        if (!c2044jB.A07()) {
            this.A04.A0J();
        } else {
            this.A0D.A03();
        }
        this.A08 = this.A0C;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public void A2d(C2044jB c2044jB) {
        super.A2d(c2044jB);
        this.A03 = null;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A0D.A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final void A2m(C7O c7o, C2037j4 c2037j4) {
        super.A2m(c7o, c2037j4);
        if (this.A09) {
            A2Y(c2037j4);
            c2037j4.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public void A2o(C7O c7o, C2044jB c2044jB, int i2) {
        J5 linearSmoothScroller = new J5(c7o.getContext());
        linearSmoothScroller.A0H(i2);
        A2c(linearSmoothScroller);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final void A2p(String str) {
        if (this.A03 == null) {
            super.A2p(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final boolean A2u() {
        if (A1V() != 1073741824 && A1f() != 1073741824) {
            boolean zA2r = A2r();
            if (A0G[0].length() == 7) {
                throw new RuntimeException();
            }
            A0G[0] = "ZYU5Lu8KJdo1W8";
            if (zA2r) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final boolean A2v() {
        return this.A00 == 0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public final boolean A2w() {
        return this.A00 == 1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2029iw
    public boolean A2x() {
        return this.A03 == null && this.A08 == this.A0C;
    }

    public final int A38() {
        View child = A0V(0, A1T(), true, false);
        if (child == null) {
            return -1;
        }
        return A1o(child);
    }

    public final int A39() {
        View child = A0V(0, A1T(), false, true);
        if (child == null) {
            return -1;
        }
        return A1o(child);
    }

    public final int A3A() {
        View child = A0V(A1T() - 1, -1, false, true);
        if (child == null) {
            return -1;
        }
        return A1o(child);
    }

    public final int A3B() {
        return this.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0061, code lost:
    
        if (r4 == 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
    
        if (r4 == 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0072, code lost:
    
        if (A3K() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0074, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0075, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int A3C(int r8) {
        /*
            r7 = this;
            r6 = -1
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1
            switch(r8) {
                case 1: goto L4d;
                case 2: goto L40;
                case 17: goto L38;
                case 33: goto L30;
                case 66: goto L2a;
                case 130: goto L8;
                default: goto L7;
            }
        L7:
            return r5
        L8:
            int r4 = r7.A00
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.J7.A0G
            r0 = 1
            r1 = r1[r0]
            r0 = 30
            char r1 = r1.charAt(r0)
            r0 = 111(0x6f, float:1.56E-43)
            if (r1 == r0) goto L1f
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L1f:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.J7.A0G
            java.lang.String r1 = "6DQtaB3lJkGKNvmH8s9QQc68TsOBLDE"
            r0 = 3
            r2[r0] = r1
            if (r4 != r3) goto L29
            r5 = 1
        L29:
            return r5
        L2a:
            int r0 = r7.A00
            if (r0 != 0) goto L2f
            r5 = 1
        L2f:
            return r5
        L30:
            int r0 = r7.A00
            if (r0 != r3) goto L35
        L34:
            return r6
        L35:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L34
        L38:
            int r0 = r7.A00
            if (r0 != 0) goto L3d
        L3c:
            return r6
        L3d:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L3c
        L40:
            int r0 = r7.A00
            if (r0 != r3) goto L45
            return r3
        L45:
            boolean r0 = r7.A3K()
            if (r0 == 0) goto L4c
            return r6
        L4c:
            return r3
        L4d:
            int r4 = r7.A00
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.J7.A0G
            r0 = 6
            r1 = r2[r0]
            r0 = 7
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L64
            if (r4 != r3) goto L6e
        L63:
            return r6
        L64:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.J7.A0G
            java.lang.String r1 = "tdW2fzf"
            r0 = 3
            r2[r0] = r1
            if (r4 != r3) goto L6e
            goto L63
        L6e:
            boolean r0 = r7.A3K()
            if (r0 == 0) goto L75
            return r3
        L75:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.J7.A3C(int):int");
    }

    public View A3D(C2037j4 c2037j4, C2044jB c2044jB, int i2, int i3, int i4) {
        A3E();
        View view = null;
        View view2 = null;
        int iA0B = this.A04.A0B();
        int boundsEnd = this.A04.A07();
        int boundsStart = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View outOfBoundsMatch = A20(i2);
            int iA1o = A1o(outOfBoundsMatch);
            if (iA1o >= 0 && iA1o < i4) {
                if (((C2030ix) outOfBoundsMatch.getLayoutParams()).A02()) {
                    if (view == null) {
                        view = outOfBoundsMatch;
                    }
                } else if (this.A04.A0G(outOfBoundsMatch) >= boundsEnd || this.A04.A0D(outOfBoundsMatch) < iA0B) {
                    if (view2 == null) {
                        view2 = outOfBoundsMatch;
                    }
                } else {
                    return outOfBoundsMatch;
                }
            }
            i2 += boundsStart;
        }
        return view2 != null ? view2 : view;
    }

    public final void A3E() {
        if (this.A07 == null) {
            this.A07 = A0e();
        }
        if (this.A04 == null) {
            this.A04 = AbstractC2013ig.A02(this, this.A00);
        }
    }

    public final void A3F(int i2) {
        if (i2 != 0 && i2 != 1) {
            throw new IllegalArgumentException(A0f(0, 20, 1) + i2);
        }
        if (A0G[1].charAt(30) != 'o') {
            throw new RuntimeException();
        }
        A0G[1] = "wMuOUB68W5cmyVCUMue198JFnL9Wkeot";
        A2p(null);
        if (i2 == this.A00) {
            return;
        }
        this.A00 = i2;
        this.A04 = null;
        A28();
    }

    public final void A3G(int i2, int i3) {
        this.A01 = i2;
        this.A02 = i3;
        if (this.A03 != null) {
            this.A03.A00();
        }
        A28();
        if (A0G[1].charAt(30) != 'o') {
            throw new RuntimeException();
        }
        A0G[3] = "tDl3kZGUKMTs";
    }

    public void A3H(C2037j4 c2037j4, C2044jB c2044jB, C2008iZ c2008iZ, int i2) {
    }

    public void A3I(C2037j4 c2037j4, C2044jB c2044jB, C2010ib c2010ib, C2009ia c2009ia) {
        int iA1d;
        int right;
        int iA1b;
        int iA0F;
        View viewA03 = c2010ib.A03(c2037j4);
        if (viewA03 == null) {
            c2009ia.A01 = true;
            return;
        }
        C2030ix c2030ix = (C2030ix) viewA03.getLayoutParams();
        if (c2010ib.A08 == null) {
            if (this.A05 == (c2010ib.A05 == -1)) {
                A2L(viewA03);
            } else {
                A2N(viewA03, 0);
            }
        } else {
            boolean z = this.A05;
            int bottom = c2010ib.A05;
            if (z == (bottom == -1)) {
                A2K(viewA03);
            } else {
                A2M(viewA03, 0);
            }
        }
        A2O(viewA03, 0, 0);
        c2009ia.A00 = this.A04.A0E(viewA03);
        if (this.A00 == 1) {
            if (A3K()) {
                iA0F = A1e() - A1c();
                iA1b = iA0F - this.A04.A0F(viewA03);
            } else {
                iA1b = A1b();
                iA0F = this.A04.A0F(viewA03) + iA1b;
            }
            if (c2010ib.A05 == -1) {
                right = c2010ib.A06;
                iA1d = c2010ib.A06 - c2009ia.A00;
            } else {
                iA1d = c2010ib.A06;
                right = c2010ib.A06 + c2009ia.A00;
            }
        } else {
            iA1d = A1d();
            right = this.A04.A0F(viewA03) + iA1d;
            int bottom2 = c2010ib.A05;
            if (bottom2 == -1) {
                iA0F = c2010ib.A06;
                int i2 = c2010ib.A06;
                int bottom3 = c2009ia.A00;
                iA1b = i2 - bottom3;
            } else {
                iA1b = c2010ib.A06;
                int i3 = c2010ib.A06;
                int bottom4 = c2009ia.A00;
                iA0F = i3 + bottom4;
            }
        }
        A2P(viewA03, iA1b, iA1d, iA0F, right);
        if (c2030ix.A02() || c2030ix.A01()) {
            c2009ia.A03 = true;
        }
        c2009ia.A02 = viewA03.hasFocusable();
    }

    public void A3J(C2044jB c2044jB, C2010ib c2010ib, InterfaceC2027iu interfaceC2027iu) {
        int i2 = c2010ib.A01;
        if (i2 >= 0) {
            int pos = c2044jB.A03();
            if (i2 < pos) {
                int pos2 = c2010ib.A07;
                interfaceC2027iu.A4S(i2, Math.max(0, pos2));
            }
        }
    }

    public final boolean A3K() {
        return A1X() == 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2041j8
    public final PointF A5f(int i2) {
        if (A1T() == 0) {
            return null;
        }
        int i3 = (i2 < A1o(A20(0))) != this.A05 ? -1 : 1;
        int i4 = this.A00;
        int firstChildPos = A0G[0].length();
        if (firstChildPos == 7) {
            throw new RuntimeException();
        }
        A0G[5] = "5EjIyJt0kzQOvAP28HqeuGPqaebz9kN";
        if (i4 == 0) {
            return new PointF(i3, 0.0f);
        }
        return new PointF(0.0f, i3);
    }
}

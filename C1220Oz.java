package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1220Oz {
    public static byte[] A0E;
    public static String[] A0F = {"xeNmsN5JKd3AA", "Z04P8T13CEqsnfEVcttKFEqj29GRXKUL", "lC6IfUxfJXSeS", "mqCbdzoESXNqi7TcuBtcGY3oRo12E4Pd", "NLwB4WZdcWvz5YN3eLjjOx3Ay2p6uDYK", "ZPMzBEU0DQA2C", "r1txEiQ0trD4b", "F2qoMedzc104itDVaFIeKDfHUX98ZJvI"};
    public P0 A00;
    public boolean A01;
    public boolean A02;
    public long A03;
    public C1220Oz A04;
    public RY A05 = RY.A06;
    public C1393Wj A06;
    public final InterfaceC1272Rl A07;
    public final Object A08;
    public final VF[] A09;
    public final InterfaceC1219Oy A0A;
    public final AbstractC1392Wi A0B;
    public final InterfaceC1222Pe[] A0C;
    public final boolean[] A0D;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        byte[] bArr = {94, 118, 119, 122, 114, 67, 118, 97, 122, 124, 119, 91, 124, 127, 119, 118, 97, 44, 25, 14, 21, 19, 24, 92, 14, 25, 16, 25, 29, 15, 25, 92, 26, 29, 21, 16, 25, 24, 82};
        String[] strArr = A0F;
        if (strArr[6].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[5] = "xrsRfx8FMqka3";
        strArr2[0] = "gzwWjpeZxHefO";
        A0E = bArr;
    }

    static {
        A04();
    }

    @MetaExoPlayerCustomization
    public C1220Oz(InterfaceC1222Pe[] interfaceC1222PeArr, long j, AbstractC1392Wi abstractC1392Wi, InterfaceC1396Wm interfaceC1396Wm, InterfaceC1345Uj interfaceC1345Uj, P0 p0, C1393Wj c1393Wj) {
        this.A0C = interfaceC1222PeArr;
        this.A03 = j - p0.A03;
        this.A0B = abstractC1392Wi;
        this.A08 = AbstractC1131Ln.A01(p0.A04.A04);
        this.A00 = p0;
        this.A06 = c1393Wj;
        this.A09 = new VF[interfaceC1222PeArr.length];
        this.A0D = new boolean[interfaceC1222PeArr.length];
        this.A0A = new C1294Sh(this, interfaceC1345Uj);
        this.A07 = A00(p0.A04, this.A0A, interfaceC1396Wm, p0.A03, p0.A01);
    }

    @MetaExoPlayerCustomization
    public static InterfaceC1272Rl A00(C1271Rk c1271Rk, InterfaceC1219Oy interfaceC1219Oy, InterfaceC1396Wm interfaceC1396Wm, long j, long j2) {
        InterfaceC1272Rl interfaceC1272RlA65 = interfaceC1219Oy.A65(c1271Rk, interfaceC1396Wm, j);
        if (j2 != C.TIME_UNSET) {
            return new C8t(interfaceC1272RlA65, true, 0L, j2);
        }
        return interfaceC1272RlA65;
    }

    private void A02() {
        if (!A08()) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            boolean rendererEnabled = this.A06.A00(i2);
            RA ra = this.A06.A04[i2];
            if (rendererEnabled && ra != null) {
                ra.A6W();
            }
        }
    }

    private void A03() {
        if (!A08()) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            boolean rendererEnabled = this.A06.A00(i2);
            RA ra = this.A06.A04[i2];
            if (rendererEnabled && ra != null) {
                ra.A6t();
            }
        }
    }

    @MetaExoPlayerCustomization
    public static void A05(InterfaceC1219Oy interfaceC1219Oy, InterfaceC1272Rl interfaceC1272Rl) {
        try {
            if (interfaceC1272Rl instanceof C8t) {
                interfaceC1219Oy.AIy(((C8t) interfaceC1272Rl).A05);
            } else {
                interfaceC1219Oy.AIy(interfaceC1272Rl);
            }
        } catch (RuntimeException e) {
            MV.A08(A01(0, 17, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), A01(17, 22, 25), e);
        }
    }

    private void A06(VF[] vfArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.A0C[i2].AA0() == -2 && this.A06.A00(i2)) {
                vfArr[i2] = new C1274Rn();
            }
        }
    }

    private void A07(VF[] vfArr) {
        int i2 = 0;
        while (true) {
            InterfaceC1222Pe[] interfaceC1222PeArr = this.A0C;
            String[] strArr = A0F;
            String str = strArr[3];
            String str2 = strArr[7];
            int iCharAt = str.charAt(12);
            int i3 = str2.charAt(12);
            if (iCharAt != i3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[1] = "e67iNPwlo2xMyItWeFWVrh6Sq5MD7b9N";
            strArr2[4] = "8j5sJWHYuA8HuIuKrszfSbVSyNbW6rIm";
            int i4 = interfaceC1222PeArr.length;
            if (i2 < i4) {
                int iAA0 = this.A0C[i2].AA0();
                String[] strArr3 = A0F;
                String str3 = strArr3[5];
                String str4 = strArr3[0];
                int length = str3.length();
                int i5 = str4.length();
                if (length != i5) {
                    throw new RuntimeException();
                }
                String[] strArr4 = A0F;
                strArr4[1] = "a5omIPsi53glrCjuYuliWX9X1uQjkwF7";
                strArr4[4] = "o4jjjRHo4L3CtOBwjjyvFJ2NYpv36dqm";
                if (iAA0 == -2) {
                    vfArr[i2] = null;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    private boolean A08() {
        return this.A04 == null;
    }

    public final long A09() {
        if (!this.A02) {
            return this.A00.A03;
        }
        long jA7i = this.A01 ? this.A07.A7i() : Long.MIN_VALUE;
        return jA7i == Long.MIN_VALUE ? this.A00.A00 : jA7i;
    }

    public final long A0A() {
        if (this.A02) {
            return this.A07.A9E();
        }
        return 0L;
    }

    public final long A0B() {
        return this.A03;
    }

    @MetaExoPlayerCustomization
    public final long A0C(long j) {
        return this.A07.A7g(j);
    }

    public final long A0D(long j) {
        return j - A0B();
    }

    public final long A0E(long j) {
        return A0B() + j;
    }

    public final long A0F(C1393Wj c1393Wj, long j, boolean z) {
        return A0G(c1393Wj, j, z, new boolean[this.A0C.length]);
    }

    public final long A0G(C1393Wj c1393Wj, long j, boolean z, boolean[] zArr) {
        int i2 = 0;
        while (true) {
            boolean z2 = false;
            if (i2 >= c1393Wj.A00) {
                break;
            }
            boolean[] zArr2 = this.A0D;
            if (!z && c1393Wj.A01(this.A06, i2)) {
                z2 = true;
            }
            zArr2[i2] = z2;
            i2++;
        }
        A07(this.A09);
        A02();
        this.A06 = c1393Wj;
        A03();
        long jAKR = this.A07.AKR(c1393Wj.A04, this.A0D, this.A09, zArr, j);
        A06(this.A09);
        this.A01 = false;
        for (int i3 = 0; i3 < this.A09.length; i3++) {
            if (this.A09[i3] != null) {
                AbstractC1131Ln.A08(c1393Wj.A00(i3));
                int iAA0 = this.A0C[i3].AA0();
                String[] strArr = A0F;
                if (strArr[5].length() != strArr[0].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0F;
                strArr2[5] = "SpfogtgHHCqG6";
                strArr2[0] = "WCRSsSXzpYDpA";
                if (iAA0 != -2) {
                    this.A01 = true;
                }
            } else {
                AbstractC1131Ln.A08(c1393Wj.A04[i3] == null);
            }
        }
        return jAKR;
    }

    @MetaExoPlayerCustomization
    public final long A0H(boolean z) {
        if (!z) {
            return this.A03;
        }
        return this.A00.A03 + this.A03;
    }

    public final C1220Oz A0I() {
        return this.A04;
    }

    public final RY A0J() {
        return this.A05;
    }

    public final C1393Wj A0K() {
        return this.A06;
    }

    public final C1393Wj A0L(float f, Timeline timeline) throws AnonymousClass96 {
        C1393Wj c1393WjA0b = this.A0B.A0b(this.A0C, A0J(), this.A00.A04, timeline);
        for (RA ra : c1393WjA0b.A04) {
            if (ra != null) {
                ra.AGO(f);
            }
        }
        return c1393WjA0b;
    }

    @MetaExoPlayerCustomization
    public final void A0M() {
        A02();
        A05(this.A0A, this.A07);
    }

    public final void A0N(float f, Timeline timeline) throws AnonymousClass96 {
        this.A02 = true;
        this.A05 = this.A07.A9z();
        long jA0F = A0F(A0L(f, timeline), this.A00.A03, false);
        this.A03 += this.A00.A03 - jA0F;
        this.A00 = this.A00.A00(jA0F);
    }

    public final void A0O(long j) {
        AbstractC1131Ln.A08(A08());
        this.A07.A5l(A0D(j));
    }

    public final void A0P(long j) {
        AbstractC1131Ln.A08(A08());
        if (this.A02) {
            this.A07.AIk(A0D(j));
        }
    }

    public final void A0Q(C1220Oz c1220Oz) {
        if (c1220Oz == this.A04) {
            return;
        }
        A02();
        this.A04 = c1220Oz;
        A03();
    }

    public final boolean A0R() {
        return this.A02 && (!this.A01 || this.A07.A7i() == Long.MIN_VALUE);
    }
}

package com.facebook.ads.redexgen.X;

import com.applovin.shadow.okio.Utf8;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1228Po extends AbstractC1463Zg {
    public static byte[] A06;
    public static String[] A07 = {"VXQzmafGpgtWhEkBLcCTQ3OOINcBIoFq", "Q5AhDM", "cCcAJxXI", "N5", "HRzWeWWLcDAAUqorlOIbyKZ5OoUiaA3G", "XJ", "WYSOyGJw2Wt", "4TFKrJ4oALacLHu9H2K32UZjEBwm9O"};
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final C1153Mk A04;
    public final C1153Mk A05;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 127);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{26, 37, 40, 41, 35, 108, 42, 35, 62, 33, 45, 56, 108, 34, 35, 56, 108, Utf8.REPLACEMENT_BYTE, 57, 60, 60, 35, 62, 56, 41, 40, 118, 108, 101, 122, 119, 118, 124, 60, 114, 101, 112};
    }

    static {
        A01();
    }

    public C1228Po(ZP zp) {
        super(zp);
        this.A05 = new C1153Mk(ZE.A03);
        this.A04 = new C1153Mk(4);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1463Zg
    public final boolean A0B(C1153Mk c1153Mk) throws C1229Pp {
        int iA0I = c1153Mk.A0I();
        int header = iA0I >> 4;
        int frameType = header & 15;
        int i2 = iA0I & 15;
        if (i2 == 7) {
            this.A00 = frameType;
            return frameType != 5;
        }
        throw new C1229Pp(A00(0, 28, 51) + i2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1463Zg
    public final boolean A0C(C1153Mk c1153Mk, long j) throws L9 {
        int iA0I = c1153Mk.A0I();
        long jA0D = j + (((long) c1153Mk.A0D()) * 1000);
        if (iA0I == 0 && !this.A02) {
            C1153Mk c1153Mk2 = new C1153Mk(new byte[c1153Mk.A07()]);
            c1153Mk.A0k(c1153Mk2.A0l(), 0, c1153Mk.A07());
            C1439Yh c1439YhA00 = C1439Yh.A00(c1153Mk2);
            this.A01 = c1439YhA00.A02;
            super.A00.A7E(new C1098Ke().A11(A00(28, 9, 108)).A0w(c1439YhA00.A04).A0r(c1439YhA00.A03).A0f(c1439YhA00.A01).A0Y(c1439YhA00.A00).A12(c1439YhA00.A05).A14());
            this.A02 = true;
            return false;
        }
        if (iA0I == 1) {
            boolean z = this.A02;
            String[] strArr = A07;
            if (strArr[5].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            A07[4] = "kazTvJC8QQO7VkcBkDWHPauriRsGawQM";
            if (z) {
                boolean z2 = this.A00 == 1;
                if (!this.A03 && !z2) {
                    return false;
                }
                byte[] bArrA0l = this.A04.A0l();
                bArrA0l[0] = 0;
                bArrA0l[1] = 0;
                bArrA0l[2] = 0;
                int i2 = 4 - this.A01;
                int i3 = 0;
                while (true) {
                    int iA07 = c1153Mk.A07();
                    String[] strArr2 = A07;
                    if (strArr2[5].length() == strArr2[3].length()) {
                        A07[2] = "eW229L4";
                        if (iA07 <= 0) {
                            break;
                        }
                        c1153Mk.A0k(this.A04.A0l(), i2, this.A01);
                        this.A04.A0f(0);
                        int packetType = this.A04.A0L();
                        this.A05.A0f(0);
                        super.A00.AK9(this.A05, 4);
                        super.A00.AK9(c1153Mk, packetType);
                        i3 = i3 + 4 + packetType;
                    } else {
                        A07[2] = "wZG7HldhCNqJ3oZTqOCPmxjXNK";
                        if (iA07 <= 0) {
                            break;
                        }
                        c1153Mk.A0k(this.A04.A0l(), i2, this.A01);
                        this.A04.A0f(0);
                        int packetType2 = this.A04.A0L();
                        this.A05.A0f(0);
                        super.A00.AK9(this.A05, 4);
                        super.A00.AK9(c1153Mk, packetType2);
                        i3 = i3 + 4 + packetType2;
                    }
                }
                super.A00.AKC(jA0D, z2 ? 1 : 0, i3, 0, null);
                this.A03 = true;
                return true;
            }
        }
        return false;
    }
}

package com.facebook.ads.redexgen.X;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1438Yg {
    public static byte[] A00;
    public static String[] A01 = {"imRiVJMXc4SZWZ3QF4KZhVfgmTG74Bx6", "TKTPIiZZWa9SThJfc", "A7KzpJx3Wk4oG2yt7ajGdVAH98sppej4", "IOrzIYYjcAtAJh", "0UHCQx5ZqnE0yq", "IZiHjia3uwt4n4b3PzA3ciBQItqIkJHo", "fER0trA7btID3ir", "lpP13lDDXmkolxPGNEllOpMJaT"};
    public static final int[] A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1437Yf A04(C1152Mj c1152Mj) {
        int iA04 = c1152Mj.A04(16);
        int iA05 = c1152Mj.A04(16);
        int i2 = 0 + 2 + 2;
        if (iA05 == 65535) {
            iA05 = c1152Mj.A04(24);
            i2 += 3;
        }
        int i3 = iA05 + i2;
        String[] strArr = A01;
        if (strArr[4].length() == strArr[3].length()) {
            A01[0] = "Gg6kPH8l";
            if (iA04 == 44097) {
                i3 += 2;
            }
            int iA06 = c1152Mj.A04(2);
            if (iA06 == 3) {
                iA06 += A00(c1152Mj, 2);
            }
            int iA07 = c1152Mj.A04(10);
            if (c1152Mj.A0H()) {
                int iA08 = c1152Mj.A04(3);
                String[] strArr2 = A01;
                if (strArr2[2].charAt(7) == strArr2[5].charAt(7)) {
                    String[] strArr3 = A01;
                    strArr3[4] = "ayuLqZobphgEmr";
                    strArr3[3] = "NfuHHN0k5dTWhX";
                    if (iA08 > 0) {
                        c1152Mj.A09(2);
                    }
                }
            }
            int i4 = c1152Mj.A0H() ? 48000 : 44100;
            int iA09 = c1152Mj.A04(4);
            int i5 = 0;
            if (i4 != 44100 || iA09 != 13) {
                if (i4 == 48000 && iA09 < A02.length) {
                    i5 = A02[iA09];
                    switch (iA07 % 5) {
                        case 1:
                        case 3:
                            if (iA09 == 3 || iA09 == 8) {
                                i5++;
                            }
                            break;
                        case 2:
                            if (iA09 == 8 || iA09 == 11) {
                                i5++;
                                if (A01[6].length() == 11) {
                                    throw new RuntimeException();
                                }
                                A01[7] = "8s5sCt1xBK7Wlyo4Q9R6ORZ54V";
                            }
                            break;
                        case 4:
                            if (iA09 == 3 || iA09 == 8 || iA09 == 11) {
                                i5++;
                            }
                            break;
                    }
                }
            } else {
                i5 = A02[iA09];
            }
            return new C1437Yf(iA06, 2, i4, i3, i5);
        }
        throw new RuntimeException();
    }

    public static String A05(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{-95, -75, -92, -87, -81, 111, -95, -93, 116};
    }

    static {
        A06();
        A02 = new int[]{2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, VttCssStyle.STYLE_HAS_SHADOW_WIDTH};
    }

    public static int A00(C1152Mj c1152Mj, int i2) {
        int i3 = 0;
        while (true) {
            int value = c1152Mj.A04(i2);
            int i4 = i3 + value;
            if (!c1152Mj.A0H()) {
                return i4;
            }
            i3 = (i4 + 1) << i2;
        }
    }

    public static int A01(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return A04(new C1152Mj(bArr)).A03;
    }

    public static int A02(byte[] bArr, int i2) {
        if (bArr.length < 7) {
            return -1;
        }
        int headerSize = bArr[2];
        int i3 = (headerSize & 255) << 8;
        int headerSize2 = bArr[3];
        int i4 = i3 | (headerSize2 & 255);
        int frameSize = 2 + 2;
        if (i4 == 65535) {
            int headerSize3 = bArr[4];
            int i5 = (headerSize3 & 255) << 16;
            int headerSize4 = bArr[5];
            int i6 = i5 | ((headerSize4 & 255) << 8);
            int headerSize5 = bArr[6];
            i4 = i6 | (headerSize5 & 255);
            frameSize += 3;
        }
        if (i2 == 44097) {
            frameSize += 2;
        }
        int i7 = i4 + frameSize;
        if (A01[1].length() == 3) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[4] = "iVzOvX0cBgopOX";
        strArr[3] = "PteoiuDwHidTEn";
        return i7;
    }

    public static VC A03(C1153Mk c1153Mk, String str, String str2, DrmInitData drmInitData) {
        c1153Mk.A0g(1);
        return new C1098Ke().A0y(str).A11(A05(0, 9, 40)).A0b(2).A0m(((c1153Mk.A0I() & 32) >> 5) == 1 ? 48000 : 44100).A0u(drmInitData).A10(str2).A14();
    }

    public static void A07(int i2, C1153Mk c1153Mk) {
        c1153Mk.A0d(7);
        byte[] bArrA0l = c1153Mk.A0l();
        bArrA0l[0] = -84;
        bArrA0l[1] = 64;
        bArrA0l[2] = -1;
        bArrA0l[3] = -1;
        bArrA0l[4] = (byte) ((i2 >> 16) & 255);
        bArrA0l[5] = (byte) ((i2 >> 8) & 255);
        bArrA0l[6] = (byte) (i2 & 255);
    }
}

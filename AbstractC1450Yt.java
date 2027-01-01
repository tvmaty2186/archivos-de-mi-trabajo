package com.facebook.ads.redexgen.X;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1450Yt {
    public static byte[] A00;
    public static String[] A01 = {"XD1VVcqNSBFJbwW6eHZsmBMHnupZn01K", "N1oSAR1IK", "3lVSFIQXYXjEQOPdqX0UeKbtKj53aBPQ", "aHeQsfUZHyw0JkmIGhjZxkVg5EpF", "gRNVicHale59LaAXZrmmSJnj5ElYjvrb", "a7fW6ld7vJRE7ntXdjWzxUPW8W6dKgcq", "BA3H9nXCXT8w4D4Bib1SSz39xArljIew", "zOC5JwQQuoKAyO9HRsx"};
    public static final int[] A02;
    public static final int[] A03;
    public static final int[] A04;

    public static String A05(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            int i6 = (bArrCopyOfRange[i5] - i4) - 26;
            if (A01[4].charAt(15) != 'X') {
                throw new RuntimeException();
            }
            A01[4] = "AJoXbhRQuybif1WXqT0ioUQAqPv2Quyv";
            bArrCopyOfRange[i5] = (byte) i6;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{-70, -50, -67, -62, -56, -120, -49, -57, -67, -121, -67, -51, -52};
    }

    static {
        A06();
        A02 = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        A03 = new int[]{-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
        A04 = new int[]{64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    }

    public static int A00(ByteBuffer byteBuffer) {
        int nblks;
        int iPosition = byteBuffer.position();
        int position = byteBuffer.get(iPosition);
        switch (position) {
            case -2:
                int position2 = iPosition + 5;
                int i2 = (byteBuffer.get(position2) & 1) << 6;
                int position3 = iPosition + 4;
                nblks = i2 | ((byteBuffer.get(position3) & 252) >> 2);
                break;
            case -1:
                int position4 = iPosition + 4;
                int i3 = (byteBuffer.get(position4) & 7) << 4;
                int position5 = iPosition + 7;
                nblks = i3 | ((byteBuffer.get(position5) & 60) >> 2);
                break;
            case 31:
                int position6 = iPosition + 5;
                int i4 = (byteBuffer.get(position6) & 7) << 4;
                int position7 = iPosition + 6;
                nblks = i4 | ((byteBuffer.get(position7) & 60) >> 2);
                break;
            default:
                int position8 = iPosition + 4;
                int i5 = (byteBuffer.get(position8) & 1) << 6;
                int position9 = iPosition + 5;
                nblks = i5 | ((byteBuffer.get(position9) & 252) >> 2);
                break;
        }
        int i6 = nblks + 1;
        String[] strArr = A01;
        String str = strArr[0];
        String str2 = strArr[6];
        int nblks2 = str.charAt(13);
        int position10 = str2.charAt(13);
        if (nblks2 == position10) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = "0PGqiVran1cRjQqCheO3Ah5n2J7tLg40";
        strArr2[6] = "TkdEi1fiF4is4vTW1kKg89pxvAF4cNNG";
        int position11 = i6 * 32;
        return position11;
    }

    public static int A01(byte[] bArr) {
        int i2;
        boolean z = false;
        switch (bArr[0]) {
            case -2:
                i2 = (((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4) | ((bArr[6] & 240) >> 4)) + 1;
                break;
            case -1:
                i2 = (((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4) | ((bArr[9] & 60) >> 2)) + 1;
                z = true;
                break;
            case 31:
                i2 = (((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4) | ((bArr[8] & 60) >> 2)) + 1;
                z = true;
                break;
            default:
                i2 = (((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4) | ((bArr[7] & 240) >> 4)) + 1;
                break;
        }
        return z ? (i2 * 16) / 14 : i2;
    }

    public static int A02(byte[] bArr) {
        int i2;
        switch (bArr[0]) {
            case -2:
                int nblks = bArr[5];
                i2 = ((nblks & 1) << 6) | ((bArr[4] & 252) >> 2);
                break;
            case -1:
                i2 = ((bArr[4] & 7) << 4) | ((bArr[7] & 60) >> 2);
                break;
            case 31:
                i2 = ((bArr[5] & 7) << 4) | ((bArr[6] & 60) >> 2);
                break;
            default:
                i2 = ((bArr[4] & 1) << 6) | ((bArr[5] & 252) >> 2);
                break;
        }
        int nblks2 = i2 + 1;
        return nblks2 * 32;
    }

    public static VC A03(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        int i2;
        C1152Mj c1152MjA04 = A04(bArr);
        c1152MjA04.A09(60);
        int amode = c1152MjA04.A04(6);
        int bitrate = A02[amode];
        int amode2 = c1152MjA04.A04(4);
        int rate = A03[amode2];
        int amode3 = c1152MjA04.A04(5);
        if (amode3 >= A04.length) {
            i2 = -1;
        } else {
            i2 = (A04[amode3] * 1000) / 2;
        }
        c1152MjA04.A09(10);
        int amode4 = c1152MjA04.A04(2);
        int amode5 = amode4 > 0 ? 1 : 0;
        return new C1098Ke().A0y(str).A11(A05(0, 13, 63)).A0a(i2).A0b(bitrate + amode5).A0m(rate).A0u(drmInitData).A10(str2).A14();
    }

    public static C1152Mj A04(byte[] bArr) {
        if (bArr[0] == 127) {
            return new C1152Mj(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (A08(bArrCopyOf)) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b = bArrCopyOf[i2];
                bArrCopyOf[i2] = bArrCopyOf[i2 + 1];
                bArrCopyOf[i2 + 1] = b;
            }
        }
        C1152Mj c1152Mj = new C1152Mj(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C1152Mj c1152Mj2 = new C1152Mj(bArrCopyOf);
            while (c1152Mj2.A01() >= 16) {
                c1152Mj2.A09(2);
                c1152Mj.A0B(c1152Mj2.A04(14), 14);
            }
        }
        c1152Mj.A0D(bArrCopyOf);
        return c1152Mj;
    }

    public static boolean A07(int i2) {
        return i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368;
    }

    public static boolean A08(byte[] bArr) {
        return bArr[0] == -2 || bArr[0] == -1;
    }
}

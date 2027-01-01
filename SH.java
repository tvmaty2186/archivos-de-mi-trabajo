package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import java.math.RoundingMode;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class SH implements R4 {
    public static String[] A06 = {"vVoc5jcdJe2LFOFlAirLALNERYvZ", "DPCZBvkIhTWcn2GI8rqdpX8BFDsy3eq4", "HiiLLUtP6tI8QxYT4tmnS0JrICDK6dk7", "fBHaVoXc674rH5GSwFfIC1ARKs84JuJK", "6OtP1Rm2JuYqTNiTJGDHmmDJE1qpGXzT", "gX0MsemDdUduU6ozFSe6nLCHbSkQOWJi", "oYgRL2moXUWAzw8fTfKC6KPOnPaR16wM", "iHkxWo"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;

    public SH(RE re) {
        this.A02 = re.A02;
        this.A01 = re.A01;
        this.A05 = re.A05;
        this.A04 = re.A04;
        this.A03 = re.A03;
        this.A00 = re.A00;
    }

    public static int A00(int i2) {
        switch (i2) {
            case 5:
                return 80000;
            case 6:
            case 18:
                if (A06[7].length() == 8) {
                    throw new RuntimeException();
                }
                A06[2] = "uPw02FGMQS2L9yJBYxI8Noq2zCvZ632B";
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return DefaultOggSeeker.MATCH_BYTE_RANGE;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            case 19:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
            case 20:
                return 63750;
        }
    }

    private final int A01(int i2) {
        int iA00 = A00(i2);
        int maxByteRate = this.A03;
        return AnonymousClass19.A02((((long) maxByteRate) * ((long) iA00)) / 1000000);
    }

    private final int A02(int i2, int i3) {
        int bufferSizeUs;
        int i4 = this.A04;
        if (i2 == 5) {
            int bufferSizeUs2 = this.A00;
            i4 *= bufferSizeUs2;
        }
        if (i3 != -1) {
            bufferSizeUs = C3E.A00(i3, 8, RoundingMode.CEILING);
        } else {
            bufferSizeUs = A00(i2);
        }
        return AnonymousClass19.A02((((long) i4) * ((long) bufferSizeUs)) / 1000000);
    }

    public static int A03(int i2, int i3, int i4) {
        return AnonymousClass19.A02(((((long) i2) * ((long) i3)) * ((long) i4)) / 1000000);
    }

    private final int A04(int i2, int i3, int i4) {
        int maxAppBufferSize = this.A05 * i2;
        int targetBufferSize = this.A02;
        int minAppBufferSize = A03(targetBufferSize, i3, i4);
        int targetBufferSize2 = this.A01;
        return N1.A07(maxAppBufferSize, minAppBufferSize, A03(targetBufferSize2, i3, i4));
    }

    private final int A05(int i2, int i3, int i4, int i5, int i6, int i7) {
        switch (i4) {
            case 0:
                return A04(i2, i6, i5);
            case 1:
                return A01(i3);
            case 2:
                return A02(i3, i7);
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // com.facebook.ads.redexgen.X.R4
    public final int A7f(int i2, int i3, int i4, int i5, int i6, int i7, double d) {
        int bufferSize = A05(i2, i3, i4, i5, i6, i7);
        return (((Math.max(i2, (int) (((double) bufferSize) * d)) + i5) - 1) / i5) * i5;
    }
}

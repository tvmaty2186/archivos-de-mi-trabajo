package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public abstract class AbstractC1524ag {
    public static byte[] A01;

    @MetaExoPlayerCustomization
    public static final int A02;
    public final int A00;

    public static String A05(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A01 = new byte[]{52, 33, 32, 108};
    }

    static {
        A06();
        A02 = N1.A0D(A05(0, 4, 37));
    }

    public AbstractC1524ag(int i2) {
        this.A00 = i2;
    }

    public static int A02(int i2) {
        return 16777215 & i2;
    }

    public static int A03(int i2) {
        return (i2 >> 24) & 255;
    }

    public static String A04(int i2) {
        return A05(0, 0, 17) + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255));
    }

    public String toString() {
        return A04(this.A00);
    }
}

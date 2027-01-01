package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class Lv {
    public static byte[] A00;
    public static final byte[] A01;
    public static final String[] A02;

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 62);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{-115, -124, -113, -111, -73, -32, -109, -101, 22, 43, 24, -26, -29, -38, -27, -25, 13, -38, -27, -25, 13, -38, -27, -25, 13, 21, 35, 16, -34, -37, -46, 32, -46, 17, -37, -46, 5, -37, -46, 16, -46, 17};
    }

    static {
        A05();
        A01 = new byte[]{0, 0, 0, 1};
        A02 = new String[]{A02(0, 0, 67), A02(5, 1, 97), A02(6, 1, 19), A02(7, 1, 26)};
    }

    public static Pair<Integer, Integer> A00(byte[] bArr) {
        C1153Mk c1153Mk = new C1153Mk(bArr);
        c1153Mk.A0f(9);
        int sampleRate = c1153Mk.A0I();
        c1153Mk.A0f(20);
        return Pair.create(Integer.valueOf(c1153Mk.A0L()), Integer.valueOf(sampleRate));
    }

    public static String A01(int i2, int i3, int i4) {
        return String.format(A02(8, 17, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static String A03(int i2, boolean z, int i3, int i4, int[] iArr, int i5) {
        StringBuilder sb = new StringBuilder(N1.A0n(A02(25, 17, 111), A02[i2], Integer.valueOf(i3), Integer.valueOf(i4), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i5)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i6 = 0; i6 < length; i6++) {
            sb.append(String.format(A02(0, 5, 33), Integer.valueOf(iArr[i6])));
        }
        return sb.toString();
    }

    public static List<byte[]> A04(boolean z) {
        byte[] bArr = new byte[1];
        if (z) {
            bArr[0] = 1;
        } else {
            bArr[0] = 0;
        }
        return Collections.singletonList(bArr);
    }

    public static boolean A06(List<byte[]> initializationData) {
        return initializationData.size() == 1 && initializationData.get(0).length == 1 && initializationData.get(0)[0] == 1;
    }

    public static byte[] A07(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[A01.length + i3];
        byte[] bArr3 = A01;
        byte[] nalUnit = A01;
        System.arraycopy(bArr3, 0, bArr2, 0, nalUnit.length);
        byte[] nalUnit2 = A01;
        System.arraycopy(bArr, i2, bArr2, nalUnit2.length, i3);
        return bArr2;
    }
}

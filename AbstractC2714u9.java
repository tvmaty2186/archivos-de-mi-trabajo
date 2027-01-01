package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.u9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class AbstractC2714u9 {
    public static byte[] A00;
    public static String[] A01 = {"9766QmI7GpgX53tkmMgs3wOhfalm", "jFzMZORvcmcNWTFWI7X1zB6g6", "HaOkDAN9Ib", "TzBdWvKXpojw9qkUfTAfiC3s7GvkX", "4sLwUUcBr8vq2yQ7ppMDNrhtIEp45yU", "CHCVxIC1D6S", "IbsDsuiIpDZ5QuQUlwls8N", "gieggNMTQJptfRnARSxqjUbkYMxH"};

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            int i6 = (bArrCopyOfRange[i5] - i4) - 115;
            if (A01[5].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[7] = "PyqOed2wcwdrI4SnXqFGQ6yTxny9";
            strArr[0] = "ayXSggX4OKfseoUHhaELz0kEcXXh";
            bArrCopyOfRange[i5] = (byte) i6;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{10, 11, 18, 15, 19, 15, 26, 11, 24};
    }

    static {
        A02();
    }

    public static /* synthetic */ String A01(CharSequence charSequence, CharSequence[] charSequenceArr) {
        if (charSequence == null) {
            throw new NullPointerException(A00(0, 9, 51));
        }
        StringBuilder sb = new StringBuilder();
        if (charSequenceArr.length > 0) {
            sb.append(charSequenceArr[0]);
            for (int i2 = 1; i2 < charSequenceArr.length; i2++) {
                sb.append(charSequence);
                sb.append(charSequenceArr[i2]);
            }
        }
        return sb.toString();
    }
}

package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9W, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public final class C9W extends AbstractC1363Vc<Comparable<?>> implements Serializable {
    public static byte[] A00;
    public static final C9W A01;
    public static final long serialVersionUID = 0;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{68, 121, 111, 110, 121, 98, 101, 108, 37, 101, 106, 127, 126, 121, 106, 103, 35, 34, 37, 121, 110, 125, 110, 121, 120, 110, 35, 34};
    }

    static {
        A02();
        A01 = new C9W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC1363Vc, java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(Comparable<?> left, Comparable<?> right) {
        AbstractC1404Wu.A04(left);
        if (left == right) {
            return 0;
        }
        return right.compareTo(left);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1363Vc
    public final <S extends Comparable<?>> AbstractC1363Vc<S> A06() {
        return AbstractC1363Vc.A03();
    }

    public final String toString() {
        return A01(0, 28, 51);
    }
}

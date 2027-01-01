package com.facebook.ads.redexgen.X;

import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1454Yx {
    public static int A00(Q9 q9, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        while (i4 < i3) {
            int totalBytesPeeked = i3 - i4;
            int bytesPeeked = q9.AI5(bArr, i2 + i4, totalBytesPeeked);
            if (bytesPeeked == -1) {
                break;
            }
            i4 += bytesPeeked;
        }
        return i4;
    }

    @Pure
    public static void A01(boolean z, String str) throws L9 {
        if (z) {
        } else {
            throw L9.A01(str, null);
        }
    }

    public static boolean A02(Q9 q9, int i2) throws IOException {
        try {
            q9.ALL(i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean A03(Q9 q9, byte[] bArr, int i2, int i3) throws IOException {
        try {
            q9.readFully(bArr, i2, i3);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean A04(Q9 q9, byte[] bArr, int i2, int i3, boolean z) throws IOException {
        try {
            return q9.AI7(bArr, i2, i3, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }
}

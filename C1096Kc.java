package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1096Kc {
    public final SparseBooleanArray A00;

    public C1096Kc(SparseBooleanArray sparseBooleanArray) {
        this.A00 = sparseBooleanArray;
    }

    public final int A00() {
        return this.A00.size();
    }

    public final int A01(int i2) {
        AbstractC1131Ln.A00(i2, 0, A00());
        return this.A00.keyAt(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1096Kc)) {
            return false;
        }
        C1096Kc c1096Kc = (C1096Kc) obj;
        if (N1.A02 < 24) {
            if (A00() != c1096Kc.A00()) {
                return false;
            }
            for (int i2 = 0; i2 < A00(); i2++) {
                if (A01(i2) != c1096Kc.A01(i2)) {
                    return false;
                }
            }
            return true;
        }
        return this.A00.equals(c1096Kc.A00);
    }

    public final int hashCode() {
        if (N1.A02 < 24) {
            int i2 = A00();
            for (int i3 = 0; i3 < hashCode; i3++) {
                int hashCode = A01(i3);
                i2 = (i2 * 31) + hashCode;
            }
            return i2;
        }
        return this.A00.hashCode();
    }
}

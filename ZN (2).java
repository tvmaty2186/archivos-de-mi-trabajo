package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ZN {
    public final int A00;
    public final int A01;
    public final int A02;
    public final byte[] A03;

    public ZN(int i2, byte[] bArr, int i3, int i4) {
        this.A01 = i2;
        this.A03 = bArr;
        this.A02 = i3;
        this.A00 = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ZN zn = (ZN) obj;
        if (this.A01 == zn.A01 && this.A02 == zn.A02 && this.A00 == zn.A00 && Arrays.equals(this.A03, zn.A03)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A01;
        int i2 = result * 31;
        int result2 = Arrays.hashCode(this.A03);
        int result3 = (((i2 + result2) * 31) + this.A02) * 31;
        int result4 = this.A00;
        return result3 + result4;
    }
}

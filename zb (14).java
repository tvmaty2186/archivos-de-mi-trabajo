package com.bytedance.sdk.openadsdk.tn;

import defpackage.k5c;
import defpackage.zg0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class zb {
    private int[] dj;
    private int sya;
    private int ycx;
    private int zb;

    public zb(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            zg0.p("Both dimensions must be greater than 0");
            throw null;
        }
        this.ycx = i2;
        this.zb = i3;
        int i4 = (i2 + 31) / 32;
        this.sya = i4;
        this.dj = new int[i4 * i3];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof zb)) {
            return false;
        }
        zb zbVar = (zb) obj;
        return this.ycx == zbVar.ycx && this.zb == zbVar.zb && this.sya == zbVar.sya && Arrays.equals(this.dj, zbVar.dj);
    }

    public int hashCode() {
        int i2 = this.ycx;
        return Arrays.hashCode(this.dj) + ((((k5c.b(i2, 31, i2, 31) + this.zb) * 31) + this.sya) * 31);
    }

    public void ycx(int i2, int i3, int i4, int i5) {
        if (i3 < 0 || i2 < 0) {
            zg0.p("Left and top must be nonnegative");
            return;
        }
        if (i5 <= 0 || i4 <= 0) {
            zg0.p("Height and width must be at least 1");
            return;
        }
        int i6 = i4 + i2;
        int i7 = i5 + i3;
        if (i7 > this.zb || i6 > this.ycx) {
            zg0.p("The region must fit inside the matrix");
            return;
        }
        while (i3 < i7) {
            int i8 = this.sya * i3;
            for (int i9 = i2; i9 < i6; i9++) {
                int[] iArr = this.dj;
                int i10 = (i9 / 32) + i8;
                iArr[i10] = iArr[i10] | (1 << (i9 & 31));
            }
            i3++;
        }
    }

    public boolean ycx(int i2, int i3) {
        return ((this.dj[(i2 / 32) + (i3 * this.sya)] >>> (i2 & 31)) & 1) != 0;
    }
}

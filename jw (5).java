package com.bytedance.sdk.openadsdk.tn;

import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class jw {
    public static final jw ycx = new jw(285, 256, 0);
    private final jc dj;
    private final int lt;
    private final int lud;
    private final int[] sya;
    private final int[] zb;

    public jw(int i2, int i3, int i4) {
        this.lud = i3;
        this.lt = i4;
        this.zb = new int[i3];
        this.sya = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.zb[i6] = i5;
            i5 *= 2;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.sya[this.zb[i7]] = i7;
        }
        this.dj = new jc(this, new int[]{0});
    }

    public int sya(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.zb;
        int[] iArr2 = this.sya;
        return iArr[(iArr2[i2] + iArr2[i3]) % (this.lud - 1)];
    }

    public jc ycx(int i2, int i3) {
        if (i2 < 0) {
            gx8.c();
            return null;
        }
        if (i3 == 0) {
            return this.dj;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new jc(this, iArr);
    }

    public int zb(int i2) {
        if (i2 != 0) {
            return this.zb[(this.lud - this.sya[i2]) - 1];
        }
        throw new ArithmeticException();
    }

    public static int zb(int i2, int i3) {
        return i2 ^ i3;
    }

    public int zb() {
        return this.lt;
    }

    public jc ycx() {
        return this.dj;
    }

    public int ycx(int i2) {
        return this.zb[i2];
    }
}

package com.bytedance.sdk.openadsdk.tn;

import defpackage.zg0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ycx {
    private static final int[] ycx = new int[0];
    private int sya = 0;
    private int[] zb = ycx;

    private static int[] sya(int i2) {
        return new int[(i2 + 31) / 32];
    }

    private void zb(int i2) {
        if (i2 > this.zb.length * 32) {
            int[] iArrSya = sya((int) Math.ceil(i2 / 0.75f));
            int[] iArr = this.zb;
            System.arraycopy(iArr, 0, iArrSya, 0, iArr.length);
            this.zb = iArrSya;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ycx)) {
            return false;
        }
        ycx ycxVar = (ycx) obj;
        return this.sya == ycxVar.sya && Arrays.equals(this.zb, ycxVar.zb);
    }

    public int hashCode() {
        return Arrays.hashCode(this.zb) + (this.sya * 31);
    }

    public void ycx(int i2, int i3) {
        if (i3 < 0 || i3 > 32) {
            zg0.p("Num bits must be between 0 and 32");
            return;
        }
        int i4 = this.sya;
        zb(i4 + i3);
        for (int i5 = i3 - 1; i5 >= 0; i5--) {
            if (((1 << i5) & i2) != 0) {
                int[] iArr = this.zb;
                int i6 = i4 / 32;
                iArr[i6] = iArr[i6] | (1 << (i4 & 31));
            }
            i4++;
        }
        this.sya = i4;
    }

    public int zb() {
        return (this.sya + 7) / 8;
    }

    public void zb(ycx ycxVar) {
        if (this.sya != ycxVar.sya) {
            zg0.p("Sizes don't match");
            return;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.zb;
            if (i2 >= iArr.length) {
                return;
            }
            iArr[i2] = iArr[i2] ^ ycxVar.zb[i2];
            i2++;
        }
    }

    public boolean ycx(int i2) {
        return (this.zb[i2 / 32] & (1 << (i2 & 31))) != 0;
    }

    public void ycx(boolean z) {
        zb(this.sya + 1);
        if (z) {
            int[] iArr = this.zb;
            int i2 = this.sya;
            int i3 = i2 / 32;
            iArr[i3] = (1 << (i2 & 31)) | iArr[i3];
        }
        this.sya++;
    }

    public int ycx() {
        return this.sya;
    }

    public void ycx(ycx ycxVar) {
        int i2 = ycxVar.sya;
        zb(this.sya + i2);
        for (int i3 = 0; i3 < i2; i3++) {
            ycx(ycxVar.ycx(i3));
        }
    }

    public void ycx(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = 0;
            for (int i7 = 0; i7 < 8; i7++) {
                if (ycx(i2)) {
                    i6 |= 1 << (7 - i7);
                }
                i2++;
            }
            bArr[i3 + i5] = (byte) i6;
        }
    }
}

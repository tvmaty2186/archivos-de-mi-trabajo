package com.bytedance.sdk.openadsdk.tn;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class sya {
    private final int sya;
    private final byte[][] ycx;
    private final int zb;

    public sya(int i2, int i3) {
        this.ycx = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, i2);
        this.zb = i2;
        this.sya = i3;
    }

    public byte[][] sya() {
        return this.ycx;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.zb * 2 * this.sya) + 2);
        for (int i2 = 0; i2 < this.sya; i2++) {
            byte[] bArr = this.ycx[i2];
            for (int i3 = 0; i3 < this.zb; i3++) {
                byte b = bArr[i3];
                if (b == 0) {
                    sb.append(" 0");
                } else if (b != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public void ycx(byte b) {
        for (byte[] bArr : this.ycx) {
            Arrays.fill(bArr, b);
        }
    }

    public int zb() {
        return this.zb;
    }

    public byte ycx(int i2, int i3) {
        return this.ycx[i3][i2];
    }

    public void ycx(int i2, int i3, int i4) {
        this.ycx[i3][i2] = (byte) i4;
    }

    public void ycx(int i2, int i3, boolean z) {
        this.ycx[i3][i2] = z ? (byte) 1 : (byte) 0;
    }

    public int ycx() {
        return this.sya;
    }
}

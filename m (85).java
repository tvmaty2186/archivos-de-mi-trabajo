package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m {
    private int a;
    private final int[] b = new int[10];

    public void a(m mVar) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (mVar.d(i2)) {
                a(i2, mVar.a(i2));
            }
        }
    }

    public int b() {
        if ((this.a & 2) != 0) {
            return this.b[1];
        }
        return -1;
    }

    public int c() {
        if ((this.a & 128) != 0) {
            return this.b[7];
        }
        return 65535;
    }

    public boolean d(int i2) {
        return (this.a & (1 << i2)) != 0;
    }

    public int d() {
        return Integer.bitCount(this.a);
    }

    public int b(int i2) {
        return (this.a & 16) != 0 ? this.b[4] : i2;
    }

    public int c(int i2) {
        return (this.a & 32) != 0 ? this.b[5] : i2;
    }

    public m a(int i2, int i3) {
        if (i2 >= 0) {
            int[] iArr = this.b;
            if (i2 < iArr.length) {
                this.a = (1 << i2) | this.a;
                iArr[i2] = i3;
            }
        }
        return this;
    }

    public int a(int i2) {
        return this.b[i2];
    }

    public void a() {
        this.a = 0;
        Arrays.fill(this.b, 0);
    }
}

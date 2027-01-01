package com.bytedance.sdk.openadsdk.wie;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public static int dj = 2;
    public static int lud = 3;
    public static int sya = 1;
    public static int ycx = -1;
    public static int zb;
    private int lt = ycx;
    private long ul = 0;
    private long fby = 0;
    private final List<sya> jw = new ArrayList();
    private long jc = 0;

    public void dj(long j) {
        int i2 = this.lt;
        if (i2 == ycx || i2 != dj) {
            return;
        }
        this.lt = sya;
        this.jw.add(new sya(this.jc, j));
        this.jc = 0L;
    }

    public void sya(long j) {
        int i2;
        int i3 = this.lt;
        if (i3 == ycx || i3 == (i2 = dj) || i3 == lud) {
            return;
        }
        this.lt = i2;
        this.jc = j;
    }

    public long ycx(long j, long j2) {
        long j3;
        long j4;
        long j5;
        long jZb;
        long j6 = this.fby;
        if (j6 != 0 && j > j6) {
            return 0L;
        }
        int i2 = 0;
        for (sya syaVar : this.jw) {
            if (syaVar.zb() > j) {
                if (j < syaVar.ycx()) {
                    j5 = i2;
                    jZb = syaVar.zb() - syaVar.ycx();
                } else {
                    j5 = i2;
                    jZb = syaVar.zb() - j;
                }
                i2 = (int) (jZb + j5);
            }
        }
        long j7 = this.ul;
        long j8 = this.jc;
        if (j7 < j) {
            if (j8 != 0) {
                if (j8 <= j) {
                    return 0L;
                }
                j4 = j8 - j;
                return j4 - ((long) i2);
            }
            long j9 = this.fby;
            if (j9 != 0) {
                return (j9 - j) - ((long) i2);
            }
            j3 = j2 - j;
            return j3 - ((long) i2);
        }
        if (j8 != 0) {
            if (j8 <= j7) {
                return 0L;
            }
            j4 = j8 - j7;
            return j4 - ((long) i2);
        }
        long j10 = this.fby;
        if (j10 != 0) {
            return (j10 - j7) - ((long) i2);
        }
        j3 = j2 - j7;
        return j3 - ((long) i2);
    }

    public void zb(long j) {
        int i2;
        int i3 = this.lt;
        if (i3 == ycx || i3 == (i2 = lud)) {
            return;
        }
        this.lt = i2;
        this.fby = j;
    }

    public void ycx(long j) {
        this.lt = zb;
        this.ul = j;
    }

    public int ycx() {
        return this.lt;
    }
}

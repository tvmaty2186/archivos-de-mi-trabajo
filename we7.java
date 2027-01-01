package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class we7 {
    public float c;
    public float d;
    public int a = Integer.MIN_VALUE;
    public int b = Integer.MIN_VALUE;
    public long e = -11;

    public final boolean a(int i2, int i3) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.e;
        boolean z = (jUptimeMillis - j <= 10 && this.a == i2 && this.b == i3) ? false : true;
        if (jUptimeMillis - j != 0) {
            this.c = (i2 - this.a) / (jUptimeMillis - j);
            this.d = (i3 - this.b) / (jUptimeMillis - j);
        }
        this.e = jUptimeMillis;
        this.a = i2;
        this.b = i3;
        return z;
    }
}

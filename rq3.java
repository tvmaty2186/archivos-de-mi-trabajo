package defpackage;

import android.os.SystemClock;
import android.view.animation.AccelerateDecelerateInterpolator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rq3 {
    public float c;
    public float d;
    public float e;
    public long f;
    public boolean b = true;
    public long g = 250;
    public final AccelerateDecelerateInterpolator a = new AccelerateDecelerateInterpolator();

    public final void a() {
        if (this.b) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f;
        long j = this.g;
        if (jElapsedRealtime >= j) {
            this.b = true;
            this.e = this.d;
        } else {
            float interpolation = this.a.getInterpolation(jElapsedRealtime / j);
            float f = this.c;
            this.e = y02.a(this.d, f, interpolation, f);
        }
    }
}

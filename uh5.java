package defpackage;

import android.os.SystemClock;
import com.facebook.react.modules.core.JavaTimerManager;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class uh5 implements Runnable {
    public final long a;
    public volatile boolean b;
    public final /* synthetic */ JavaTimerManager c;

    public uh5(JavaTimerManager javaTimerManager, long j) {
        this.c = javaTimerManager;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        if (this.b) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - (this.a / 1000000);
        long jCurrentTimeMillis = System.currentTimeMillis() - jUptimeMillis;
        if (16.666666f - jUptimeMillis < 1.0f) {
            return;
        }
        JavaTimerManager javaTimerManager = this.c;
        synchronized (javaTimerManager.f) {
            z = javaTimerManager.o;
            Unit unit = Unit.a;
        }
        if (z) {
            this.c.b.callIdleCallbacks(jCurrentTimeMillis);
        }
        this.c.l = null;
    }
}

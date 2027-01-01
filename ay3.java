package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ay3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ by3 b;

    public /* synthetic */ ay3(by3 by3Var, int i2) {
        this.a = i2;
        this.b = by3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        by3 by3Var = this.b;
        switch (i2) {
            case 0:
                ViewParent parent = by3Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                by3Var.a();
                View view = by3Var.d;
                if (view.isEnabled() && !view.isLongClickable() && by3Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    by3Var.g = true;
                    break;
                }
                break;
        }
    }
}

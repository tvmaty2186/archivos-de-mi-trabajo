package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sk4 {
    public float a;
    public float b;
    public Object c;

    public void a(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (((VelocityTracker) this.c) == null) {
            this.c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = (VelocityTracker) this.c;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
            int action = motionEvent.getAction() & 255;
            if (action == 1 || action == 3) {
                velocityTracker.computeCurrentVelocity(1);
                this.a = velocityTracker.getXVelocity();
                this.b = velocityTracker.getYVelocity();
                velocityTracker.recycle();
                this.c = null;
            }
        }
    }
}

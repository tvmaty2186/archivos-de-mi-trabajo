package defpackage;

import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qqb extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public volatile long b;
    public volatile Point c;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        motionEvent.getClass();
        this.a = true;
        this.b = System.currentTimeMillis();
        this.c = !(motionEvent.getSource() == 2) ? new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) : null;
        return super.onSingleTapUp(motionEvent);
    }
}

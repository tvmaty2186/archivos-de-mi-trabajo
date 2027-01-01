package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qe5 implements qp8 {
    public final /* synthetic */ we5 a;

    public qe5(we5 we5Var) {
        this.a = we5Var;
    }

    @Override // defpackage.qp8
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        we5 we5Var = this.a;
        c6 c6Var = we5Var.r;
        ((GestureDetector) we5Var.w.b).onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = we5Var.s;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (we5Var.l == -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int iFindPointerIndex = motionEvent.findPointerIndex(we5Var.l);
        if (iFindPointerIndex >= 0 && we5Var.c == null && actionMasked == 2 && we5Var.n != 2) {
            we5Var.m.getClass();
        }
        c0 c0Var = we5Var.c;
        if (c0Var == null) {
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (iFindPointerIndex >= 0) {
                    we5Var.n(motionEvent, we5Var.o, iFindPointerIndex);
                    we5Var.l(c0Var);
                    we5Var.q.removeCallbacks(c6Var);
                    c6Var.run();
                    we5Var.q.invalidate();
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex) == we5Var.l) {
                    we5Var.l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    we5Var.n(motionEvent, we5Var.o, actionIndex);
                    return;
                }
                return;
            }
            VelocityTracker velocityTracker2 = we5Var.s;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        }
        we5Var.m(null, 0);
        we5Var.l = -1;
    }

    @Override // defpackage.qp8
    public final boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        we5 we5Var = this.a;
        bqa bqaVar = we5Var.m;
        ((GestureDetector) we5Var.w.b).onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        re5 re5Var = null;
        if (actionMasked == 0) {
            we5Var.l = motionEvent.getPointerId(0);
            we5Var.d = motionEvent.getX();
            we5Var.e = motionEvent.getY();
            VelocityTracker velocityTracker = we5Var.s;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            we5Var.s = VelocityTracker.obtain();
            if (we5Var.c == null) {
                ArrayList arrayList = we5Var.p;
                if (!arrayList.isEmpty()) {
                    View viewI = we5Var.i(motionEvent);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        re5 re5Var2 = (re5) arrayList.get(size);
                        if (re5Var2.e.itemView == viewI) {
                            re5Var = re5Var2;
                            break;
                        }
                    }
                }
                if (re5Var != null) {
                    c0 c0Var = re5Var.e;
                    we5Var.d -= re5Var.f4041i;
                    we5Var.e -= re5Var.j;
                    we5Var.h(c0Var, true);
                    if (we5Var.a.remove(c0Var.itemView)) {
                        bqaVar.e(we5Var.q, c0Var);
                    }
                    we5Var.m(c0Var, re5Var.f);
                    we5Var.n(motionEvent, we5Var.o, 0);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            we5Var.l = -1;
            we5Var.m(null, 0);
        } else {
            int i2 = we5Var.l;
            if (i2 != -1 && motionEvent.findPointerIndex(i2) >= 0 && we5Var.c == null && actionMasked == 2 && we5Var.n != 2) {
                bqaVar.getClass();
            }
        }
        VelocityTracker velocityTracker2 = we5Var.s;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return we5Var.c != null;
    }

    @Override // defpackage.qp8
    public final void e(boolean z) {
        if (z) {
            this.a.m(null, 0);
        }
    }
}

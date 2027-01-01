package defpackage;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ii7 implements gi7 {
    public final float a = 3.0f;
    public final float b = 1.0f;
    public final tk4 c;
    public int d;
    public final /* synthetic */ uk4 e;

    public ii7(uk4 uk4Var) {
        this.e = uk4Var;
        this.c = uk4Var.a();
    }

    @Override // defpackage.gi7
    public final int f() {
        return this.d;
    }

    @Override // defpackage.gi7
    public final boolean g() {
        uk4 uk4Var = this.e;
        fi7 fi7Var = uk4Var.e;
        gi7 gi7Var = uk4Var.f;
        uk4Var.f = fi7Var;
        fi7Var.b(gi7Var);
        return false;
    }

    @Override // defpackage.gi7
    public final boolean l(MotionEvent motionEvent) {
        uk4 uk4Var = this.e;
        hi7 hi7Var = uk4Var.a;
        if (hi7Var.a != motionEvent.getPointerId(0)) {
            fi7 fi7Var = uk4Var.e;
            gi7 gi7Var = uk4Var.f;
            uk4Var.f = fi7Var;
            fi7Var.b(gi7Var);
            return true;
        }
        RecyclerView recyclerView = (RecyclerView) uk4Var.b.b;
        tk4 tk4Var = this.c;
        if (!tk4Var.a(recyclerView, motionEvent)) {
            return true;
        }
        float f = tk4Var.b;
        boolean z = tk4Var.c;
        boolean z2 = hi7Var.c;
        float f2 = f / (z == z2 ? this.a : this.b);
        float f3 = tk4Var.a + f2;
        if ((!z2 || z || f3 > hi7Var.b) && (z2 || !z || f3 < hi7Var.b)) {
            if (recyclerView.getParent() != null) {
                recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
            }
            long eventTime = motionEvent.getEventTime() - motionEvent.getHistoricalEventTime(0);
            if (eventTime > 0) {
                uk4Var.f4297h = f2 / eventTime;
            }
            recyclerView.setTranslationX(f3);
            return true;
        }
        float f4 = hi7Var.b;
        recyclerView.setTranslationX(f4);
        motionEvent.offsetLocation(f4 - motionEvent.getX(0), 0.0f);
        ah6 ah6Var = uk4Var.c;
        gi7 gi7Var2 = uk4Var.f;
        uk4Var.f = ah6Var;
        ah6Var.A(gi7Var2);
        return true;
    }
}

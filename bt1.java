package defpackage;

import com.newleaf.app.android.victor.manager.d;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bt1 {
    public final int a;
    public final Lazy b = a.b(new qd0(this, 26));
    public Timer c;
    public at1 d;

    public bt1(int i2) {
        this.a = i2;
    }

    public static final void a(bt1 bt1Var) {
        if (((d) bt1Var.b.getValue()).hasObservers()) {
            return;
        }
        ct1.a.B().remove(Integer.valueOf(bt1Var.a));
        Timer timer = bt1Var.c;
        if (timer != null) {
            timer.cancel();
        }
        bt1Var.c = null;
        at1 at1Var = bt1Var.d;
        if (at1Var != null) {
            at1Var.cancel();
        }
        bt1Var.d = null;
    }

    public final void b(ds5 ds5Var, long j, jc7 jc7Var) {
        ds5Var.getClass();
        jc7Var.getClass();
        Lazy lazy = this.b;
        ((d) lazy.getValue()).observe(ds5Var, jc7Var);
        if (((d) lazy.getValue()).hasObservers() && this.c == null) {
            this.c = new Timer();
            this.d = new at1(this, 0);
            Timer timer = this.c;
            timer.getClass();
            timer.schedule(this.d, j, this.a);
        }
    }

    public final void c(ds5 ds5Var, jc7 jc7Var) {
        ds5Var.getClass();
        jc7Var.getClass();
        b(ds5Var, 0L, jc7Var);
    }

    public final void d(jc7 jc7Var) {
        jc7Var.getClass();
        ((d) this.b.getValue()).removeObserver(jc7Var);
    }
}

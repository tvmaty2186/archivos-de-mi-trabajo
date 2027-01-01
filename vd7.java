package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vd7 {
    public boolean a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public Function0 c;

    public vd7(boolean z) {
        this.a = z;
    }

    public abstract void b();

    public void c(fb0 fb0Var) {
        fb0Var.getClass();
    }

    public void d(fb0 fb0Var) {
        fb0Var.getClass();
    }

    public final void e() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((wz0) it.next()).cancel();
        }
    }

    public final void f(boolean z) {
        this.a = z;
        Function0 function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void a() {
    }
}

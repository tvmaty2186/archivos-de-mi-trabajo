package defpackage;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class bs5 {
    public final Function1 a;
    public final iy b;
    public long c;
    public boolean d;

    public bs5(Function1 function1) {
        function1.getClass();
        this.a = function1;
        this.b = new iy();
        this.c = -1L;
    }

    public final void a(long j, as5 as5Var) {
        as5 as5Var2;
        as5Var.getClass();
        synchronized (this) {
            if (j <= this.c) {
                return;
            }
            this.c = j;
            this.b.addLast(as5Var);
            if (this.d) {
                return;
            }
            this.d = true;
            Unit unit = Unit.a;
            while (true) {
                synchronized (this) {
                    if (this.b.isEmpty()) {
                        this.d = false;
                        return;
                    }
                    as5Var2 = (as5) this.b.removeFirst();
                }
                try {
                    px8 px8Var = Result.Companion;
                    this.a.invoke(as5Var2);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
            }
        }
    }
}

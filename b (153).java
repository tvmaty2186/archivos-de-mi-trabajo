package androidx.concurrent.futures;

import defpackage.ew8;
import defpackage.qy0;
import defpackage.ry0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public Object a;
    public ry0 b;
    public ew8 c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        ry0 ry0Var = this.b;
        if (ry0Var == null || !ry0Var.b.j(obj)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void b(Throwable th) {
        this.d = true;
        ry0 ry0Var = this.b;
        if (ry0Var == null || !ry0Var.b.k(th)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        ew8 ew8Var;
        ry0 ry0Var = this.b;
        if (ry0Var != null) {
            qy0 qy0Var = ry0Var.b;
            if (!qy0Var.isDone()) {
                final String str = "The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a;
                qy0Var.k(new Throwable(str) { // from class: androidx.concurrent.futures.CallbackToFutureAdapter$FutureGarbageCollectedException
                    @Override // java.lang.Throwable
                    public synchronized Throwable fillInStackTrace() {
                        return this;
                    }
                });
            }
        }
        if (this.d || (ew8Var = this.c) == null) {
            return;
        }
        ew8Var.j(null);
    }
}

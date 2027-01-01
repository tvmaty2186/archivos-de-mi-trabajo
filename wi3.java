package defpackage;

import java.security.AccessControlContext;
import java8.util.concurrent.b;
import java8.util.concurrent.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class wi3 extends Thread {
    public final c a;
    public final b b;

    public wi3(c cVar, ClassLoader classLoader, ThreadGroup threadGroup, AccessControlContext accessControlContext) {
        super(threadGroup, "aFJWorkerThread");
        super.setContextClassLoader(classLoader);
        e6a.e(this, accessControlContext);
        e6a.a(this);
        this.a = cVar;
        this.b = cVar.U(this);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        c cVar = this.a;
        b bVar = this.b;
        if (bVar.f3385h == null) {
            try {
                cVar.Y(bVar);
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            cVar.h(this, th);
        }
    }

    public void a() {
    }

    public wi3(c cVar, ClassLoader classLoader) {
        super("aFJWorkerThread");
        e6a.d(this, classLoader);
        this.a = cVar;
        this.b = cVar.U(this);
    }
}

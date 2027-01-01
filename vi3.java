package defpackage;

import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.ProtectionDomain;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class vi3 extends wi3 {
    public static final ThreadGroup c = (ThreadGroup) AccessController.doPrivileged(new oi3(1));
    public static final AccessControlContext d = new AccessControlContext(new ProtectionDomain[]{new ProtectionDomain(null, null)});

    @Override // defpackage.wi3
    public final void a() {
        e6a.a(this);
    }

    @Override // java.lang.Thread
    public final void setContextClassLoader(ClassLoader classLoader) {
        if (classLoader == null || ClassLoader.getSystemClassLoader() == classLoader) {
            return;
        }
        m53.i("setContextClassLoader");
    }

    @Override // java.lang.Thread
    public final void setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
    }
}

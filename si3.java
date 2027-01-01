package defpackage;

import java.security.AccessControlContext;
import java.security.AccessController;
import java8.util.concurrent.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class si3 implements ri3 {
    public static final AccessControlContext a = c.b(c.l, new RuntimePermission("enableContextClassLoaderOverride"), new RuntimePermission("modifyThreadGroup"), new RuntimePermission("getClassLoader"), new RuntimePermission("setContextClassLoader"));

    @Override // defpackage.ri3
    public final wi3 a(c cVar) {
        return (wi3) AccessController.doPrivileged(new pi3(cVar, 1), a);
    }
}

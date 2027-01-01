package defpackage;

import java.security.PrivilegedAction;
import java8.util.concurrent.c;
import org.apache.commons.logging.impl.SimpleLog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class pi3 implements PrivilegedAction {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pi3(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new wi3((c) obj, ClassLoader.getSystemClassLoader());
            case 1:
                return new vi3((c) obj, ClassLoader.getSystemClassLoader(), vi3.c, vi3.d);
            default:
                ClassLoader contextClassLoader = SimpleLog.getContextClassLoader();
                String str = (String) obj;
                return contextClassLoader != null ? contextClassLoader.getResourceAsStream(str) : ClassLoader.getSystemResourceAsStream(str);
        }
    }
}

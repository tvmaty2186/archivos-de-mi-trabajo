package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dn5 {
    public final gn5 a;
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final AtomicInteger c = new AtomicInteger(0);

    public dn5(gn5 gn5Var) {
        this.a = gn5Var;
    }

    public final void a(boolean z) {
        this.c.compareAndSet(0, z ? 1 : 2);
    }

    public final Boolean b() {
        int i2 = this.c.get();
        if (i2 == 1) {
            return Boolean.TRUE;
        }
        if (i2 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    public final boolean c() {
        return this.b.get() && ((Boolean) this.a.invoke()).booleanValue();
    }
}

package defpackage;

import androidx.core.util.Pools$SimplePool;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n38 extends Pools$SimplePool {
    public final Object c;

    public n38(int i2) {
        super(i2);
        this.c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, defpackage.l38
    public final boolean d(Object obj) {
        boolean zD;
        obj.getClass();
        synchronized (this.c) {
            zD = super.d(obj);
        }
        return zD;
    }

    @Override // androidx.core.util.Pools$SimplePool, defpackage.l38
    public final Object e() {
        Object objE;
        synchronized (this.c) {
            objE = super.e();
        }
        return objE;
    }
}

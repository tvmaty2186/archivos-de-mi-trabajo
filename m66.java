package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m66 extends WeakReference implements o66 {
    public final int a;

    public m66(ReferenceQueue referenceQueue, Object obj, int i2) {
        super(obj, referenceQueue);
        this.a = i2;
    }

    public o66 b() {
        return null;
    }

    @Override // defpackage.o66
    public final int c() {
        return this.a;
    }

    @Override // defpackage.o66
    public final Object getKey() {
        return get();
    }
}

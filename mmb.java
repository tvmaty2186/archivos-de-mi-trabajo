package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class mmb {
    public final WeakReference a;
    public final int b;

    public mmb(Object obj) {
        this.a = new WeakReference(obj);
        this.b = obj.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mmb)) {
            return false;
        }
        mmb mmbVar = (mmb) obj;
        Object obj2 = this.a.get();
        Object obj3 = mmbVar.a.get();
        if (obj2 == null) {
            return obj3 == null && this.b == mmbVar.b;
        }
        return obj2.equals(obj3);
    }

    public final int hashCode() {
        return this.b;
    }

    public mmb(Object obj, ReferenceQueue referenceQueue) {
        this.a = new nmb(obj, referenceQueue, this);
        this.b = obj.hashCode();
    }
}

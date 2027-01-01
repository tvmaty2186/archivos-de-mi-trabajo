package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class omb extends WeakReference {
    public final ec a;
    public final int b;
    public Object c;

    public omb(w7b w7bVar, int i2, ec ecVar, ReferenceQueue referenceQueue) {
        super(w7bVar, referenceQueue);
        this.b = i2;
        this.a = ecVar;
    }

    public final boolean a() {
        boolean z;
        Object obj = this.c;
        if (obj != null) {
            ec ecVar = this.a;
            ecVar.getClass();
            ((vv5) obj).removeObserver(ecVar);
            z = true;
        } else {
            z = false;
        }
        this.c = null;
        return z;
    }
}

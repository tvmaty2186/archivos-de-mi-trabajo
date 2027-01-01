package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class nmb extends WeakReference {
    public final mmb a;

    public nmb(Object obj, ReferenceQueue referenceQueue, mmb mmbVar) {
        super(obj, referenceQueue);
        this.a = mmbVar;
    }
}

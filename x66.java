package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x66 extends WeakReference implements w66 {
    public final o66 a;

    public x66(ReferenceQueue referenceQueue, Object obj, o66 o66Var) {
        super(obj, referenceQueue);
        this.a = o66Var;
    }

    @Override // defpackage.w66
    public final o66 a() {
        return this.a;
    }

    @Override // defpackage.w66
    public final w66 b(ReferenceQueue referenceQueue, v66 v66Var) {
        return new x66(referenceQueue, get(), v66Var);
    }
}

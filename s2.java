package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class s2 extends rv {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f4088i;
    public final AtomicReferenceFieldUpdater j;
    public final AtomicReferenceFieldUpdater k;
    public final AtomicReferenceFieldUpdater l;
    public final AtomicReferenceFieldUpdater m;

    public s2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f4088i = atomicReferenceFieldUpdater;
        this.j = atomicReferenceFieldUpdater2;
        this.k = atomicReferenceFieldUpdater3;
        this.l = atomicReferenceFieldUpdater4;
        this.m = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.rv
    public final void f0(v2 v2Var, v2 v2Var2) {
        this.j.lazySet(v2Var, v2Var2);
    }

    @Override // defpackage.rv
    public final boolean g(w2 w2Var, r2 r2Var, r2 r2Var2) {
        return js1.y(this.l, w2Var, r2Var, r2Var2);
    }

    @Override // defpackage.rv
    public final void g0(v2 v2Var, Thread thread) {
        this.f4088i.lazySet(v2Var, thread);
    }

    @Override // defpackage.rv
    public final boolean h(w2 w2Var, Object obj, Object obj2) {
        return js1.A(this.m, w2Var, obj, obj2);
    }

    @Override // defpackage.rv
    public final boolean i(w2 w2Var, v2 v2Var, v2 v2Var2) {
        return js1.z(this.k, w2Var, v2Var, v2Var2);
    }
}

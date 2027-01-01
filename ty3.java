package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ty3 extends ca {
    public final /* synthetic */ AtomicReference a;

    public ty3(AtomicReference atomicReference, z9 z9Var) {
        this.a = atomicReference;
    }

    @Override // defpackage.ca
    public final void b(Object obj) {
        ca caVar = (ca) this.a.get();
        if (caVar != null) {
            caVar.b(obj);
        } else {
            j2b.h("Operation cannot be started before fragment is in created state");
        }
    }

    @Override // defpackage.ca
    public final void c() {
        ca caVar = (ca) this.a.getAndSet(null);
        if (caVar != null) {
            caVar.c();
        }
    }
}

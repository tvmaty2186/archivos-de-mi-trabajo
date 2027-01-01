package defpackage;

import io.bidmachine.rendering.internal.adform.a;
import io.bidmachine.rendering.internal.controller.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class s3c extends q3c {
    public final /* synthetic */ d c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3c(d dVar) {
        super(dVar);
        this.c = dVar;
    }

    @Override // defpackage.q3c
    public final void b(a aVar, eb3 eb3Var) {
        aVar.getClass();
        eb3Var.getClass();
        super.b(aVar, eb3Var);
        d dVar = this.c;
        dVar.h(aVar, dVar.o);
    }

    @Override // defpackage.q3c
    public final void e(a aVar, eb3 eb3Var) {
        super.e(aVar, eb3Var);
        d dVar = this.c;
        dVar.h(aVar, dVar.o);
    }

    @Override // defpackage.q3c
    public final void f(a aVar) {
        aVar.getClass();
        if (!aVar.w()) {
            b(aVar, new eb3("Failed to setup ad element (" + aVar + ')'));
        }
        d dVar = this.c;
        if (dVar.l.isEmpty() && dVar.c.c(true)) {
            dVar.d.d(dVar);
        }
    }
}

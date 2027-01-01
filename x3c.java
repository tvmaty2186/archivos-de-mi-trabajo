package defpackage;

import io.bidmachine.rendering.internal.controller.d;
import io.bidmachine.rendering.internal.controller.f$f$i$a;
import io.bidmachine.rendering.internal.state.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class x3c implements w39 {
    public final /* synthetic */ d a;
    public final /* synthetic */ String b;
    public final /* synthetic */ a91 c;

    public x3c(d dVar, String str, a91 a91Var) {
        this.a = dVar;
        this.b = str;
        this.c = a91Var;
    }

    @Override // defpackage.w39
    public final void P(t78 t78Var) {
        d dVar = this.a;
        a aVar = dVar.c;
        if (t78Var.a) {
            ki1.C(aVar.i(), aVar.r.a(), null, new f$f$i$a(dVar, this.b, "onClickResolved", i54.class, null, t78Var, this.c), 2);
        }
        u4c u4cVar = dVar.w;
        if (u4cVar != null) {
            u4cVar.d();
        }
    }

    @Override // defpackage.w39
    public final void b(Throwable th) {
        mq5.h(th);
    }
}

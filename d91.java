package defpackage;

import io.bidmachine.AdProcessCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d91 implements w39 {
    public final ora a;
    public final uq4 b;

    public d91(ora oraVar, uq4 uq4Var) {
        oraVar.getClass();
        this.a = oraVar;
        this.b = uq4Var;
    }

    @Override // defpackage.w39
    public final void P(t78 t78Var) {
        boolean z = t78Var.a;
        uq4 uq4Var = this.b;
        if (z) {
            uq4Var.b();
            ((AdProcessCallback) ((ve) this.a).b).processClicked(t78Var.b, null);
        }
        uq4Var.a();
    }
}

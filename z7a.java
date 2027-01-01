package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class z7a implements ar1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ph6 b;

    public /* synthetic */ z7a(ph6 ph6Var, int i2) {
        this.a = i2;
        this.b = ph6Var;
    }

    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) {
        int i2 = this.a;
        ph6 ph6Var = this.b;
        switch (i2) {
            case 0:
                if (b8aVar.e()) {
                    ph6Var.k();
                } else if (b8aVar.f()) {
                    ph6Var.l(b8aVar.c());
                } else {
                    ph6Var.m(b8aVar.d());
                }
                break;
            default:
                if (b8aVar.e()) {
                    ph6Var.k();
                } else if (b8aVar.f()) {
                    ph6Var.l(b8aVar.c());
                } else {
                    ph6Var.m(b8aVar.d());
                }
                break;
        }
        return Unit.a;
    }
}

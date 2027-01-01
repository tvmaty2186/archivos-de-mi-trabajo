package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class fxb implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ uyb b;

    public /* synthetic */ fxb(uyb uybVar, int i2) {
        this.a = i2;
        this.b = uybVar;
    }

    @Override // defpackage.h49
    public final void p() {
        int i2 = this.a;
        uyb uybVar = this.b;
        switch (i2) {
            case 0:
                vyb vybVar = uybVar.y;
                if (vybVar != null) {
                    vybVar.l();
                }
                break;
            case 1:
                vyb vybVar2 = uybVar.y;
                if (vybVar2 != null) {
                    try {
                        vybVar2.e.set(false);
                        vybVar2.y();
                        vybVar2.l = vybVar2.c();
                        Unit unit = Unit.a;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 2:
                vyb vybVar3 = uybVar.y;
                if (vybVar3 != null) {
                    try {
                        vybVar3.f4430i = true;
                        Long lValueOf = vybVar3.f.get() ? Long.valueOf(vybVar3.k) : null;
                        vybVar3.e.set(true);
                        vybVar3.g(false, lValueOf);
                    } catch (Exception e) {
                        vybVar3.j(new eb3(e));
                        return;
                    }
                }
                break;
            case 3:
                gra.a(new fxb(uybVar, 4));
                break;
            case 4:
                vyb vybVar4 = uybVar.y;
                if (vybVar4 != null) {
                    vybVar4.o();
                }
                uybVar.y = null;
                break;
            default:
                vyb vybVar5 = uybVar.y;
                if (vybVar5 != null) {
                    vybVar5.n();
                }
                break;
        }
    }
}

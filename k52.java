package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k52 implements jv5 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ q5b b;

    public /* synthetic */ k52(ak akVar, q5b q5bVar) {
        this.b = q5bVar;
    }

    @Override // defpackage.jv5
    public final void invoke(Object obj) {
        int i2 = this.a;
        q5b q5bVar = this.b;
        switch (i2) {
            case 0:
                fe6 fe6Var = (fe6) ((ck) obj);
                wj1 wj1Var = fe6Var.p;
                if (wj1Var != null) {
                    b bVar = (b) wj1Var.c;
                    if (bVar.v == -1) {
                        mx3 mx3VarA = bVar.a();
                        mx3VarA.t = q5bVar.a;
                        mx3VarA.u = q5bVar.b;
                        fe6Var.p = new wj1(new b(mx3VarA), wj1Var.b, (String) wj1Var.d);
                    }
                }
                int i3 = q5bVar.a;
                break;
            default:
                ((ou7) obj).o(q5bVar);
                break;
        }
    }

    public /* synthetic */ k52(q5b q5bVar) {
        this.b = q5bVar;
    }
}

package defpackage;

import com.airbnb.lottie.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g26 implements k26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ float c;

    public /* synthetic */ g26(b bVar, float f, int i2) {
        this.a = i2;
        this.b = bVar;
        this.c = f;
    }

    @Override // defpackage.k26
    public final void run() {
        int i2 = this.a;
        float f = this.c;
        b bVar = this.b;
        switch (i2) {
            case 0:
                v16 v16Var = bVar.a;
                if (v16Var != null) {
                    v26 v26Var = bVar.b;
                    v26Var.l(v26Var.j, fl6.f(v16Var.l, v16Var.m, f));
                } else {
                    bVar.g.add(new g26(bVar, f, 0));
                }
                break;
            case 1:
                v16 v16Var2 = bVar.a;
                if (v16Var2 != null) {
                    bVar.u((int) fl6.f(v16Var2.l, v16Var2.m, f));
                } else {
                    bVar.g.add(new g26(bVar, f, 1));
                }
                break;
            default:
                bVar.w(f);
                break;
        }
    }
}

package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class vk1 implements tb8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vk1(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.tb8
    public final Object get() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                bk1 bk1Var = (bk1) obj;
                return bk1Var.f.c(new tr(bk1Var, (wk1) obj2));
            case 1:
                return new ii4((Context) obj2, (String) obj);
            default:
                go3 go3Var = (go3) obj2;
                String strD = go3Var.d();
                return new c12((Context) obj, strD);
        }
    }
}

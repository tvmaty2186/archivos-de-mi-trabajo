package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sv2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vv2 b;

    public /* synthetic */ sv2(vv2 vv2Var, int i2) {
        this.a = i2;
        this.b = vv2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        vv2 vv2Var = this.b;
        switch (i2) {
            case 0:
                return new uv2(vv2Var);
            case 1:
                return vv2Var.a.d(vv2Var.e);
            default:
                return vv2Var.a.d(vv2Var.f);
        }
    }
}

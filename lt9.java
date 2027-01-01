package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lt9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nt9 b;

    public /* synthetic */ lt9(nt9 nt9Var, int i2) {
        this.a = i2;
        this.b = nt9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        int i3 = 0;
        nt9 nt9Var = this.b;
        switch (i2) {
            case 0:
                nt9Var.l.set(false);
                if (nt9Var.f) {
                    nt9Var.c.b();
                } else {
                    nt9Var.a.b();
                }
                break;
            case 1:
                nt9Var.e();
                nt9Var.f();
                break;
            default:
                if (!nt9Var.g && nt9Var.l.compareAndSet(false, true)) {
                    nt9Var.g(new lt9(nt9Var, i3));
                }
                break;
        }
        return Unit.a;
    }
}

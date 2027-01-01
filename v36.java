package defpackage;

import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v36 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ x36 b;

    public /* synthetic */ v36(x36 x36Var, int i2) {
        this.a = i2;
        this.b = x36Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        x36 x36Var = this.b;
        switch (i2) {
            case 0:
                x36Var.k++;
                x36Var.c.clear();
                x36Var.f = false;
                x36Var.g = false;
                x36Var.f4544h = false;
                x36Var.f4545i = false;
                x36Var.j = false;
                x36Var.d(new v36(x36Var, 3));
                break;
            case 1:
                Looper.myQueue().addIdleHandler(x36Var.m);
                break;
            case 2:
                if (((Boolean) x36Var.a.invoke()).booleanValue()) {
                    x36Var.f = true;
                    x36Var.e();
                }
                break;
            default:
                Looper.myQueue().removeIdleHandler(x36Var.m);
                break;
        }
        return Unit.a;
    }
}

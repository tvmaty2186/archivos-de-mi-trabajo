package defpackage;

import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wm1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xm1 b;

    public /* synthetic */ wm1(xm1 xm1Var, int i2) {
        this.a = i2;
        this.b = xm1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        xm1 xm1Var = this.b;
        switch (i2) {
            case 0:
                wm1 wm1Var = (wm1) xm1Var.j;
                if (wm1Var != null) {
                    wm1Var.invoke();
                }
                break;
            case 1:
                wm1 wm1Var2 = (wm1) xm1Var.k;
                if (wm1Var2 != null) {
                    wm1Var2.invoke();
                }
                break;
            case 2:
                int i3 = TestDialogActivity.O;
                xm1Var.dismiss();
                break;
            default:
                int i4 = TestDialogActivity.O;
                xm1Var.dismiss();
                break;
        }
        return Unit.a;
    }
}

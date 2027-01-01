package defpackage;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class uz5 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LoginNewActivity b;

    public /* synthetic */ uz5(LoginNewActivity loginNewActivity, int i2) {
        this.a = i2;
        this.b = loginNewActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        LoginNewActivity loginNewActivity = this.b;
        switch (i2) {
            case 0:
                vd7 vd7Var = (vd7) obj;
                int i3 = LoginNewActivity.L;
                vd7Var.getClass();
                LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_CANCEL).post("");
                vd7Var.f(false);
                loginNewActivity.getOnBackPressedDispatcher().d();
                vd7Var.f(true);
                break;
            case 1:
                Lazy lazy = loginNewActivity.F;
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = LoginNewActivity.L;
                int i5 = uIStatus == null ? -1 : wz5.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i5 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i5 != 2) {
                    ((xw5) lazy.getValue()).dismiss();
                } else {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
            default:
                int i6 = LoginNewActivity.L;
                rea.i(loginNewActivity, (String) obj);
                break;
        }
        return Unit.a;
    }
}

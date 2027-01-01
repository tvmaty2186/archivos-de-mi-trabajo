package defpackage;

import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t15 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewSubscribeUnlockDialog b;

    public /* synthetic */ t15(InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog, int i2) {
        this.a = i2;
        this.b = interactNewSubscribeUnlockDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = this.b;
        switch (i2) {
            case 0:
                return new u15(interactNewSubscribeUnlockDialog);
            case 1:
                interactNewSubscribeUnlockDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 2:
                interactNewSubscribeUnlockDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 3:
                xw5 xw5Var = interactNewSubscribeUnlockDialog.k;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                return Unit.a;
            case 4:
                t25 t25Var = interactNewSubscribeUnlockDialog.j;
                if (t25Var != null) {
                    t25Var.invoke();
                }
                return Unit.a;
            default:
                xw5 xw5Var2 = interactNewSubscribeUnlockDialog.k;
                if (xw5Var2 != null) {
                    xw5Var2.dismiss();
                }
                return Unit.a;
        }
    }
}

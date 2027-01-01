package defpackage;

import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vhb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipUpgradeDialog b;

    public /* synthetic */ vhb(VipUpgradeDialog vipUpgradeDialog, int i2) {
        this.a = i2;
        this.b = vipUpgradeDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VipUpgradeDialog vipUpgradeDialog = this.b;
        switch (i2) {
            case 0:
                return new yhb(vipUpgradeDialog);
            case 1:
                vipUpgradeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 2:
                vipUpgradeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 3:
                vipUpgradeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 4:
                xw5 xw5Var = vipUpgradeDialog.f2197h;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                return Unit.a;
            case 5:
                cta ctaVar = vipUpgradeDialog.p;
                if (ctaVar != null) {
                    ctaVar.invoke();
                }
                return Unit.a;
            default:
                xw5 xw5Var2 = vipUpgradeDialog.f2197h;
                if (xw5Var2 != null) {
                    xw5Var2.dismiss();
                }
                return Unit.a;
        }
    }
}

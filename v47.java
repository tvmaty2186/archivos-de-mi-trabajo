package defpackage;

import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v47 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewSubscribeUnlockDialog b;

    public /* synthetic */ v47(NewSubscribeUnlockDialog newSubscribeUnlockDialog, int i2) {
        this.a = i2;
        this.b = newSubscribeUnlockDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        NewSubscribeUnlockDialog newSubscribeUnlockDialog = this.b;
        switch (i2) {
            case 0:
                newSubscribeUnlockDialog.y().y1 = true;
                return Unit.a;
            case 1:
                cta ctaVar = newSubscribeUnlockDialog.k;
                return Boolean.valueOf(ctaVar != null ? ((Boolean) ctaVar.invoke()).booleanValue() : false);
            case 2:
                return new x47(newSubscribeUnlockDialog);
            case 3:
                newSubscribeUnlockDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 4:
                newSubscribeUnlockDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 5:
                xw5 xw5Var = newSubscribeUnlockDialog.l;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                return Unit.a;
            case 6:
                hta htaVar = newSubscribeUnlockDialog.j;
                if (htaVar != null) {
                    htaVar.invoke(Boolean.FALSE);
                }
                return Unit.a;
            case 7:
                xw5 xw5Var2 = newSubscribeUnlockDialog.l;
                if (xw5Var2 != null) {
                    xw5Var2.dismiss();
                }
                return Unit.a;
            default:
                int i3 = UnlockControlHelpView.q;
                newSubscribeUnlockDialog.g = null;
                a86.b();
                return Unit.a;
        }
    }
}

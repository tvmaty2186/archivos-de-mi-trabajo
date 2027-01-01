package defpackage;

import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class gq8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RedeemCodeActivity b;

    public /* synthetic */ gq8(RedeemCodeActivity redeemCodeActivity, int i2) {
        this.a = i2;
        this.b = redeemCodeActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        RedeemCodeActivity redeemCodeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = RedeemCodeActivity.H;
                return new xw5(redeemCodeActivity);
            case 1:
                int i4 = RedeemCodeActivity.H;
                qd3 qd3Var = new qd3(redeemCodeActivity);
                qd3Var.setOnDismissListener(new hq8(redeemCodeActivity, 0));
                return qd3Var;
            case 2:
                int i5 = RedeemCodeActivity.H;
                return new lq8(redeemCodeActivity);
            default:
                int i6 = RedeemCodeActivity.H;
                redeemCodeActivity.finish();
                return Unit.a;
        }
    }
}

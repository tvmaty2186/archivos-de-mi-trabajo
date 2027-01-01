package defpackage;

import com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lk9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SubscribeVipDialog b;

    public /* synthetic */ lk9(SubscribeVipDialog subscribeVipDialog, int i2) {
        this.a = i2;
        this.b = subscribeVipDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        SubscribeVipDialog subscribeVipDialog = this.b;
        switch (i2) {
            case 0:
                subscribeVipDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 1:
                subscribeVipDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 2:
                return new v0a(subscribeVipDialog);
            case 3:
                subscribeVipDialog.m = true;
                Function0 function0 = subscribeVipDialog.k;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            default:
                subscribeVipDialog.dismissAllowingStateLoss();
                return Unit.a;
        }
    }
}

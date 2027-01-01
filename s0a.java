package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s0a implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SubscribeVipDialog b;

    public /* synthetic */ s0a(SubscribeVipDialog subscribeVipDialog, int i2) {
        this.a = i2;
        this.b = subscribeVipDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        SubscribeVipDialog subscribeVipDialog = this.b;
        switch (i2) {
            case 0:
                subscribeVipDialog.dismissAllowingStateLoss();
                break;
            case 1:
                subscribeVipDialog.dismissAllowingStateLoss();
                break;
            default:
                subscribeVipDialog.dismissAllowingStateLoss();
                break;
        }
    }
}

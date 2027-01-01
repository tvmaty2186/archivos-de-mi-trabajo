package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class hq8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ RedeemCodeActivity b;

    public /* synthetic */ hq8(RedeemCodeActivity redeemCodeActivity, int i2) {
        this.a = i2;
        this.b = redeemCodeActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        RedeemCodeActivity redeemCodeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = RedeemCodeActivity.H;
                ((u9) redeemCodeActivity.C()).r.setText("");
                break;
            default:
                int i4 = RedeemCodeActivity.H;
                redeemCodeActivity.finish();
                break;
        }
    }
}

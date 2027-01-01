package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class phb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipSubscribeVideoCardView b;

    public /* synthetic */ phb(VipSubscribeVideoCardView vipSubscribeVideoCardView, int i2) {
        this.a = i2;
        this.b = vipSubscribeVideoCardView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        VipSubscribeVideoCardView vipSubscribeVideoCardView = this.b;
        switch (i2) {
            case 0:
                int i3 = VipSubscribeVideoCardView.C;
                vipSubscribeVideoCardView.L();
                break;
            default:
                int i4 = VipSubscribeVideoCardView.C;
                vipSubscribeVideoCardView.L();
                break;
        }
    }
}

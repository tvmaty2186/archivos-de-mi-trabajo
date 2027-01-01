package defpackage;

import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nhb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipSubscribeVideoCardView b;

    public /* synthetic */ nhb(VipSubscribeVideoCardView vipSubscribeVideoCardView, int i2) {
        this.a = i2;
        this.b = vipSubscribeVideoCardView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        VipSubscribeVideoCardView vipSubscribeVideoCardView = this.b;
        switch (i2) {
            case 0:
                int i3 = VipSubscribeVideoCardView.C;
                vipSubscribeVideoCardView.J();
                break;
            default:
                int i4 = VipSubscribeVideoCardView.C;
                vipSubscribeVideoCardView.B();
                break;
        }
    }
}

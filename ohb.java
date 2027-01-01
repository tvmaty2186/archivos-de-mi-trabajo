package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ohb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipSubscribeVideoCardView b;

    public /* synthetic */ ohb(VipSubscribeVideoCardView vipSubscribeVideoCardView, int i2) {
        this.a = i2;
        this.b = vipSubscribeVideoCardView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VipSubscribeVideoCardView vipSubscribeVideoCardView = this.b;
        switch (i2) {
            case 0:
                int i3 = VipSubscribeVideoCardView.C;
                AppCompatActivity activity = vipSubscribeVideoCardView.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return Unit.a;
            case 1:
                int i4 = VipSubscribeVideoCardView.C;
                return new rhb(vipSubscribeVideoCardView);
            case 2:
                int i5 = VipSubscribeVideoCardView.C;
                vipSubscribeVideoCardView.l();
                Function0<Unit> onError = vipSubscribeVideoCardView.getOnError();
                if (onError != null) {
                    onError.invoke();
                }
                return Unit.a;
            default:
                int i6 = VipSubscribeVideoCardView.C;
                vipSubscribeVideoCardView.H();
                vipSubscribeVideoCardView.L();
                return Unit.a;
        }
    }
}

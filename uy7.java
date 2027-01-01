package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class uy7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerRecommendVideoCardView b;

    public /* synthetic */ uy7(PlayerRecommendVideoCardView playerRecommendVideoCardView, int i2) {
        this.a = i2;
        this.b = playerRecommendVideoCardView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        PlayerRecommendVideoCardView playerRecommendVideoCardView = this.b;
        switch (i2) {
            case 0:
                int i3 = PlayerRecommendVideoCardView.A;
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(0);
                playerRecommendVideoCardView.D();
                break;
            case 1:
                int i4 = PlayerRecommendVideoCardView.A;
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(0);
                playerRecommendVideoCardView.D();
                break;
            case 2:
                int i5 = PlayerRecommendVideoCardView.A;
                playerRecommendVideoCardView.l();
                Function0<Unit> onError = playerRecommendVideoCardView.getOnError();
                if (onError != null) {
                    onError.invoke();
                }
                break;
            default:
                int i6 = PlayerRecommendVideoCardView.A;
                AppCompatActivity activity = playerRecommendVideoCardView.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
        }
        return Unit.a;
    }
}

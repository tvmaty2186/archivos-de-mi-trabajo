package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardView;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yy8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RewardVideoCardView b;

    public /* synthetic */ yy8(RewardVideoCardView rewardVideoCardView, int i2) {
        this.a = i2;
        this.b = rewardVideoCardView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        RewardVideoCardView rewardVideoCardView = this.b;
        switch (i2) {
            case 0:
                int i3 = RewardVideoCardView.v;
                AppCompatActivity activity = rewardVideoCardView.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            case 1:
                int i4 = RewardVideoCardView.v;
                rewardVideoCardView.k("earn_coins_click");
                rewardVideoCardView.c();
                AppCompatActivity activity2 = rewardVideoCardView.getActivity();
                if (activity2 != null) {
                    int i5 = EarnRewardsActivity.H;
                    mf9.p(activity2, "player", 12);
                }
                break;
            default:
                int i6 = RewardVideoCardView.v;
                rewardVideoCardView.l();
                Function0<Unit> onError = rewardVideoCardView.getOnError();
                if (onError != null) {
                    onError.invoke();
                }
                break;
        }
        return Unit.a;
    }
}

package defpackage;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.interackPlayer.fragment.InteractPlayerOptionsFragment;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f25 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractPlayerOptionsFragment b;

    public /* synthetic */ f25(InteractPlayerOptionsFragment interactPlayerOptionsFragment, int i2) {
        this.a = i2;
        this.b = interactPlayerOptionsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        InteractPlayerOptionsFragment interactPlayerOptionsFragment = this.b;
        switch (i2) {
            case 0:
                Context contextRequireContext = interactPlayerOptionsFragment.requireContext();
                contextRequireContext.getClass();
                return new xw5(contextRequireContext);
            case 1:
                Set set = x94.a;
                LottieAnimationView lottieAnimationView = ((g04) interactPlayerOptionsFragment.k()).r;
                lottieAnimationView.getClass();
                x94.d("interact_player_countdown.json", lottieAnimationView, interactPlayerOptionsFragment.q);
                return Unit.a;
            case 2:
                Set set2 = x94.a;
                LottieAnimationView lottieAnimationView2 = ((g04) interactPlayerOptionsFragment.k()).r;
                lottieAnimationView2.getClass();
                x94.d("interact_player_countdown.json", lottieAnimationView2, interactPlayerOptionsFragment.q);
                return Unit.a;
            case 3:
                interactPlayerOptionsFragment.v().P = true;
                LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_PAUSE, Boolean.TYPE).post(Boolean.FALSE);
                return Unit.a;
            default:
                InteractNewRechargeDialog interactNewRechargeDialog = interactPlayerOptionsFragment.g;
                return Boolean.valueOf(interactNewRechargeDialog != null && interactNewRechargeDialog.d);
        }
    }
}

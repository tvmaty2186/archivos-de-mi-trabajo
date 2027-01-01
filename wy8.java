package defpackage;

import android.animation.Animator;
import android.os.Handler;
import android.view.View;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardSlideItemView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wy8 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ RewardVideoCardSlideItemView b;

    public wy8(int i2, RewardVideoCardSlideItemView rewardVideoCardSlideItemView) {
        this.a = i2;
        this.b = rewardVideoCardSlideItemView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        RewardVideoCardSlideItemView rewardVideoCardSlideItemView = this.b;
        int i2 = rewardVideoCardSlideItemView.e;
        int i3 = this.a;
        if (i3 != i2) {
            return;
        }
        rewardVideoCardSlideItemView.d = null;
        sy0 sy0Var = new sy0((View) rewardVideoCardSlideItemView, i3, 5);
        rewardVideoCardSlideItemView.f = sy0Var;
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.postDelayed(sy0Var, 2000L);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}

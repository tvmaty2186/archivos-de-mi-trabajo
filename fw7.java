package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.dialog.a;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.view.RecyclerViewAtPlayer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fw7 extends Handler {
    public final /* synthetic */ PlayerContainerView2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw7(PlayerContainerView2 playerContainerView2, Looper looper) {
        super(looper);
        this.a = playerContainerView2;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        View hdExperienceIDLayout;
        message.getClass();
        int i2 = message.what;
        PlayerContainerView2 playerContainerView2 = this.a;
        switch (i2) {
            case 1020:
                playerContainerView2.b1(true);
                break;
            case 1021:
                RecyclerViewAtPlayer recyclerViewAtPlayer = playerContainerView2.getMBinding().w;
                recyclerViewAtPlayer.getClass();
                k5b k5bVarM = tv.m(recyclerViewAtPlayer, playerContainerView2.getMCurrentPosition());
                int playState = playerContainerView2.R.getPlayState();
                if (k5bVarM != null && playState != 5) {
                    k5bVarM.l.C.k();
                    break;
                }
                break;
            case 1023:
                if (playerContainerView2.getRecommendBookLayout() != null) {
                    View recommendBookLayout = playerContainerView2.getRecommendBookLayout();
                    recommendBookLayout.getClass();
                    if (recommendBookLayout.getVisibility() == 8) {
                        View recommendBookLayout2 = playerContainerView2.getRecommendBookLayout();
                        recommendBookLayout2.getClass();
                        recommendBookLayout2.setVisibility(0);
                    }
                }
                break;
            case 1024:
                if (playerContainerView2.getRemindLayout() != null) {
                    View remindLayout = playerContainerView2.getRemindLayout();
                    remindLayout.getClass();
                    if (remindLayout.getVisibility() == 8) {
                        View remindLayout2 = playerContainerView2.getRemindLayout();
                        remindLayout2.getClass();
                        PlayerContainerView2.E(playerContainerView2, remindLayout2);
                    }
                }
                break;
            case 1025:
                playerContainerView2.setNeedShowCatalogDialog(false);
                break;
            case 1026:
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(playerContainerView2.getContext(), R.anim.landing_toast_exit);
                animationLoadAnimation.setAnimationListener(new hr1(playerContainerView2, 1));
                playerContainerView2.getMBinding().y.startAnimation(animationLoadAnimation);
                break;
            case 1027:
                a aVar = playerContainerView2.f2248i;
                if (aVar != null) {
                    aVar.l();
                }
                break;
            case 1028:
                View hdExperienceIDLayout2 = playerContainerView2.getHdExperienceIDLayout();
                if ((hdExperienceIDLayout2 == null || hdExperienceIDLayout2.getVisibility() != 8) && (hdExperienceIDLayout = playerContainerView2.getHdExperienceIDLayout()) != null) {
                    hdExperienceIDLayout.setVisibility(8);
                }
                break;
        }
    }
}

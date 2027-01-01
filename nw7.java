package defpackage;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.VoteEntranceView;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverView;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverViewV2;
import com.newleaf.app.android.victor.hall.foryou.view.PreferenceSavedTipView;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardView;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.RecommendView;
import com.newleaf.app.android.victor.player.view.SerialBeforeCompleteView;
import com.newleaf.app.android.victor.player.widgetView.PreviewLayout;
import com.newleaf.app.android.victor.rewards.widget.VipRewardBubbleView;
import com.newleaf.app.android.victor.view.TestPlayerView;
import com.newleaf.app.android.victor.view.VipContainerView;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nw7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ nw7(KeyEvent.Callback callback, int i2) {
        this.a = i2;
        this.b = callback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i2) {
            case 0:
                PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) callback;
                return z02.c(LayoutInflater.from(playerContainerView2.getContext()), R.layout.player_m_view_layout, playerContainerView2, true);
            case 1:
                PlayerRecommendVideoCardView playerRecommendVideoCardView = (PlayerRecommendVideoCardView) callback;
                return z02.c(LayoutInflater.from(playerRecommendVideoCardView.getContext()), R.layout.item_video_card_recommend, playerRecommendVideoCardView, true);
            case 2:
                PreferenceSavedTipView preferenceSavedTipView = (PreferenceSavedTipView) callback;
                return z02.c(LayoutInflater.from(preferenceSavedTipView.getContext()), R.layout.view_preference_saved_tip, preferenceSavedTipView, true);
            case 3:
                PreviewLayout previewLayout = (PreviewLayout) callback;
                return z02.c(LayoutInflater.from(previewLayout.getContext()), R.layout.player_preview_float_layout, previewLayout, true);
            case 4:
                ic8 ic8Var = (ic8) callback;
                w7b w7bVarC = z02.c(ic8Var.getLayoutInflater(), R.layout.dialog_purchase_failed_layout, null, false);
                ic8Var.setContentView(w7bVarC.d);
                return w7bVarC;
            case 5:
                un8 un8Var = (un8) callback;
                w7b w7bVarC2 = z02.c(un8Var.getLayoutInflater(), R.layout.dialog_recharge_confirm_layout, null, false);
                un8Var.setContentView(w7bVarC2.d);
                return w7bVarC2;
            case 6:
                RecommendView recommendView = (RecommendView) callback;
                return z02.c(LayoutInflater.from(recommendView.getContext()), R.layout.player_recommend_view, recommendView, true);
            case 7:
                lq8 lq8Var = (lq8) callback;
                w7b w7bVarC3 = z02.c(lq8Var.getLayoutInflater(), R.layout.dialog_redeem_code_error, null, false);
                lq8Var.setContentView(w7bVarC3.d);
                return w7bVarC3;
            case 8:
                t31 t31Var = (t31) callback;
                w7b w7bVarC4 = z02.c(t31Var.getLayoutInflater(), R.layout.dialog_replay_warn_layout, null, false);
                t31Var.setContentView(w7bVarC4.d);
                return w7bVarC4;
            case 9:
                t31 t31Var2 = (t31) callback;
                w7b w7bVarC5 = z02.c(t31Var2.getLayoutInflater(), R.layout.dialog_resume_subscription_payment, null, false);
                t31Var2.setContentView(w7bVarC5.d);
                return w7bVarC5;
            case 10:
                RewardVideoCardView rewardVideoCardView = (RewardVideoCardView) callback;
                return z02.c(LayoutInflater.from(rewardVideoCardView.getContext()), R.layout.item_video_card_reward, rewardVideoCardView, true);
            case 11:
                SerialBeforeCompleteView serialBeforeCompleteView = (SerialBeforeCompleteView) callback;
                return z02.c(LayoutInflater.from(serialBeforeCompleteView.getContext()), R.layout.view_serial_before_complete, serialBeforeCompleteView, true);
            case 12:
                fc9 fc9Var = (fc9) callback;
                w7b w7bVarC6 = z02.c(fc9Var.getLayoutInflater(), R.layout.dialog_serial_reminder_permission, null, false);
                fc9Var.setContentView(w7bVarC6.d);
                return w7bVarC6;
            case 13:
                SeriesCombineCoverView seriesCombineCoverView = (SeriesCombineCoverView) callback;
                return z02.c(LayoutInflater.from(seriesCombineCoverView.getContext()), R.layout.view_series_combine_cover, seriesCombineCoverView, true);
            case 14:
                SeriesCombineCoverViewV2 seriesCombineCoverViewV2 = (SeriesCombineCoverViewV2) callback;
                return z02.c(LayoutInflater.from(seriesCombineCoverViewV2.getContext()), R.layout.view_series_combine_cover_v2, seriesCombineCoverViewV2, true);
            case 15:
                yl9 yl9Var = (yl9) callback;
                w7b w7bVarC7 = z02.c(yl9Var.getLayoutInflater(), R.layout.dialog_single_content, null, false);
                yl9Var.setContentView(w7bVarC7.d);
                return w7bVarC7;
            case 16:
                Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = (Test3WatchTaskFloatChildView) callback;
                return z02.c(LayoutInflater.from(test3WatchTaskFloatChildView.getContext()), R.layout.view_play_watch_task_float_test3_layout, test3WatchTaskFloatChildView, true);
            case 17:
                TestPlayerView testPlayerView = (TestPlayerView) callback;
                return z02.c(LayoutInflater.from(testPlayerView.getContext()), R.layout.view_test_player, testPlayerView, true);
            case 18:
                fea feaVar = (fea) callback;
                w7b w7bVarC8 = z02.c(feaVar.getLayoutInflater(), R.layout.dialog_get_bonus, null, false);
                feaVar.setContentView(w7bVarC8.d);
                return w7bVarC8;
            case 19:
                w71 w71Var = (w71) callback;
                w7b w7bVarC9 = z02.c(w71Var.getLayoutInflater(), R.layout.dialog_vip_benefit_layout, null, false);
                w71Var.setContentView(w7bVarC9.d);
                return w7bVarC9;
            case 20:
                VipContainerView vipContainerView = (VipContainerView) callback;
                return z02.c(LayoutInflater.from(vipContainerView.getContext()), R.layout.view_vip_container_layout, vipContainerView, true);
            case 21:
                VipRewardBubbleView vipRewardBubbleView = (VipRewardBubbleView) callback;
                return z02.c(LayoutInflater.from(vipRewardBubbleView.getContext()), R.layout.view_vip_reward_bubble_layout, vipRewardBubbleView, true);
            case 22:
                VipSubscribeVideoCardView vipSubscribeVideoCardView = (VipSubscribeVideoCardView) callback;
                return z02.c(LayoutInflater.from(vipSubscribeVideoCardView.getContext()), R.layout.item_video_card_vip_sub, vipSubscribeVideoCardView, true);
            case 23:
                ejb ejbVar = (ejb) callback;
                w7b w7bVarC10 = z02.c(ejbVar.getLayoutInflater(), R.layout.dialog_vote_close_layout, null, false);
                ejbVar.setContentView(w7bVarC10.d);
                return w7bVarC10;
            case 24:
                VoteEntranceView voteEntranceView = (VoteEntranceView) callback;
                return z02.c(LayoutInflater.from(voteEntranceView.getContext()), R.layout.view_vote_entrance, voteEntranceView, true);
            case 25:
                mjb mjbVar = (mjb) callback;
                w7b w7bVarC11 = z02.c(mjbVar.getLayoutInflater(), R.layout.dialog_vote_expired_layout, null, false);
                mjbVar.setContentView(w7bVarC11.d);
                return w7bVarC11;
            case 26:
                w71 w71Var2 = (w71) callback;
                w7b w7bVarC12 = z02.c(w71Var2.getLayoutInflater(), R.layout.dialog_vote_previous_win_top_layout, null, false);
                w71Var2.setContentView(w7bVarC12.d);
                return w7bVarC12;
            case 27:
                w71 w71Var3 = (w71) callback;
                w7b w7bVarC13 = z02.c(w71Var3.getLayoutInflater(), R.layout.dialog_vote_ranking_empty_layout, null, false);
                w71Var3.setContentView(w7bVarC13.d);
                return w7bVarC13;
            case 28:
                ckb ckbVar = (ckb) callback;
                w7b w7bVarC14 = z02.c(ckbVar.getLayoutInflater(), R.layout.dialog_vote_retention_layout, null, false);
                ckbVar.setContentView(w7bVarC14.d);
                return w7bVarC14;
            default:
                mjb mjbVar2 = (mjb) callback;
                w7b w7bVarC15 = z02.c(mjbVar2.getLayoutInflater(), R.layout.dialog_vpn_forbid, null, false);
                mjbVar2.setContentView(w7bVarC15.d);
                return w7bVarC15;
        }
    }
}

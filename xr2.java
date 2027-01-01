package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverView;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverViewV2;
import com.newleaf.app.android.victor.hall.foryou.view.ForYouGuideView;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListDeleteView;
import com.newleaf.app.android.victor.rewards.b;
import com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleAnimatorView;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.HDExperienceToWatchTopHintView;
import com.newleaf.app.android.victor.view.NewDeleteHistoryView;
import com.newleaf.app.android.victor.view.NewEditBottomActionView;
import com.newleaf.app.android.victor.view.PaymentMethodView;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xr2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xr2(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                yr2 yr2Var = (yr2) obj;
                w7b w7bVarC = z02.c(yr2Var.getLayoutInflater(), R.layout.dialog_discover_push_permision_layout, null, false);
                yr2Var.setContentView(w7bVarC.d);
                return w7bVarC;
            case 1:
                EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView = (EarnRewardBubbleAnimatorView) obj;
                return z02.c(LayoutInflater.from(earnRewardBubbleAnimatorView.getContext()), R.layout.view_earn_reward_bubble_animator_layout, earnRewardBubbleAnimatorView, true);
            case 2:
                b bVar = (b) obj;
                w7b w7bVarC2 = z02.c(bVar.getLayoutInflater(), R.layout.toast_coin_bag_rewards_receive_success, null, false);
                bVar.setContentView(w7bVarC2.d);
                return w7bVarC2;
            case 3:
                qd3 qd3Var = (qd3) obj;
                w7b w7bVarC3 = z02.c(qd3Var.getLayoutInflater(), R.layout.dialog_exchange_success_layout, null, false);
                qd3Var.setContentView(w7bVarC3.d);
                return w7bVarC3;
            case 4:
                ForYouGuideView forYouGuideView = (ForYouGuideView) obj;
                return z02.c(LayoutInflater.from(forYouGuideView.getContext()), R.layout.view_for_you_guide, forYouGuideView, true);
            case 5:
                xm1 xm1Var = (xm1) obj;
                w7b w7bVarC4 = z02.c(xm1Var.getLayoutInflater(), R.layout.dialog_forward_to_settings_layout, null, false);
                xm1Var.setContentView(w7bVarC4.d);
                return w7bVarC4;
            case 6:
                GridSeriesCombineCoverView gridSeriesCombineCoverView = (GridSeriesCombineCoverView) obj;
                return z02.c(LayoutInflater.from(gridSeriesCombineCoverView.getContext()), R.layout.view_grid_series_combine_cover, gridSeriesCombineCoverView, true);
            case 7:
                GridSeriesCombineCoverViewV2 gridSeriesCombineCoverViewV2 = (GridSeriesCombineCoverViewV2) obj;
                return z02.c(LayoutInflater.from(gridSeriesCombineCoverViewV2.getContext()), R.layout.view_grid_series_combine_cover_v2, gridSeriesCombineCoverViewV2, true);
            case 8:
                HDExperienceToWatchTopHintView hDExperienceToWatchTopHintView = (HDExperienceToWatchTopHintView) obj;
                return z02.c(LayoutInflater.from(hDExperienceToWatchTopHintView.getContext()), R.layout.player_hd_experience_popup_layout, hDExperienceToWatchTopHintView, true);
            case 9:
                ((Function1) obj).invoke(Boolean.TRUE);
                return Unit.a;
            case 10:
                z15 z15Var = (z15) obj;
                w7b w7bVarC5 = z02.c(z15Var.getLayoutInflater(), R.layout.interact_play_guide, null, false);
                z15Var.setContentView(w7bVarC5.d);
                return w7bVarC5;
            case 11:
                InteractPlayerOptionsView interactPlayerOptionsView = (InteractPlayerOptionsView) obj;
                return z02.c(LayoutInflater.from(interactPlayerOptionsView.getContext()), R.layout.view_interact_player_options_panel, interactPlayerOptionsView, true);
            case 12:
                b06 b06Var = (b06) obj;
                w7b w7bVarC6 = z02.c(b06Var.getLayoutInflater(), R.layout.dialog_login_reward, null, false);
                b06Var.setContentView(w7bVarC6.d);
                return w7bVarC6;
            case 13:
                PopData popData = (PopData) obj;
                return Integer.valueOf(popData != null ? popData.getCondition() : -1);
            case 14:
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var.g("vip_new_benefits_guide_dialog_show", true);
                LinkedHashSet linkedHashSet = MainFragment.L;
                ((MainFragment) obj).V();
                return Unit.a;
            case 15:
                MyListBooksEditView myListBooksEditView = (MyListBooksEditView) obj;
                return z02.c(LayoutInflater.from(myListBooksEditView.getContext()), R.layout.view_my_list_books_edit, myListBooksEditView, true);
            case 16:
                qy6 qy6Var = (qy6) obj;
                w7b w7bVarC7 = z02.c(qy6Var.getLayoutInflater(), R.layout.dialog_negative_feed_back_tips_layout, null, false);
                qy6Var.setContentView(w7bVarC7.d);
                return w7bVarC7;
            case 17:
                o17 o17Var = (o17) obj;
                w7b w7bVarC8 = z02.c(o17Var.getLayoutInflater(), R.layout.dialog_new_bind_email_layout, null, false);
                o17Var.setContentView(w7bVarC8.d);
                return w7bVarC8;
            case 18:
                w17 w17Var = (w17) obj;
                w7b w7bVarC9 = z02.c(w17Var.getLayoutInflater(), R.layout.common_dialog_new_layout, null, false);
                w17Var.setContentView(w7bVarC9.d);
                return w7bVarC9;
            case 19:
                NewDeleteHistoryView newDeleteHistoryView = (NewDeleteHistoryView) obj;
                return z02.c(LayoutInflater.from(newDeleteHistoryView.getContext()), R.layout.view_new_delete_history, newDeleteHistoryView, true);
            case 20:
                NewEditBottomActionView newEditBottomActionView = (NewEditBottomActionView) obj;
                return z02.c(LayoutInflater.from(newEditBottomActionView.getContext()), R.layout.view_new_edit_bottom_action_layout, newEditBottomActionView, true);
            case 21:
                NewMyListDeleteView newMyListDeleteView = (NewMyListDeleteView) obj;
                return z02.c(LayoutInflater.from(newMyListDeleteView.getContext()), R.layout.view_new_my_list_delete_layout, newMyListDeleteView, true);
            case 22:
                b5 b5Var = (b5) obj;
                w7b w7bVarC10 = z02.c(b5Var.getLayoutInflater(), R.layout.dialog_new_vip_benefits_layout, null, false);
                b5Var.setContentView(w7bVarC10.d);
                return w7bVarC10;
            case 23:
                w71 w71Var = (w71) obj;
                w7b w7bVarC11 = z02.c(w71Var.getLayoutInflater(), R.layout.dialog_normal_apply_notification_permision_layout, null, false);
                w71Var.setContentView(w7bVarC11.d);
                return w7bVarC11;
            case 24:
                com.newleaf.app.android.victor.dialog.g gVar = (com.newleaf.app.android.victor.dialog.g) obj;
                w7b w7bVarC12 = z02.c(gVar.getLayoutInflater(), R.layout.dialog_notice_layout, null, false);
                gVar.setContentView(w7bVarC12.d);
                return w7bVarC12;
            case 25:
                n67 n67Var = (n67) obj;
                w7b w7bVarC13 = z02.c(n67Var.getLayoutInflater(), R.layout.dialog_notice_subscribe_layout, null, false);
                n67Var.setContentView(w7bVarC13.d);
                return w7bVarC13;
            case 26:
                ((NovelUnlockHelperFragment) obj).l();
                return Unit.a;
            case 27:
                dn7 dn7Var = (dn7) obj;
                w7b w7bVarC14 = z02.c(dn7Var.getLayoutInflater(), R.layout.dialog_pay_retention_layout, null, false);
                dn7Var.setContentView(w7bVarC14.d);
                return w7bVarC14;
            case 28:
                PaymentMethodView paymentMethodView = (PaymentMethodView) obj;
                return z02.c(LayoutInflater.from(paymentMethodView.getContext()), R.layout.view_new_payment_method_layout, paymentMethodView, true);
            default:
                ((View) obj).setVisibility(8);
                return Unit.a;
        }
    }
}

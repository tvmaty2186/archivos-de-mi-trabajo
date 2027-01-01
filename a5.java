package defpackage;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.CurVoteCountView;
import com.newleaf.app.android.victor.hall.category.CategoryFilterStickyViewV2;
import com.newleaf.app.android.victor.hall.discover.newhall.view.DiscoverCategoryFilterStickyViewV2;
import com.newleaf.app.android.victor.hall.discover.newhall.view.DiscoverCategoryFilterViewV2;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.player.ad.view.CommonVideoCardView;
import com.newleaf.app.android.victor.player.view.CatalogView;
import com.newleaf.app.android.victor.player.view.CompletePlayRewardView;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.ContinueToWatchTopHintView;
import com.newleaf.app.android.victor.view.CountDownDaySplitTextView;
import com.newleaf.app.android.victor.view.CountDownSplitTextView;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import com.newleaf.app.android.victor.view.DeleteLibraryView;
import com.newleaf.app.android.victor.view.DeleteLibraryView2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a5 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ a5(KeyEvent.Callback callback, int i2) {
        this.a = i2;
        this.b = callback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i2) {
            case 0:
                b5 b5Var = (b5) callback;
                w7b w7bVarC = z02.c(b5Var.getLayoutInflater(), R.layout.dialog_account_banned_layout, null, false);
                b5Var.setContentView(w7bVarC.d);
                return w7bVarC;
            case 1:
                th thVar = (th) callback;
                w7b w7bVarC2 = z02.c(thVar.getLayoutInflater(), R.layout.dialog_ais_vip_recover_layout, null, false);
                thVar.setContentView(w7bVarC2.d);
                return w7bVarC2;
            case 2:
                pm0 pm0Var = (pm0) callback;
                w7b w7bVarC3 = z02.c(pm0Var.getLayoutInflater(), R.layout.dialog_bind_phone_error, null, false);
                pm0Var.setContentView(w7bVarC3.d);
                return w7bVarC3;
            case 3:
                rm0 rm0Var = (rm0) callback;
                w7b w7bVarC4 = z02.c(rm0Var.getLayoutInflater(), R.layout.dialog_binding_login, null, false);
                rm0Var.setContentView(w7bVarC4.d);
                return w7bVarC4;
            case 4:
                BookCoverView bookCoverView = (BookCoverView) callback;
                return z02.c(LayoutInflater.from(bookCoverView.getContext()), R.layout.view_book_cover, bookCoverView, true);
            case 5:
                CatalogView catalogView = (CatalogView) callback;
                return z02.c(LayoutInflater.from(catalogView.getContext()), R.layout.view_catalog_layout, catalogView, true);
            case 6:
                CategoryFilterStickyViewV2 categoryFilterStickyViewV2 = (CategoryFilterStickyViewV2) callback;
                return z02.c(LayoutInflater.from(categoryFilterStickyViewV2.getContext()), R.layout.view_category_filter_sticky_v2, categoryFilterStickyViewV2, true);
            case 7:
                t31 t31Var = (t31) callback;
                w7b w7bVarC5 = z02.c(t31Var.getLayoutInflater(), R.layout.dialog_change_bind_email_layout, null, false);
                t31Var.setContentView(w7bVarC5.d);
                return w7bVarC5;
            case 8:
                w71 w71Var = (w71) callback;
                w7b w7bVarC6 = z02.c(w71Var.getLayoutInflater(), R.layout.dialog_claim_vote_layout, null, false);
                w71Var.setContentView(w7bVarC6.d);
                return w7bVarC6;
            case 9:
                nc1 nc1Var = (nc1) callback;
                w7b w7bVarC7 = z02.c(nc1Var.getLayoutInflater(), R.layout.dialog_coins_experience, null, false);
                nc1Var.setContentView(w7bVarC7.d);
                return w7bVarC7;
            case 10:
                th1 th1Var = (th1) callback;
                w7b w7bVarC8 = z02.c(th1Var.getLayoutInflater(), R.layout.dialog_common_coupons_layout, null, false);
                th1Var.setContentView(w7bVarC8.d);
                return w7bVarC8;
            case 11:
                CommonVideoCardView commonVideoCardView = (CommonVideoCardView) callback;
                return z02.c(LayoutInflater.from(commonVideoCardView.getContext()), R.layout.item_video_card_common, commonVideoCardView, true);
            case 12:
                yi1 yi1Var = (yi1) callback;
                w7b w7bVarC9 = z02.c(yi1Var.getLayoutInflater(), R.layout.dialog_compesation_layout, null, false);
                yi1Var.setContentView(w7bVarC9.d);
                return w7bVarC9;
            case 13:
                CompletePlayRewardView completePlayRewardView = (CompletePlayRewardView) callback;
                return z02.c(LayoutInflater.from(completePlayRewardView.getContext()), R.layout.view_complete_play_reward, completePlayRewardView, true);
            case 14:
                tj1 tj1Var = (tj1) callback;
                w7b w7bVarC10 = z02.c(tj1Var.getLayoutInflater(), R.layout.dialog_completed_play_feedback_layout, null, false);
                tj1Var.setContentView(w7bVarC10.d);
                return w7bVarC10;
            case 15:
                vj1 vj1Var = (vj1) callback;
                w7b w7bVarC11 = z02.c(vj1Var.getLayoutInflater(), R.layout.dialog_completed_play_feedback_sub_layout, null, false);
                vj1Var.setContentView(w7bVarC11.d);
                return w7bVarC11;
            case 16:
                xm1 xm1Var = (xm1) callback;
                w7b w7bVarC12 = z02.c(xm1Var.getLayoutInflater(), R.layout.dialog_confirm_layout, null, false);
                xm1Var.setContentView(w7bVarC12.d);
                return w7bVarC12;
            case 17:
                ContinueToWatchTopHintView continueToWatchTopHintView = (ContinueToWatchTopHintView) callback;
                return z02.c(LayoutInflater.from(continueToWatchTopHintView.getContext()), R.layout.view_continue_to_watch_top_hint, continueToWatchTopHintView, true);
            case 18:
                ContinueWatchCardView continueWatchCardView = (ContinueWatchCardView) callback;
                return z02.c(LayoutInflater.from(continueWatchCardView.getContext()), R.layout.view_foryou_continue_watch_card_layout, continueWatchCardView, true);
            case 19:
                CountDownDaySplitTextView countDownDaySplitTextView = (CountDownDaySplitTextView) callback;
                return z02.c(LayoutInflater.from(countDownDaySplitTextView.getContext()), R.layout.countdown_day_text_layout, countDownDaySplitTextView, true);
            case 20:
                CountDownSplitTextView countDownSplitTextView = (CountDownSplitTextView) callback;
                return z02.c(LayoutInflater.from(countDownSplitTextView.getContext()), R.layout.countdown_text_layout, countDownSplitTextView, true);
            case 21:
                CurVoteCountView curVoteCountView = (CurVoteCountView) callback;
                return z02.c(LayoutInflater.from(curVoteCountView.getContext()), R.layout.view_cur_vote_count, curVoteCountView, true);
            case 22:
                w42 w42Var = (w42) callback;
                w7b w7bVarC13 = z02.c(w42Var.getLayoutInflater(), R.layout.dialog_recommend_works_layout, null, false);
                w42Var.setContentView(w7bVarC13.d);
                return w7bVarC13;
            case 23:
                x42 x42Var = (x42) callback;
                w7b w7bVarC14 = z02.c(x42Var.getLayoutInflater(), R.layout.dialog_recommend_works_layout, null, false);
                x42Var.setContentView(w7bVarC14.d);
                return w7bVarC14;
            case 24:
                wd2 wd2Var = (wd2) callback;
                w7b w7bVarC15 = z02.c(wd2Var.getLayoutInflater(), R.layout.dialog_delete_account_limit_v2, null, false);
                wd2Var.setContentView(w7bVarC15.d);
                return w7bVarC15;
            case 25:
                DeleteHistoryView deleteHistoryView = (DeleteHistoryView) callback;
                return z02.c(LayoutInflater.from(deleteHistoryView.getContext()), R.layout.view_delete_history, deleteHistoryView, true);
            case 26:
                DeleteLibraryView deleteLibraryView = (DeleteLibraryView) callback;
                return z02.c(LayoutInflater.from(deleteLibraryView.getContext()), R.layout.view_delete_library, deleteLibraryView, true);
            case 27:
                DeleteLibraryView2 deleteLibraryView2 = (DeleteLibraryView2) callback;
                return z02.c(LayoutInflater.from(deleteLibraryView2.getContext()), R.layout.view_new_delete_book_layout, deleteLibraryView2, true);
            case 28:
                DiscoverCategoryFilterStickyViewV2 discoverCategoryFilterStickyViewV2 = (DiscoverCategoryFilterStickyViewV2) callback;
                return z02.c(LayoutInflater.from(discoverCategoryFilterStickyViewV2.getContext()), R.layout.view_discover_category_filter_sticky_v2, discoverCategoryFilterStickyViewV2, true);
            default:
                DiscoverCategoryFilterViewV2 discoverCategoryFilterViewV2 = (DiscoverCategoryFilterViewV2) callback;
                return z02.c(LayoutInflater.from(discoverCategoryFilterViewV2.getContext()), R.layout.view_discover_category_filter_v2, discoverCategoryFilterViewV2, true);
        }
    }
}

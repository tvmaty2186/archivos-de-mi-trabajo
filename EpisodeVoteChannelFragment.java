package com.newleaf.app.android.victor.common.vote.v2;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.CurVoteCountView;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.common.vote.PreviousWinsTopBean;
import com.newleaf.app.android.victor.common.vote.VoteRetentionScene;
import com.newleaf.app.android.victor.common.vote.VoteRetentionType;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.common.vote.v2.c;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTab;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment;
import com.newleaf.app.android.victor.view.CustomNestedScrollView;
import com.newleaf.app.android.victor.view.LinearLayoutAtViewPager2;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bbb;
import defpackage.bjb;
import defpackage.cjb;
import defpackage.ckb;
import defpackage.cw1;
import defpackage.djb;
import defpackage.dkb;
import defpackage.ebb;
import defpackage.ekb;
import defpackage.fkb;
import defpackage.gba;
import defpackage.gc1;
import defpackage.gf7;
import defpackage.goa;
import defpackage.h9c;
import defpackage.in7;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.js1;
import defpackage.jx1;
import defpackage.ki1;
import defpackage.ky0;
import defpackage.l2c;
import defpackage.lt8;
import defpackage.m01;
import defpackage.mr6;
import defpackage.nt2;
import defpackage.oa3;
import defpackage.oz;
import defpackage.oz3;
import defpackage.p57;
import defpackage.pa3;
import defpackage.px8;
import defpackage.qh;
import defpackage.r34;
import defpackage.ra3;
import defpackage.rv;
import defpackage.s2b;
import defpackage.u8b;
import defpackage.va3;
import defpackage.w34;
import defpackage.wq8;
import defpackage.x94;
import defpackage.xjb;
import defpackage.ya;
import defpackage.yjb;
import defpackage.yk7;
import defpackage.yt9;
import defpackage.z69;
import defpackage.zab;
import defpackage.zjb;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/v2/EpisodeVoteChannelFragment;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/BaseDiscoverFragment;", "Loz3;", "Lcom/newleaf/app/android/victor/common/vote/v2/c;", "<init>", "()V", "yi0", "sa3", "ua3", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EpisodeVoteChannelFragment extends BaseDiscoverFragment<oz3, c> {
    public final zab j;
    public int k;
    public boolean m;
    public int[] n;
    public ckb q;
    public boolean r;
    public yt9 s;
    public float l = 310.0f;
    public final Lazy o = kotlin.a.b(new pa3(this, 0));
    public final gc1 p = new gc1(18);

    public EpisodeVoteChannelFragment() {
        final Function0 function0 = null;
        this.j = new zab(wq8.a(bjb.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void D(float f, int i2) {
        if (isAdded() && q()) {
            CustomNestedScrollView customNestedScrollView = ((oz3) k()).A;
            customNestedScrollView.getClass();
            jr0.E(customNestedScrollView, 0, i2, 0, 0);
            View view = ((oz3) k()).O;
            view.getClass();
            jr0.E(view, 0, i2, 0, 0);
        }
    }

    public final void H() {
        ConstraintLayout constraintLayout = ((oz3) k()).w;
        constraintLayout.getClass();
        if (!constraintLayout.isLaidOut() || constraintLayout.isLayoutRequested()) {
            constraintLayout.addOnLayoutChangeListener(new qh(this, 8));
            return;
        }
        AppCompatTextView appCompatTextView = ((oz3) k()).G;
        appCompatTextView.getClass();
        w34.J(appCompatTextView, new String[]{"#FFF1D9", "#FF9350"}, 1);
        AppCompatTextView appCompatTextView2 = ((oz3) k()).H;
        appCompatTextView2.getClass();
        w34.J(appCompatTextView2, new String[]{"#FFF1D9", "#FF9350"}, 1);
    }

    public final void I() {
        Unit unit;
        try {
            px8 px8Var = Result.Companion;
            ckb ckbVar = this.q;
            if (ckbVar != null) {
                ckbVar.dismiss();
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        this.q = null;
        this.r = false;
    }

    public final boolean J() {
        FragmentActivity activity;
        return z69.c || ((activity = getActivity()) != null && u8b.n(activity));
    }

    public final void K() {
        Set set = x94.a;
        Integer numValueOf = Integer.valueOf(J() ? R.drawable.img_vote_main_large_bg2 : R.drawable.img_vote_main_bg2);
        ImageView imageView = ((oz3) k()).t;
        imageView.getClass();
        x94.f(numValueOf, imageView, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(z69.a(this.l))), null, 4060);
    }

    public final boolean L() {
        FragmentActivity activity = getActivity();
        EpisodeVoteActivity episodeVoteActivity = activity instanceof EpisodeVoteActivity ? (EpisodeVoteActivity) activity : null;
        int i2 = 0;
        if (episodeVoteActivity == null) {
            return false;
        }
        if (!isAdded() || !getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) || episodeVoteActivity.isFinishing() || episodeVoteActivity.isDestroyed() || getParentFragmentManager().N()) {
            episodeVoteActivity.finish();
            return true;
        }
        if (this.r) {
            return true;
        }
        c cVar = (c) l();
        fkb fkbVar = new fkb(VoteRetentionScene.RANKING, cVar.L, cVar.M, Integer.valueOf(cVar.Q), cVar.N);
        dkb dkbVarA = ekb.a.a();
        this.p.getClass();
        yk7 yk7VarC = gc1.c(fkbVar, dkbVarA);
        if (yk7VarC.equals(xjb.q)) {
            episodeVoteActivity.finish();
            return true;
        }
        if (yk7VarC instanceof yjb) {
            O(episodeVoteActivity, VoteRetentionType.REMAINING_VOTES, ((yjb) yk7VarC).q, new nt2(14));
            return true;
        }
        if (!(yk7VarC instanceof zjb)) {
            l2c.g();
            return false;
        }
        zjb zjbVar = (zjb) yk7VarC;
        O(episodeVoteActivity, VoteRetentionType.VOTE_TASKS, zjbVar.r, new a(i2, this, zjbVar));
        return true;
    }

    public final void M() {
        boolean zJ = J();
        ConstraintLayout constraintLayout = ((oz3) k()).w;
        constraintLayout.getClass();
        u8b.a(constraintLayout, -1, Integer.valueOf(goa.e(zJ ? 491.0f : 505.0f)));
        ImageView imageView = ((oz3) k()).v;
        imageView.getClass();
        boolean zJ2 = J();
        int i2 = Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE;
        u8b.a(imageView, -1, Integer.valueOf(goa.e(zJ2 ? 480 : 310)));
        ImageView imageView2 = ((oz3) k()).v;
        imageView2.getClass();
        goa.u(zJ ? goa.e(0.0f) : goa.e(162.0f), imageView2);
        AppCompatTextView appCompatTextView = ((oz3) k()).G;
        appCompatTextView.getClass();
        goa.u(goa.e(zJ ? 74.0f : 88.0f), appCompatTextView);
        AppCompatTextView appCompatTextView2 = ((oz3) k()).H;
        appCompatTextView2.getClass();
        goa.u(goa.e(zJ ? 91.0f : 105.0f), appCompatTextView2);
        RoundImageView roundImageView = ((oz3) k()).u;
        roundImageView.getClass();
        goa.u(goa.e(zJ ? 148.0f : 162.0f), roundImageView);
        AppCompatTextView appCompatTextView3 = ((oz3) k()).L;
        appCompatTextView3.getClass();
        goa.u(goa.e(zJ ? 443.0f : 457.0f), appCompatTextView3);
        ((oz3) k()).G.setTextColor(-1);
        ((oz3) k()).H.setTextColor(-1);
        H();
        P();
        goa.n(new pa3(this, 1), ((oz3) k()).L);
        AppCompatTextView appCompatTextView4 = ((oz3) k()).L;
        appCompatTextView4.getClass();
        jr0.O(appCompatTextView4, goa.e(4.0f));
        AppCompatTextView appCompatTextView5 = ((oz3) k()).L;
        Context context = ((oz3) k()).L.getContext();
        context.getClass();
        appCompatTextView5.setBackground(new djb(context, djb.f2625i, R.drawable.btn_vote_light, 4));
        Set set = x94.a;
        Integer numValueOf = Integer.valueOf(J() ? R.drawable.img_vote_main_large_bg1 : R.drawable.img_vote_main_bg1);
        ImageView imageView3 = ((oz3) k()).v;
        imageView3.getClass();
        Integer numValueOf2 = Integer.valueOf(z69.i());
        if (J()) {
            i2 = 480;
        }
        x94.f(numValueOf, imageView3, new Pair(numValueOf2, Integer.valueOf(goa.e(i2))), null, 4060);
    }

    public final void O(EpisodeVoteActivity episodeVoteActivity, VoteRetentionType voteRetentionType, int i2, Function0 function0) {
        if (!isAdded() || !getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) || episodeVoteActivity.isFinishing() || episodeVoteActivity.isDestroyed() || getParentFragmentManager().N()) {
            episodeVoteActivity.finish();
            return;
        }
        this.r = true;
        int i3 = ckb.n;
        ckb ckbVarE0 = in7.E0(episodeVoteActivity, voteRetentionType, i2, function0, new jx1(episodeVoteActivity, 12), new ra3(voteRetentionType, 0), new pa3(this, 2));
        this.q = ckbVarE0;
        if (ckbVarE0 == null) {
            this.r = false;
            episodeVoteActivity.finish();
        }
    }

    public final void P() {
        AppCompatTextView appCompatTextView = ((oz3) k()).F;
        appCompatTextView.getClass();
        int[] iArrD = Build.VERSION.SDK_INT >= 27 ? gba.d(appCompatTextView) : appCompatTextView.getAutoSizeTextAvailableSizes();
        iArrD.getClass();
        if (iArrD.length != 0) {
            this.n = iArrD;
        }
        int[] iArr = this.n;
        ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
        layoutParams.height = -2;
        appCompatTextView.setLayoutParams(layoutParams);
        if (iArr != null) {
            int[] iArr2 = iArr.length == 0 ? null : iArr;
            if (iArr2 != null) {
                r34.I(appCompatTextView, 0);
                appCompatTextView.setTextSize(0, oz.G(iArr2));
            }
        }
        appCompatTextView.requestLayout();
        gf7.a(appCompatTextView, new ky0(appCompatTextView, 3, iArr, appCompatTextView));
    }

    public final void Q(boolean z) {
        StartPlay start_play;
        StartPlay start_play2;
        String chapter_id;
        StartPlay start_play3;
        String book_id;
        if (z) {
            PreviousWinsTopBean previousWinsTopBean = (PreviousWinsTopBean) ((c) l()).p.getValue();
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            p57.p("past_win_top_show", Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene", cVar.a, (previousWinsTopBean == null || (start_play3 = previousWinsTopBean.getStart_play()) == null || (book_id = start_play3.getBook_id()) == null) ? "" : book_id, (previousWinsTopBean == null || (start_play2 = previousWinsTopBean.getStart_play()) == null || (chapter_id = start_play2.getChapter_id()) == null) ? "" : chapter_id, (previousWinsTopBean == null || (start_play = previousWinsTopBean.getStart_play()) == null) ? -1 : start_play.getChapter_index(), 0, 0, 0, 0, 0, null, null, null, 0, 32704);
        }
        this.m = z;
        Group group = ((oz3) k()).s;
        group.getClass();
        group.setVisibility(!z ? 0 : 8);
        ConstraintLayout constraintLayout = ((oz3) k()).w;
        constraintLayout.getClass();
        constraintLayout.setVisibility(z ? 0 : 8);
        if (z) {
            CurVoteCountView curVoteCountView = ((oz3) k()).P;
            curVoteCountView.getClass();
            curVoteCountView.setVisibility(8);
        }
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.f(((oz3) k()).r);
        dVar.e(R.id.tab_layout, 3);
        if (z) {
            dVar.h(R.id.tab_layout, 3, R.id.layout_previous_wins_header, 4, goa.e(24.0f));
        } else {
            dVar.h(R.id.tab_layout, 3, R.id.view_vote_count, 4, goa.e(16.0f));
            dVar.k(R.id.tab_layout).e.O = 0;
        }
        dVar.b(((oz3) k()).r);
        if (z) {
            H();
        }
    }

    public final void R() {
        int measuredHeight;
        int iA;
        int iA2;
        LinearLayoutAtViewPager2 linearLayoutAtViewPager2 = ((oz3) k()).x;
        linearLayoutAtViewPager2.getClass();
        u8b.a(linearLayoutAtViewPager2, -1, Integer.valueOf(z69.h()));
        if (getActivity() instanceof MainActivity) {
            if (B() && C()) {
                measuredHeight = ((oz3) k()).z.getMeasuredHeight();
                iA = z69.a(76.0f) + z69.b;
                iA2 = z69.a(18.0f);
            } else if ((!B() || C()) && !B() && C()) {
                measuredHeight = ((oz3) k()).z.getMeasuredHeight();
                iA = z69.b;
                iA2 = z69.a(58.0f);
            } else {
                measuredHeight = ((oz3) k()).z.getMeasuredHeight();
                iA = z69.b;
                iA2 = z69.a(58.0f);
            }
            int i2 = measuredHeight - (iA2 + iA);
            View view = ((oz3) k()).O;
            view.getClass();
            view.setVisibility(0);
            this.k = ((oz3) k()).z.getMeasuredHeight() - i2;
            View view2 = ((oz3) k()).O;
            view2.getClass();
            u8b.a(view2, -1, Integer.valueOf(goa.e(44.0f) + this.k));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_episode_vote_channel_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String voteId;
        String bookId;
        HallSecondChannelTab tab;
        mr6 mr6Var;
        c cVar = (c) l();
        Bundle arguments = getArguments();
        cVar.f1943i = arguments != null ? (Arguments) arguments.getParcelable("argument_extra") : null;
        Arguments arguments2 = ((c) l()).f1943i;
        String str = "";
        if (arguments2 == null || !arguments2.getIsHall()) {
            c cVar2 = (c) l();
            Arguments arguments3 = ((c) l()).f1943i;
            if (arguments3 == null || (voteId = arguments3.getVoteId()) == null) {
                voteId = "";
            }
            Arguments arguments4 = ((c) l()).f1943i;
            if (arguments4 != null && (bookId = arguments4.getBookId()) != null) {
                str = bookId;
            }
            Arguments arguments5 = ((c) l()).f1943i;
            int needVotePage = arguments5 != null ? arguments5.getNeedVotePage() : 0;
            Arguments arguments6 = ((c) l()).f1943i;
            cVar2.m(needVotePage, arguments6 != null ? arguments6.getPageType() : 1, voteId, str);
            return;
        }
        c cVar3 = (c) l();
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVarX = x();
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f fVarY = y();
        Bundle arguments7 = getArguments();
        cVar3.G = eVarX;
        cVar3.H = fVarY;
        if (arguments7 != null) {
            arguments7.getInt("hall_content_position");
            cVar3.E = arguments7.getInt("hall_first_channel_id");
            Serializable serializable = arguments7.getSerializable("hall_second_channel_info");
            cVar3.F = serializable instanceof HallSecondChannelDetail ? (HallSecondChannelDetail) serializable : null;
        }
        HallSecondChannelDetail hallSecondChannelDetail = cVar3.F;
        if (hallSecondChannelDetail != null && (tab = hallSecondChannelDetail.getTab()) != null && tab.isShowRedPoint()) {
            Lazy lazy = s2b.a;
            HallSecondChannelDetail hallSecondChannelDetail2 = cVar3.F;
            s2b.t(hallSecondChannelDetail2 != null ? hallSecondChannelDetail2.getRedPointTabMark() : null);
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar = cVar3.G;
            if (eVar != null && (mr6Var = eVar.x) != null) {
                HallSecondChannelDetail hallSecondChannelDetail3 = cVar3.F;
                mr6Var.postValue(hallSecondChannelDetail3 != null ? hallSecondChannelDetail3.getRedPointTabMark() : null);
            }
        }
        HallResponse hallResponseP = eVarX != null ? eVarX.p(cVar3.E, cVar3.F) : null;
        if (hallResponseP != null) {
            ArrayList<HallBookShelf> lists = hallResponseP.getLists();
            HallBookShelf hallBookShelf = lists != null ? (HallBookShelf) CollectionsKt.firstOrNull(lists) : null;
            if ((hallBookShelf != null ? hallBookShelf.getWebInfo() : null) != null) {
                hallBookShelf.getBs_id();
                hallResponseP.getShow_session_id();
                String vote_id = hallBookShelf.getWebInfo().getVote_id();
                int i2 = hallBookShelf.getWebInfo().getApp_page() == 6 ? 1 : 2;
                if (vote_id == null) {
                    vote_id = "";
                }
                cVar3.m(0, i2, vote_id, "");
            } else {
                cVar3.k(RefreshScene.SWITCH_TAB, true);
            }
        }
        if (hallResponseP == null || !hallResponseP.getIsNetData()) {
            cVar3.k(RefreshScene.SWITCH_TAB, true);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((oz3) k()).A.setCanIntercept(new ya(this, 9));
        int i2 = 3;
        ((oz3) k()).A.setOnScroll(new oa3(this, i2));
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = ((oz3) k()).z;
        int i3 = 4;
        victorRefreshLayoutV4.setOnListenerScrollDirection(new oa3(this, i3));
        victorRefreshLayoutV4.setVictorRefresh(new h9c(this, 22));
        ((oz3) k()).y.setEmptyButtonText(ji1.o(R.string.try_again));
        ((oz3) k()).y.setEmptyErrorMsg(getString(R.string.data_is_empty));
        ((oz3) k()).y.setShowButtonToEmpty(false);
        ((oz3) k()).y.setOnClickRefresh(new pa3(this, i2));
        int i4 = 2;
        if (getActivity() instanceof MainActivity) {
            ConstraintLayout constraintLayout = ((oz3) k()).D.s;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            AppCompatTextView appCompatTextView = ((oz3) k()).E;
            appCompatTextView.getClass();
            goa.u(goa.e(100.0f), appCompatTextView);
            ((oz3) k()).E.setTextSize(2, 14.0f);
            r34.H(((oz3) k()).E, goa.e(7.0f), goa.e(14.0f));
            AppCompatTextView appCompatTextView2 = ((oz3) k()).K;
            appCompatTextView2.getClass();
            goa.u(goa.e(117.0f), appCompatTextView2);
            ((oz3) k()).K.setTextSize(2, 18.0f);
            r34.H(((oz3) k()).K, goa.e(11.0f), goa.e(22.0f));
            if (J()) {
                ImageView imageView = ((oz3) k()).t;
                imageView.getClass();
                goa.u(goa.e(-40.0f), imageView);
                this.l = 437.0f;
            } else {
                ImageView imageView2 = ((oz3) k()).t;
                imageView2.getClass();
                goa.u(goa.e(-20.0f), imageView2);
                this.l = 342.0f;
            }
        } else {
            ConstraintLayout constraintLayout2 = ((oz3) k()).D.s;
            constraintLayout2.getClass();
            constraintLayout2.setVisibility(0);
            AppCompatTextView appCompatTextView3 = ((oz3) k()).E;
            appCompatTextView3.getClass();
            goa.u(goa.e(33.0f), appCompatTextView3);
            ((oz3) k()).E.setTextSize(2, 14.0f);
            r34.H(((oz3) k()).E, goa.e(7.0f), goa.e(14.0f));
            AppCompatTextView appCompatTextView4 = ((oz3) k()).K;
            appCompatTextView4.getClass();
            goa.u(goa.e(49.0f), appCompatTextView4);
            ((oz3) k()).z.setEnableRefresh(false);
            ((oz3) k()).K.setTextSize(2, 22.0f);
            r34.H(((oz3) k()).K, goa.e(11.0f), goa.e(22.0f));
            if (J()) {
                ImageView imageView3 = ((oz3) k()).t;
                imageView3.getClass();
                goa.u(goa.e(-70.0f), imageView3);
                this.l = 437.0f;
            } else {
                ImageView imageView4 = ((oz3) k()).t;
                imageView4.getClass();
                goa.u(goa.e(-40.0f), imageView4);
                this.l = 342.0f;
            }
        }
        ImageView imageView5 = ((oz3) k()).t;
        ViewGroup.LayoutParams layoutParams = ((oz3) k()).t.getLayoutParams();
        layoutParams.height = z69.a(this.l);
        imageView5.setLayoutParams(layoutParams);
        ((oz3) k()).D.t.setText(getString(R.string.rule_character));
        goa.n(new pa3(this, i3), ((oz3) k()).D.q);
        goa.n(new pa3(this, 5), ((oz3) k()).D.t);
        oz3 oz3Var = (oz3) k();
        oz3Var.M.setSaveEnabled(false);
        int i5 = 1;
        oz3Var.C.setSnapOnTabClick(true);
        ((oz3) k()).C.addOnLayoutChangeListener(new m01(this, i5));
        ((oz3) k()).C.setOnPageSelectedAction(new oa3(this, i4));
        M();
        K();
        R();
        rv.Y(this, new oa3(this, i5));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        I();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (q()) {
            ((oz3) k()).z.a();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return c.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("hall_content_position") : 0) == 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        ((c) l()).f1942h.observe(this, new va3(0, new oa3(this, i2)));
        Class cls = Integer.TYPE;
        LiveEventBus.get(EventBusConfigKt.EVENT_VOTE_SUCCESS_REFRESH_DATA, cls).observe(this, new jc7(this) { // from class: qa3
            public final /* synthetic */ EpisodeVoteChannelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String voteId;
                int needVotePage;
                String bookId;
                String voteId2;
                String bookId2;
                Arguments arguments;
                String voteId3;
                String bookId3;
                int i3 = i2;
                String str = "";
                EpisodeVoteChannelFragment episodeVoteChannelFragment = this.b;
                switch (i3) {
                    case 0:
                        Arguments arguments2 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments2 != null && arguments2.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            c cVar = (c) episodeVoteChannelFragment.l();
                            Arguments arguments3 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments3 == null || (voteId = arguments3.getVoteId()) == null) {
                                voteId = "";
                            }
                            Arguments arguments4 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments4 != null && (bookId = arguments4.getBookId()) != null) {
                                str = bookId;
                            }
                            Arguments arguments5 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments5 != null ? arguments5.getNeedVotePage() : 0;
                            Arguments arguments6 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar.m(needVotePage, arguments6 != null ? arguments6.getPageType() : 1, voteId, str);
                        }
                        break;
                    case 1:
                        cjb cjbVar = (cjb) obj;
                        Arguments arguments7 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        String voteId4 = arguments7 != null ? arguments7.getVoteId() : null;
                        if (voteId4 != null && voteId4.length() != 0 && Intrinsics.b(cjbVar.a, voteId4)) {
                            c cVar2 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments8 = cVar2.f1943i;
                            String voteId5 = arguments8 != null ? arguments8.getVoteId() : null;
                            if (voteId5 != null && voteId5.length() != 0 && Intrinsics.b(cjbVar.a, voteId5)) {
                                cVar2.P++;
                                cVar2.M = Integer.valueOf(cjbVar.b);
                                break;
                            }
                        }
                        break;
                    case 2:
                        String str2 = (String) obj;
                        Arguments arguments9 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments9 != null && arguments9.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            if (str2 != null && str2.length() != 0 && (arguments = ((c) episodeVoteChannelFragment.l()).f1943i) != null) {
                                arguments.setVoteId(str2);
                            }
                            c cVar3 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments10 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments10 == null || (voteId2 = arguments10.getVoteId()) == null) {
                                voteId2 = "";
                            }
                            Arguments arguments11 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments11 != null && (bookId2 = arguments11.getBookId()) != null) {
                                str = bookId2;
                            }
                            Arguments arguments12 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments12 != null ? arguments12.getNeedVotePage() : 0;
                            Arguments arguments13 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar3.m(needVotePage, arguments13 != null ? arguments13.getPageType() : 1, voteId2, str);
                        }
                        break;
                    case 3:
                        if (((Integer) obj).intValue() > 0) {
                            Arguments arguments14 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments14 != null && arguments14.getIsHall()) {
                                ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                            } else {
                                c cVar4 = (c) episodeVoteChannelFragment.l();
                                Arguments arguments15 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments15 == null || (voteId3 = arguments15.getVoteId()) == null) {
                                    voteId3 = "";
                                }
                                Arguments arguments16 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments16 != null && (bookId3 = arguments16.getBookId()) != null) {
                                    str = bookId3;
                                }
                                Arguments arguments17 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                needVotePage = arguments17 != null ? arguments17.getNeedVotePage() : 0;
                                Arguments arguments18 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                cVar4.m(needVotePage, arguments18 != null ? arguments18.getPageType() : 1, voteId3, str);
                            }
                        }
                        break;
                    default:
                        Integer num = (Integer) obj;
                        c cVar5 = (c) episodeVoteChannelFragment.l();
                        num.getClass();
                        cVar5.Q = num.intValue();
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get("event_vote_balance_update", cjb.class).observe(this, new jc7(this) { // from class: qa3
            public final /* synthetic */ EpisodeVoteChannelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String voteId;
                int needVotePage;
                String bookId;
                String voteId2;
                String bookId2;
                Arguments arguments;
                String voteId3;
                String bookId3;
                int i4 = i3;
                String str = "";
                EpisodeVoteChannelFragment episodeVoteChannelFragment = this.b;
                switch (i4) {
                    case 0:
                        Arguments arguments2 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments2 != null && arguments2.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            c cVar = (c) episodeVoteChannelFragment.l();
                            Arguments arguments3 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments3 == null || (voteId = arguments3.getVoteId()) == null) {
                                voteId = "";
                            }
                            Arguments arguments4 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments4 != null && (bookId = arguments4.getBookId()) != null) {
                                str = bookId;
                            }
                            Arguments arguments5 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments5 != null ? arguments5.getNeedVotePage() : 0;
                            Arguments arguments6 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar.m(needVotePage, arguments6 != null ? arguments6.getPageType() : 1, voteId, str);
                        }
                        break;
                    case 1:
                        cjb cjbVar = (cjb) obj;
                        Arguments arguments7 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        String voteId4 = arguments7 != null ? arguments7.getVoteId() : null;
                        if (voteId4 != null && voteId4.length() != 0 && Intrinsics.b(cjbVar.a, voteId4)) {
                            c cVar2 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments8 = cVar2.f1943i;
                            String voteId5 = arguments8 != null ? arguments8.getVoteId() : null;
                            if (voteId5 != null && voteId5.length() != 0 && Intrinsics.b(cjbVar.a, voteId5)) {
                                cVar2.P++;
                                cVar2.M = Integer.valueOf(cjbVar.b);
                                break;
                            }
                        }
                        break;
                    case 2:
                        String str2 = (String) obj;
                        Arguments arguments9 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments9 != null && arguments9.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            if (str2 != null && str2.length() != 0 && (arguments = ((c) episodeVoteChannelFragment.l()).f1943i) != null) {
                                arguments.setVoteId(str2);
                            }
                            c cVar3 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments10 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments10 == null || (voteId2 = arguments10.getVoteId()) == null) {
                                voteId2 = "";
                            }
                            Arguments arguments11 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments11 != null && (bookId2 = arguments11.getBookId()) != null) {
                                str = bookId2;
                            }
                            Arguments arguments12 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments12 != null ? arguments12.getNeedVotePage() : 0;
                            Arguments arguments13 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar3.m(needVotePage, arguments13 != null ? arguments13.getPageType() : 1, voteId2, str);
                        }
                        break;
                    case 3:
                        if (((Integer) obj).intValue() > 0) {
                            Arguments arguments14 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments14 != null && arguments14.getIsHall()) {
                                ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                            } else {
                                c cVar4 = (c) episodeVoteChannelFragment.l();
                                Arguments arguments15 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments15 == null || (voteId3 = arguments15.getVoteId()) == null) {
                                    voteId3 = "";
                                }
                                Arguments arguments16 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments16 != null && (bookId3 = arguments16.getBookId()) != null) {
                                    str = bookId3;
                                }
                                Arguments arguments17 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                needVotePage = arguments17 != null ? arguments17.getNeedVotePage() : 0;
                                Arguments arguments18 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                cVar4.m(needVotePage, arguments18 != null ? arguments18.getPageType() : 1, voteId3, str);
                            }
                        }
                        break;
                    default:
                        Integer num = (Integer) obj;
                        c cVar5 = (c) episodeVoteChannelFragment.l();
                        num.getClass();
                        cVar5.Q = num.intValue();
                        break;
                }
            }
        });
        final int i4 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_VOTE_EXPIRED_DIALOG_DISMISS, String.class).observe(this, new jc7(this) { // from class: qa3
            public final /* synthetic */ EpisodeVoteChannelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String voteId;
                int needVotePage;
                String bookId;
                String voteId2;
                String bookId2;
                Arguments arguments;
                String voteId3;
                String bookId3;
                int i5 = i4;
                String str = "";
                EpisodeVoteChannelFragment episodeVoteChannelFragment = this.b;
                switch (i5) {
                    case 0:
                        Arguments arguments2 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments2 != null && arguments2.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            c cVar = (c) episodeVoteChannelFragment.l();
                            Arguments arguments3 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments3 == null || (voteId = arguments3.getVoteId()) == null) {
                                voteId = "";
                            }
                            Arguments arguments4 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments4 != null && (bookId = arguments4.getBookId()) != null) {
                                str = bookId;
                            }
                            Arguments arguments5 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments5 != null ? arguments5.getNeedVotePage() : 0;
                            Arguments arguments6 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar.m(needVotePage, arguments6 != null ? arguments6.getPageType() : 1, voteId, str);
                        }
                        break;
                    case 1:
                        cjb cjbVar = (cjb) obj;
                        Arguments arguments7 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        String voteId4 = arguments7 != null ? arguments7.getVoteId() : null;
                        if (voteId4 != null && voteId4.length() != 0 && Intrinsics.b(cjbVar.a, voteId4)) {
                            c cVar2 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments8 = cVar2.f1943i;
                            String voteId5 = arguments8 != null ? arguments8.getVoteId() : null;
                            if (voteId5 != null && voteId5.length() != 0 && Intrinsics.b(cjbVar.a, voteId5)) {
                                cVar2.P++;
                                cVar2.M = Integer.valueOf(cjbVar.b);
                                break;
                            }
                        }
                        break;
                    case 2:
                        String str2 = (String) obj;
                        Arguments arguments9 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments9 != null && arguments9.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            if (str2 != null && str2.length() != 0 && (arguments = ((c) episodeVoteChannelFragment.l()).f1943i) != null) {
                                arguments.setVoteId(str2);
                            }
                            c cVar3 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments10 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments10 == null || (voteId2 = arguments10.getVoteId()) == null) {
                                voteId2 = "";
                            }
                            Arguments arguments11 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments11 != null && (bookId2 = arguments11.getBookId()) != null) {
                                str = bookId2;
                            }
                            Arguments arguments12 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments12 != null ? arguments12.getNeedVotePage() : 0;
                            Arguments arguments13 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar3.m(needVotePage, arguments13 != null ? arguments13.getPageType() : 1, voteId2, str);
                        }
                        break;
                    case 3:
                        if (((Integer) obj).intValue() > 0) {
                            Arguments arguments14 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments14 != null && arguments14.getIsHall()) {
                                ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                            } else {
                                c cVar4 = (c) episodeVoteChannelFragment.l();
                                Arguments arguments15 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments15 == null || (voteId3 = arguments15.getVoteId()) == null) {
                                    voteId3 = "";
                                }
                                Arguments arguments16 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments16 != null && (bookId3 = arguments16.getBookId()) != null) {
                                    str = bookId3;
                                }
                                Arguments arguments17 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                needVotePage = arguments17 != null ? arguments17.getNeedVotePage() : 0;
                                Arguments arguments18 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                cVar4.m(needVotePage, arguments18 != null ? arguments18.getPageType() : 1, voteId3, str);
                            }
                        }
                        break;
                    default:
                        Integer num = (Integer) obj;
                        c cVar5 = (c) episodeVoteChannelFragment.l();
                        num.getClass();
                        cVar5.Q = num.intValue();
                        break;
                }
            }
        });
        final int i5 = 3;
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EpisodeVoteChannelFragment$observe$5(this, null), 3);
        ((c) l()).g.observe(this, new va3(0, new oa3(this, 5)));
        LiveEventBus.get(EventBusConfigKt.EVENT_WEB_REWARD_VOTE, cls).observe(this, new jc7(this) { // from class: qa3
            public final /* synthetic */ EpisodeVoteChannelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String voteId;
                int needVotePage;
                String bookId;
                String voteId2;
                String bookId2;
                Arguments arguments;
                String voteId3;
                String bookId3;
                int i6 = i5;
                String str = "";
                EpisodeVoteChannelFragment episodeVoteChannelFragment = this.b;
                switch (i6) {
                    case 0:
                        Arguments arguments2 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments2 != null && arguments2.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            c cVar = (c) episodeVoteChannelFragment.l();
                            Arguments arguments3 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments3 == null || (voteId = arguments3.getVoteId()) == null) {
                                voteId = "";
                            }
                            Arguments arguments4 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments4 != null && (bookId = arguments4.getBookId()) != null) {
                                str = bookId;
                            }
                            Arguments arguments5 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments5 != null ? arguments5.getNeedVotePage() : 0;
                            Arguments arguments6 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar.m(needVotePage, arguments6 != null ? arguments6.getPageType() : 1, voteId, str);
                        }
                        break;
                    case 1:
                        cjb cjbVar = (cjb) obj;
                        Arguments arguments7 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        String voteId4 = arguments7 != null ? arguments7.getVoteId() : null;
                        if (voteId4 != null && voteId4.length() != 0 && Intrinsics.b(cjbVar.a, voteId4)) {
                            c cVar2 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments8 = cVar2.f1943i;
                            String voteId5 = arguments8 != null ? arguments8.getVoteId() : null;
                            if (voteId5 != null && voteId5.length() != 0 && Intrinsics.b(cjbVar.a, voteId5)) {
                                cVar2.P++;
                                cVar2.M = Integer.valueOf(cjbVar.b);
                                break;
                            }
                        }
                        break;
                    case 2:
                        String str2 = (String) obj;
                        Arguments arguments9 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments9 != null && arguments9.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            if (str2 != null && str2.length() != 0 && (arguments = ((c) episodeVoteChannelFragment.l()).f1943i) != null) {
                                arguments.setVoteId(str2);
                            }
                            c cVar3 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments10 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments10 == null || (voteId2 = arguments10.getVoteId()) == null) {
                                voteId2 = "";
                            }
                            Arguments arguments11 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments11 != null && (bookId2 = arguments11.getBookId()) != null) {
                                str = bookId2;
                            }
                            Arguments arguments12 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments12 != null ? arguments12.getNeedVotePage() : 0;
                            Arguments arguments13 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar3.m(needVotePage, arguments13 != null ? arguments13.getPageType() : 1, voteId2, str);
                        }
                        break;
                    case 3:
                        if (((Integer) obj).intValue() > 0) {
                            Arguments arguments14 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments14 != null && arguments14.getIsHall()) {
                                ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                            } else {
                                c cVar4 = (c) episodeVoteChannelFragment.l();
                                Arguments arguments15 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments15 == null || (voteId3 = arguments15.getVoteId()) == null) {
                                    voteId3 = "";
                                }
                                Arguments arguments16 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments16 != null && (bookId3 = arguments16.getBookId()) != null) {
                                    str = bookId3;
                                }
                                Arguments arguments17 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                needVotePage = arguments17 != null ? arguments17.getNeedVotePage() : 0;
                                Arguments arguments18 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                cVar4.m(needVotePage, arguments18 != null ? arguments18.getPageType() : 1, voteId3, str);
                            }
                        }
                        break;
                    default:
                        Integer num = (Integer) obj;
                        c cVar5 = (c) episodeVoteChannelFragment.l();
                        num.getClass();
                        cVar5.Q = num.intValue();
                        break;
                }
            }
        });
        final int i6 = 4;
        LiveEventBus.get(EventBusConfigKt.EVENT_TODAY_VOTE_TASK_LEFT, cls).observe(this, new jc7(this) { // from class: qa3
            public final /* synthetic */ EpisodeVoteChannelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String voteId;
                int needVotePage;
                String bookId;
                String voteId2;
                String bookId2;
                Arguments arguments;
                String voteId3;
                String bookId3;
                int i7 = i6;
                String str = "";
                EpisodeVoteChannelFragment episodeVoteChannelFragment = this.b;
                switch (i7) {
                    case 0:
                        Arguments arguments2 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments2 != null && arguments2.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            c cVar = (c) episodeVoteChannelFragment.l();
                            Arguments arguments3 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments3 == null || (voteId = arguments3.getVoteId()) == null) {
                                voteId = "";
                            }
                            Arguments arguments4 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments4 != null && (bookId = arguments4.getBookId()) != null) {
                                str = bookId;
                            }
                            Arguments arguments5 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments5 != null ? arguments5.getNeedVotePage() : 0;
                            Arguments arguments6 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar.m(needVotePage, arguments6 != null ? arguments6.getPageType() : 1, voteId, str);
                        }
                        break;
                    case 1:
                        cjb cjbVar = (cjb) obj;
                        Arguments arguments7 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        String voteId4 = arguments7 != null ? arguments7.getVoteId() : null;
                        if (voteId4 != null && voteId4.length() != 0 && Intrinsics.b(cjbVar.a, voteId4)) {
                            c cVar2 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments8 = cVar2.f1943i;
                            String voteId5 = arguments8 != null ? arguments8.getVoteId() : null;
                            if (voteId5 != null && voteId5.length() != 0 && Intrinsics.b(cjbVar.a, voteId5)) {
                                cVar2.P++;
                                cVar2.M = Integer.valueOf(cjbVar.b);
                                break;
                            }
                        }
                        break;
                    case 2:
                        String str2 = (String) obj;
                        Arguments arguments9 = ((c) episodeVoteChannelFragment.l()).f1943i;
                        if (arguments9 != null && arguments9.getIsHall()) {
                            ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                        } else {
                            if (str2 != null && str2.length() != 0 && (arguments = ((c) episodeVoteChannelFragment.l()).f1943i) != null) {
                                arguments.setVoteId(str2);
                            }
                            c cVar3 = (c) episodeVoteChannelFragment.l();
                            Arguments arguments10 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments10 == null || (voteId2 = arguments10.getVoteId()) == null) {
                                voteId2 = "";
                            }
                            Arguments arguments11 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments11 != null && (bookId2 = arguments11.getBookId()) != null) {
                                str = bookId2;
                            }
                            Arguments arguments12 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            needVotePage = arguments12 != null ? arguments12.getNeedVotePage() : 0;
                            Arguments arguments13 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            cVar3.m(needVotePage, arguments13 != null ? arguments13.getPageType() : 1, voteId2, str);
                        }
                        break;
                    case 3:
                        if (((Integer) obj).intValue() > 0) {
                            Arguments arguments14 = ((c) episodeVoteChannelFragment.l()).f1943i;
                            if (arguments14 != null && arguments14.getIsHall()) {
                                ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                            } else {
                                c cVar4 = (c) episodeVoteChannelFragment.l();
                                Arguments arguments15 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments15 == null || (voteId3 = arguments15.getVoteId()) == null) {
                                    voteId3 = "";
                                }
                                Arguments arguments16 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                if (arguments16 != null && (bookId3 = arguments16.getBookId()) != null) {
                                    str = bookId3;
                                }
                                Arguments arguments17 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                needVotePage = arguments17 != null ? arguments17.getNeedVotePage() : 0;
                                Arguments arguments18 = ((c) episodeVoteChannelFragment.l()).f1943i;
                                cVar4.m(needVotePage, arguments18 != null ? arguments18.getPageType() : 1, voteId3, str);
                            }
                        }
                        break;
                    default:
                        Integer num = (Integer) obj;
                        c cVar5 = (c) episodeVoteChannelFragment.l();
                        num.getClass();
                        cVar5.Q = num.intValue();
                        break;
                }
            }
        });
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final View v() {
        return null;
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void E() {
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void F() {
    }
}

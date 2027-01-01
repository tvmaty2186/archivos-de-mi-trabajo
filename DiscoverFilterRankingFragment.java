package com.newleaf.app.android.victor.hall.discover.newhall;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import androidx.viewpager2.widget.ViewPager2;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTab;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import com.newleaf.app.android.victor.view.LinearLayoutAtViewPager2;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;
import defpackage.ab6;
import defpackage.b52;
import defpackage.fb;
import defpackage.goa;
import defpackage.jx1;
import defpackage.kz3;
import defpackage.lg4;
import defpackage.lz3;
import defpackage.mr6;
import defpackage.qp2;
import defpackage.qs7;
import defpackage.rp2;
import defpackage.s2b;
import defpackage.xa;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverFilterRankingFragment;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/BaseDiscoverFragment;", "Lkz3;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/viewmodel/d;", "<init>", "()V", "rp2", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverFilterRankingFragment extends BaseDiscoverFragment<kz3, d> {
    public final Lazy j = kotlin.a.b(new b52(16));

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void D(float f, int i2) {
        if (isAdded() && q()) {
            ConstraintLayout constraintLayout = ((kz3) k()).q;
            constraintLayout.getClass();
            goa.r(constraintLayout, null, Integer.valueOf(i2), null, null, 13);
        }
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void E() {
        this.f2020i = true;
        ((kz3) k()).t.e();
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void F() {
        DiscoverFilterRankingBookFragment discoverFilterRankingBookFragmentH = H();
        if (discoverFilterRankingBookFragmentH != null) {
            ((lz3) discoverFilterRankingBookFragmentH.k()).r.stopScroll();
            v layoutManager = ((lz3) discoverFilterRankingBookFragmentH.k()).r.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPosition(0);
            }
        }
    }

    public final DiscoverFilterRankingBookFragment H() {
        try {
            int currentItem = ((kz3) k()).x.getCurrentItem();
            q adapter = ((kz3) k()).x.getAdapter();
            if (adapter instanceof rp2) {
                Fragment fragmentH = ((rp2) adapter).h(currentItem);
                if (fragmentH instanceof DiscoverFilterRankingBookFragment) {
                    return (DiscoverFilterRankingBookFragment) fragmentH;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void I() {
        int iE;
        List<RankingPageFilterTag> time_filter;
        RankingPageResponse rankingPageResponse = (RankingPageResponse) ((d) l()).t.getValue();
        boolean z = ((rankingPageResponse == null || (time_filter = rankingPageResponse.getTime_filter()) == null) ? 0 : time_filter.size()) > 1;
        if (B() && C()) {
            iE = goa.e(141.0f);
        } else if (!B() || C()) {
            iE = (B() || !C()) ? goa.e(62.0f) : goa.e(100.0f);
        } else {
            iE = goa.e(100.0f);
        }
        XSlidingTabLayout2 xSlidingTabLayout2 = ((kz3) k()).v;
        xSlidingTabLayout2.getClass();
        xSlidingTabLayout2.setVisibility(z ? 0 : 8);
        LinearLayoutAtViewPager2 linearLayoutAtViewPager2 = ((kz3) k()).r;
        linearLayoutAtViewPager2.getClass();
        goa.r(linearLayoutAtViewPager2, null, Integer.valueOf(iE), null, null, 13);
        ViewPager2 viewPager2 = ((kz3) k()).x;
        viewPager2.getClass();
        goa.r(viewPager2, null, Integer.valueOf(z ? goa.e(8.0f) : 0), null, null, 13);
    }

    public final void J(DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment) {
        if (q() && discoverFilterRankingBookFragment == H()) {
            int iComputeVerticalScrollOffset = (discoverFilterRankingBookFragment == null || !discoverFilterRankingBookFragment.q()) ? 0 : ((lz3) discoverFilterRankingBookFragment.k()).r.computeVerticalScrollOffset();
            ((kz3) k()).w.setTranslationY(-(iComputeVerticalScrollOffset >= 0 ? iComputeVerticalScrollOffset : 0));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_discover_filter_ranking;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ArrayList<HallBookShelf> lists;
        HallBookShelf hallBookShelf;
        HallSecondChannelTab tab;
        mr6 mr6Var;
        d dVar = (d) l();
        e eVarX = x();
        f fVarY = y();
        Bundle arguments = getArguments();
        dVar.f2027i = eVarX;
        dVar.j = fVarY;
        List<Object> listRankingItems = null;
        if (arguments != null) {
            arguments.getInt("hall_content_position");
            dVar.g = arguments.getInt("hall_first_channel_id");
            Serializable serializable = arguments.getSerializable("hall_second_channel_info");
            dVar.f2026h = serializable instanceof HallSecondChannelDetail ? (HallSecondChannelDetail) serializable : null;
        }
        HallSecondChannelDetail hallSecondChannelDetail = dVar.f2026h;
        boolean z = true;
        if (hallSecondChannelDetail != null && (tab = hallSecondChannelDetail.getTab()) != null && tab.isShowRedPoint()) {
            Lazy lazy = s2b.a;
            HallSecondChannelDetail hallSecondChannelDetail2 = dVar.f2026h;
            s2b.t(hallSecondChannelDetail2 != null ? hallSecondChannelDetail2.getRedPointTabMark() : null);
            e eVar = dVar.f2027i;
            if (eVar != null && (mr6Var = eVar.x) != null) {
                HallSecondChannelDetail hallSecondChannelDetail3 = dVar.f2026h;
                mr6Var.postValue(hallSecondChannelDetail3 != null ? hallSecondChannelDetail3.getRedPointTabMark() : null);
            }
        }
        HallResponse hallResponseP = eVarX != null ? eVarX.p(dVar.g, dVar.f2026h) : null;
        if (hallResponseP != null) {
            ArrayList<HallBookShelf> lists2 = hallResponseP.getLists();
            HallBookShelf hallBookShelf2 = lists2 != null ? (HallBookShelf) CollectionsKt.firstOrNull(lists2) : null;
            if ((hallBookShelf2 != null ? hallBookShelf2.getRankInfo() : null) == null || hallBookShelf2.rankingItems().isEmpty()) {
                d.m(dVar, RefreshScene.SWITCH_TAB, 2);
            } else {
                RankingPageResponse rankingPageResponseK = dVar.k(hallBookShelf2, hallResponseP.getShow_session_id());
                dVar.v = hallBookShelf2.getBs_id();
                dVar.A = hallResponseP.getShow_session_id();
                dVar.t.postValue(rankingPageResponseK);
                dVar.p(UIStatus.STATE_HIDE_LOADING, RefreshScene.OTHER);
            }
        }
        if (hallResponseP == null || !hallResponseP.getIsNetData()) {
            RefreshScene refreshScene = RefreshScene.SWITCH_TAB;
            if (hallResponseP != null && (lists = hallResponseP.getLists()) != null && (hallBookShelf = (HallBookShelf) CollectionsKt.firstOrNull(lists)) != null) {
                listRankingItems = hallBookShelf.rankingItems();
            }
            List<Object> list = listRankingItems;
            if (list != null && !list.isEmpty()) {
                z = false;
            }
            dVar.l(refreshScene, z);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((kz3) k()).w.setBackground((lg4) this.j.getValue());
        ((kz3) k()).v.setSnapOnTabClick(true);
        ((kz3) k()).v.setSmoothScrollingEnabled(false);
        ((kz3) k()).x.setSaveEnabled(false);
        ((kz3) k()).s.setOnClickRefresh(new jx1(this, 6));
        I();
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = ((kz3) k()).t;
        victorRefreshLayoutV4.setOnListenerScrollDirection(new qp2(this, 4));
        victorRefreshLayoutV4.setVictorRefresh(new ab6(this, 21));
        if (isAdded() && q()) {
            try {
                Fragment parentFragment = getParentFragment();
                Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
                DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment2 instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment2 : null;
                int iA = discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0;
                ConstraintLayout constraintLayout = ((kz3) k()).q;
                constraintLayout.getClass();
                goa.r(constraintLayout, null, Integer.valueOf(iA), null, null, 13);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (((d) l()).m) {
            d.m((d) l(), RefreshScene.EXIT_PLAYER, 2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (q()) {
            ((kz3) k()).t.a();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new xa(this, 10));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return d.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("hall_content_position") : 0) == 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((d) l()).r.observe(this, new fb(23, new qp2(this, 0)));
        ((d) l()).q.observe(this, new fb(23, new qp2(this, 1)));
        int i2 = 2;
        ((d) l()).t.observe(this, new fb(23, new qp2(this, i2)));
        LiveEventBus.get("book_offline", String.class).observe(this, new b(this, i2));
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final View v() {
        return null;
    }
}

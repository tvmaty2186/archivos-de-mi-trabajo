package com.newleaf.app.android.victor.hall.discover.newhall;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.hall.bean.HallActorRankBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.f0;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.goa;
import defpackage.h9c;
import defpackage.jp2;
import defpackage.kp2;
import defpackage.l52;
import defpackage.lz3;
import defpackage.o57;
import defpackage.ob;
import defpackage.pb;
import defpackage.pp2;
import defpackage.q57;
import defpackage.rl9;
import defpackage.sb;
import defpackage.wq8;
import defpackage.zab;
import defpackage.zq8;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverFilterRankingBookFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Llz3;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/viewmodel/d;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverFilterRankingBookFragment extends BaseVMFragment<lz3, d> {
    public LinearLayoutManager g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zab f2021h;

    public DiscoverFilterRankingBookFragment() {
        super(true);
        final jp2 jp2Var = new jp2(this, 0);
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) jp2Var.invoke();
            }
        });
        final Function0 function0 = null;
        this.f2021h = new zab(wq8.a(d.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                bbb defaultViewModelProviderFactory;
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return (fh4Var == null || (defaultViewModelProviderFactory = fh4Var.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                if (function1 != null && (cw1Var = (cw1) function1.invoke()) != null) {
                    return cw1Var;
                }
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
            }
        });
    }

    public static final void v(DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment, String str, int i2, String str2, String str3, int i3) {
        if (discoverFilterRankingBookFragment.getContext() == null) {
            return;
        }
        int i4 = FilterTagBookActivity.H;
        Context contextRequireContext = discoverFilterRankingBookFragment.requireContext();
        contextRequireContext.getClass();
        int i5 = ((d) discoverFilterRankingBookFragment.l()).g;
        int i6 = i2 + 1;
        int i7 = ((d) discoverFilterRankingBookFragment.l()).v;
        e eVar = ((d) discoverFilterRankingBookFragment.l()).f2027i;
        q57.g(contextRequireContext, "discover", str, 0, 3, i5, "rank_page", str2, str3, Integer.valueOf(i6), null, Integer.valueOf(eVar != null ? eVar.n() : 0), Integer.valueOf(i7), ((d) discoverFilterRankingBookFragment.l()).o(), Integer.valueOf(i3), null, 33792);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_discover_filter_ranking_book;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String string;
        List<RankingPageFilterTag> time_filter;
        RankingPageFilterTag rankingPageFilterTag;
        ItemPageList lists;
        ((d) l()).v = w().v;
        w();
        d dVar = (d) l();
        Bundle arguments = getArguments();
        int type = -1;
        dVar.x = arguments != null ? arguments.getInt("ranking_period", -1) : -1;
        d dVar2 = (d) l();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("ranking_tab_name")) == null) {
            string = "-1";
        }
        dVar2.y = string;
        ((d) l()).k = w();
        if (w().x != -1) {
            type = w().x;
        } else {
            RankingPageResponse rankingPageResponse = (RankingPageResponse) w().t.getValue();
            if (rankingPageResponse != null && (time_filter = rankingPageResponse.getTime_filter()) != null && (rankingPageFilterTag = (RankingPageFilterTag) CollectionsKt.firstOrNull(time_filter)) != null) {
                type = rankingPageFilterTag.getType();
            }
        }
        if (((d) l()).x == type) {
            RankingPageResponse rankingPageResponse2 = (RankingPageResponse) w().t.getValue();
            List<Object> listRankingItems = (rankingPageResponse2 == null || (lists = rankingPageResponse2.getLists()) == null) ? null : lists.rankingItems();
            if (listRankingItems != null && !listRankingItems.isEmpty()) {
                ObservableArrayList observableArrayList = ((d) l()).n;
                Object value = w().t.getValue();
                value.getClass();
                ItemPageList lists2 = ((RankingPageResponse) value).getLists();
                lists2.getClass();
                observableArrayList.setNewData(lists2.rankingItems());
                d dVar3 = (d) l();
                Object value2 = w().t.getValue();
                value2.getClass();
                ItemPageList lists3 = ((RankingPageResponse) value2).getLists();
                lists3.getClass();
                dVar3.j(lists3);
                return;
            }
        }
        d.n((d) l(), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        List<RankingPageFilterTag> time_filter;
        if (getContext() == null) {
            return;
        }
        ((lz3) k()).q.setAsyncBackground(true);
        ((lz3) k()).q.setOnClickRefresh(new jp2(this, 1));
        ((lz3) k()).s.D(new RefreshFooterView(getContext(), null));
        ((lz3) k()).s.B = false;
        ((lz3) k()).s.A(true);
        ((lz3) k()).s.L = false;
        ((lz3) k()).s.K = true;
        SmartRefreshLayout smartRefreshLayout = ((lz3) k()).s;
        h9c h9cVar = new h9c(this, 18);
        smartRefreshLayout.c0 = h9cVar;
        zq8 zq8Var = smartRefreshLayout.v0;
        if (zq8Var != null) {
            zq8Var.f4759i.b = h9cVar;
        }
        ((lz3) k()).s.C(new l52(this, 7));
        RankingPageResponse rankingPageResponse = (RankingPageResponse) w().t.getValue();
        ((lz3) k()).r.setPadding(((lz3) k()).r.getPaddingLeft(), ((rankingPageResponse == null || (time_filter = rankingPageResponse.getTime_filter()) == null) ? 0 : time_filter.size()) > 1 ? goa.e(8.0f) : 0, ((lz3) k()).r.getPaddingRight(), ((lz3) k()).r.getPaddingBottom());
        ((lz3) k()).r.addItemDecoration(new rl9(goa.e(4.0f), 0, goa.e(4.0f), goa.e(4.0f)));
        this.g = new LinearLayoutManager(getContext());
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((lz3) k()).r;
        LinearLayoutManager linearLayoutManager = this.g;
        if (linearLayoutManager == null) {
            Intrinsics.h("layoutManager");
            throw null;
        }
        recyclerViewAtViewPager2.setLayoutManager(linearLayoutManager);
        RecyclerViewAtViewPager2 recyclerViewAtViewPager3 = ((lz3) k()).r;
        recyclerViewAtViewPager3.getClass();
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        pb pbVar = new pb(recyclerViewAtViewPager3, viewLifecycleOwner, "discover", new jp2(this, 2), new jp2(this, 3));
        RecyclerViewAtViewPager2 recyclerViewAtViewPager4 = ((lz3) k()).r;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((d) l()).n);
        observableListMultiTypeAdapter.register(HallActorRankBean.class, (ItemViewDelegate) new sb(this, "discover", new DiscoverFilterRankingBookFragment$initRecycleView$1$1(pbVar)));
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new pp2(this));
        recyclerViewAtViewPager4.setAdapter(observableListMultiTypeAdapter);
        ((lz3) k()).r.addOnScrollListener(new ob(this, 10));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return d.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((d) l()).s.observe(this, new f0(13, new kp2(this, 0)));
    }

    public final d w() {
        return (d) this.f2021h.getValue();
    }
}

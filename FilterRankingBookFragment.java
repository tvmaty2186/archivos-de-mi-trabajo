package com.newleaf.app.android.victor.hall.ranking;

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
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.ranking.b;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.f0;
import defpackage.goa;
import defpackage.hn3;
import defpackage.kp2;
import defpackage.l52;
import defpackage.nt2;
import defpackage.o57;
import defpackage.ob;
import defpackage.pb;
import defpackage.q57;
import defpackage.qz3;
import defpackage.rl9;
import defpackage.sb;
import defpackage.wq8;
import defpackage.zab;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/ranking/FilterRankingBookFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lqz3;", "Lcom/newleaf/app/android/victor/hall/ranking/b;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FilterRankingBookFragment extends BaseVMFragment<qz3, b> {
    public LinearLayoutManager g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zab f2061h;

    public FilterRankingBookFragment() {
        super(true);
        final Function0 function0 = null;
        this.f2061h = new zab(wq8.a(b.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment$special$$inlined$activityViewModels$default$2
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

    public static final void v(FilterRankingBookFragment filterRankingBookFragment, String str, int i2, String str2, String str3, Integer num) {
        if (filterRankingBookFragment.getContext() == null) {
            return;
        }
        int i3 = FilterTagBookActivity.H;
        Context contextRequireContext = filterRankingBookFragment.requireContext();
        contextRequireContext.getClass();
        q57.g(contextRequireContext, "rank", str, -1, 3, -1, "rank_page", str2, str3, Integer.valueOf(i2 + 1), null, null, null, null, num, null, 48128);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_filter_ranking_book;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String string;
        List<RankingPageFilterTag> time_filter;
        RankingPageFilterTag rankingPageFilterTag;
        ItemPageList lists;
        ((b) l()).n = w().n;
        ((b) l()).o = w().o;
        ((b) l()).q = w().q;
        w();
        ((b) l()).p = w().p;
        ((b) l()).w = w().w;
        b bVar = (b) l();
        String str = w().x;
        str.getClass();
        bVar.x = str;
        b bVar2 = (b) l();
        Bundle arguments = getArguments();
        int type = -1;
        bVar2.s = arguments != null ? arguments.getInt("ranking_period", -1) : -1;
        b bVar3 = (b) l();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("ranking_tab_name")) == null) {
            string = "-1";
        }
        bVar3.t = string;
        b bVar4 = (b) l();
        Bundle arguments3 = getArguments();
        bVar4.u = arguments3 != null ? arguments3.getInt("ranking_rule", w().u) : w().u;
        if (w().s != -1) {
            type = w().s;
        } else {
            RankingPageResponse rankingPageResponse = (RankingPageResponse) w().l.getValue();
            if (rankingPageResponse != null && (time_filter = rankingPageResponse.getTime_filter()) != null && (rankingPageFilterTag = (RankingPageFilterTag) CollectionsKt.firstOrNull(time_filter)) != null) {
                type = rankingPageFilterTag.getType();
            }
        }
        if (((b) l()).s == type) {
            RankingPageResponse rankingPageResponse2 = (RankingPageResponse) w().l.getValue();
            List<Object> listRankingItems = (rankingPageResponse2 == null || (lists = rankingPageResponse2.getLists()) == null) ? null : lists.rankingItems();
            if (listRankingItems != null && !listRankingItems.isEmpty()) {
                ObservableArrayList observableArrayList = ((b) l()).g;
                Object value = w().l.getValue();
                value.getClass();
                ItemPageList lists2 = ((RankingPageResponse) value).getLists();
                lists2.getClass();
                observableArrayList.setNewData(lists2.rankingItems());
                b bVar5 = (b) l();
                Object value2 = w().l.getValue();
                value2.getClass();
                ItemPageList lists3 = ((RankingPageResponse) value2).getLists();
                lists3.getClass();
                bVar5.j(lists3);
                return;
            }
        }
        ((b) l()).k(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        if (getContext() == null) {
            return;
        }
        final int i2 = 1;
        ((qz3) k()).q.setAsyncBackground(true);
        final int i3 = 0;
        ((qz3) k()).q.setOnClickRefresh(new Function0(this) { // from class: cn3
            public final /* synthetic */ FilterRankingBookFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                FilterRankingBookFragment filterRankingBookFragment = this.b;
                switch (i4) {
                    case 0:
                        ((b) filterRankingBookFragment.l()).k(true);
                        return Unit.a;
                    default:
                        LinkedHashMap linkedHashMap = filterRankingBookFragment.w().f2062h;
                        Integer numValueOf = Integer.valueOf(((b) filterRankingBookFragment.l()).s);
                        Object lbVar = linkedHashMap.get(numValueOf);
                        if (lbVar == null) {
                            lbVar = new lb();
                            linkedHashMap.put(numValueOf, lbVar);
                        }
                        return (lb) lbVar;
                }
            }
        });
        ((qz3) k()).s.D(new RefreshFooterView(getContext(), null));
        ((qz3) k()).s.B = false;
        ((qz3) k()).s.A(true);
        ((qz3) k()).s.L = false;
        ((qz3) k()).s.K = true;
        ((qz3) k()).s.C(new l52(this, 25));
        ((qz3) k()).r.addItemDecoration(new rl9(goa.e(4.0f), 0, goa.e(4.0f), goa.e(4.0f)));
        this.g = new LinearLayoutManager(getContext());
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((qz3) k()).r;
        LinearLayoutManager linearLayoutManager = this.g;
        if (linearLayoutManager == null) {
            Intrinsics.h("layoutManager");
            throw null;
        }
        recyclerViewAtViewPager2.setLayoutManager(linearLayoutManager);
        RecyclerViewAtViewPager2 recyclerViewAtViewPager3 = ((qz3) k()).r;
        recyclerViewAtViewPager3.getClass();
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        pb pbVar = new pb(recyclerViewAtViewPager3, viewLifecycleOwner, "rank", new nt2(25), new Function0(this) { // from class: cn3
            public final /* synthetic */ FilterRankingBookFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                FilterRankingBookFragment filterRankingBookFragment = this.b;
                switch (i4) {
                    case 0:
                        ((b) filterRankingBookFragment.l()).k(true);
                        return Unit.a;
                    default:
                        LinkedHashMap linkedHashMap = filterRankingBookFragment.w().f2062h;
                        Integer numValueOf = Integer.valueOf(((b) filterRankingBookFragment.l()).s);
                        Object lbVar = linkedHashMap.get(numValueOf);
                        if (lbVar == null) {
                            lbVar = new lb();
                            linkedHashMap.put(numValueOf, lbVar);
                        }
                        return (lb) lbVar;
                }
            }
        });
        RecyclerViewAtViewPager2 recyclerViewAtViewPager4 = ((qz3) k()).r;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((b) l()).g);
        observableListMultiTypeAdapter.register(HallActorRankBean.class, (ItemViewDelegate) new sb(this, "rank", new FilterRankingBookFragment$initRecycleView$1$1(pbVar)));
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new hn3(this));
        recyclerViewAtViewPager4.setAdapter(observableListMultiTypeAdapter);
        ((qz3) k()).r.addOnScrollListener(new ob(this, 13));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((b) l()).k.observe(this, new f0(27, new kp2(this, 22)));
    }

    public final b w() {
        return (b) this.f2061h.getValue();
    }
}

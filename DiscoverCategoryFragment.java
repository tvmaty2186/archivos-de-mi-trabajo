package com.newleaf.app.android.victor.hall.discover.newhall;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.bean.RequestScene;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.TryCrashStaggeredGridLayoutManager;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.ab6;
import defpackage.ag4;
import defpackage.b52;
import defpackage.dd1;
import defpackage.ds5;
import defpackage.fb;
import defpackage.ff4;
import defpackage.gz6;
import defpackage.hf4;
import defpackage.jq2;
import defpackage.jr0;
import defpackage.l52;
import defpackage.lf4;
import defpackage.lg4;
import defpackage.lo2;
import defpackage.mo2;
import defpackage.mr6;
import defpackage.no2;
import defpackage.o57;
import defpackage.ob;
import defpackage.qr5;
import defpackage.qs7;
import defpackage.rs2;
import defpackage.vz3;
import defpackage.wp2;
import defpackage.wq2;
import defpackage.xw5;
import defpackage.yf4;
import defpackage.yt9;
import defpackage.z69;
import defpackage.zk;
import defpackage.zq8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverCategoryFragment;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/BaseDiscoverFragment;", "Lvz3;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/viewmodel/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverCategoryFragment extends BaseDiscoverFragment<vz3, com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a> {
    public TryCrashStaggeredGridLayoutManager j;
    public yt9 k;
    public boolean n;
    public int o;
    public boolean p;
    public float q;
    public final Lazy l = kotlin.a.b(new mo2(this, 1));
    public final Lazy m = kotlin.a.b(new b52(13));
    public final LinkedHashMap r = new LinkedHashMap();

    public static /* synthetic */ void L(DiscoverCategoryFragment discoverCategoryFragment, RefreshScene refreshScene, int i2) {
        if ((i2 & 1) != 0) {
            refreshScene = RefreshScene.OTHER;
        }
        discoverCategoryFragment.K(refreshScene, (i2 & 2) == 0);
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void D(float f, int i2) {
        if (isAdded() && q()) {
            View view = ((vz3) k()).z;
            view.getClass();
            jr0.E(view, 0, i2, 0, 0);
            P(i2);
        }
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void E() {
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        O();
        this.f2020i = true;
        e eVarX2 = x();
        Direction direction = (eVarX2 == null || (mr6Var2 = eVarX2.w) == null) ? null : (Direction) mr6Var2.getValue();
        Direction direction2 = Direction.UP;
        if (direction != direction2 && (eVarX = x()) != null && (mr6Var = eVarX.w) != null) {
            mr6Var.postValue(direction2);
        }
        ((vz3) k()).s.e();
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void F() {
        ((vz3) k()).t.stopScroll();
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager = this.j;
        if (tryCrashStaggeredGridLayoutManager != null) {
            tryCrashStaggeredGridLayoutManager.scrollToPositionWithOffset(0, 0);
        }
        H();
    }

    public final void H() {
        float height;
        int iComputeVerticalScrollOffset = ((vz3) k()).t.computeVerticalScrollOffset();
        if (iComputeVerticalScrollOffset > 0) {
            height = (float) ((((double) iComputeVerticalScrollOffset) * 1.0d) / ((double) ((vz3) k()).A.getHeight()));
            if (height > 1.0f) {
                height = 1.0f;
            }
        } else {
            height = 0.0f;
        }
        int iArgb = Color.argb((int) (255.0f * height), 0, 0, 0);
        if (!this.n || this.o != iArgb) {
            ((vz3) k()).A.setBackgroundColor(iArgb);
            this.o = iArgb;
            this.n = true;
        }
        if (((vz3) k()).A.getAlpha() != 1.0f && B()) {
            ((vz3) k()).A.setAlpha(1.0f);
        }
        if (iComputeVerticalScrollOffset < 0) {
            iComputeVerticalScrollOffset = 0;
        }
        float f = -iComputeVerticalScrollOffset;
        if (this.p && this.q == f) {
            return;
        }
        ((vz3) k()).y.setTranslationY(f);
        this.q = f;
        this.p = true;
    }

    public final void I(String str, boolean z) {
        if (str != null) {
            int i2 = 0;
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
            if (listSplit$default != null) {
                List list = listSplit$default;
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.x0((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    this.r.put((String) obj2, Boolean.valueOf(z));
                }
            }
        }
    }

    public final xw5 J() {
        return (xw5) this.l.getValue();
    }

    public final void K(RefreshScene refreshScene, boolean z) {
        com.newleaf.app.android.victor.hall.discover.viewmodel.c.A.clear();
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a aVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l();
        HallSecondChannelDetail hallSecondChannelDetail = aVar.o;
        if ((hallSecondChannelDetail == null || !hallSecondChannelDetail.getIsFilterResultPage()) && (!aVar.L || z)) {
            aVar.x(refreshScene, true);
        } else {
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a.C(aVar, refreshScene, null, 5);
        }
    }

    public final void M(List list, int i2, RequestScene requestScene) {
        if (requestScene != RequestScene.REQUEST_FILTER && i2 == ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).I) {
            return;
        }
        O();
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a aVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l();
        ArrayList arrayList = aVar.K;
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        aVar.L = true;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            FilterTagInfo filterTagInfo = null;
            if (!it.hasNext()) {
                arrayList.clear();
                arrayList.addAll(arrayList2);
                aVar.I = i2;
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a.C(aVar, null, requestScene, 3);
                return;
            }
            Object next = it.next();
            ArrayList<FilterTagInfo> list2 = ((DiscoverCategoryInfo) next).getList();
            if (list2 != null) {
                int size = list2.size();
                int i3 = 0;
                while (i3 < size) {
                    FilterTagInfo filterTagInfo2 = list2.get(i3);
                    i3++;
                    if (filterTagInfo2.isSelect()) {
                        filterTagInfo = filterTagInfo2;
                        break;
                    }
                }
                filterTagInfo = filterTagInfo;
            }
            if (filterTagInfo != null) {
                arrayList2.add(next);
            }
        }
    }

    public final void O() {
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager = this.j;
        if (tryCrashStaggeredGridLayoutManager != null) {
            if (tryCrashStaggeredGridLayoutManager.getChildCount() == 0) {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).E = null;
            } else {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).E = new DiscoverCategoryFragment$setNeedScrollCallbackFunction$1(this, tryCrashStaggeredGridLayoutManager, null);
            }
        }
    }

    public final void P(int i2) {
        int iA;
        if (i2 == 0) {
            Fragment parentFragment = getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment2 instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment2 : null;
            i2 = discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0;
        }
        if (B() && C()) {
            iA = z69.a(135.0f);
        } else if (B() && !C()) {
            iA = z69.a(100.0f);
        } else if (B() || !C()) {
            iA = z69.a(68.0f);
        } else {
            iA = ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).z() ? z69.a(97.0f) : z69.a(100.0f);
        }
        if (iA > 0) {
            iA += i2;
        }
        SmartRefreshLayout smartRefreshLayout = ((vz3) k()).u;
        smartRefreshLayout.getClass();
        ViewGroup.LayoutParams layoutParams = smartRefreshLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if ((marginLayoutParams != null ? marginLayoutParams.topMargin : 0) == iA) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = ((vz3) k()).u.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            layoutParams3.addRule(3, ((vz3) k()).v.getId());
            layoutParams3.setMargins(0, iA, 0, 0);
            ((vz3) k()).u.setLayoutParams(layoutParams3);
        }
    }

    public final void Q() {
        if (isAdded() && q()) {
            View view = ((vz3) k()).z;
            ViewGroup.LayoutParams layoutParams = ((vz3) k()).z.getLayoutParams();
            layoutParams.height = A();
            view.setLayoutParams(layoutParams);
            Fragment parentFragment = getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment2 instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment2 : null;
            int iA = discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0;
            View view2 = ((vz3) k()).z;
            view2.getClass();
            jr0.E(view2, 0, iA, 0, 0);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_hall_discover_category_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).y(x(), y(), getArguments());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        int i2 = 1;
        ((vz3) k()).r.setDark(true);
        ((vz3) k()).r.setEmptyErrorMsg(getString(R.string.common_no_data));
        LoadFailView loadFailView = ((vz3) k()).r;
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        loadFailView.g(lifecycle);
        int i3 = 0;
        ((vz3) k()).r.setOnClickRefresh(new mo2(this, i3));
        Context context = getContext();
        if (context != null) {
            ((vz3) k()).u.D(new RefreshFooterView(context, null));
            ((vz3) k()).u.B = false;
            ((vz3) k()).u.A(true);
            ((vz3) k()).u.L = false;
            ((vz3) k()).u.K = true;
            SmartRefreshLayout smartRefreshLayout = ((vz3) k()).u;
            gz6 gz6Var = new gz6(this, 18);
            smartRefreshLayout.c0 = gz6Var;
            zq8 zq8Var = smartRefreshLayout.v0;
            if (zq8Var != null) {
                zq8Var.f4759i.b = gz6Var;
            }
            ((vz3) k()).u.C(new l52(this, 5));
        }
        ((vz3) k()).s.setOnListenerScrollDirection(new lo2(this, i2));
        ((vz3) k()).s.setVictorRefresh(new ab6(this, 20));
        int iE = hf4.e();
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).f2035i);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new wq2(viewLifecycleOwner, 4, R.layout.foot_view_no_more_data_layout));
        observableListMultiTypeAdapter.register(ag4.class, (ItemViewDelegate) new jq2(viewLifecycleOwner, R.layout.item_hall_shelf_name_layout, 2));
        observableListMultiTypeAdapter.register(ff4.class, (ItemViewDelegate) new wp2(viewLifecycleOwner, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l()));
        observableListMultiTypeAdapter.register(lf4.class, (ItemViewDelegate) new jq2(viewLifecycleOwner, R.layout.item_discover_load_fail_layout, i3));
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager = new TryCrashStaggeredGridLayoutManager(iE);
        ((vz3) k()).t.setLayoutManager(tryCrashStaggeredGridLayoutManager);
        this.j = tryCrashStaggeredGridLayoutManager;
        ((vz3) k()).t.setItemAnimator(null);
        ((vz3) k()).t.addOnAttachStateChangeListener(new zk(this, 3));
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((vz3) k()).t;
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager2 = this.j;
        tryCrashStaggeredGridLayoutManager2.getClass();
        recyclerViewAtViewPager2.addItemDecoration(new rs2(tryCrashStaggeredGridLayoutManager2, (com.newleaf.app.android.victor.hall.discover.viewmodel.c) l(), false, false, 28));
        ((vz3) k()).t.setAdapter(observableListMultiTypeAdapter);
        ((vz3) k()).t.addOnScrollListener(new ob(this, 8));
        Q();
        P(0);
        ((vz3) k()).y.setBackground((lg4) this.m.getValue());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        q adapter = ((vz3) k()).t.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        this.n = false;
        this.p = false;
        this.r.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        yf4.a.clear();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        LinkedHashMap linkedHashMap = this.r;
        if (!linkedHashMap.isEmpty()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            String strU = CollectionsKt.U(linkedHashMap2.keySet(), ",", null, null, null, 62);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (!((Boolean) entry2.getValue()).booleanValue()) {
                    linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                }
            }
            String strU2 = CollectionsKt.U(linkedHashMap3.keySet(), ",", null, null, null, 62);
            linkedHashMap.clear();
            if (strU.length() > 0) {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).B(strU, true);
            }
            if (strU2.length() > 0) {
                ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).B(strU2, false);
            }
        }
        if (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).F) {
            K(RefreshScene.EXIT_PLAYER, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (q()) {
            ((vz3) k()).s.a();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new no2(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("hall_content_position") : 0) == 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        int i2 = 0;
        int i3 = 20;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).D.observe(this, new fb(i3, new lo2(this, i2)));
        int i4 = 2;
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).b.observe(this, new fb(i3, new lo2(this, i4)));
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).C.observe(this, new fb(i3, new lo2(this, 3)));
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).B.observe(this, new fb(i3, new lo2(this, 4)));
        ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) l()).r.observe(this, new fb(i3, new a(this, i2)));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(this, new no2(this, 1));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(this, new no2(this, i4));
        LiveEventBus.get("book_offline", String.class).observe(this, new b(this, i2));
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final View v() {
        return ((vz3) k()).B;
    }
}

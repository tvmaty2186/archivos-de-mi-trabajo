package com.newleaf.app.android.victor.hall.discover.newhall;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.a04;
import defpackage.ds5;
import defpackage.ed9;
import defpackage.fb;
import defpackage.goa;
import defpackage.hr7;
import defpackage.jr0;
import defpackage.js2;
import defpackage.ks2;
import defpackage.l52;
import defpackage.lb0;
import defpackage.ls2;
import defpackage.mr6;
import defpackage.o57;
import defpackage.ob;
import defpackage.oz6;
import defpackage.ql4;
import defpackage.ql9;
import defpackage.qs7;
import defpackage.rv;
import defpackage.tr7;
import defpackage.u11;
import defpackage.u36;
import defpackage.ur7;
import defpackage.wq2;
import defpackage.wt9;
import defpackage.yt9;
import defpackage.yz0;
import defpackage.zq8;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverSeriesCombineFragment;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/BaseDiscoverFragment;", "La04;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/viewmodel/g;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverSeriesCombineFragment extends BaseDiscoverFragment<a04, g> {
    public LinearLayoutManager j;
    public yt9 k;
    public LoadFailView l;
    public boolean m;
    public int n;
    public final LinkedHashMap o = new LinkedHashMap();

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void D(float f, int i2) {
        if (isAdded() && q()) {
            int iComputeVerticalScrollOffset = ((a04) k()).s.computeVerticalScrollOffset();
            View view = ((a04) k()).v;
            if (iComputeVerticalScrollOffset > 0) {
                f = 1.0f;
            }
            view.setAlpha(f);
            View view2 = ((a04) k()).v;
            view2.getClass();
            jr0.E(view2, 0, i2, 0, 0);
            L(i2);
        }
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void E() {
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        LinearLayoutManager linearLayoutManager = this.j;
        Direction direction = null;
        if (linearLayoutManager != null) {
            if (linearLayoutManager.getChildCount() == 0) {
                ((g) l()).B = null;
            } else {
                ((g) l()).B = new DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1(this, linearLayoutManager, null);
            }
        }
        this.f2020i = true;
        e eVarX2 = x();
        if (eVarX2 != null && (mr6Var2 = eVarX2.w) != null) {
            direction = (Direction) mr6Var2.getValue();
        }
        Direction direction2 = Direction.UP;
        if (direction != direction2 && (eVarX = x()) != null && (mr6Var = eVarX.w) != null) {
            mr6Var.postValue(direction2);
        }
        ((a04) k()).r.e();
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void F() {
        ((a04) k()).s.stopScroll();
        LinearLayoutManager linearLayoutManager = this.j;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        }
        H();
    }

    public final void H() {
        float height;
        int iComputeVerticalScrollOffset = ((a04) k()).s.computeVerticalScrollOffset();
        if (iComputeVerticalScrollOffset > 0) {
            height = (float) ((((double) iComputeVerticalScrollOffset) * 1.0d) / ((double) ((a04) k()).v.getHeight()));
            if (height > 1.0f) {
                height = 1.0f;
            }
        } else {
            height = 0.0f;
        }
        M(height);
        if (((a04) k()).v.getAlpha() != 1.0f && B()) {
            ((a04) k()).v.setAlpha(1.0f);
        }
    }

    public final LoadFailView I() {
        LoadFailView loadFailView = this.l;
        if (loadFailView != null) {
            return loadFailView;
        }
        try {
            try {
                ViewStub viewStub = (ViewStub) ((a04) k()).q.a;
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                LoadFailView loadFailView2 = viewInflate instanceof LoadFailView ? (LoadFailView) viewInflate : null;
                this.l = loadFailView2;
                if (loadFailView2 != null) {
                    loadFailView2.setDark(true);
                    loadFailView2.setEmptyErrorMsg(getString(R.string.common_no_data));
                    loadFailView2.g(getViewLifecycleOwner().getLifecycle());
                    loadFailView2.setOnClickRefresh(new js2(this, 1));
                }
            } catch (Exception e) {
                yz0.n(e, "ensureLoadFailView failed completely: ", "DiscoverSeriesCombineFragment");
            }
        } catch (Exception unused) {
            this.l = (LoadFailView) ((a04) k()).d.findViewById(R.id.load_fail_view);
        }
        return this.l;
    }

    public final void J(RefreshScene refreshScene) {
        g gVar = (g) l();
        int i2 = g.I;
        gVar.y(refreshScene, true);
    }

    public final void K() {
        try {
            LinearLayoutManager linearLayoutManager = this.j;
            if (linearLayoutManager != null) {
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                Integer numValueOf = Integer.valueOf(iFindFirstVisibleItemPosition);
                if (iFindFirstVisibleItemPosition == -1) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iIntValue);
                if (viewFindViewByPosition != null) {
                    ref$IntRef.element = viewFindViewByPosition.getTop();
                }
                q adapter = ((a04) k()).s.getAdapter();
                ((a04) k()).s.getRecycledViewPool().a();
                ((a04) k()).s.setAdapter(null);
                ((a04) k()).s.setAdapter(adapter);
                if (iIntValue > 0 || ref$IntRef.element != 0) {
                    ((a04) k()).s.post(new u11(linearLayoutManager, iIntValue, ref$IntRef, 6));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void L(int i2) {
        int iE;
        if (i2 == 0) {
            Fragment parentFragment = getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment2 instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment2 : null;
            i2 = discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0;
        }
        boolean zB = B();
        boolean zC = C();
        if (zB && zC) {
            iE = goa.e(140.0f);
        } else if (!zB || zC) {
            iE = (zB || !zC) ? goa.e(60.0f) : goa.e(91.0f);
        } else {
            iE = goa.e(100.0f);
        }
        int i3 = iE + i2;
        SmartRefreshLayout smartRefreshLayout = ((a04) k()).t;
        smartRefreshLayout.getClass();
        ViewGroup.LayoutParams layoutParams = smartRefreshLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if ((marginLayoutParams != null ? marginLayoutParams.topMargin : 0) == i3) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = ((a04) k()).t.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            layoutParams3.setMargins(0, i3, 0, 0);
            ((a04) k()).t.setLayoutParams(layoutParams3);
        }
    }

    public final void M(float f) {
        int iArgb = Color.argb((int) (255.0f * f), 0, 0, 0);
        if (this.m && this.n == iArgb) {
            return;
        }
        ((a04) k()).v.setBackgroundColor(iArgb);
        this.n = iArgb;
        this.m = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_hall_discover_series_combine_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        try {
            ((g) l()).z(x(), y(), getArguments());
        } catch (Exception e) {
            yz0.n(e, "initData error: ", "DiscoverSeriesCombineFragment");
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        float height;
        rv.Y(this, new ks2(this, 0));
        Context context = getContext();
        int i2 = 1;
        if (context != null) {
            ((a04) k()).t.D(new RefreshFooterView(context, null));
            ((a04) k()).t.B = false;
            ((a04) k()).t.A(true);
            ((a04) k()).t.L = false;
            ((a04) k()).t.K = true;
            SmartRefreshLayout smartRefreshLayout = ((a04) k()).t;
            wt9 wt9Var = new wt9(this, 19);
            smartRefreshLayout.c0 = wt9Var;
            zq8 zq8Var = smartRefreshLayout.v0;
            if (zq8Var != null) {
                zq8Var.f4759i.b = wt9Var;
            }
            ((a04) k()).t.C(new l52(this, 9));
        }
        ((a04) k()).r.setOnListenerScrollDirection(new ks2(this, 3));
        ((a04) k()).r.setVictorRefresh(new oz6(this, 23));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ds5 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((g) l()).f2035i);
            observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new wq2(viewLifecycleOwner, 4, R.layout.foot_view_no_more_data_layout));
            observableListMultiTypeAdapter.register(tr7.class, (ItemViewDelegate) new ur7(new js2(this, 0)));
            observableListMultiTypeAdapter.register(hr7.class, (ItemViewDelegate) ql4.L(viewLifecycleOwner, 0, null, new ks2(this, i2), new ks2(this, 2), 142));
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity, 1, false);
            ((a04) k()).s.setLayoutManager(linearLayoutManager);
            this.j = linearLayoutManager;
            ((a04) k()).s.setItemAnimator(null);
            RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((a04) k()).s;
            recyclerViewAtViewPager2.getClass();
            lb0.Y(recyclerViewAtViewPager2, new ql9(0, 0, 0, goa.e(12.0f), 0, goa.e(32.0f), null, 87));
            ((a04) k()).s.setAdapter(observableListMultiTypeAdapter);
            ((a04) k()).s.addOnScrollListener(new ob(this, 11));
            WeakReference weakReference = u36.a;
            ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            RecyclerViewAtViewPager2 recyclerViewAtViewPager3 = ((a04) k()).s;
            recyclerViewAtViewPager3.getClass();
            u36.c(viewLifecycleOwner2, recyclerViewAtViewPager3);
        }
        if (isAdded() && q()) {
            View view = ((a04) k()).v;
            ViewGroup.LayoutParams layoutParams = ((a04) k()).v.getLayoutParams();
            layoutParams.height = A();
            view.setLayoutParams(layoutParams);
            Fragment parentFragment = getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            DiscoverFirstChannelFragment discoverFirstChannelFragment = parentFragment2 instanceof DiscoverFirstChannelFragment ? (DiscoverFirstChannelFragment) parentFragment2 : null;
            int iA = discoverFirstChannelFragment != null ? discoverFirstChannelFragment.A() : 0;
            View view2 = ((a04) k()).v;
            view2.getClass();
            jr0.E(view2, 0, iA, 0, 0);
            int iComputeVerticalScrollOffset = ((a04) k()).s.computeVerticalScrollOffset();
            if (iComputeVerticalScrollOffset > 0) {
                height = (float) ((((double) iComputeVerticalScrollOffset) * 1.0d) / ((double) ((a04) k()).v.getHeight()));
                if (height > 1.0f) {
                    height = 1.0f;
                }
            } else {
                height = 0.0f;
            }
            M(height);
        }
        L(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        q adapter = ((a04) k()).s.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        this.m = false;
        this.o.clear();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        H();
        LinkedHashMap linkedHashMap = this.o;
        if (!linkedHashMap.isEmpty()) {
            Collection collectionValues = linkedHashMap.values();
            collectionValues.getClass();
            List listQ0 = CollectionsKt.q0(collectionValues);
            linkedHashMap.clear();
            ((g) l()).B(listQ0);
        }
        if (((g) l()).C) {
            J(RefreshScene.EXIT_PLAYER);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (q()) {
            ((a04) k()).r.a();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new ls2(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return g.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("hall_content_position") : 0) == 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((g) l()).b.observe(this, new fb(27, new ks2(this, 4)));
        int i2 = 3;
        ((g) l()).r.observe(this, new fb(27, new a(this, i2)));
        LiveEventBus.get(EventBusConfigKt.EVENT_SERIES_COLLECT_DATA_SYNC, ed9.class).observe(this, new ls2(this, 1));
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_DELETE, String.class).observe(this, new ls2(this, 2));
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_CHANGED, String.class).observe(this, new ls2(this, i2));
        LiveEventBus.get("book_offline", String.class).observe(this, new b(this, i2));
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final View v() {
        return null;
    }
}

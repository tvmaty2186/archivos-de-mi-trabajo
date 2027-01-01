package com.newleaf.app.android.victor.hall.discover.newhall;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.q;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.RefreshHeaderViewV2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.ag4;
import defpackage.ds5;
import defpackage.ff4;
import defpackage.fh4;
import defpackage.fo2;
import defpackage.h9c;
import defpackage.hf4;
import defpackage.io2;
import defpackage.jo2;
import defpackage.jq2;
import defpackage.l52;
import defpackage.lf4;
import defpackage.o57;
import defpackage.qr5;
import defpackage.to2;
import defpackage.tp0;
import defpackage.uz3;
import defpackage.wq2;
import defpackage.x11;
import defpackage.x57;
import defpackage.zq8;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverCategoryBookListFragmentV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Luz3;", "Lx57;", "<init>", "()V", "jo2", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverCategoryBookListFragmentV2 extends BaseVMFragment<uz3, x57> {
    public final Lazy g;

    public DiscoverCategoryBookListFragmentV2() {
        super(true);
        this.g = kotlin.a.b(new io2(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_hall_discover_category_book_list_v2_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        int i2 = 1;
        ((uz3) k()).q.setAsyncBackground(true);
        ((uz3) k()).q.setDark(true);
        ((uz3) k()).q.setEmptyErrorMsg(getString(R.string.common_no_data));
        LoadFailView loadFailView = ((uz3) k()).q;
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        loadFailView.g(lifecycle);
        ((uz3) k()).q.setOnClickRefresh(new io2(this, i2));
        ((uz3) k()).s.D(new RefreshFooterView(requireContext(), null));
        ((uz3) k()).s.E(new RefreshHeaderViewV2(requireContext(), null));
        ((uz3) k()).s.B = false;
        ((uz3) k()).s.A(true);
        ((uz3) k()).s.L = false;
        ((uz3) k()).s.K = true;
        SmartRefreshLayout smartRefreshLayout = ((uz3) k()).s;
        h9c h9cVar = new h9c(this, 17);
        smartRefreshLayout.c0 = h9cVar;
        zq8 zq8Var = smartRefreshLayout.v0;
        if (zq8Var != null) {
            zq8Var.f4759i.b = h9cVar;
        }
        ((uz3) k()).s.C(new l52(this, 4));
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(v().f2035i);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new wq2(viewLifecycleOwner, 4, R.layout.foot_view_no_more_data_layout));
        observableListMultiTypeAdapter.register(ag4.class, (ItemViewDelegate) new jq2(viewLifecycleOwner, R.layout.item_hall_shelf_name_v2_layout, 1));
        observableListMultiTypeAdapter.register(ff4.class, (ItemViewDelegate) new fo2(viewLifecycleOwner, v()));
        observableListMultiTypeAdapter.register(lf4.class, (ItemViewDelegate) new jq2(viewLifecycleOwner, R.layout.item_discover_load_fail_layout, 0));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), hf4.e(), 0);
        gridLayoutManager.g = new x11(this, gridLayoutManager, i2);
        ((uz3) k()).r.setLayoutManager(gridLayoutManager);
        ((uz3) k()).r.setItemAnimator(null);
        ((uz3) k()).r.addItemDecoration(new to2(gridLayoutManager, v().f2035i));
        ((uz3) k()).r.setAdapter(observableListMultiTypeAdapter);
        ((uz3) k()).r.addOnScrollListener(new tp0(i2, this, gridLayoutManager));
        fh4 parentFragment = getParentFragment();
        jo2 jo2Var = parentFragment instanceof jo2 ? (jo2) parentFragment : null;
        if (jo2Var != null) {
            DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) jo2Var;
            discoverCategoryFragmentV2.j = gridLayoutManager;
            discoverCategoryFragmentV2.t = true;
            if (discoverCategoryFragmentV2.s) {
                discoverCategoryFragmentV2.V();
            } else {
                discoverCategoryFragmentV2.O().x().setVisibility(4);
            }
            if (discoverCategoryFragmentV2.u) {
                discoverCategoryFragmentV2.R();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        q adapter = ((uz3) k()).r.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        super.onDestroyView();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        return true;
    }

    public final com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b v() {
        return (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) this.g.getValue();
    }

    public final LoadFailView w() {
        LoadFailView loadFailView = ((uz3) k()).q;
        loadFailView.getClass();
        return loadFailView;
    }

    public final RecyclerViewAtViewPager2 x() {
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((uz3) k()).r;
        recyclerViewAtViewPager2.getClass();
        return recyclerViewAtViewPager2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
    }
}

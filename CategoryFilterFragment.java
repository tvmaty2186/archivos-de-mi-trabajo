package com.newleaf.app.android.victor.hall.category;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.v;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterViewV2;
import com.newleaf.app.android.victor.view.RefreshHeaderViewV2;
import com.newleaf.app.android.victor.view.TryCrashStaggeredGridLayoutManager;
import defpackage.ag4;
import defpackage.bbb;
import defpackage.bz3;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fb;
import defpackage.ff4;
import defpackage.hf4;
import defpackage.jq2;
import defpackage.lf4;
import defpackage.o57;
import defpackage.ob;
import defpackage.p11;
import defpackage.qr5;
import defpackage.r11;
import defpackage.rs2;
import defpackage.rv;
import defpackage.s11;
import defpackage.t11;
import defpackage.to2;
import defpackage.v11;
import defpackage.wq2;
import defpackage.wq8;
import defpackage.x11;
import defpackage.x57;
import defpackage.xc0;
import defpackage.zab;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/category/CategoryFilterFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lbz3;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CategoryFilterFragment extends BaseVMFragment<bz3, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f1995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v f1996i;
    public final Lazy j;

    public CategoryFilterFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(b.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.hall.category.CategoryFilterFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.hall.category.CategoryFilterFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.hall.category.CategoryFilterFragment$special$$inlined$activityViewModels$default$2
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
        this.f1995h = kotlin.a.b(new v11(this, 0));
        this.j = kotlin.a.b(new xc0(23));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_category_filter_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        int i2 = 0;
        rv.Y(this, new s11(this, i2));
        int i3 = 1;
        ((bz3) k()).q.setAsyncBackground(true);
        ((bz3) k()).q.setDark(true);
        ((bz3) k()).q.setEmptyErrorMsg(getString(R.string.common_no_data));
        LoadFailView loadFailView = ((bz3) k()).q;
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        loadFailView.g(lifecycle);
        ((bz3) k()).q.setOnClickRefresh(new v11(this, i3));
        Context context = getContext();
        if (context != null) {
            ((bz3) k()).s.D(new RefreshFooterViewV2(context, null));
            ((bz3) k()).s.E(new RefreshHeaderViewV2(context, null));
            ((bz3) k()).s.B = true;
            ((bz3) k()).s.A(true);
            ((bz3) k()).s.L = false;
            ((bz3) k()).s.C(new t11(this));
            ((bz3) k()).s.W = new t11(this);
        }
        int iE = hf4.e();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(v().q);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new wq2(this, 4, R.layout.foot_view_no_more_data_layout));
        Lazy lazy = this.j;
        observableListMultiTypeAdapter.register(ag4.class, (ItemViewDelegate) (((Boolean) lazy.getValue()).booleanValue() ? new jq2(this, R.layout.item_hall_shelf_name_v2_layout, i3) : new jq2(this, R.layout.item_hall_shelf_name_layout, 2)));
        observableListMultiTypeAdapter.register(ff4.class, (ItemViewDelegate) (((Boolean) lazy.getValue()).booleanValue() ? new p11(this) : new r11(this)));
        observableListMultiTypeAdapter.register(lf4.class, (ItemViewDelegate) new jq2(this, R.layout.item_discover_load_fail_layout, i2));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), iE, 0);
            gridLayoutManager.g = new x11(this, gridLayoutManager, i2);
            this.f1996i = gridLayoutManager;
            ((bz3) k()).r.setLayoutManager(gridLayoutManager);
            ((bz3) k()).r.addItemDecoration(new to2(gridLayoutManager, v().q));
        } else {
            TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager = new TryCrashStaggeredGridLayoutManager(iE);
            this.f1996i = tryCrashStaggeredGridLayoutManager;
            ((bz3) k()).r.setLayoutManager(tryCrashStaggeredGridLayoutManager);
            ((bz3) k()).r.addItemDecoration(new rs2(tryCrashStaggeredGridLayoutManager, null, false, false, 26));
        }
        ((bz3) k()).r.setItemAnimator(null);
        ((bz3) k()).r.setAdapter(observableListMultiTypeAdapter);
        ((bz3) k()).r.addOnScrollListener(new ob(this, 3));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        v().k.observe(getViewLifecycleOwner(), new fb(11, new s11(this, 1)));
        v().j.observe(getViewLifecycleOwner(), new fb(11, new s11(this, 2)));
        v().f1999h.observe(getViewLifecycleOwner(), new fb(11, new s11(this, 3)));
        v().f2000i.observe(getViewLifecycleOwner(), new fb(11, new s11(this, 4)));
        v().m.observe(getViewLifecycleOwner(), new fb(11, new s11(this, 5)));
        v().n.observe(getViewLifecycleOwner(), new fb(11, new s11(this, 6)));
    }

    public final b v() {
        return (b) this.g.getValue();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }
}

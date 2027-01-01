package com.newleaf.app.android.victor.library.fragment;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.b14;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.c27;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.jf0;
import defpackage.lb0;
import defpackage.m37;
import defpackage.o37;
import defpackage.p14;
import defpackage.q37;
import defpackage.qs6;
import defpackage.r37;
import defpackage.rs6;
import defpackage.s37;
import defpackage.ss6;
import defpackage.ts6;
import defpackage.u8b;
import defpackage.wq8;
import defpackage.x57;
import defpackage.z69;
import defpackage.zab;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/library/fragment/NewMyListSavedFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lb14;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewMyListSavedFragment extends BaseVMFragment<b14, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObservableListMultiTypeAdapter f2112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2113i;
    public final p14 j;
    public final Lazy k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListSavedFragment() {
        super(true);
        final int i2 = 1;
        final int i3 = 0;
        final Function0 function0 = new Function0(this) { // from class: p37
            public final /* synthetic */ NewMyListSavedFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                NewMyListSavedFragment newMyListSavedFragment = this.b;
                switch (i4) {
                    case 0:
                        Fragment fragmentRequireParentFragment = newMyListSavedFragment.requireParentFragment();
                        fragmentRequireParentFragment.getClass();
                        return fragmentRequireParentFragment;
                    default:
                        return new s37(newMyListSavedFragment);
                }
            }
        };
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.g = new zab(wq8.a(e.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function2 = function1;
                if (function2 != null && (cw1Var = (cw1) function2.invoke()) != null) {
                    return cw1Var;
                }
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
            }
        });
        this.f2113i = 3;
        this.j = new p14(this, 1);
        this.k = kotlin.a.b(new Function0(this) { // from class: p37
            public final /* synthetic */ NewMyListSavedFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                NewMyListSavedFragment newMyListSavedFragment = this.b;
                switch (i4) {
                    case 0:
                        Fragment fragmentRequireParentFragment = newMyListSavedFragment.requireParentFragment();
                        fragmentRequireParentFragment.getClass();
                        return fragmentRequireParentFragment;
                    default:
                        return new s37(newMyListSavedFragment);
                }
            }
        });
    }

    public static final void v(NewMyListSavedFragment newMyListSavedFragment) {
        if (newMyListSavedFragment.getView() != null) {
            ((b14) newMyListSavedFragment.k()).q.invalidateItemDecorations();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_new_my_list_saved_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        FragmentActivity activity;
        this.f2113i = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        MaxHeightRecyclerView maxHeightRecyclerView = ((b14) k()).q;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(maxHeightRecyclerView.getContext(), this.f2113i, 0);
        gridLayoutManager.g = (s37) this.k.getValue();
        maxHeightRecyclerView.setLayoutManager(gridLayoutManager);
        maxHeightRecyclerView.setItemAnimator(null);
        maxHeightRecyclerView.setHasFixedSize(true);
        zab zabVar = this.g;
        lb0.Y(maxHeightRecyclerView, new c27((e) zabVar.getValue()));
        maxHeightRecyclerView.addOnChildAttachStateChangeListener(new r37());
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((e) zabVar.getValue()).t);
        observableListMultiTypeAdapter.register(rs6.class, (ItemViewDelegate) new m37(this, (e) zabVar.getValue()));
        observableListMultiTypeAdapter.register(ss6.class, (ItemViewDelegate) new o37(this, (e) zabVar.getValue()));
        observableListMultiTypeAdapter.register(ts6.class, (ItemViewDelegate) new jf0(this, 4, R.layout.item_new_my_list_recommend_title_layout));
        observableListMultiTypeAdapter.register(qs6.class, (ItemViewDelegate) new q37(this, 4, R.layout.item_new_my_list_empty_data_layout));
        observableListMultiTypeAdapter.registerAdapterDataObserver(this.j);
        this.f2112h = observableListMultiTypeAdapter;
        maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.f2112h;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.unregisterAdapterDataObserver(this.j);
        }
        ((b14) k()).q.setAdapter(null);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = this.f2112h;
        if (observableListMultiTypeAdapter2 != null) {
            observableListMultiTypeAdapter2.releaseChangedCallback();
        }
        this.f2112h = null;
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

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
    }
}

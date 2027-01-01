package com.newleaf.app.android.victor.library.fragment;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.viewmodel.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.at6;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.c35;
import defpackage.ct6;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.goa;
import defpackage.ix3;
import defpackage.ks6;
import defpackage.ql9;
import defpackage.w04;
import defpackage.wq8;
import defpackage.ws6;
import defpackage.x57;
import defpackage.zab;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/library/fragment/MyListBooksFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lw04;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyListBooksFragment extends BaseVMFragment<w04, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObservableListMultiTypeAdapter f2105h;

    public MyListBooksFragment() {
        super(true);
        final at6 at6Var = new at6(this, 1);
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.library.fragment.MyListBooksFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) at6Var.invoke();
            }
        });
        final Function0 function0 = null;
        this.g = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.library.fragment.MyListBooksFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.library.fragment.MyListBooksFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.library.fragment.MyListBooksFragment$special$$inlined$viewModels$default$3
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

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_my_list_books;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ct6 ct6VarM = ((c) this.g.getValue()).m(v());
        if (ct6VarM == null) {
            return;
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(ct6VarM.a);
        observableListMultiTypeAdapter.register(LibraryBookBean.class, (ItemViewDelegate) new ws6(this, v(), false, new c35(18), new MyListBooksFragment$initView$1$1(this)));
        this.f2105h = observableListMultiTypeAdapter;
        RecyclerView recyclerView = ((w04) k()).r;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setItemAnimator(null);
        recyclerView.addItemDecoration(new ql9(0, 0, 0, goa.e(12.0f), 0, goa.e(32.0f), null, 87));
        recyclerView.setAdapter(this.f2105h);
        LoadFailView loadFailView = ((w04) k()).q;
        loadFailView.setAsyncBackground(true);
        loadFailView.setEmptyIconResId(R.drawable.icon_empty_night);
        loadFailView.setEmptyErrorMsg(getString(v().equals("300") ? R.string.my_list_catch_up_empty : R.string.my_list_reserved_empty));
        loadFailView.setShowButtonToEmpty(false);
        loadFailView.setOnClickRefresh(new at6(this, 0));
        w();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((w04) k()).r.setAdapter(null);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.f2105h;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        this.f2105h = null;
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
    public final void u() {
        ((c) this.g.getValue()).f2120h.observe(getViewLifecycleOwner(), new ix3(5, new ks6(this, 2)));
    }

    public final String v() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("my_list_books_tab") : null;
        return string == null ? "" : string;
    }

    public final void w() {
        ct6 ct6VarM = ((c) this.g.getValue()).m(v());
        if (ct6VarM == null) {
            return;
        }
        ObservableArrayList observableArrayList = ct6VarM.a;
        RecyclerView recyclerView = ((w04) k()).r;
        recyclerView.getClass();
        recyclerView.setVisibility(!observableArrayList.isEmpty() ? 0 : 8);
        LoadFailView loadFailView = ((w04) k()).q;
        if (!observableArrayList.isEmpty()) {
            loadFailView.f();
            return;
        }
        if (ct6VarM.e) {
            loadFailView.k();
            return;
        }
        if (ct6VarM.g) {
            loadFailView.i();
        } else if (ct6VarM.f) {
            loadFailView.h();
        } else {
            loadFailView.f();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }
}

package com.newleaf.app.android.victor.profile.ugcPlayList.select;

import android.os.Bundle;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.bbb;
import defpackage.bl0;
import defpackage.cw1;
import defpackage.da8;
import defpackage.df5;
import defpackage.ebb;
import defpackage.he9;
import defpackage.lb0;
import defpackage.n24;
import defpackage.pqa;
import defpackage.pr9;
import defpackage.qqa;
import defpackage.rqa;
import defpackage.rv;
import defpackage.tq0;
import defpackage.tqa;
import defpackage.u8b;
import defpackage.wq8;
import defpackage.z69;
import defpackage.zab;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/select/UgcSelectSeriesBookFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Ln24;", "Lcom/newleaf/app/android/victor/profile/ugcPlayList/select/b;", "<init>", "()V", "bl0", "qqa", "rqa", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UgcSelectSeriesBookFragment extends BaseVMFragment<n24, b> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObservableListMultiTypeAdapter f2302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2303i;
    public int j;
    public final PathInterpolator k;

    public UgcSelectSeriesBookFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(com.newleaf.app.android.victor.profile.ugcPlayList.a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment$special$$inlined$activityViewModels$default$2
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
        this.f2303i = -1;
        this.j = 3;
        this.k = new PathInterpolator(0.5f, 0.0f, 0.5f, 1.0f);
    }

    public static final void v(UgcSelectSeriesBookFragment ugcSelectSeriesBookFragment, df5 df5Var, String str, int i2, boolean z) {
        boolean z2 = false;
        boolean z3 = i2 > 0;
        View view = df5Var.s;
        TextView textView = df5Var.r;
        Object tag = view.getTag();
        qqa qqaVar = tag instanceof qqa ? (qqa) tag : null;
        if (z) {
            if (Intrinsics.b(qqaVar != null ? qqaVar.a : null, str) && qqaVar.b != z3) {
                z2 = true;
            }
        }
        view.setTag(new qqa(str, z3));
        if (z3) {
            textView.setText(String.valueOf(i2));
        }
        ugcSelectSeriesBookFragment.y(view, z3, z2);
        textView.getClass();
        ugcSelectSeriesBookFragment.y(textView, z3, z2);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_ugc_select_series_book;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String str = w().g == 1 ? w().f2294h : "";
        b bVar = (b) l();
        Bundle arguments = getArguments();
        str.getClass();
        bVar.g = (arguments != null ? arguments.getInt("arg_tab_type", 0) : 0) == 1 ? 1 : 0;
        bVar.m = str;
        bVar.k(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        FragmentActivity activity;
        SmartRefreshLayout smartRefreshLayout = ((n24) k()).s;
        smartRefreshLayout.D(new RefreshFooterView(requireContext(), null));
        int i2 = 0;
        smartRefreshLayout.B = false;
        smartRefreshLayout.A(true);
        smartRefreshLayout.L = true;
        smartRefreshLayout.C(new da8(this, 27));
        this.j = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((b) l()).f2306h);
        observableListMultiTypeAdapter.register(LibraryBookBean.class, (ItemViewDelegate) new tqa(this, getViewLifecycleOwner()));
        this.f2302h = observableListMultiTypeAdapter;
        RecyclerView recyclerView = ((n24) k()).r;
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), this.j));
        recyclerView.setItemAnimator(null);
        lb0.Y(recyclerView, new bl0(this, 2));
        recyclerView.setAdapter(this.f2302h);
        LoadFailView loadFailView = ((n24) k()).q;
        loadFailView.setAsyncBackground(true);
        loadFailView.setEmptyErrorMsg(getString(((b) l()).g == 1 ? R.string.ugc_no_watch_history : R.string.ugc_no_saved_dramas));
        loadFailView.setShowButtonToEmpty(false);
        loadFailView.setErrorContentWrapContent(true);
        loadFailView.g(getViewLifecycleOwner().getLifecycle());
        loadFailView.setOnClickRefresh(new pr9(this, 8));
        rv.Y(this, new pqa(this, i2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((n24) k()).r.setAdapter(null);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.f2302h;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        this.f2302h = null;
        super.onDestroyView();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Integer num = (Integer) w().o.getValue();
        x(num != null ? num.intValue() : 0, false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        w().o.observe(getViewLifecycleOwner(), new he9(4, new pqa(this, 1)));
        ((b) l()).j.observe(getViewLifecycleOwner(), new he9(4, new pqa(this, 2)));
        ((b) l()).f2307i.observe(getViewLifecycleOwner(), new he9(4, new pqa(this, 3)));
    }

    public final com.newleaf.app.android.victor.profile.ugcPlayList.a w() {
        return (com.newleaf.app.android.victor.profile.ugcPlayList.a) this.g.getValue();
    }

    public final void x(int i2, boolean z) {
        if (this.f2303i == i2) {
            return;
        }
        this.f2303i = i2;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.f2302h;
        if (observableListMultiTypeAdapter == null || observableListMultiTypeAdapter.getItemCount() <= 0) {
            return;
        }
        observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), new rqa(z));
    }

    public final void y(View view, boolean z, boolean z2) {
        view.animate().cancel();
        if (!z2) {
            view.setAlpha(1.0f);
            if (z) {
                view.setVisibility(0);
                return;
            } else {
                view.setVisibility(8);
                return;
            }
        }
        PathInterpolator pathInterpolator = this.k;
        if (!z) {
            view.animate().alpha(0.0f).setDuration(97L).setInterpolator(pathInterpolator).withEndAction(new tq0(4, view)).start();
            return;
        }
        view.setAlpha(0.0f);
        view.setVisibility(0);
        view.animate().alpha(1.0f).setDuration(98L).setInterpolator(pathInterpolator).start();
    }
}

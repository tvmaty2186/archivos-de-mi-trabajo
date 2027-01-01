package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fb;
import defpackage.goa;
import defpackage.iz3;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.md2;
import defpackage.nd2;
import defpackage.od2;
import defpackage.pd2;
import defpackage.qd2;
import defpackage.rd0;
import defpackage.rd2;
import defpackage.td2;
import defpackage.ud2;
import defpackage.uw4;
import defpackage.vd2;
import defpackage.wq8;
import defpackage.x57;
import defpackage.xw5;
import defpackage.zab;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0006\u0007\b\tB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountConfirmFragmentV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Liz3;", "Lx57;", "<init>", "()V", "od2", "rd2", "pd2", "qd2", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeleteAccountConfirmFragmentV2 extends BaseVMFragment<iz3, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObservableListMultiTypeAdapter f2288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public xw5 f2289i;

    public DeleteAccountConfirmFragmentV2() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(b.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmFragmentV2$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmFragmentV2$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmFragmentV2$special$$inlined$activityViewModels$default$2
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

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_delete_account_confirm_v2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        uw4 uw4Var = ((iz3) k()).s;
        FrameLayout frameLayout = uw4Var.r;
        frameLayout.getClass();
        frameLayout.setVisibility(4);
        uw4Var.v.setText(getString(R.string.delete_account));
        goa.n(new md2(this, 0), uw4Var.q);
        int i2 = 1;
        goa.n(new a(this, i2), ((iz3) k()).t);
        LoadFailView loadFailView = ((iz3) k()).q;
        loadFailView.setAsyncBackground(true);
        loadFailView.g(getViewLifecycleOwner().getLifecycle());
        loadFailView.setOnClickRefresh(new md2(this, i2));
        if (v().m.isEmpty()) {
            loadFailView.i();
        } else {
            loadFailView.f();
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(v().m);
        observableListMultiTypeAdapter.register(td2.class, (ItemViewDelegate) new od2(this, 0, R.layout.item_delete_account_confirm_header_v2));
        observableListMultiTypeAdapter.register(vd2.class, (ItemViewDelegate) new rd2(this));
        observableListMultiTypeAdapter.register(ud2.class, (ItemViewDelegate) new pd2(this));
        this.f2288h = observableListMultiTypeAdapter;
        RecyclerView recyclerView = ((iz3) k()).r;
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = this.f2288h;
        if (observableListMultiTypeAdapter2 == null) {
            Intrinsics.h("confirmAdapter");
            throw null;
        }
        recyclerView.setAdapter(observableListMultiTypeAdapter2);
        lb0.Y(recyclerView, new qd2(v().m));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        if (this.f2288h != null) {
            ((iz3) k()).r.setAdapter(null);
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.f2288h;
            if (observableListMultiTypeAdapter == null) {
                Intrinsics.h("confirmAdapter");
                throw null;
            }
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        xw5 xw5Var = this.f2289i;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        this.f2289i = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        v().g("main_scene", "delete_double_check");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        b bVarV = v();
        if (!bVarV.D || bVarV.E) {
            bVarV.D = true;
            bVarV.E = false;
            ((rd0) bVarV.k.getValue()).cancel();
            bVarV.g.setValue(Integer.valueOf((int) ((bVarV.f2285i - 1) / bVarV.j)));
            ((rd0) bVarV.k.getValue()).start();
        }
        b bVarV2 = v();
        c cVar = lt8.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(bVarV2, "main_scene", "delete_double_check", cVar.a, null, true, null, null, 104);
        cVar.s1("delete_double_check");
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
        v().n.observe(getViewLifecycleOwner(), new fb(18, new nd2(this, 0)));
        v().g.observe(getViewLifecycleOwner(), new fb(18, new nd2(this, 1)));
        v().q.observe(getViewLifecycleOwner(), new fb(18, new nd2(this, 2)));
        v().t.observe(getViewLifecycleOwner(), new fb(18, new nd2(this, 3)));
    }

    public final b v() {
        return (b) this.g.getValue();
    }

    public final void w(boolean z) {
        if (!z) {
            xw5 xw5Var = this.f2289i;
            if (xw5Var != null) {
                xw5Var.dismiss();
                return;
            }
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        xw5 xw5Var2 = this.f2289i;
        if (xw5Var2 == null) {
            xw5Var2 = new xw5(activity);
            this.f2289i = xw5Var2;
        }
        if (xw5Var2.isShowing()) {
            return;
        }
        xw5Var2.show();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }
}

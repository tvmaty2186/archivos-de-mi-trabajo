package com.newleaf.app.android.victor.actor;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.goa;
import defpackage.nl9;
import defpackage.q;
import defpackage.rv;
import defpackage.tb;
import defpackage.u8b;
import defpackage.ub;
import defpackage.wq8;
import defpackage.x57;
import defpackage.xb;
import defpackage.yy3;
import defpackage.z69;
import defpackage.zab;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/actor/ActorSeriesFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lyy3;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActorSeriesFragment extends BaseVMFragment<yy3, x57> {
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f1900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zab f1901i;
    public String j;
    public int k;
    public Pair l;
    public int m;
    public int n;

    public ActorSeriesFragment() {
        FragmentActivity activity;
        super(true);
        int i2 = 4;
        this.g = kotlin.a.b(new q(4));
        this.f1900h = kotlin.a.b(new q(5));
        final ub ubVar = new ub(this, 0);
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.actor.ActorSeriesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) ubVar.invoke();
            }
        });
        final Function0 function0 = null;
        this.f1901i = new zab(wq8.a(d.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.actor.ActorSeriesFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.actor.ActorSeriesFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.actor.ActorSeriesFragment$special$$inlined$viewModels$default$3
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
        this.j = "";
        this.k = 50011;
        if (!z69.c && ((activity = getActivity()) == null || !u8b.n(activity))) {
            i2 = 3;
        }
        this.m = i2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_actor_series;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("channel_tag")) == null) {
            string = "";
        }
        this.j = string;
        this.k = string.equals("New") ? 50011 : 50012;
        if (w().n.get(this.j) == null) {
            w().j(this.j);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((yy3) k()).q.setOnClickRefresh(new ub(this, 1));
        ((yy3) k()).q.setEmptyErrorMsg(getString(R.string.common_no_data));
        ((yy3) k()).q.setAsyncBackground(true);
        ((yy3) k()).r.addItemDecoration(new nl9(((Number) this.g.getValue()).intValue(), 0, ((Number) this.f1900h.getValue()).intValue(), goa.e(16.0f)));
        rv.Y(this, new tb(this, 2));
        v();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new xb(this, getViewLifecycleOwner()));
        ((yy3) k()).r.setAdapter(observableListMultiTypeAdapter);
        ((yy3) k()).r.setLayoutManager(new GridLayoutManager(getContext(), this.m, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        w().f1903i.observe(getViewLifecycleOwner(), new fb(1, new tb(this, 0)));
        w().j.observe(this, new fb(1, new tb(this, 1)));
    }

    public final void v() {
        int i2 = (z69.i() - ((z69.a(16.0f) * 2) + (((Number) this.g.getValue()).intValue() * (this.m - 1)))) / this.m;
        this.l = new Pair(Integer.valueOf(i2), Integer.valueOf((i2 * 148) / 111));
    }

    public final d w() {
        return (d) this.f1901i.getValue();
    }
}

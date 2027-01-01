package com.newleaf.app.android.victor.hall.discover.newhall;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.base.mvvm.a;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.mr6;
import defpackage.w7b;
import defpackage.wq8;
import defpackage.z69;
import defpackage.zab;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/BaseDiscoverFragment;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/mvvm/a;", "VM", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseDiscoverFragment<B extends w7b, VM extends com.newleaf.app.android.victor.base.mvvm.a> extends BaseVMFragment<B, VM> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zab f2019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2020i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDiscoverFragment() {
        super(true);
        final int i2 = 1;
        final int i3 = 0;
        final Function0 function0 = new Function0(this) { // from class: ud0
            public final /* synthetic */ BaseDiscoverFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                BaseDiscoverFragment baseDiscoverFragment = this.b;
                switch (i4) {
                    case 0:
                        Fragment fragmentRequireParentFragment = baseDiscoverFragment.requireParentFragment().requireParentFragment();
                        fragmentRequireParentFragment.getClass();
                        return fragmentRequireParentFragment;
                    default:
                        Fragment fragmentRequireParentFragment2 = baseDiscoverFragment.requireParentFragment();
                        fragmentRequireParentFragment2.getClass();
                        return fragmentRequireParentFragment2;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazyA = kotlin.a.a(lazyThreadSafetyMode, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment$special$$inlined$viewModels$default$1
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
        this.g = new zab(wq8.a(e.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment$special$$inlined$viewModels$default$3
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
        final Function0 function2 = new Function0(this) { // from class: ud0
            public final /* synthetic */ BaseDiscoverFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                BaseDiscoverFragment baseDiscoverFragment = this.b;
                switch (i4) {
                    case 0:
                        Fragment fragmentRequireParentFragment = baseDiscoverFragment.requireParentFragment().requireParentFragment();
                        fragmentRequireParentFragment.getClass();
                        return fragmentRequireParentFragment;
                    default:
                        Fragment fragmentRequireParentFragment2 = baseDiscoverFragment.requireParentFragment();
                        fragmentRequireParentFragment2.getClass();
                        return fragmentRequireParentFragment2;
                }
            }
        };
        final Lazy lazyA2 = kotlin.a.a(lazyThreadSafetyMode, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) function2.invoke();
            }
        });
        this.f2019h = new zab(wq8.a(f.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA2.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment$special$$inlined$viewModels$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                bbb defaultViewModelProviderFactory;
                fbb fbbVar = (fbb) lazyA2.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return (fh4Var == null || (defaultViewModelProviderFactory = fh4Var.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment$special$$inlined$viewModels$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function3 = function1;
                if (function3 != null && (cw1Var = (cw1) function3.invoke()) != null) {
                    return cw1Var;
                }
                fbb fbbVar = (fbb) lazyA2.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
            }
        });
    }

    public final int A() {
        if (B() && C()) {
            return z69.a(132.0f);
        }
        if (!B() || C()) {
            return (B() || !C()) ? z69.a(56.0f) : z69.a(94.0f);
        }
        return z69.a(94.0f);
    }

    public final boolean B() {
        mr6 mr6Var;
        List list;
        e eVarX = x();
        return ((eVarX == null || (mr6Var = eVarX.r) == null || (list = (List) mr6Var.getValue()) == null) ? 0 : list.size()) > 1;
    }

    public final boolean C() {
        mr6 mr6Var;
        List list;
        HallSecondChannelDetail hallSecondChannelDetail;
        f fVarY = y();
        if (fVarY == null || (mr6Var = fVarY.l) == null || (list = (List) mr6Var.getValue()) == null) {
            return false;
        }
        return list.size() > 1 || (list.size() == 1 && (hallSecondChannelDetail = (HallSecondChannelDetail) CollectionsKt.R(0, list)) != null && hallSecondChannelDetail.getTabCategory() == 3);
    }

    public abstract void D(float f, int i2);

    public abstract void E();

    public abstract void F();

    public abstract View v();

    public final DiscoverFirstChannelFragment w() {
        Fragment parentFragment = getParentFragment();
        Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
        if (parentFragment2 instanceof DiscoverFirstChannelFragment) {
            return (DiscoverFirstChannelFragment) parentFragment2;
        }
        return null;
    }

    public final e x() {
        Fragment parentFragment = getParentFragment();
        if ((parentFragment != null ? parentFragment.getParentFragment() : null) != null) {
            return (e) this.g.getValue();
        }
        return null;
    }

    public final f y() {
        if (getParentFragment() != null) {
            return (f) this.f2019h.getValue();
        }
        return null;
    }

    public final DiscoverSecondChannelFragment z() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof DiscoverSecondChannelFragment) {
            return (DiscoverSecondChannelFragment) parentFragment;
        }
        return null;
    }
}

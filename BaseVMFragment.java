package com.newleaf.app.android.victor.base.mvvm;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.base.mvvm.a;
import com.newleaf.app.android.victor.hall.MainFragment;
import defpackage.bbb;
import defpackage.c81;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.pq;
import defpackage.w7b;
import defpackage.wq8;
import defpackage.z02;
import defpackage.z58;
import defpackage.zg0;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/mvvm/a;", "VM", "Landroidx/fragment/app/Fragment;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseVMFragment<B extends w7b, VM extends a> extends Fragment {
    public boolean a;
    public boolean b;
    public boolean c;
    public final boolean d;
    public a e;
    public w7b f;

    public BaseVMFragment(boolean z) {
        this.d = z;
    }

    public abstract int h();

    public final a j() {
        ebb viewModelStore = getViewModelStore();
        bbb defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        cw1 defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        c81 c81VarA = wq8.a(p());
        String qualifiedName = c81VarA.getQualifiedName();
        if (qualifiedName != null) {
            return (a) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        }
        zg0.p("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public final w7b k() {
        w7b w7bVar = this.f;
        if (w7bVar != null) {
            return w7bVar;
        }
        Intrinsics.h("mBinding");
        throw null;
    }

    public final a l() {
        a aVar = this.e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.h("mViewModel");
        throw null;
    }

    public abstract int m();

    public abstract void n();

    public abstract void o();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.e = j();
        ConcurrentHashMap concurrentHashMap = z58.a;
        View viewB = z58.b(m(), viewGroup, layoutInflater.getContext());
        boolean z = this.d;
        if (viewB != null) {
            if (z) {
                w7b w7bVarA = z02.a(viewB);
                w7bVarA.getClass();
                this.f = w7bVarA;
                k().s(getViewLifecycleOwner());
            }
            return viewB;
        }
        if (!z) {
            return layoutInflater.inflate(m(), viewGroup, false);
        }
        w7b w7bVarC = z02.c(layoutInflater, m(), viewGroup, false);
        w7bVarC.getClass();
        this.f = w7bVarC;
        k().s(getViewLifecycleOwner());
        return k().d;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.a = false;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        if (!this.a) {
            this.a = true;
            if (!t() || !this.c) {
                n();
                o();
                this.c = true;
            }
            u();
        }
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        l();
        if (h() > 0) {
            k().u(h(), l());
        }
        if (t()) {
            n();
            o();
            this.c = true;
        }
        super.onViewCreated(view, bundle);
    }

    public abstract Class p();

    public final boolean q() {
        return this.f != null;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    public boolean t() {
        return this instanceof MainFragment;
    }

    public abstract void u();

    public BaseVMFragment() {
        this(true);
    }
}

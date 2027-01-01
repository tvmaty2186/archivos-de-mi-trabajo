package com.newleaf.app.android.victor.base.mvvm;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.newleaf.app.android.victor.base.mvvm.a;
import defpackage.bbb;
import defpackage.c81;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.pq;
import defpackage.qy9;
import defpackage.w7b;
import defpackage.wq8;
import defpackage.z02;
import defpackage.zg0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/mvvm/a;", "VM", "Lcom/newleaf/app/android/victor/base/mvvm/CommonActivity;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseVMActivity<B extends w7b, VM extends a> extends CommonActivity {
    public a A;
    public final boolean B;
    public w7b C;
    public String D;

    public BaseVMActivity(int i2) {
        this.B = true;
        this.D = "";
    }

    public abstract int B();

    public final w7b C() {
        w7b w7bVar = this.C;
        if (w7bVar != null) {
            return w7bVar;
        }
        Intrinsics.h("mBinding");
        throw null;
    }

    public final a D() {
        a aVar = this.A;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.h("mViewModel");
        throw null;
    }

    public abstract int E();

    public abstract void F();

    public abstract void G();

    public abstract Class H();

    public boolean I() {
        return false;
    }

    public abstract void J();

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void y(Bundle bundle) {
        if (I()) {
            return;
        }
        ebb viewModelStore = getViewModelStore();
        bbb defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        cw1 defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        c81 c81VarA = wq8.a(H());
        String qualifiedName = c81VarA.getQualifiedName();
        if (qualifiedName == null) {
            zg0.p("Local and anonymous classes can not be ViewModels");
            return;
        }
        this.A = (a) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        if (this.B) {
            int iE = E();
            DataBinderMapperImpl dataBinderMapperImpl = z02.a;
            setContentView(iE);
            w7b w7bVarB = z02.b((ViewGroup) getWindow().getDecorView().findViewById(R.id.content), 0, iE);
            w7bVarB.getClass();
            this.C = w7bVarB;
            C().s(this);
            if (B() > 0) {
                C().u(B(), D());
            }
        } else {
            setContentView(E());
        }
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("_pre_page_name") : null;
        Lazy lazy = qy9.a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.D = stringExtra;
        F();
        G();
        J();
    }

    public BaseVMActivity() {
        this(0);
    }
}

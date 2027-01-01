package com.newleaf.app.android.victor.base.mvvm;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import defpackage.lt8;
import defpackage.qy9;
import defpackage.w7b;
import defpackage.z02;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/mvvm/CommonActivity;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseActivity<B extends w7b> extends CommonActivity {
    public final boolean A;
    public w7b B;
    public long C;
    public String D;

    public BaseActivity(boolean z) {
        this.A = z;
        this.D = "";
    }

    public final w7b B() {
        w7b w7bVar = this.B;
        if (w7bVar != null) {
            return w7bVar;
        }
        Intrinsics.h("mBinding");
        throw null;
    }

    public abstract int C();

    public abstract void D();

    public abstract void E();

    public final void G(String str) {
        lt8.a.b0((System.currentTimeMillis() - this.C) / 1000, "main_scene", str);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void y(Bundle bundle) {
        this.C = System.currentTimeMillis();
        if (this.A) {
            int iC = C();
            DataBinderMapperImpl dataBinderMapperImpl = z02.a;
            setContentView(iC);
            w7b w7bVarB = z02.b((ViewGroup) getWindow().getDecorView().findViewById(R.id.content), 0, iC);
            w7bVarB.getClass();
            this.B = w7bVarB;
            B().s(this);
        } else {
            setContentView(C());
        }
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("_pre_page_name") : null;
        Lazy lazy = qy9.a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.D = stringExtra;
        D();
        E();
        F();
    }

    public BaseActivity() {
        this(true);
    }

    public void F() {
    }
}

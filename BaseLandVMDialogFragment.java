package com.newleaf.app.android.victor.base.mvvm.land;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.a;
import defpackage.bbb;
import defpackage.c81;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.ji1;
import defpackage.pq;
import defpackage.u8b;
import defpackage.w7b;
import defpackage.wq8;
import defpackage.x57;
import defpackage.z02;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/base/mvvm/land/BaseLandVMDialogFragment;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/mvvm/a;", "VM", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseLandVMDialogFragment<B extends w7b, VM extends a> extends DialogFragment {
    public boolean a;
    public w7b b;

    public final w7b j() {
        w7b w7bVar = this.b;
        if (w7bVar != null) {
            return w7bVar;
        }
        Intrinsics.h("mBinding");
        throw null;
    }

    public abstract void k();

    public abstract void l();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        super.onCreate(bundle);
        setStyle(1, R.style.noStatusDialog);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        w7b w7bVarC = z02.c(layoutInflater, R.layout.view_player_speed_layout, viewGroup, false);
        w7bVarC.getClass();
        this.b = w7bVarC;
        ebb viewModelStore = getViewModelStore();
        bbb defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        cw1 defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        c81 c81VarA = wq8.a(x57.class);
        String qualifiedName = c81VarA.getQualifiedName();
        if (qualifiedName == null) {
            zg0.p("Local and anonymous classes can not be ViewModels");
            return null;
        }
        j().s(getViewLifecycleOwner());
        return j().d;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.a) {
            return;
        }
        this.a = true;
        k();
        l();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        u8b.j(window, true);
        window.setLayout(-1, -1);
        window.setGravity(16);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setDimAmount(0.5f);
        if (ji1.x()) {
            window.setWindowAnimations(R.style.LeftSlideAnimation);
        } else {
            window.setWindowAnimations(R.style.RightSlideAnimation);
        }
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(134217728);
        window.setFlags(512, 512);
    }
}

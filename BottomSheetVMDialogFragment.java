package com.newleaf.app.android.victor.base.mvvm;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.a;
import com.newleaf.app.android.victor.util.d;
import com.newleaf.app.android.victor.util.f;
import defpackage.abc;
import defpackage.bbb;
import defpackage.c81;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.mr6;
import defpackage.pq;
import defpackage.u8b;
import defpackage.w7b;
import defpackage.wq8;
import defpackage.z02;
import defpackage.z4;
import defpackage.z69;
import defpackage.zc0;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/mvvm/a;", "VM", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BottomSheetVMDialogFragment<B extends w7b, VM extends a> extends BottomSheetDialogFragment {
    public boolean b;
    public boolean c;
    public BottomSheetBehavior d;
    public a e;
    public w7b f;

    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[Catch: all -> 0x00ab, TryCatch #0 {all -> 0x00ab, blocks: (B:2:0x0000, B:4:0x0014, B:8:0x001d, B:10:0x0025, B:15:0x0032, B:18:0x003b, B:20:0x0052, B:23:0x005c, B:25:0x0062, B:26:0x0063, B:35:0x0077, B:37:0x007d, B:39:0x0088, B:40:0x0091, B:42:0x00a3, B:44:0x00a7, B:27:0x0067, B:30:0x006d), top: B:49:0x0000 }] */
    public final int l() {
        int iB;
        float f;
        FrameLayout frameLayout;
        try {
            mr6 mr6Var = f.a;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            f.a(contextRequireContext);
            FragmentActivity activity = getActivity();
            boolean z = false;
            boolean z2 = activity != null && u8b.n(activity);
            boolean z3 = d.a().a;
            boolean z4 = z3 && d.a().c;
            if (z3 && !d.a().c) {
                z = true;
            }
            boolean z5 = z69.c;
            int i2 = z69.i();
            int iH = z69.h();
            int iMin = Math.min(i2, iH);
            int iMax = Math.max(i2, iH);
            if ((z4 && iMax / iMin < 1.5f) || z5) {
                iB = f.b();
                if (iB > 0) {
                    f = iB;
                } else {
                    f = iMin;
                }
                iMin = (int) (f * 0.8f);
            } else if (z && z2) {
                iB = f.b();
                if (iB > 0) {
                    f = iB;
                } else {
                    f = iMin;
                }
                iMin = (int) (f * 0.8f);
            } else if (!z2) {
                iMin = -1;
            }
            Dialog dialog = getDialog();
            if (dialog != null && (frameLayout = (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet)) != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                layoutParams.width = iMin;
                frameLayout.setLayoutParams(layoutParams);
            }
            View view = o().d;
            ViewGroup.LayoutParams layoutParams2 = o().d.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = iMin;
            } else {
                layoutParams2 = null;
            }
            view.setLayoutParams(layoutParams2);
            return iMin;
        } catch (Throwable th) {
            th.printStackTrace();
            return z69.i();
        }
    }

    public abstract int m();

    public int n() {
        return 3;
    }

    public final w7b o() {
        w7b w7bVar = this.f;
        if (w7bVar != null) {
            return w7bVar;
        }
        Intrinsics.h("mBinding");
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Window window;
        WindowManager.LayoutParams attributes;
        super.onActivityCreated(bundle);
        Object parent = o().d.getParent();
        parent.getClass();
        this.d = BottomSheetBehavior.D((View) parent);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.windowAnimations = R.style.DialogAnimation;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.CustomBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        abc.I(getActivity());
        w7b w7bVarC = z02.c(layoutInflater, s(), viewGroup, false);
        w7bVarC.getClass();
        this.f = w7bVarC;
        ebb viewModelStore = getViewModelStore();
        bbb defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        cw1 defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        c81 c81VarA = wq8.a(v());
        String qualifiedName = c81VarA.getQualifiedName();
        if (qualifiedName == null) {
            zg0.p("Local and anonymous classes can not be ViewModels");
            return null;
        }
        this.e = (a) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        o().s(getViewLifecycleOwner());
        if (m() > 0) {
            o().u(m(), p());
        }
        return o().d;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Window window;
        super.onPause();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(R.style.bottomOnlyOutAnim);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.b || this.c) {
            return;
        }
        this.b = true;
        t();
        u();
        w();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.d;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.N(n());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new zc0(this, 1));
        }
        view.post(new z4(this, 27));
    }

    public final a p() {
        a aVar = this.e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.h("mViewModel");
        throw null;
    }

    public int q() {
        return o().d.getMeasuredHeight();
    }

    public abstract int s();

    public abstract void t();

    public abstract void u();

    public abstract Class v();

    public abstract void w();

    public final void x() {
        BottomSheetBehavior bottomSheetBehavior = this.d;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.M(o().d.getMeasuredHeight());
        }
    }
}

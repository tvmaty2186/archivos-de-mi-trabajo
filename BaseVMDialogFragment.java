package com.newleaf.app.android.victor.base.mvvm;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.base.mvvm.a;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.dialog.TargetGuideDialog;
import com.newleaf.app.android.victor.util.d;
import com.newleaf.app.android.victor.util.f;
import defpackage.bbb;
import defpackage.bd0;
import defpackage.c81;
import defpackage.cw1;
import defpackage.d7b;
import defpackage.ebb;
import defpackage.fu;
import defpackage.mr6;
import defpackage.pq;
import defpackage.r6b;
import defpackage.u8b;
import defpackage.w7b;
import defpackage.wq8;
import defpackage.z02;
import defpackage.z69;
import defpackage.zg0;
import java.lang.reflect.Field;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/mvvm/a;", "VM", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseVMDialogFragment<B extends w7b, VM extends a> extends DialogFragment {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d = true;
    public a e;
    public w7b f;

    public static void l(ConstraintLayout.LayoutParams layoutParams) {
        layoutParams.f198i = -1;
        layoutParams.j = -1;
        layoutParams.k = -1;
        layoutParams.l = -1;
        layoutParams.t = -1;
        layoutParams.s = -1;
        layoutParams.u = -1;
        layoutParams.v = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        layoutParams.setMarginStart(0);
        layoutParams.setMarginEnd(0);
    }

    public boolean A() {
        return !(this instanceof TargetGuideDialog);
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public boolean getD() {
        return this.d;
    }

    public abstract void C();

    public void D(w wVar) {
        wVar.getClass();
        if (wVar.N()) {
            return;
        }
        this.c = true;
        show(wVar, getClass().getName());
    }

    public final void E(int i2, int i3, ImageView imageView, ConstraintLayout constraintLayout) {
        int iA;
        boolean z;
        Window window;
        FragmentActivity activity = getActivity();
        int i4 = activity != null ? u8b.n(activity) : false ? 376 : 260;
        try {
            if (getActivity() == null) {
                iA = 0;
            } else {
                if (!z69.m(getActivity())) {
                    FragmentActivity activity2 = getActivity();
                    z = activity2 != null ? u8b.n(activity2) : false;
                }
                z69.a(360.0f);
                z69.i();
                z69.a(60.0f);
                iA = z ? z69.a(i4) : z69.a(260.0f);
                int i5 = z69.i() - z69.a(60.0f);
                if (iA > i5) {
                    iA = i5;
                }
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setLayout(iA, n());
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.width = iA;
                    attributes.gravity = m();
                    window.setAttributes(attributes);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (imageView == null || constraintLayout == null) {
            return;
        }
        try {
            if ((imageView.getParent() instanceof ConstraintLayout) && getActivity() != null && imageView.getId() != -1 && constraintLayout.getId() != -1) {
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 == null) {
                    return;
                }
                FragmentActivity activity3 = getActivity();
                if (activity3 == null || !u8b.n(activity3)) {
                    if (iA < 0) {
                        iA = 0;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = iA;
                    l(layoutParams4);
                    layoutParams4.j = constraintLayout.getId();
                    ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = z69.a(22.0f);
                    layoutParams4.t = 0;
                    layoutParams4.v = 0;
                } else {
                    int iA2 = iA - z69.a(116.0f);
                    if (iA2 < 0) {
                        iA2 = 0;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = iA2;
                    l(layoutParams4);
                    layoutParams4.s = constraintLayout.getId();
                    layoutParams4.setMarginStart(z69.a(6.0f));
                    layoutParams4.f198i = constraintLayout.getId();
                    ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = 0;
                }
                constraintLayout.setLayoutParams(layoutParams2);
                imageView.setLayoutParams(layoutParams4);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[Catch: Exception -> 0x00b1, TryCatch #0 {Exception -> 0x00b1, blocks: (B:2:0x0000, B:4:0x0014, B:8:0x001d, B:10:0x0025, B:15:0x0032, B:18:0x003b, B:20:0x0052, B:23:0x005c, B:25:0x0062, B:26:0x0063, B:35:0x0077, B:37:0x007d, B:39:0x0083, B:40:0x0097, B:42:0x00a9, B:44:0x00ad, B:27:0x0067, B:30:0x006d), top: B:49:0x0000 }] */
    public final int j() {
        int iB;
        float f;
        Window window;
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
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setLayout(iMin, n());
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = iMin;
                attributes.gravity = 81;
                window.setAttributes(attributes);
            }
            View view = o().d;
            ViewGroup.LayoutParams layoutParams = o().d.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iMin;
            } else {
                layoutParams = null;
            }
            view.setLayoutParams(layoutParams);
            return iMin;
        } catch (Exception e) {
            e.printStackTrace();
            return z69.i();
        }
    }

    public abstract int k();

    public abstract int m();

    public abstract int n();

    public final w7b o() {
        w7b w7bVar = this.f;
        if (w7bVar != null) {
            return w7bVar;
        }
        Intrinsics.h("mBinding");
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        FragmentActivity activity = getActivity();
        int i2 = 1;
        if (activity == null || u8b.e(activity) != getResources().getConfiguration().orientation) {
            Configuration configuration = getResources().getConfiguration();
            FragmentActivity activity2 = getActivity();
            configuration.orientation = activity2 != null ? u8b.e(activity2) : 1;
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.createConfigurationContext(getResources().getConfiguration());
            }
            getResources().updateConfiguration(getResources().getConfiguration(), getResources().getDisplayMetrics());
        }
        bd0 bd0Var = new bd0(this, i2);
        try {
            Field declaredField = DialogFragment.class.getDeclaredField("mObserver");
            declaredField.setAccessible(true);
            declaredField.set(this, bd0Var);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        FragmentActivity activity;
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        if (y()) {
            View view = o().d;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = ((z69.c || ((activity = getActivity()) != null && u8b.n(activity))) && x()) ? z69.a(375.0f) : z69.i();
            layoutParams2.gravity = m();
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (s() <= 0) {
            return super.onCreateDialog(bundle);
        }
        fu fuVar = new fu(requireContext(), s());
        fuVar.setCanceledOnTouchOutside(!(this instanceof TargetGuideDialog));
        return fuVar;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        w7b w7bVarC = z02.c(layoutInflater, q(), viewGroup, false);
        w7bVarC.getClass();
        this.f = w7bVarC;
        ebb viewModelStore = getViewModelStore();
        bbb defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        cw1 defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        c81 c81VarA = wq8.a(w());
        String qualifiedName = c81VarA.getQualifiedName();
        if (qualifiedName == null) {
            zg0.p("Local and anonymous classes can not be ViewModels");
            return null;
        }
        this.e = (a) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        o().s(getViewLifecycleOwner());
        if (k() > 0) {
            o().u(k(), p());
        }
        if (n() == z69.h() && A() && Build.VERSION.SDK_INT >= 35) {
            FragmentActivity activity = getActivity();
            int i2 = 1;
            if (activity == null || !u8b.m(activity)) {
                View view = o().d;
                zg0 zg0Var = new zg0(i2);
                WeakHashMap weakHashMap = d7b.a;
                r6b.u(view, zg0Var);
            }
        }
        return o().d;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.c = false;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(t(), n());
            window.setGravity(m());
            FragmentActivity activity = getActivity();
            if (activity != null && u8b.n(activity) && getD()) {
                u8b.j(window, true);
            }
        }
        if (this.a || this.b) {
            return;
        }
        this.a = true;
        u();
        v();
        C();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        try {
            super.onStart();
        } catch (WindowManager.BadTokenException e) {
            e.printStackTrace();
            dismissAllowingStateLoss();
        }
    }

    public final a p() {
        a aVar = this.e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.h("mViewModel");
        throw null;
    }

    public abstract int q();

    public abstract int s();

    public abstract int t();

    public abstract void u();

    public abstract void v();

    public abstract Class w();

    public boolean x() {
        return !(this instanceof EpisodeVoteDialog);
    }

    public final boolean y() {
        return this.f != null;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getC() {
        return this.c;
    }
}

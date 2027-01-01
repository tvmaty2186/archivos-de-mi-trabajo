package com.newleaf.app.android.victor.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.ad0;
import defpackage.ae;
import defpackage.bd0;
import defpackage.goa;
import defpackage.i30;
import defpackage.ji1;
import defpackage.mr6;
import defpackage.rv;
import defpackage.s20;
import defpackage.u8b;
import defpackage.w7b;
import defpackage.yc0;
import defpackage.z02;
import defpackage.z69;
import defpackage.zc0;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lw7b;", "B", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseBottomDialog<B extends w7b> extends BottomSheetDialogFragment {
    public BottomSheetBehavior b;
    public w7b c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public Function0 g;

    public static void l(BaseBottomDialog baseBottomDialog) {
        FrameLayout frameLayout;
        Window window;
        try {
            super.onStart();
            BottomSheetBehavior bottomSheetBehavior = baseBottomDialog.b;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.N(3);
            }
            FragmentActivity activity = baseBottomDialog.getActivity();
            if (activity != null && u8b.n(activity) && baseBottomDialog.f) {
                Dialog dialog = baseBottomDialog.getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    u8b.j(window, true);
                    window.setLayout(-1, -1);
                    window.setBackgroundDrawable(new ColorDrawable(0));
                    if (ji1.x()) {
                        window.setWindowAnimations(R.style.LeftSlideAnimation);
                    } else {
                        window.setWindowAnimations(R.style.RightSlideAnimation);
                    }
                    window.addFlags(Integer.MIN_VALUE);
                    window.clearFlags(134217728);
                    window.setFlags(512, 512);
                }
                Dialog dialog2 = baseBottomDialog.getDialog();
                if (dialog2 != null && (frameLayout = (FrameLayout) dialog2.findViewById(R.id.design_bottom_sheet)) != null) {
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    layoutParams.getClass();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    frameLayout.setLayoutParams(layoutParams);
                    if (frameLayout.getParent() instanceof ViewGroup) {
                        ViewParent parent = frameLayout.getParent();
                        parent.getClass();
                        ((ViewGroup) parent).setPadding(0, 0, 0, 0);
                    }
                }
                baseBottomDialog.o();
            }
        } catch (WindowManager.BadTokenException unused) {
            baseBottomDialog.dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    public static final int n(int i2, BaseBottomDialog baseBottomDialog, boolean z) {
        float f;
        if (z) {
            if (z) {
                mr6 mr6Var = com.newleaf.app.android.victor.util.f.a;
                if (com.newleaf.app.android.victor.util.f.b() <= 0) {
                    Context contextRequireContext = baseBottomDialog.requireContext();
                    contextRequireContext.getClass();
                    com.newleaf.app.android.victor.util.f.a(contextRequireContext);
                }
            }
            mr6 mr6Var2 = com.newleaf.app.android.victor.util.f.a;
            int iB = com.newleaf.app.android.victor.util.f.b();
            if (iB > 0) {
                f = iB;
            } else {
                f = i2;
            }
        } else {
            f = i2;
        }
        return (int) (f * 0.8f);
    }

    public static void t(BaseBottomDialog baseBottomDialog, View view, int i2) {
        int i3 = 0;
        boolean z = (i2 & 2) != 0;
        baseBottomDialog.getClass();
        if (view == null) {
            return;
        }
        try {
            view.post(new ad0(view, baseBottomDialog, z, i3));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int m(boolean z) {
        View view;
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams;
        if (z) {
            try {
                w();
            } catch (Exception e) {
                rv.C("BaseBottomDialog", "adjustDialogWidth error: " + e.getMessage());
                return z69.i();
            }
        }
        FragmentActivity activity = getActivity();
        boolean z2 = false;
        boolean z3 = activity != null && u8b.n(activity);
        boolean z4 = com.newleaf.app.android.victor.util.d.a().a;
        boolean z5 = z4 && com.newleaf.app.android.victor.util.d.a().c;
        if (z4 && !com.newleaf.app.android.victor.util.d.a().c) {
            z2 = true;
        }
        boolean zM = z69.m(getActivity());
        int i2 = z69.i();
        int iH = z69.h();
        int iMin = Math.min(i2, iH);
        int iMax = Math.max(i2, iH);
        if ((z5 && iMax / iMin < 1.5f) || zM) {
            iMin = n(iMin, this, z4);
        } else if (z2 && z3) {
            iMin = n(iMin, this, z4);
        } else if (!z3) {
            iMin = z69.i();
        }
        Dialog dialog = getDialog();
        if (dialog != null && (frameLayout = (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet)) != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            layoutParams.width = iMin;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 81;
            }
            frameLayout.setLayoutParams(layoutParams);
        }
        w7b w7bVar = this.c;
        if (w7bVar != null && (view = w7bVar.d) != null) {
            view.post(new s20(this, iMin, 2));
        }
        return iMin;
    }

    public final void o() {
        ViewGroup.LayoutParams layoutParams;
        View view;
        try {
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet);
            FragmentActivity activity = getActivity();
            boolean z = activity != null && u8b.n(activity) && this.f;
            Window window = dialog.getWindow();
            if (window != null) {
                if (z) {
                    window.addFlags(Integer.MIN_VALUE);
                    window.clearFlags(134217728);
                    window.setFlags(512, 512);
                } else {
                    window.setFlags(512, 512);
                }
                window.setLayout(-1, z ? -1 : -2);
                if (!z) {
                    window.setGravity(80);
                }
                w7b w7bVar = this.c;
                if (w7bVar != null && (view = w7bVar.d) != null) {
                    view.post(new i30(this, z, 2));
                }
            }
            if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
                layoutParams.width = -1;
                layoutParams.height = z ? -1 : -2;
                frameLayout.setLayoutParams(layoutParams);
            }
            ViewParent parent = frameLayout != null ? frameLayout.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.setPadding(0, 0, 0, 0);
            }
            if (frameLayout != null) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            BottomSheetBehavior bottomSheetBehavior = this.b;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.K(true);
                bottomSheetBehavior.J = true;
                bottomSheetBehavior.N(3);
                if (z) {
                    bottomSheetBehavior.M(0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        Window window;
        WindowManager.LayoutParams attributes;
        View view;
        Dialog dialog2;
        Window window2;
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && u8b.n(activity) && this.f && (dialog2 = getDialog()) != null && (window2 = dialog2.getWindow()) != null) {
            u8b.j(window2, true);
        }
        w7b w7bVar = this.c;
        Object parent = (w7bVar == null || (view = w7bVar.d) == null) ? null : view.getParent();
        parent.getClass();
        this.b = BottomSheetBehavior.D((View) parent);
        q();
        p();
        FragmentActivity activity2 = getActivity();
        if ((activity2 != null && u8b.n(activity2) && this.f) || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.windowAnimations = R.style.DialogAnimation;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        FragmentActivity activity = getActivity();
        int i2 = (activity == null || !u8b.o(activity)) ? 1 : 2;
        if (i2 != getResources().getConfiguration().orientation) {
            getResources().getConfiguration().orientation = i2;
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.createConfigurationContext(getResources().getConfiguration());
            }
            getResources().updateConfiguration(getResources().getConfiguration(), getResources().getDisplayMetrics());
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 == null || !u8b.n(activity3) || !this.f) {
            bd0 bd0Var = new bd0(this, 0);
            try {
                Field declaredField = DialogFragment.class.getDeclaredField("mObserver");
                declaredField.setAccessible(true);
                declaredField.set(this, bd0Var);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
            }
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        try {
            o();
            mr6 mr6Var = com.newleaf.app.android.victor.util.f.a;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            com.newleaf.app.android.victor.util.f.a(contextRequireContext);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && u8b.n(activity) && this.f) {
            setStyle(1, R.style.landscapeNoStatusDialog);
        } else {
            setStyle(0, R.style.CustomBottomSheetDialogTheme);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        if (this.c == null) {
            w7b w7bVarC = z02.c(layoutInflater, s(), viewGroup, false);
            this.c = w7bVarC;
            if (w7bVarC != null) {
                w7bVarC.s(getViewLifecycleOwner());
            }
        }
        w7b w7bVar = this.c;
        if (w7bVar != null) {
            return w7bVar.d;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.d = false;
        this.c = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        abc.E("bottom_dialog_window_on_start", getClass().getSimpleName(), "onStart", new yc0(this, 0));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new zc0(this, 0));
        }
        view.post(new yc0(this, 1));
    }

    public abstract void p();

    public abstract void q();

    public abstract int s();

    public final void u() {
        View view;
        BottomSheetBehavior bottomSheetBehavior = this.b;
        if (bottomSheetBehavior != null) {
            w7b w7bVar = this.c;
            Integer numValueOf = (w7bVar == null || (view = w7bVar.d) == null) ? null : Integer.valueOf(view.getMeasuredHeight());
            bottomSheetBehavior.M(numValueOf != null ? numValueOf.intValue() : 0);
        }
    }

    public final void v(boolean z) {
        BottomSheetBehavior bottomSheetBehavior = this.b;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.K = z;
        }
    }

    public final void w() {
        View view;
        w7b w7bVar = this.c;
        if (w7bVar == null || (view = w7bVar.d) == null) {
            return;
        }
        goa.b(z69.f4704i, view);
    }

    public void x(w wVar) {
        wVar.getClass();
        if (this.d || isAdded() || wVar.J || wVar.N()) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isFinishing()) {
            if (activity == null || !activity.isDestroyed()) {
                abc.E("bottom_dialog_show", getClass().getSimpleName(), "showDialog", new ae(24, this, wVar));
            }
        }
    }
}

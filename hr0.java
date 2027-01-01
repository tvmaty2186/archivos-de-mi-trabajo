package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class hr0 extends fu {
    public BottomSheetBehavior f;
    public FrameLayout g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CoordinatorLayout f2950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f2951i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public gr0 n;
    public boolean o;
    public i93 p;
    public final aj0 q;

    public hr0(Context context, int i2) {
        int i3 = 1;
        if (i2 == 0) {
            TypedValue typedValue = new TypedValue();
            i2 = context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog;
        }
        super(context, i2);
        this.k = true;
        this.l = true;
        this.q = new aj0(this, i3);
        f().g(1);
        this.o = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        BottomSheetBehavior bottomSheetBehaviorJ = j();
        if (!this.j || bottomSheetBehaviorJ.L == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorJ.N(5);
        }
    }

    public final void i() {
        if (this.g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.g = frameLayout;
            this.f2950h = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.g.findViewById(R.id.design_bottom_sheet);
            this.f2951i = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorD = BottomSheetBehavior.D(frameLayout2);
            this.f = bottomSheetBehaviorD;
            bottomSheetBehaviorD.w(this.q);
            this.f.L(this.k);
            this.p = new i93(this.f, this.f2951i);
        }
    }

    public final BottomSheetBehavior j() {
        if (this.f == null) {
            i();
        }
        return this.f;
    }

    public final FrameLayout k(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        i();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.g.findViewById(R.id.coordinator);
        if (i2 != 0 && view == null) {
            view = getLayoutInflater().inflate(i2, (ViewGroup) coordinatorLayout, false);
        }
        if (this.o) {
            FrameLayout frameLayout = this.f2951i;
            opb opbVar = new opb(this, 11);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(frameLayout, opbVar);
        }
        this.f2951i.removeAllViews();
        FrameLayout frameLayout2 = this.f2951i;
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new g5(this, 2));
        d7b.o(this.f2951i, new jk8(this, 3));
        this.f2951i.setOnTouchListener(new lh0(1));
        return this.g;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.o && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.f2950h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            abc.H(window, !z);
            gr0 gr0Var = this.n;
            if (gr0Var != null) {
                gr0Var.e(window);
            }
        }
        i93 i93Var = this.p;
        if (i93Var == null) {
            return;
        }
        if (this.k) {
            i93Var.S(false);
            return;
        }
        p86 p86Var = (p86) i93Var.b;
        if (p86Var != null) {
            p86Var.c((View) i93Var.d);
        }
    }

    @Override // defpackage.fu, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        p86 p86Var;
        gr0 gr0Var = this.n;
        if (gr0Var != null) {
            gr0Var.e(null);
        }
        i93 i93Var = this.p;
        if (i93Var == null || (p86Var = (p86) i93Var.b) == null) {
            return;
        }
        p86Var.c((View) i93Var.d);
    }

    @Override // defpackage.pk1, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.L != 5) {
            return;
        }
        bottomSheetBehavior.N(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        i93 i93Var;
        super.setCancelable(z);
        if (this.k != z) {
            this.k = z;
            BottomSheetBehavior bottomSheetBehavior = this.f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.L(z);
            }
            if (getWindow() == null || (i93Var = this.p) == null) {
                return;
            }
            if (this.k) {
                i93Var.S(false);
                return;
            }
            p86 p86Var = (p86) i93Var.b;
            if (p86Var != null) {
                p86Var.c((View) i93Var.d);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.k) {
            this.k = true;
        }
        this.l = z;
        this.m = true;
    }

    @Override // defpackage.fu, defpackage.pk1, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(k(view, 0, null));
    }

    @Override // defpackage.fu, defpackage.pk1, android.app.Dialog
    public final void setContentView(int i2) {
        super.setContentView(k(null, i2, null));
    }

    @Override // defpackage.fu, defpackage.pk1, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(k(view, 0, layoutParams));
    }
}

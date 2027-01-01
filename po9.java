package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class po9 extends mh0 {
    public static final int[] D = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};
    public final AccessibilityManager B;
    public boolean C;

    public po9(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.B = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:31:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x002a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:3:0x0002->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static po9 g(String str, int i2, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Object parent;
        ViewGroup viewGroup3 = null;
        while (true) {
            if (viewGroup instanceof CoordinatorLayout) {
                viewGroup2 = (ViewGroup) viewGroup;
                break;
            }
            if (!(viewGroup instanceof FrameLayout)) {
                if (viewGroup != 0) {
                    parent = viewGroup.getParent();
                    if (parent instanceof View) {
                        viewGroup = (View) parent;
                    } else {
                        viewGroup = 0;
                    }
                }
                if (viewGroup == 0) {
                    viewGroup2 = viewGroup3;
                    break;
                }
            } else {
                if (viewGroup.getId() == 16908290) {
                    viewGroup2 = (ViewGroup) viewGroup;
                    break;
                }
                viewGroup3 = (ViewGroup) viewGroup;
                if (viewGroup != 0) {
                    parent = viewGroup.getParent();
                    if (parent instanceof View) {
                        viewGroup = (View) parent;
                    } else {
                        viewGroup = 0;
                    }
                }
                if (viewGroup == 0) {
                    viewGroup2 = viewGroup3;
                    break;
                }
            }
        }
        if (viewGroup2 == null) {
            zg0.p("No suitable parent found from the given view. Please provide a valid view.");
            return null;
        }
        Context context = viewGroup2.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(D);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) layoutInflaterFrom.inflate((resourceId == -1 || resourceId2 == -1) ? R.layout.design_layout_snackbar_include : R.layout.mtrl_layout_snackbar_include, viewGroup2, false);
        po9 po9Var = new po9(context, viewGroup2, snackbarContentLayout, snackbarContentLayout);
        ((SnackbarContentLayout) po9Var.f3636i.getChildAt(0)).getMessageView().setText(str);
        po9Var.k = i2;
        return po9Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    public final void h() {
        ve9 ve9VarH = ve9.H();
        AccessibilityManager accessibilityManager = this.B;
        int recommendedTimeoutMillis = this.k;
        boolean z = false;
        if (recommendedTimeoutMillis == -2) {
            recommendedTimeoutMillis = -2;
        } else {
            int i2 = Build.VERSION.SDK_INT;
            boolean z2 = this.C;
            if (i2 >= 29) {
                recommendedTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(recommendedTimeoutMillis, (z2 ? 4 : 0) | 3);
            } else if (z2 && accessibilityManager.isTouchExplorationEnabled()) {
                recommendedTimeoutMillis = -2;
            }
        }
        kh0 kh0Var = this.v;
        synchronized (ve9VarH.b) {
            try {
                if (ve9VarH.N(kh0Var)) {
                    so9 so9Var = (so9) ve9VarH.d;
                    so9Var.b = recommendedTimeoutMillis;
                    ((Handler) ve9VarH.c).removeCallbacksAndMessages(so9Var);
                    ve9VarH.Y((so9) ve9VarH.d);
                    return;
                }
                so9 so9Var2 = (so9) ve9VarH.e;
                if (so9Var2 != null && so9Var2.a.get() == kh0Var) {
                    z = true;
                }
                if (z) {
                    ((so9) ve9VarH.e).b = recommendedTimeoutMillis;
                } else {
                    ve9VarH.e = new so9(recommendedTimeoutMillis, kh0Var);
                }
                so9 so9Var3 = (so9) ve9VarH.d;
                if (so9Var3 == null || !ve9VarH.w(so9Var3, 4)) {
                    ve9VarH.d = null;
                    ve9VarH.e0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

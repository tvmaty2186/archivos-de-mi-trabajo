package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.newleaf.app.android.victor.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ssb extends wsb {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final gk3 f = new gk3(0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator();

    public static void e(View view, xsb xsbVar) {
        z41 z41VarI = i(view);
        if (z41VarI != null) {
            z41VarI.a(xsbVar);
            if (z41VarI.a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), xsbVar);
            }
        }
    }

    public static void f(View view, xsb xsbVar, WindowInsets windowInsets, boolean z) {
        z41 z41VarI = i(view);
        if (z41VarI != null) {
            z41VarI.b = windowInsets;
            if (!z) {
                z41VarI.c(xsbVar);
                z = z41VarI.a == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), xsbVar, windowInsets, z);
            }
        }
    }

    public static void g(View view, ktb ktbVar, List list) {
        z41 z41VarI = i(view);
        if (z41VarI != null) {
            ktbVar = z41VarI.d(ktbVar, list);
            if (z41VarI.a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), ktbVar, list);
            }
        }
    }

    public static void h(View view, xsb xsbVar, ee6 ee6Var) {
        z41 z41VarI = i(view);
        if (z41VarI != null) {
            z41VarI.e(xsbVar, ee6Var);
            if (z41VarI.a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), xsbVar, ee6Var);
            }
        }
    }

    public static z41 i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof rsb) {
            return ((rsb) tag).a;
        }
        return null;
    }
}

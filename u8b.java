package defpackage;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.newleaf.app.android.victor.R;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u8b {
    public static final Lazy a = a.b(new tka(24));

    public static final void a(View view, Integer num, Integer num2) {
        view.getClass();
        if (num.intValue() == 0 || num2.intValue() == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(num.intValue(), num2.intValue());
        } else {
            layoutParams.width = num.intValue();
            layoutParams.height = num2.intValue();
        }
        view.setLayoutParams(layoutParams);
    }

    public static final void b(rl9 rl9Var) {
        rl9Var.getClass();
        if (ji1.x()) {
            int i2 = rl9Var.a;
            rl9Var.a = rl9Var.c;
            rl9Var.c = i2;
        }
    }

    public static final void c(Rect rect) {
        rect.getClass();
        if (ji1.x()) {
            int i2 = rect.left;
            rect.left = rect.right;
            rect.right = i2;
        }
    }

    public static final Activity d(Context context) {
        context.getClass();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return d(baseContext);
    }

    public static final int e(Activity activity) {
        activity.getClass();
        int iF = f(activity);
        if (iF != 0) {
            if (iF != 1) {
                if (iF != 2) {
                    if (iF != 3) {
                        return 0;
                    }
                }
            }
            return 2;
        }
        return 1;
    }

    public static final int f(Activity activity) {
        activity.getClass();
        return activity.getWindowManager().getDefaultDisplay().getRotation();
    }

    public static final void g(View view) {
        view.getClass();
        view.setAlpha(1.0f);
        goa.s(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator((LinearInterpolator) a.getValue());
        objectAnimatorOfFloat.addListener(new j57(2, view));
        objectAnimatorOfFloat.setDuration(200L);
        gf8.e(objectAnimatorOfFloat, view, R.id.tag_view_common_animator);
    }

    public static final void h(ViewGroup viewGroup, Function0 function0) {
        viewGroup.getClass();
        r34.i(viewGroup, 300L, new float[]{0.0f, viewGroup.getHeight()}, new vr9(11, viewGroup, function0));
    }

    public static void i(View view, long j) {
        view.getClass();
        r34.i(view, j, new float[]{0.0f, -view.getHeight()}, new h25(2, view));
    }

    public static final void j(Window window, boolean z) {
        rv mtbVar;
        window.getClass();
        qp9 qp9Var = new qp9(window.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            mtbVar = new ntb(window, qp9Var);
        } else {
            mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
        }
        if (z) {
            mtbVar.m0();
        }
        mtbVar.R(7);
    }

    public static final void k(Window window, boolean z) {
        rv mtbVar;
        qp9 qp9Var = new qp9(window.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            mtbVar = new ntb(window, qp9Var);
        } else {
            mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
        }
        if (z) {
            mtbVar.m0();
        }
        mtbVar.R(2);
    }

    public static final void l(Window window) {
        rv mtbVar;
        qp9 qp9Var = new qp9(window.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            mtbVar = new ntb(window, qp9Var);
        } else {
            mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
        }
        mtbVar.R(1);
    }

    public static final boolean m(Activity activity) {
        activity.getClass();
        return e(activity) == 2;
    }

    public static final boolean n(Activity activity) {
        activity.getClass();
        Boolean bool = r32.m;
        return bool != null ? bool.booleanValue() : m(activity);
    }

    public static final boolean o(Context context) {
        context.getClass();
        Activity activityD = d(context);
        if (activityD != null) {
            return n(activityD);
        }
        Boolean bool = r32.m;
        if (bool != null) {
            return bool.booleanValue();
        }
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static final boolean p(Context context) {
        context.getClass();
        try {
            return context.getResources().getConfiguration().getLayoutDirection() == 1;
        } catch (Exception unused) {
            return ji1.x();
        }
    }

    public static final boolean q(FragmentActivity fragmentActivity) {
        return ((ji1.x() && f(fragmentActivity) == 1) || (!ji1.x() && f(fragmentActivity) == 3)) && z69.k(fragmentActivity);
    }

    public static final void r(int i2, View view) {
        view.getClass();
        if (i2 <= 0) {
            view.setClipToOutline(false);
        } else {
            view.setOutlineProvider(new s8b(i2, 0));
            view.setClipToOutline(true);
        }
    }

    public static final void s(int i2, View view) {
        view.getClass();
        if (i2 <= 0) {
            view.setClipToOutline(false);
        } else {
            view.setOutlineProvider(new s8b(i2, 1));
            view.setClipToOutline(true);
        }
    }

    public static final void t(View view) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).c();
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void u(View view) {
        view.getClass();
        view.setAlpha(0.0f);
        goa.s(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator((LinearInterpolator) a.getValue());
        objectAnimatorOfFloat.setDuration(100L);
        gf8.e(objectAnimatorOfFloat, view, R.id.tag_view_common_animator);
    }

    public static void v(View view, long j) {
        view.getClass();
        goa.s(view);
        r34.i(view, j, new float[]{-view.getHeight(), 0.0f}, new tka(25));
    }

    public static void w(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        goa.s(constraintLayout);
        r34.i(constraintLayout, 300L, new float[]{constraintLayout.getHeight(), 0.0f}, new tka(26));
    }

    public static final void x(Window window) {
        rv mtbVar;
        qp9 qp9Var = new qp9(window.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            mtbVar = new ntb(window, qp9Var);
        } else {
            mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
        }
        mtbVar.n0(7);
    }
}

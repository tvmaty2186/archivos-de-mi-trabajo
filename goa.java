package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.crazymaple.common.base.AppConfig;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class goa {
    public static final void a(EditText editText, Function1 function1) {
        editText.getClass();
        editText.addTextChangedListener(new ct8(function1, 5));
    }

    public static final void b(int i2, View view) {
        view.getClass();
        if (view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i2;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static final FragmentActivity c(Context context) {
        context.getClass();
        while (context instanceof ContextWrapper) {
            if (context instanceof FragmentActivity) {
                return (FragmentActivity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            context.getClass();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Activity d(ds5 ds5Var) {
        if (ds5Var instanceof FragmentActivity) {
            return (Activity) ds5Var;
        }
        if (ds5Var instanceof Fragment) {
            return ((Fragment) ds5Var).getActivity();
        }
        if (ds5Var instanceof ComponentActivity) {
            return (Activity) ds5Var;
        }
        return null;
    }

    public static final int e(float f) {
        if (f == 0.0f) {
            return 0;
        }
        AppConfig appConfig = AppConfig.INSTANCE;
        return (int) (((appConfig.getDensity() == 0.0f ? appConfig.getApplication().getResources().getDisplayMetrics().density : appConfig.getDensity()) * f) + 0.5f);
    }

    public static final int f(int i2) {
        return e(i2);
    }

    public static final float g(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        AppConfig appConfig = AppConfig.INSTANCE;
        return ((appConfig.getDensity() == 0.0f ? appConfig.getApplication().getResources().getDisplayMetrics().density : appConfig.getDensity()) * f) + 0.5f;
    }

    public static final w h(ds5 ds5Var) {
        if (ds5Var instanceof FragmentActivity) {
            return ((FragmentActivity) ds5Var).getSupportFragmentManager();
        }
        if (ds5Var instanceof Fragment) {
            return ((Fragment) ds5Var).getChildFragmentManager();
        }
        return null;
    }

    public static final void i(View view) {
        view.getClass();
        view.setVisibility(8);
    }

    public static final void j(View view) {
        view.getClass();
        view.setVisibility(4);
    }

    public static final boolean k(View view) {
        view.getClass();
        return view.getVisibility() == 0;
    }

    public static final void l(int i2, View view) {
        view.getClass();
        if (view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = i2;
                marginLayoutParams.rightMargin = i2;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static final void m(int i2, View view) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart(i2);
                view.setLayoutParams(layoutParams);
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                if (ji1.x()) {
                    marginLayoutParams.rightMargin = i2;
                } else {
                    marginLayoutParams.leftMargin = i2;
                }
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static final void n(Function0 function0, View view) {
        function0.getClass();
        if (view == null) {
            rv.B("onClick, but view is null");
        } else {
            jr0.L(new nr(9, function0), view);
        }
    }

    public static final void o(View view, Function0 function0, Function0 function1) {
        oc ocVar = new oc(27, function0);
        oc ocVar2 = new oc(28, function1);
        if (view == null) {
            return;
        }
        be beVar = new be(view, 14, ocVar2, ocVar);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            beVar.run();
        } else {
            view.post(beVar);
        }
    }

    public static final void p(int i2, View view) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd(i2);
                view.setLayoutParams(layoutParams);
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                if (ji1.x()) {
                    marginLayoutParams.leftMargin = i2;
                } else {
                    marginLayoutParams.rightMargin = i2;
                }
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static final void q(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        view.getClass();
        if (view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = num != null ? num.intValue() : 0;
                marginLayoutParams.topMargin = num2 != null ? num2.intValue() : 0;
                marginLayoutParams.rightMargin = num3 != null ? num3.intValue() : 0;
                marginLayoutParams.bottomMargin = num4 != null ? num4.intValue() : 0;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static /* synthetic */ void r(View view, Integer num, Integer num2, Integer num3, Integer num4, int i2) {
        if ((i2 & 1) != 0) {
            num = 0;
        }
        if ((i2 & 2) != 0) {
            num2 = 0;
        }
        if ((i2 & 4) != 0) {
            num3 = 0;
        }
        if ((i2 & 8) != 0) {
            num4 = 0;
        }
        q(view, num, num2, num3, num4);
    }

    public static final void s(View view) {
        view.getClass();
        view.setVisibility(0);
    }

    public static final String t(Integer num) {
        num.getClass();
        String str = new DecimalFormat("#,###", new DecimalFormatSymbols(Locale.US)).format(num);
        str.getClass();
        return str;
    }

    public static final void u(int i2, View view) {
        view.getClass();
        if (view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = i2;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }
}

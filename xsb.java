package defpackage;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xsb {
    public wsb a;

    public xsb(int i2, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new vsb(tsb.b(i2, interpolator, j));
        } else {
            this.a = new ssb(i2, interpolator, j);
        }
    }

    public static void a(View view, z41 z41Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            vsb.g(view, z41Var);
            return;
        }
        PathInterpolator pathInterpolator = ssb.e;
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (z41Var == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            return;
        }
        View.OnApplyWindowInsetsListener rsbVar = new rsb(view, z41Var);
        view.setTag(R.id.tag_window_insets_animation_callback, rsbVar);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(rsbVar);
        }
    }
}

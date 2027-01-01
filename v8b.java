package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.view.BezierOvalView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class v8b extends w7b {
    public final BezierOvalView q;
    public final Group r;
    public final Group s;
    public final LottieAnimationView t;
    public final LottieAnimationView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;

    public v8b(x02 x02Var, View view, BezierOvalView bezierOvalView, Group group, Group group2, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, TextView textView, TextView textView2, TextView textView3) {
        super(view, 0, x02Var);
        this.q = bezierOvalView;
        this.r = group;
        this.s = group2;
        this.t = lottieAnimationView;
        this.u = lottieAnimationView2;
        this.v = textView;
        this.w = textView2;
        this.x = textView3;
    }
}

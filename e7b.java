package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e7b extends w7b {
    public final ImageView q;
    public final LottieAnimationView r;
    public final ConstraintLayout s;
    public final TextView t;
    public final TextView u;
    public final View v;

    public e7b(x02 x02Var, View view, ImageView imageView, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, View view2) {
        super(view, 0, x02Var);
        this.q = imageView;
        this.r = lottieAnimationView;
        this.s = constraintLayout;
        this.t = textView;
        this.u = textView2;
        this.v = view2;
    }
}

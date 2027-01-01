package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.view.AnimatablePillProgressView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class wcb extends w7b {
    public final TextView q;
    public final TextView r;
    public final ConstraintLayout s;
    public final ImageView t;
    public final AnimatablePillProgressView u;
    public final LottieAnimationView v;
    public final ConstraintLayout w;
    public final AppCompatTextView x;
    public final AppCompatTextView y;

    public wcb(x02 x02Var, View view, TextView textView, TextView textView2, ConstraintLayout constraintLayout, ImageView imageView, AnimatablePillProgressView animatablePillProgressView, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(view, 0, x02Var);
        this.q = textView;
        this.r = textView2;
        this.s = constraintLayout;
        this.t = imageView;
        this.u = animatablePillProgressView;
        this.v = lottieAnimationView;
        this.w = constraintLayout2;
        this.x = appCompatTextView;
        this.y = appCompatTextView2;
    }
}

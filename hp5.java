package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class hp5 extends w7b {
    public final Group q;
    public final AppCompatImageView r;
    public final AppCompatImageView s;
    public final LottieAnimationView t;
    public final ConstraintLayout u;
    public final RecyclerView v;
    public final AppCompatTextView w;

    public hp5(x02 x02Var, View view, Group group, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, RecyclerView recyclerView, AppCompatTextView appCompatTextView) {
        super(view, 0, x02Var);
        this.q = group;
        this.r = appCompatImageView;
        this.s = appCompatImageView2;
        this.t = lottieAnimationView;
        this.u = constraintLayout;
        this.v = recyclerView;
        this.w = appCompatTextView;
    }
}

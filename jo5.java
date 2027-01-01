package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class jo5 extends w7b {
    public final AppCompatTextView q;
    public final LinearLayout r;
    public final LottieAnimationView s;

    public jo5(x02 x02Var, View view, AppCompatTextView appCompatTextView, LinearLayout linearLayout, LottieAnimationView lottieAnimationView) {
        super(view, 0, x02Var);
        this.q = appCompatTextView;
        this.r = linearLayout;
        this.s = lottieAnimationView;
    }
}

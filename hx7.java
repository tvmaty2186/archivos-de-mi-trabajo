package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class hx7 extends w7b {
    public final FrameLayout q;
    public final RoundImageView r;
    public final RelativeLayout s;
    public final LinearLayout t;
    public final View u;
    public final TextView v;

    public hx7(x02 x02Var, View view, FrameLayout frameLayout, RoundImageView roundImageView, RelativeLayout relativeLayout, LinearLayout linearLayout, View view2, TextView textView) {
        super(view, 0, x02Var);
        this.q = frameLayout;
        this.r = roundImageView;
        this.s = relativeLayout;
        this.t = linearLayout;
        this.u = view2;
        this.v = textView;
    }
}

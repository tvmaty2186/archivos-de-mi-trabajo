package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class x7b extends w7b {
    public final TextView A;
    public final CheckBox q;
    public final FrameLayout r;
    public final ImageView s;
    public final LinearLayout t;
    public final ConstraintLayout u;
    public final ConstraintLayout v;
    public final View w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    public x7b(x02 x02Var, View view, CheckBox checkBox, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(view, 0, x02Var);
        this.q = checkBox;
        this.r = frameLayout;
        this.s = imageView;
        this.t = linearLayout;
        this.u = constraintLayout;
        this.v = constraintLayout2;
        this.w = view2;
        this.x = textView;
        this.y = textView2;
        this.z = textView3;
        this.A = textView4;
    }
}

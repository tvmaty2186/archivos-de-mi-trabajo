package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.view.NewEditBottomActionView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class nbb extends w7b {
    public final NewEditBottomActionView q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final View t;
    public final TextView u;
    public final TextView v;

    public nbb(x02 x02Var, View view, NewEditBottomActionView newEditBottomActionView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view2, TextView textView, TextView textView2) {
        super(view, 0, x02Var);
        this.q = newEditBottomActionView;
        this.r = constraintLayout;
        this.s = constraintLayout2;
        this.t = view2;
        this.u = textView;
        this.v = textView2;
    }
}

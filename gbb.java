package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class gbb extends w7b {
    public final ConstraintLayout q;
    public final RecyclerView r;
    public final TextView s;
    public final TextView t;

    public gbb(x02 x02Var, View view, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(view, 0, x02Var);
        this.q = constraintLayout;
        this.r = recyclerView;
        this.s = textView;
        this.t = textView2;
    }
}

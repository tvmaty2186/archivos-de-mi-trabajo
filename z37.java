package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class z37 extends w7b {
    public final ConstraintLayout q;
    public final ImageView r;
    public final ImageView s;
    public final MaxHeightRecyclerView t;
    public final FrameLayout u;
    public final TextView v;
    public final TextView w;

    public z37(x02 x02Var, View view, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, MaxHeightRecyclerView maxHeightRecyclerView, FrameLayout frameLayout, TextView textView, TextView textView2) {
        super(view, 0, x02Var);
        this.q = constraintLayout;
        this.r = imageView;
        this.s = imageView2;
        this.t = maxHeightRecyclerView;
        this.u = frameLayout;
        this.v = textView;
        this.w = textView2;
    }
}

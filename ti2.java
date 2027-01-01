package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ti2 extends w7b {
    public final ConstraintLayout q;
    public final ImageView r;
    public final MaxHeightRecyclerView s;
    public final FrameLayout t;
    public final TextView u;

    public ti2(x02 x02Var, View view, ConstraintLayout constraintLayout, ImageView imageView, MaxHeightRecyclerView maxHeightRecyclerView, FrameLayout frameLayout, TextView textView) {
        super(view, 0, x02Var);
        this.q = constraintLayout;
        this.r = imageView;
        this.s = maxHeightRecyclerView;
        this.t = frameLayout;
        this.u = textView;
    }
}

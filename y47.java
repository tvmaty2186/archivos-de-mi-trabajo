package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class y47 extends w7b {
    public final ConstraintLayout q;
    public final LoadFailView r;
    public final ImageView s;
    public final ImageView t;
    public final MaxHeightRecyclerView u;
    public final FrameLayout v;
    public final TextView w;
    public final AppCompatTextView x;
    public final TextView y;

    public y47(x02 x02Var, View view, ConstraintLayout constraintLayout, LoadFailView loadFailView, ImageView imageView, ImageView imageView2, MaxHeightRecyclerView maxHeightRecyclerView, FrameLayout frameLayout, TextView textView, AppCompatTextView appCompatTextView, TextView textView2) {
        super(view, 0, x02Var);
        this.q = constraintLayout;
        this.r = loadFailView;
        this.s = imageView;
        this.t = imageView2;
        this.u = maxHeightRecyclerView;
        this.v = frameLayout;
        this.w = textView;
        this.x = appCompatTextView;
        this.y = textView2;
    }
}

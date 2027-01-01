package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class yu7 extends w7b {
    public final jp5 q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final LinearLayout t;
    public final HorizontalScrollView u;
    public final FrameLayout v;
    public final XSlidingTabLayout2 w;
    public final View x;
    public final ViewPager2 y;

    public yu7(x02 x02Var, View view, jp5 jp5Var, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, HorizontalScrollView horizontalScrollView, FrameLayout frameLayout, XSlidingTabLayout2 xSlidingTabLayout2, View view2, ViewPager2 viewPager2) {
        super(view, 1, x02Var);
        this.q = jp5Var;
        this.r = constraintLayout;
        this.s = imageView;
        this.t = linearLayout;
        this.u = horizontalScrollView;
        this.v = frameLayout;
        this.w = xSlidingTabLayout2;
        this.x = view2;
        this.y = viewPager2;
    }
}

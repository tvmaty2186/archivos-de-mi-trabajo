package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.UserAvatarView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class uc5 extends w7b {
    public final AppCompatTextView q;
    public final View r;
    public final UserAvatarView s;
    public final RecyclerViewAtViewPager2 t;
    public final AppCompatTextView u;
    public final TextView v;

    public uc5(x02 x02Var, View view, AppCompatTextView appCompatTextView, View view2, UserAvatarView userAvatarView, RecyclerViewAtViewPager2 recyclerViewAtViewPager2, AppCompatTextView appCompatTextView2, TextView textView) {
        super(view, 0, x02Var);
        this.q = appCompatTextView;
        this.r = view2;
        this.s = userAvatarView;
        this.t = recyclerViewAtViewPager2;
        this.u = appCompatTextView2;
        this.v = textView;
    }
}

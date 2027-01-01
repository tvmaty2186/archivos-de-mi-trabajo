package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.common.vote.VoteCountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class rfb extends w7b {
    public final ImageView q;
    public final ImageView r;
    public final LinearLayout s;
    public final VoteCountDownText t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final View w;

    public rfb(x02 x02Var, View view, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, VoteCountDownText voteCountDownText, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, View view2) {
        super(view, 0, x02Var);
        this.q = imageView;
        this.r = imageView2;
        this.s = linearLayout;
        this.t = voteCountDownText;
        this.u = appCompatTextView;
        this.v = appCompatTextView2;
        this.w = view2;
    }
}

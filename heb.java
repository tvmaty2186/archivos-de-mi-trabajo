package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.opensource.svgaplayer.SVGAImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class heb extends w7b {
    public final ConstraintLayout q;
    public final SVGAImageView r;
    public final AppCompatTextView s;
    public final View t;

    public heb(x02 x02Var, View view, ConstraintLayout constraintLayout, SVGAImageView sVGAImageView, AppCompatTextView appCompatTextView, View view2) {
        super(view, 0, x02Var);
        this.q = constraintLayout;
        this.r = sVGAImageView;
        this.s = appCompatTextView;
        this.t = view2;
    }
}

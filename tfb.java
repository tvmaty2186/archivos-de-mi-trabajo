package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class tfb extends w7b {
    public final ConstraintLayout q;
    public final AppCompatImageView r;
    public final AppCompatTextView s;

    public tfb(x02 x02Var, View view, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView) {
        super(view, 0, x02Var);
        this.q = constraintLayout;
        this.r = appCompatImageView;
        this.s = appCompatTextView;
    }
}

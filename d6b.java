package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class d6b extends w7b {
    public final TextView A;
    public final View B;
    public final ConstraintLayout q;
    public final geb r;
    public final geb s;
    public final BookMarkView t;
    public final RoundConstraintLayout u;
    public final AppCompatImageView v;
    public final HallWatchHistoryProgress w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    public d6b(x02 x02Var, View view, ConstraintLayout constraintLayout, geb gebVar, geb gebVar2, BookMarkView bookMarkView, RoundConstraintLayout roundConstraintLayout, AppCompatImageView appCompatImageView, HallWatchHistoryProgress hallWatchHistoryProgress, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view2) {
        super(view, 0, x02Var);
        this.q = constraintLayout;
        this.r = gebVar;
        this.s = gebVar2;
        this.t = bookMarkView;
        this.u = roundConstraintLayout;
        this.v = appCompatImageView;
        this.w = hallWatchHistoryProgress;
        this.x = textView;
        this.y = textView2;
        this.z = textView3;
        this.A = textView4;
        this.B = view2;
    }
}

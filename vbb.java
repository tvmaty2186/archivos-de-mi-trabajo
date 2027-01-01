package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class vbb extends w7b {
    public final RecyclerView q;
    public final TextView r;

    public vbb(x02 x02Var, View view, RecyclerView recyclerView, TextView textView) {
        super(view, 0, x02Var);
        this.q = recyclerView;
        this.r = textView;
    }
}

package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class leb extends w7b {
    public final ImageView q;
    public final RecyclerView r;
    public final TextView s;

    public leb(x02 x02Var, View view, ImageView imageView, RecyclerView recyclerView, TextView textView) {
        super(view, 0, x02Var);
        this.q = imageView;
        this.r = recyclerView;
        this.s = textView;
    }
}

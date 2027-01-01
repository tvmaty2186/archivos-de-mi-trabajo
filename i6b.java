package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.view.RecyclerViewAtBottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class i6b extends w7b {
    public final RecyclerViewAtBottomSheetBehavior q;
    public final RecyclerView r;

    public i6b(x02 x02Var, View view, RecyclerViewAtBottomSheetBehavior recyclerViewAtBottomSheetBehavior, RecyclerView recyclerView) {
        super(view, 0, x02Var);
        this.q = recyclerViewAtBottomSheetBehavior;
        this.r = recyclerView;
    }
}

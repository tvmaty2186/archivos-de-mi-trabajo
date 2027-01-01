package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pu2 extends BaseRecyclerViewRootViewHolder {
    public final View c;
    public final TextView d;
    public final TextView e;
    public final FrameLayout f;
    public final RecyclerView g;

    public pu2(View view) {
        super(view);
        this.c = view;
        this.d = (TextView) view(R.id.tv_shelf_name);
        this.e = (TextView) view(R.id.tv_shelf_desc);
        this.f = (FrameLayout) view(R.id.fl_see_all);
        this.g = (RecyclerView) view(R.id.rlv_list);
    }
}

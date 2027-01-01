package defpackage;

import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.h;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ht2 extends QuickMultiTypeViewHolder2 {
    public h a;
    public final /* synthetic */ it2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht2(it2 it2Var, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_series_book_child_layout);
        this.b = it2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        i85 i85Var = (i85) holder.getDataBinding();
        TextView textView = i85Var.r;
        String book_title = hallBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        i85Var.s.setText(mq5.R(hallBookBean.getScore()));
        f6c.A(i85Var.q, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(45.0f)), Integer.valueOf(z69.a(60.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(z69.a(45.0f)), 5304);
        goa.n(new we(this, 18, holder, hallBookBean), i85Var.d);
    }
}

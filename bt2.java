package defpackage;

import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.f;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bt2 extends QuickMultiTypeViewHolder2 {
    public f a;
    public String b;
    public final /* synthetic */ ct2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt2(ct2 ct2Var, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_series_book_child_layout);
        this.c = ct2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookDetailSeriesItem bookDetailSeriesItem) {
        holder.getClass();
        bookDetailSeriesItem.getClass();
        super.onBindViewHolder(holder, bookDetailSeriesItem);
        i85 i85Var = (i85) holder.getDataBinding();
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        TextView textView = i85Var.r;
        String name = bookDetailSeriesItem.getName();
        if (name == null) {
            name = "";
        }
        textView.setText(name);
        i85Var.s.setText(mq5.R(book_info != null ? book_info.getScore() : 0L));
        f6c.A(i85Var.q, book_info != null ? book_info.getBook_pic() : null, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(45.0f)), Integer.valueOf(z69.a(60.0f))), te6.F0(bookDetailSeriesItem) == 3, null, 7352);
        goa.n(new we(this, 16, holder, bookDetailSeriesItem), i85Var.d);
    }
}

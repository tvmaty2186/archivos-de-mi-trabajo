package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.f;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ys2 extends QuickMultiTypeViewHolder2 {
    public f a;
    public String b;
    public final /* synthetic */ zs2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys2(zs2 zs2Var, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_series_child_v2_layout);
        this.c = zs2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookDetailSeriesItem bookDetailSeriesItem) {
        holder.getClass();
        bookDetailSeriesItem.getClass();
        super.onBindViewHolder(holder, bookDetailSeriesItem);
        k85 k85Var = (k85) holder.getDataBinding();
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        AppCompatTextView appCompatTextView = k85Var.r;
        String name = bookDetailSeriesItem.getName();
        if (name == null) {
            name = "";
        }
        appCompatTextView.setText(name);
        k85Var.s.setText(mq5.R(book_info != null ? book_info.getScore() : 0L));
        f6c.A(k85Var.q, book_info != null ? book_info.getBook_pic() : null, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(48.0f)), Integer.valueOf(z69.a(64.0f))), te6.F0(bookDetailSeriesItem) == 3, null, 7352);
        goa.n(new we(this, 15, holder, bookDetailSeriesItem), k85Var.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((k85) holderOnCreateViewHolder.getDataBinding()).d;
        view.getClass();
        u8b.r(goa.e(8.0f), view);
        return holderOnCreateViewHolder;
    }
}

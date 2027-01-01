package defpackage;

import androidx.recyclerview.widget.c0;
import com.crazymaple.reelshort.common.bean.BookDetailCommonTitleModel;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dp0 extends QuickMultiTypeViewHolder2 {
    public dp0() {
        super(null, 4, R.layout.item_book_detail_common_title_layout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        BookDetailCommonTitleModel bookDetailCommonTitleModel = (BookDetailCommonTitleModel) obj;
        holder.getClass();
        bookDetailCommonTitleModel.getClass();
        ((t65) holder.getDataBinding()).q.setText(bookDetailCommonTitleModel.getTitle());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        BookDetailCommonTitleModel bookDetailCommonTitleModel = (BookDetailCommonTitleModel) obj;
        holder.getClass();
        bookDetailCommonTitleModel.getClass();
        ((t65) holder.getDataBinding()).q.setText(bookDetailCommonTitleModel.getTitle());
    }
}

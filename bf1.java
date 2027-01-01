package defpackage;

import android.widget.ImageView;
import com.crazymaple.reelshort.common.bean.BookDetailTotalChapterModel;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class bf1 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ cf1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf1(cf1 cf1Var) {
        super(null, 4, R.layout.item_comic_book_detail_catalog_entry_layout);
        this.a = cf1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookDetailTotalChapterModel bookDetailTotalChapterModel) {
        holder.getClass();
        bookDetailTotalChapterModel.getClass();
        h75 h75Var = (h75) holder.getDataBinding();
        h75Var.r.setText(ji1.p(R.string.view_all_d_episodes, Integer.valueOf(bookDetailTotalChapterModel.getChapterCount())));
        boolean zX = ji1.x();
        ImageView imageView = h75Var.q;
        if (zX) {
            imageView.setScaleX(-1.0f);
        } else {
            imageView.setScaleX(1.0f);
        }
        goa.n(new qd0(this.a, 17), h75Var.d);
    }
}

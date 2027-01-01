package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.b;
import com.newleaf.app.android.victor.view.BookCoverView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class do2 extends b {
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: b */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        MultiTypeAdapter adapter = getAdapter();
        co2 co2Var = adapter instanceof co2 ? (co2) adapter : null;
        boolean z = co2Var != null && co2Var.m;
        View view = holder.itemView;
        BookCoverView bookCoverView = view instanceof BookCoverView ? (BookCoverView) view : null;
        if (bookCoverView != null) {
            BookCoverView.u(bookCoverView, hallBookBean, z, false, 0, 12);
            if (z) {
                bookCoverView.w(hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
            }
        }
    }
}

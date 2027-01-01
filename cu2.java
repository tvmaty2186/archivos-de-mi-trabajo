package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.b;
import com.newleaf.app.android.victor.view.BookCoverView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cu2 extends b {
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: b */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        MultiTypeAdapter adapter = getAdapter();
        bu2 bu2Var = adapter instanceof bu2 ? (bu2) adapter : null;
        boolean zB = bu2Var != null ? Intrinsics.b(bu2Var.m, Boolean.TRUE) : false;
        View view = holder.itemView;
        BookCoverView bookCoverView = view instanceof BookCoverView ? (BookCoverView) view : null;
        if (bookCoverView != null) {
            bookCoverView.z();
            bookCoverView.t(hallBookBean, false, zB, R.drawable.bg_rs_fills_backgrounds_bg_2_r12);
        }
    }
}

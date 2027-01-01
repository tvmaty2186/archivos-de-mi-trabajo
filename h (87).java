package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.cg4;
import defpackage.ds5;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends cg4 {
    public final void a(int i2, String str, ds5 ds5Var) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new HallStaggeredGridSeriesListItemViewModel$postPv$1(this, i2, str, ds5Var, null));
    }

    public final String b() {
        String book_pic;
        HallBookBean hallBookBean = this.b;
        List<HallBookBean> rank_list = hallBookBean.getRank_list();
        if (rank_list == null) {
            rank_list = EmptyList.INSTANCE;
        }
        HallBookBean hallBookBean2 = (HallBookBean) CollectionsKt.firstOrNull(rank_list);
        if (hallBookBean2 != null && (book_pic = hallBookBean2.getBook_pic()) != null) {
            if (book_pic.length() <= 0) {
                book_pic = null;
            }
            if (book_pic != null) {
                return book_pic;
            }
        }
        String book_pic2 = hallBookBean.getBook_pic();
        if (book_pic2 == null || book_pic2.length() <= 0) {
            return null;
        }
        return book_pic2;
    }

    public final String c() {
        String title = this.b.getTitle();
        return title == null ? "" : title;
    }
}

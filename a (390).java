package com.newleaf.app.android.victor.hall.discover.rank;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallRankDetail;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.SimpleStrokeTextView;
import defpackage.f6c;
import defpackage.goa;
import defpackage.ho2;
import defpackage.hu2;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.lu2;
import defpackage.qb;
import defpackage.w34;
import defpackage.z69;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends QuickMultiTypeViewHolderNoBinding {
    public c a;
    public hu2 b;

    public final void a(Context context, int i2, HallBookBean hallBookBean) {
        String title;
        hu2 hu2Var = this.b;
        HallRankDetail hallRankDetailB = hu2Var != null ? lu2.b(hu2Var.b) : null;
        c cVar = this.a;
        int i3 = cVar.n;
        String strS = cVar.s();
        MultiTypeAdapter adapter = getAdapter();
        ho2 ho2Var = adapter instanceof ho2 ? (ho2) adapter : null;
        int i4 = ho2Var != null ? ho2Var.k : -1;
        MultiTypeAdapter adapter2 = getAdapter();
        ho2 ho2Var2 = adapter2 instanceof ho2 ? (ho2) adapter2 : null;
        int iA = ho2Var2 != null ? ho2Var2.a() : -1;
        MultiTypeAdapter adapter3 = getAdapter();
        ho2 ho2Var3 = adapter3 instanceof ho2 ? (ho2) adapter3 : null;
        int i5 = ho2Var3 != null ? ho2Var3.j + 1 : -1;
        int i6 = i2 + 1;
        String strValueOf = String.valueOf(i3);
        if (hallRankDetailB == null || (title = hallRankDetailB.getTitle()) == null) {
            title = "";
        }
        String strL = ji1.l(strValueOf, title, String.valueOf(hallRankDetailB != null ? hallRankDetailB.getTimeFilter() : 0), i5, "-1", false, iA, i6);
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        String book_id = hallBookBean.getBook_id();
        String t_book_id = hallBookBean.getT_book_id();
        boolean z = hallBookBean.getBook_type() == 2;
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        int i7 = i4;
        int i8 = iA;
        com.newleaf.app.android.victor.report.kissreport.c.j(cVar2, "discover", book_id, null, null, i8, 0, t_book_id, null, strL, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, i7, i3, strS, 12428);
        com.newleaf.app.android.victor.common.a.f(context, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "discover", false, i8, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, i7, i3, strS, null, null, null, null, false, true, 266582360);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, HallBookBean hallBookBean) {
        baseRecyclerViewRootViewHolder.getClass();
        hallBookBean.getClass();
        int position = getPosition(baseRecyclerViewRootViewHolder);
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, hallBookBean);
        f6c.A((ImageView) baseRecyclerViewRootViewHolder.view(R.id.img_poster), hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(56.0f)), Integer.valueOf(z69.a(74.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(56.0f)), 5560);
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_book_name);
        String book_title = hallBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_book_theme);
        List<String> theme = hallBookBean.getTheme();
        w34.M(textView2, theme != null ? (String) CollectionsKt.R(0, theme) : null);
        SimpleStrokeTextView simpleStrokeTextView = (SimpleStrokeTextView) baseRecyclerViewRootViewHolder.view(R.id.tv_ranking);
        int i2 = position + 1;
        simpleStrokeTextView.setText(String.valueOf(i2));
        if (i2 == 1) {
            simpleStrokeTextView.b(new String[]{"#FFEAC1", "#FFB629"});
        } else if (i2 == 2) {
            simpleStrokeTextView.b(new String[]{"#FFFFFF", "#99ADC4"});
        } else if (i2 != 3) {
            simpleStrokeTextView.b(new String[]{"#B3FFFFFF", "#B3FFFFFF"});
        } else {
            simpleStrokeTextView.b(new String[]{"#FFFFFF", "#BB8F67"});
        }
        goa.n(new qb(this, baseRecyclerViewRootViewHolder, position, hallBookBean, 6), baseRecyclerViewRootViewHolder.itemView);
        hu2 hu2Var = this.b;
        HallRankDetail hallRankDetailB = hu2Var != null ? lu2.b(hu2Var.b) : null;
        c cVar = this.a;
        int i3 = cVar.n;
        String strS = cVar.s();
        MultiTypeAdapter adapter = getAdapter();
        ho2 ho2Var = adapter instanceof ho2 ? (ho2) adapter : null;
        int i4 = ho2Var != null ? ho2Var.k : -1;
        MultiTypeAdapter adapter2 = getAdapter();
        ho2 ho2Var2 = adapter2 instanceof ho2 ? (ho2) adapter2 : null;
        int iA = ho2Var2 != null ? ho2Var2.a() : -1;
        MultiTypeAdapter adapter3 = getAdapter();
        ho2 ho2Var3 = adapter3 instanceof ho2 ? (ho2) adapter3 : null;
        int i5 = ho2Var3 != null ? ho2Var3.j + 1 : -1;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new HallRankViewHolder$collectPvData$1(i3, strS, this, position, hallBookBean, iA, i5, i4, hallRankDetailB, null));
    }
}

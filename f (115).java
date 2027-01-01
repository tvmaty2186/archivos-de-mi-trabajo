package com.newleaf.app.android.victor.search;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.f6c;
import defpackage.ft6;
import defpackage.goa;
import defpackage.lb0;
import defpackage.lh1;
import defpackage.od8;
import defpackage.z69;
import defpackage.zd5;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ SearchActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SearchActivity searchActivity) {
        super(searchActivity, 0, R.layout.item_search_series_book);
        this.a = searchActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookDetailSeriesItem bookDetailSeriesItem) {
        List<TagBean> tag_list;
        TagBean tagBean;
        holder.getClass();
        bookDetailSeriesItem.getClass();
        int position = getPosition(holder);
        int iA = z69.a(111.0f);
        int iA2 = z69.a(148.0f);
        zd5 zd5Var = (zd5) holder.getDataBinding();
        int i2 = SearchActivity.J;
        View view = zd5Var.d;
        view.getClass();
        SearchActivity.Q(view, iA, -2);
        ConstraintLayout constraintLayout = zd5Var.r;
        constraintLayout.getClass();
        SearchActivity.Q(constraintLayout, iA, iA2);
        RoundImageView roundImageView = zd5Var.s;
        roundImageView.getClass();
        SearchActivity.Q(roundImageView, iA, iA2);
        zd5 zd5Var2 = (zd5) holder.getDataBinding();
        zd5Var2.t.setTextSize(2, 14.0f);
        zd5Var2.v.setTextSize(2, 12.0f);
        zd5Var2.u.setTextSize(2, 10.0f);
        RoundImageView roundImageView2 = ((zd5) holder.getDataBinding()).s;
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        String tagName = null;
        f6c.A(roundImageView2, book_info != null ? book_info.getBook_pic() : null, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(iA), Integer.valueOf(iA2)), false, Integer.valueOf(iA), 6072);
        BookMarkView bookMarkView = ((zd5) holder.getDataBinding()).q;
        HallBookBean book_info2 = bookDetailSeriesItem.getBook_info();
        bookMarkView.h(book_info2 != null ? book_info2.getBook_mark() : null);
        TextView textView = ((zd5) holder.getDataBinding()).t;
        textView.getClass();
        HallBookBean book_info3 = bookDetailSeriesItem.getBook_info();
        String book_title = book_info3 != null ? book_info3.getBook_title() : null;
        if (book_title == null) {
            book_title = "";
        }
        SearchActivity searchActivity = this.a;
        searchActivity.P(textView, book_title);
        HallBookBean book_info4 = bookDetailSeriesItem.getBook_info();
        if (book_info4 != null && (tag_list = book_info4.getTag_list()) != null && (tagBean = (TagBean) CollectionsKt.firstOrNull(tag_list)) != null) {
            tagName = tagBean.getTagName();
        }
        String str = tagName != null ? tagName : "";
        TextView textView2 = ((zd5) holder.getDataBinding()).v;
        textView2.getClass();
        textView2.setVisibility(str.length() > 0 ? 0 : 8);
        TextView textView3 = ((zd5) holder.getDataBinding()).v;
        textView3.getClass();
        searchActivity.P(textView3, str);
        TextView textView4 = ((zd5) holder.getDataBinding()).u;
        textView4.getClass();
        HallBookBean book_info5 = bookDetailSeriesItem.getBook_info();
        int book_type = book_info5 != null ? book_info5.getBook_type() : 0;
        HallBookBean book_info6 = bookDetailSeriesItem.getBook_info();
        long read_count = book_info6 != null ? book_info6.getRead_count() : 0L;
        HallBookBean book_info7 = bookDetailSeriesItem.getBook_info();
        lb0.a0(textView4, book_type, read_count, book_info7 != null ? book_info7.getScore() : 0L);
        ExecutorService executorService = od8.a;
        od8.b(PvPage.Search, 0, null, getMLifecycleOwner(), new lh1(bookDetailSeriesItem, position, holder, 13), 22);
        goa.n(new ft6(searchActivity, 17, holder, bookDetailSeriesItem), holder.itemView);
    }
}

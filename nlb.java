package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CustomHorizontalProgress;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nlb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ os2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nlb(ds5 ds5Var, os2 os2Var) {
        super(ds5Var, 0, R.layout.item_plant_grass_series_combine_book_layout);
        this.a = os2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SeriesCombineBookInfo seriesCombineBookInfo) {
        holder.getClass();
        seriesCombineBookInfo.getClass();
        dc5 dc5Var = (dc5) holder.getDataBinding();
        HallBookBean bookInfo = seriesCombineBookInfo.getBookInfo();
        BookMarkView bookMarkView = dc5Var.q;
        CustomHorizontalProgress customHorizontalProgress = dc5Var.t;
        bookMarkView.h(bookInfo != null ? bookInfo.getBook_mark() : null);
        customHorizontalProgress.getClass();
        customHorizontalProgress.setVisibility(0);
        customHorizontalProgress.setProgress(jg8.d(bookInfo != null ? bookInfo.getRead_progress() : 0, 0, 100) / 100.0f);
        f6c.A(dc5Var.s, bookInfo != null ? bookInfo.getBook_pic() : null, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(goa.e(96.0f)), Integer.valueOf(goa.e(128.0f))), false, Integer.valueOf(goa.e(96.0f)), 5816);
        AppCompatTextView appCompatTextView = dc5Var.u;
        String bookTitle = seriesCombineBookInfo.getBookTitle();
        if (bookTitle == null) {
            bookTitle = "";
        }
        appCompatTextView.setText(bookTitle);
        dc5Var.d.setOnClickListener(new sz9(this.a, 11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        FrameLayout frameLayout = ((dc5) holderOnCreateViewHolder.getDataBinding()).r;
        frameLayout.getClass();
        u8b.r(goa.e(8.0f), frameLayout);
        return holderOnCreateViewHolder;
    }
}

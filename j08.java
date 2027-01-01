package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j08 extends QuickMultiTypeViewHolder2 {
    public final k a;
    public final ya b;

    public j08(PlayingDetailFragment playingDetailFragment, k kVar, ya yaVar) {
        super(playingDetailFragment, 0, R.layout.item_playing_detail_related_book);
        this.a = kVar;
        this.b = yaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, g08 g08Var) {
        int iA;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        g08Var.getClass();
        sc5 sc5Var = (sc5) holder.getDataBinding();
        BookDetailSeriesItem bookDetailSeriesItem = g08Var.m;
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        String book_title = book_info != null ? book_info.getBook_title() : null;
        String str = book_title == null ? "" : book_title;
        String special_desc = book_info != null ? book_info.getSpecial_desc() : null;
        String str2 = special_desc == null ? "" : special_desc;
        View view = sc5Var.d;
        TextView textView = sc5Var.s;
        TextView textView2 = sc5Var.r;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null && marginLayoutParams.topMargin != (iA = z69.a(g08Var.o))) {
            marginLayoutParams.topMargin = iA;
            view.setLayoutParams(marginLayoutParams);
        }
        f6c.A(sc5Var.q, book_info != null ? book_info.getBook_pic() : null, numValueOf, numValueOf, null, new Pair(Integer.valueOf(z69.a(72.0f)), Integer.valueOf(z69.a(96.0f))), te6.F0(bookDetailSeriesItem) == 3, Integer.valueOf(goa.e(72.0f)), 5552);
        textView.setText(str);
        if (str2.length() > 0) {
            textView2.setText(str2);
            textView2.setVisibility(0);
        } else {
            textView2.getClass();
            textView2.setVisibility(8);
        }
        goa.n(new qv7(8, this, g08Var), view);
        PvPage pvPage = PvPage.BookDetail;
        pvPage.setSceneName(this.a.l());
        ExecutorService executorService = od8.a;
        od8.b(pvPage, 0, null, getMLifecycleOwner(), new wd0(g08Var, 20, bookDetailSeriesItem, this), 22);
    }
}

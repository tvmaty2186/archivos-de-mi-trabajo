package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.dialog.CatalogRelatedBooksFragment;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h11 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ CatalogRelatedBooksFragment a;
    public final /* synthetic */ Pair b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h11(CatalogRelatedBooksFragment catalogRelatedBooksFragment, Pair pair, FragmentActivity fragmentActivity) {
        super(fragmentActivity, 0, R.layout.item_catalog_related_book);
        this.a = catalogRelatedBooksFragment;
        this.b = pair;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookDetailSeriesItem bookDetailSeriesItem) {
        boolean z;
        holder.getClass();
        bookDetailSeriesItem.getClass();
        int position = getPosition(holder);
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        String strB0 = te6.B0(bookDetailSeriesItem);
        int iF0 = te6.F0(bookDetailSeriesItem);
        String book_title = book_info != null ? book_info.getBook_title() : null;
        if (book_title == null) {
            book_title = "";
        }
        String special_desc = book_info != null ? book_info.getSpecial_desc() : null;
        String str = special_desc != null ? special_desc : "";
        String strC0 = te6.C0(bookDetailSeriesItem);
        String strL = ji1.l("-1", "-1", "-1", -1, "-1", true, 50015, position + 1);
        a75 a75Var = (a75) holder.getDataBinding();
        RoundImageView roundImageView = a75Var.r;
        ImageView imageView = a75Var.s;
        TextView textView = a75Var.v;
        TextView textView2 = a75Var.u;
        String book_pic = book_info != null ? book_info.getBook_pic() : null;
        boolean z2 = iF0 == 3;
        Pair pair = this.b;
        f6c.A(roundImageView, book_pic, numValueOf, numValueOf, null, pair, z2, (Integer) pair.getFirst(), 5552);
        textView.setText(book_title);
        if (str.length() > 0) {
            textView2.setText(str);
            z = false;
            textView2.setVisibility(0);
        } else {
            z = false;
            textView2.getClass();
            textView2.setVisibility(8);
        }
        imageView.getClass();
        lb0.X(imageView, bookDetailSeriesItem.is_collect() == 1 ? true : z);
        View view = a75Var.w;
        view.getClass();
        SLoadingIndicatorView2 sLoadingIndicatorView2 = a75Var.t;
        sLoadingIndicatorView2.getClass();
        CatalogRelatedBooksFragment catalogRelatedBooksFragment = this.a;
        te6.O(view, sLoadingIndicatorView2, catalogRelatedBooksFragment.f2177h, strB0);
        goa.n(new we(catalogRelatedBooksFragment, 10, bookDetailSeriesItem, strL), a75Var.d);
        goa.n(new f11(strB0, bookDetailSeriesItem, a75Var, catalogRelatedBooksFragment, book_info, strL, strC0), imageView);
        catalogRelatedBooksFragment.v("show", null);
        PvPage pvPage = PvPage.PlayerNextStory;
        pvPage.setSceneName("chap_play_scene");
        pvPage.setPageName("player");
        ExecutorService executorService = od8.a;
        od8.b(pvPage, 0, null, catalogRelatedBooksFragment.getViewLifecycleOwner(), new em0(position, bookDetailSeriesItem, 1), 22);
    }
}

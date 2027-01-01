package defpackage;

import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.b;
import com.newleaf.app.android.victor.view.BookCoverView;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class tqa extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ UgcSelectSeriesBookFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqa(UgcSelectSeriesBookFragment ugcSelectSeriesBookFragment, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_ugc_select_book);
        this.a = ugcSelectSeriesBookFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, LibraryBookBean libraryBookBean) {
        LibraryBookBean libraryBookBean2;
        String string;
        holder.getClass();
        libraryBookBean.getClass();
        df5 df5Var = (df5) holder.getDataBinding();
        df5Var.q.z();
        UgcSelectSeriesBookFragment ugcSelectSeriesBookFragment = this.a;
        int i2 = ((b) ugcSelectSeriesBookFragment.l()).g;
        BookCoverView bookCoverView = df5Var.q;
        if (i2 == 1) {
            bookCoverView.getClass();
            if (libraryBookBean.is_preview() == 1) {
                libraryBookBean2 = libraryBookBean;
                BookCoverView.u(bookCoverView, libraryBookBean2, false, false, 0, 8);
                String string2 = bookCoverView.getContext().getString(R.string.ep_d, 0);
                string2.getClass();
                bookCoverView.setStatusText(string2);
            } else {
                libraryBookBean2 = libraryBookBean;
                BookCoverView.u(bookCoverView, libraryBookBean2, false, true, 0, 8);
                n39.G(bookCoverView, libraryBookBean2, true);
            }
        } else {
            libraryBookBean2 = libraryBookBean;
            bookCoverView.getClass();
            if (libraryBookBean2.is_preview() == 1) {
                BookCoverView.u(bookCoverView, libraryBookBean2, false, false, 0, 8);
                if (libraryBookBean2.getOnline_count_down() > 0) {
                    Locale locale = Locale.ENGLISH;
                    String string3 = bookCoverView.getContext().getString(R.string.coming_in_time);
                    string3.getClass();
                    string = String.format(locale, string3, Arrays.copyOf(new Object[]{mq5.c0(libraryBookBean2.getOnline_count_down())}, 1));
                } else {
                    string = bookCoverView.getContext().getString(R.string.coming_soon);
                    string.getClass();
                }
                bookCoverView.setStatusText(string);
            } else {
                boolean z = libraryBookBean2.getLast_view() > 0;
                BookCoverView.u(bookCoverView, libraryBookBean2, false, z, 0, 8);
                if (z) {
                    n39.G(bookCoverView, libraryBookBean2, true);
                }
            }
        }
        UgcSelectSeriesBookFragment.v(ugcSelectSeriesBookFragment, df5Var, libraryBookBean2.getBook_id(), ugcSelectSeriesBookFragment.w().o(libraryBookBean2.getBook_id()), false);
        df5Var.d.setOnClickListener(new zo0(12, ugcSelectSeriesBookFragment, libraryBookBean2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        Object objPrevious;
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        LibraryBookBean libraryBookBean = (LibraryBookBean) obj;
        holder.getClass();
        libraryBookBean.getClass();
        list.getClass();
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!(objPrevious instanceof rqa));
        rqa rqaVar = objPrevious instanceof rqa ? (rqa) objPrevious : null;
        if (rqaVar == null) {
            super.onBindViewHolder(holder, libraryBookBean, list);
        } else {
            UgcSelectSeriesBookFragment ugcSelectSeriesBookFragment = this.a;
            UgcSelectSeriesBookFragment.v(ugcSelectSeriesBookFragment, (df5) holder.getDataBinding(), libraryBookBean.getBook_id(), ugcSelectSeriesBookFragment.w().o(libraryBookBean.getBook_id()), rqaVar.a);
        }
    }
}

package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y27 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ NewMyListEditView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y27(NewMyListEditView newMyListEditView, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_new_my_list_library_book_layout);
        this.a = newMyListEditView;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, LibraryBookBean libraryBookBean) {
        LibraryBookBean libraryBookBean2;
        String text;
        String string;
        holder.getClass();
        libraryBookBean.getClass();
        super.onBindViewHolder(holder, libraryBookBean);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        nb5 nb5Var = (nb5) dataBinding;
        CountDownTextView countDownTextView = nb5Var.r;
        BookCoverView bookCoverView = nb5Var.q;
        bookCoverView.getClass();
        bookCoverView.v(false, false, null);
        bookCoverView.z();
        if (libraryBookBean.is_preview() == 1) {
            bookCoverView.getClass();
            libraryBookBean2 = libraryBookBean;
            BookCoverView.u(bookCoverView, libraryBookBean2, false, false, 0, 8);
            if (libraryBookBean2.getOnline_count_down() > 0) {
                Locale locale = Locale.ENGLISH;
                String string2 = bookCoverView.getContext().getString(R.string.coming_in_time);
                string2.getClass();
                string = String.format(locale, string2, Arrays.copyOf(new Object[]{mq5.c0(libraryBookBean2.getOnline_count_down())}, 1));
            } else {
                string = bookCoverView.getContext().getString(R.string.coming_soon);
                string.getClass();
            }
            bookCoverView.setStatusText(string);
        } else {
            libraryBookBean2 = libraryBookBean;
            bookCoverView.getClass();
            BookCoverView.u(bookCoverView, libraryBookBean2, false, true, 0, 8);
            n39.G(bookCoverView, libraryBookBean2, libraryBookBean2.getLast_view() > 0);
        }
        BookMarkInfo book_mark = libraryBookBean2.getBook_mark();
        if (book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) {
            ds5 ds5Var = nb5Var.j;
            if (libraryBookBean2.getRent_count_down() <= 0 || ds5Var == null) {
                countDownTextView.setVisibility(8);
            } else {
                countDownTextView.setVisibility(0);
                countDownTextView.h(ds5Var, libraryBookBean2);
            }
        } else {
            countDownTextView.setVisibility(8);
        }
        bookCoverView.x(true, libraryBookBean2.isCheck());
        goa.n(new ft6(this.a, 2, libraryBookBean2, nb5Var), nb5Var.d);
    }
}

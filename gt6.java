package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gt6 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ MyListEditView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt6(int i2, int i3, MyListEditView myListEditView, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_new_library_book_layout);
        this.a = i2;
        this.b = i3;
        this.c = myListEditView;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, LibraryBookBean libraryBookBean) {
        String text;
        String string;
        holder.getClass();
        libraryBookBean.getClass();
        super.onBindViewHolder(holder, libraryBookBean);
        getPosition(holder);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        kb5 kb5Var = (kb5) dataBinding;
        BookMarkView bookMarkView = kb5Var.q;
        View view = kb5Var.t;
        ImageView imageView = kb5Var.s;
        HallWatchHistoryProgress hallWatchHistoryProgress = kb5Var.v;
        AppCompatTextView appCompatTextView = kb5Var.y;
        RoundImageView roundImageView = kb5Var.u;
        String book_pic = libraryBookBean.getBook_pic();
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        MyListEditView myListEditView = this.c;
        Pair pair = myListEditView.x;
        f6c.A(roundImageView, book_pic, numValueOf, numValueOf, null, pair, false, pair != null ? (Integer) pair.getFirst() : null, 6064);
        kb5Var.w.getClass();
        libraryBookBean.getBook_title();
        int i2 = 0;
        if (libraryBookBean.is_preview() == 1) {
            hallWatchHistoryProgress.getClass();
            hallWatchHistoryProgress.setVisibility(8);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            if (libraryBookBean.getOnline_count_down() > 0) {
                Locale locale = Locale.ENGLISH;
                String string2 = appCompatTextView.getContext().getString(R.string.coming_in_time);
                string2.getClass();
                string = String.format(locale, string2, Arrays.copyOf(new Object[]{mq5.c0(libraryBookBean.getOnline_count_down())}, 1));
            } else {
                string = appCompatTextView.getContext().getString(R.string.coming_soon);
            }
            appCompatTextView.setText(string);
        } else if (libraryBookBean.getLast_view() <= 0) {
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            hallWatchHistoryProgress.getClass();
            hallWatchHistoryProgress.setVisibility(8);
        } else {
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            hallWatchHistoryProgress.getClass();
            hallWatchHistoryProgress.setVisibility(0);
            ou2.f(hallWatchHistoryProgress, libraryBookBean.getRead_progress());
            ou2.d(appCompatTextView, libraryBookBean);
        }
        appCompatTextView.getClass();
        CharSequence text2 = appCompatTextView.getText();
        if (text2 != null) {
            text2.toString();
        }
        imageView.getClass();
        imageView.setVisibility(0);
        view.getClass();
        view.setVisibility(8);
        BookMarkInfo book_mark = libraryBookBean.getBook_mark();
        if (book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) {
            bookMarkView.getClass();
            bookMarkView.setVisibility(8);
            int rent_count_down = libraryBookBean.getRent_count_down();
            CountDownTextView countDownTextView = kb5Var.x;
            if (rent_count_down > 0) {
                countDownTextView.setVisibility(0);
                ds5 ds5Var = kb5Var.j;
                ds5Var.getClass();
                countDownTextView.h(ds5Var, libraryBookBean);
            } else {
                countDownTextView.setVisibility(8);
            }
        } else {
            ou2.b(bookMarkView, libraryBookBean.getBook_mark());
        }
        MyListEditView.u(libraryBookBean, imageView, view);
        goa.n(new ft6(myListEditView, i2, libraryBookBean, kb5Var), kb5Var.d);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        w7b dataBinding = holderOnCreateViewHolder.getDataBinding();
        kb5 kb5Var = dataBinding instanceof kb5 ? (kb5) dataBinding : null;
        if (kb5Var != null) {
            c6b.a(kb5Var.r, Integer.valueOf(this.a), Integer.valueOf(this.b));
        }
        return holderOnCreateViewHolder;
    }
}

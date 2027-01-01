package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k37 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ NewMyListFragment a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k37(NewMyListFragment newMyListFragment, Context context) {
        super(newMyListFragment, 4, R.layout.item_new_my_list_history_book_layout);
        this.a = newMyListFragment;
        this.b = context;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, LibraryBookBean libraryBookBean) {
        LibraryBookBean libraryBookBean2;
        String text;
        holder.getClass();
        libraryBookBean.getClass();
        super.onBindViewHolder(holder, libraryBookBean);
        int position = getPosition(holder);
        ExecutorService executorService = od8.a;
        PvPage pvPage = PvPage.Library;
        NewMyListFragment newMyListFragment = this.a;
        od8.b(pvPage, 0, null, null, new j37(position, libraryBookBean, newMyListFragment), 30);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        mb5 mb5Var = (mb5) dataBinding;
        CountDownTextView countDownTextView = mb5Var.r;
        BookCoverView bookCoverView = mb5Var.q;
        bookCoverView.z();
        bookCoverView.x(false, false);
        if (libraryBookBean.is_preview() == 1) {
            bookCoverView.getClass();
            BookCoverView.u(bookCoverView, libraryBookBean, false, false, 0, 8);
            String strP = ji1.p(R.string.ep_d, 0);
            strP.getClass();
            bookCoverView.setStatusText(strP);
            libraryBookBean2 = libraryBookBean;
        } else {
            bookCoverView.getClass();
            libraryBookBean2 = libraryBookBean;
            BookCoverView.u(bookCoverView, libraryBookBean2, false, true, 0, 8);
            n39.G(bookCoverView, libraryBookBean2, true);
        }
        BookMarkInfo book_mark = libraryBookBean2.getBook_mark();
        if ((book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) && libraryBookBean2.getRent_count_down() > 0) {
            countDownTextView.setVisibility(0);
            ds5 ds5Var = mb5Var.j;
            ds5Var.getClass();
            countDownTextView.h(ds5Var, libraryBookBean2);
        } else {
            countDownTextView.setVisibility(8);
        }
        bookCoverView.v(true, libraryBookBean2.is_collect() == 1, new j37(newMyListFragment, position, libraryBookBean2));
        goa.n(new hr5(libraryBookBean, (w7b) mb5Var, (BaseVMFragment) newMyListFragment, (QuickMultiTypeViewHolder) this, holder, this.b, 2), mb5Var.d);
        if (position < pq8.g) {
            e.m((e) newMyListFragment.l(), libraryBookBean);
        }
    }
}

package defpackage;

import android.content.Context;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class st6 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ MyListFragment a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st6(MyListFragment myListFragment, Context context) {
        super(myListFragment, 4, R.layout.item_new_history_book_layout);
        this.a = myListFragment;
        this.b = context;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, LibraryBookBean libraryBookBean) {
        String text;
        holder.getClass();
        libraryBookBean.getClass();
        super.onBindViewHolder(holder, libraryBookBean);
        int position = getPosition(holder);
        ExecutorService executorService = od8.a;
        PvPage pvPage = PvPage.Library;
        MyListFragment myListFragment = this.a;
        od8.b(pvPage, 0, null, null, new lh1(position, libraryBookBean, myListFragment, 3), 30);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        ib5 ib5Var = (ib5) dataBinding;
        BookMarkView bookMarkView = ib5Var.q;
        ImageView imageView = ib5Var.w;
        AppCompatTextView appCompatTextView = ib5Var.A;
        RoundImageView roundImageView = ib5Var.v;
        String book_pic = libraryBookBean.getBook_pic();
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        f6c.A(roundImageView, book_pic, numValueOf, numValueOf, null, new Pair(Integer.valueOf(z69.a(111.0f)), Integer.valueOf(z69.a(148.0f))), false, Integer.valueOf(z69.a(111.0f)), 6064);
        ImageView imageView2 = ib5Var.t;
        imageView2.getClass();
        imageView2.setVisibility(8);
        int iIs_preview = libraryBookBean.is_preview();
        HallWatchHistoryProgress hallWatchHistoryProgress = ib5Var.x;
        if (iIs_preview == 1) {
            hallWatchHistoryProgress.getClass();
            hallWatchHistoryProgress.setVisibility(8);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            v23 v23Var = new v23();
            String strP = ji1.p(R.string.ep_d, 0);
            strP.getClass();
            v23Var.a(strP, new c35(20));
            Unit unit = Unit.a;
            appCompatTextView.setText(v23Var.a);
        } else {
            hallWatchHistoryProgress.getClass();
            hallWatchHistoryProgress.setVisibility(0);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            ou2.f(hallWatchHistoryProgress, libraryBookBean.getRead_progress());
            ou2.d(appCompatTextView, libraryBookBean);
        }
        BookMarkInfo book_mark = libraryBookBean.getBook_mark();
        if (book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) {
            bookMarkView.getClass();
            bookMarkView.setVisibility(8);
            int rent_count_down = libraryBookBean.getRent_count_down();
            CountDownTextView countDownTextView = ib5Var.z;
            if (rent_count_down > 0) {
                countDownTextView.setVisibility(0);
                ds5 ds5Var = ib5Var.j;
                ds5Var.getClass();
                countDownTextView.h(ds5Var, libraryBookBean);
            } else {
                countDownTextView.setVisibility(8);
            }
        } else {
            ou2.b(bookMarkView, libraryBookBean.getBook_mark());
        }
        imageView.setContentDescription(libraryBookBean.is_collect() == 1 ? ji1.o(R.string.description_un_collect) : ji1.o(R.string.description_collect));
        imageView.setImageResource(libraryBookBean.is_collect() == 1 ? R.drawable.icon_item_video_collect : R.drawable.icon_item_video_collect_empty);
        goa.n(new qb(myListFragment, position, libraryBookBean, ib5Var, 7), imageView);
        goa.n(new hr5(libraryBookBean, (w7b) ib5Var, (BaseVMFragment) myListFragment, (QuickMultiTypeViewHolder) this, holder, this.b, 1), ib5Var.d);
        if (position < pq8.g) {
            d.m((d) myListFragment.l(), libraryBookBean);
        }
    }
}

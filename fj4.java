package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fj4 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ HistoryNewFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj4(HistoryNewFragment historyNewFragment) {
        super(historyNewFragment, 4, R.layout.item_new_history_book_layout);
        this.a = historyNewFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, LibraryBookBean libraryBookBean) {
        holder.getClass();
        libraryBookBean.getClass();
        super.onBindViewHolder(holder, libraryBookBean);
        ib5 ib5Var = (ib5) holder.getDataBinding();
        HistoryNewFragment historyNewFragment = this.a;
        HistoryNewFragment.v(historyNewFragment, ib5Var);
        RoundImageView roundImageView = ib5Var.v;
        String book_pic = libraryBookBean.getBook_pic();
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        f6c.A(roundImageView, book_pic, numValueOf, numValueOf, null, new Pair(Integer.valueOf(historyNewFragment.l), Integer.valueOf(historyNewFragment.m)), false, Integer.valueOf(historyNewFragment.l), 6064);
        int position = getPosition(holder);
        ExecutorService executorService = od8.a;
        od8.b(PvPage.History, 0, null, getMLifecycleOwner(), new lh1(position, libraryBookBean, historyNewFragment, 2), 22);
        ib5 ib5Var2 = (ib5) holder.getDataBinding();
        String strJ = ji1.j(1, ((a) historyNewFragment.l()).s, position + 1);
        if (libraryBookBean.is_preview() == 1) {
            HallWatchHistoryProgress hallWatchHistoryProgress = ib5Var2.x;
            AppCompatTextView appCompatTextView = ib5Var2.A;
            hallWatchHistoryProgress.getClass();
            hallWatchHistoryProgress.setVisibility(8);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            v23 v23Var = new v23();
            String strP = ji1.p(R.string.ep_d, 0);
            strP.getClass();
            v23Var.a(strP, new b73(21));
            Unit unit = Unit.a;
            appCompatTextView.setText(v23Var.a);
        } else {
            HallWatchHistoryProgress hallWatchHistoryProgress2 = ib5Var2.x;
            AppCompatTextView appCompatTextView2 = ib5Var2.A;
            hallWatchHistoryProgress2.getClass();
            hallWatchHistoryProgress2.setVisibility(0);
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(0);
            ou2.f(ib5Var2.x, libraryBookBean.getRead_progress());
            ou2.d(appCompatTextView2, libraryBookBean);
        }
        BookMarkView bookMarkView = ib5Var2.q;
        ImageView imageView = ib5Var2.t;
        ImageView imageView2 = ib5Var2.w;
        ou2.b(bookMarkView, libraryBookBean.getBook_mark());
        if (Intrinsics.b(((a) historyNewFragment.l()).f2116h.getValue(), Boolean.TRUE)) {
            imageView.getClass();
            imageView.setVisibility(0);
            imageView2.getClass();
            imageView2.setVisibility(8);
            HistoryNewFragment.y(libraryBookBean, imageView);
        } else {
            imageView.getClass();
            imageView.setVisibility(8);
            imageView2.getClass();
            imageView2.setVisibility(0);
            lb0.X(imageView2, libraryBookBean.isCollect());
            goa.n(new we(libraryBookBean, 27, ib5Var2, historyNewFragment), imageView2);
        }
        goa.n(new pe(historyNewFragment, libraryBookBean, ib5Var2, strJ, 7), ib5Var2.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        HistoryNewFragment.v(this.a, (ib5) holderOnCreateViewHolder.getDataBinding());
        return holderOnCreateViewHolder;
    }
}

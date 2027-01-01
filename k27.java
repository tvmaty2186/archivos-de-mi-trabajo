package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.view.BookCoverView;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k27 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ NewHistoryViewAllFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k27(NewHistoryViewAllFragment newHistoryViewAllFragment) {
        super(newHistoryViewAllFragment, 4, R.layout.item_new_history_view_all_book_layout);
        this.a = newHistoryViewAllFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, LibraryBookBean libraryBookBean) {
        LibraryBookBean libraryBookBean2;
        holder.getClass();
        libraryBookBean.getClass();
        super.onBindViewHolder(holder, libraryBookBean);
        jb5 jb5Var = (jb5) holder.getDataBinding();
        NewHistoryViewAllFragment newHistoryViewAllFragment = this.a;
        NewHistoryViewAllFragment.v(newHistoryViewAllFragment, jb5Var);
        int position = getPosition(holder);
        ExecutorService executorService = od8.a;
        od8.b(PvPage.History, 0, null, getMLifecycleOwner(), new lh1(position, libraryBookBean, newHistoryViewAllFragment, 6), 22);
        jb5 jb5Var2 = (jb5) holder.getDataBinding();
        String strJ = ji1.j(1, ((a) newHistoryViewAllFragment.l()).s, position + 1);
        BookCoverView bookCoverView = jb5Var2.q;
        bookCoverView.z();
        int iIs_preview = libraryBookBean.is_preview();
        BookCoverView bookCoverView2 = jb5Var2.q;
        if (iIs_preview == 1) {
            bookCoverView2.getClass();
            libraryBookBean2 = libraryBookBean;
            BookCoverView.u(bookCoverView2, libraryBookBean2, false, false, 0, 8);
            String strP = ji1.p(R.string.ep_d, 0);
            strP.getClass();
            bookCoverView.setStatusText(strP);
        } else {
            libraryBookBean2 = libraryBookBean;
            bookCoverView2.getClass();
            BookCoverView.u(bookCoverView2, libraryBookBean2, false, true, 0, 8);
            bookCoverView.getClass();
            n39.G(bookCoverView, libraryBookBean2, true);
        }
        boolean zB = Intrinsics.b(((a) newHistoryViewAllFragment.l()).f2116h.getValue(), Boolean.TRUE);
        bookCoverView.x(zB, libraryBookBean2.isCheck());
        bookCoverView.v(!zB, libraryBookBean2.is_collect() == 1, new wd0(libraryBookBean2, 18, newHistoryViewAllFragment, strJ));
        goa.n(new j27(zB, newHistoryViewAllFragment, libraryBookBean2, jb5Var2, strJ), jb5Var2.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        NewHistoryViewAllFragment.v(this.a, (jb5) holderOnCreateViewHolder.getDataBinding());
        return holderOnCreateViewHolder;
    }
}

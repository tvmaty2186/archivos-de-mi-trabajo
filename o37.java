package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.view.BookCoverView;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o37 extends QuickMultiTypeViewHolder2 {
    public final NewMyListSavedFragment a;
    public final e b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o37(NewMyListSavedFragment newMyListSavedFragment, e eVar) {
        super(newMyListSavedFragment, 4, R.layout.item_new_my_list_library_recommend_layout);
        eVar.getClass();
        this.a = newMyListSavedFragment;
        this.b = eVar;
        this.c = 20008;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ss6 ss6Var) {
        holder.getClass();
        ss6Var.getClass();
        int position = getPosition(holder);
        LibraryBookBean libraryBookBean = ss6Var.a;
        ExecutorService executorService = od8.a;
        od8.b(PvPage.Library, 0, null, getMLifecycleOwner(), new n37(position, libraryBookBean, this), 22);
        ob5 ob5Var = (ob5) holder.getDataBinding();
        BookCoverView bookCoverView = ob5Var.q;
        bookCoverView.getClass();
        BookCoverView.u(bookCoverView, libraryBookBean, true, false, 0, 8);
        ob5Var.q.w(libraryBookBean.getBook_type(), libraryBookBean.getRead_count(), libraryBookBean.getScore());
        BookCoverView bookCoverView2 = ob5Var.q;
        bookCoverView2.x(false, false);
        bookCoverView2.v(true, libraryBookBean.is_collect() == 1, new n37(this, position, libraryBookBean));
        goa.n(new qb(libraryBookBean, ob5Var, this, position, 8), ob5Var.d);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }
}

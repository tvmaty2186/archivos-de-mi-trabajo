package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import com.newleaf.app.android.victor.view.BookCoverView;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w08 extends QuickMultiTypeViewHolder2 {
    public final SameTagDialog a;
    public final h b;
    public final lp0 c;

    public w08(SameTagDialog sameTagDialog, h hVar, lp0 lp0Var) {
        super(sameTagDialog, 4, R.layout.item_playing_detail_book_v2);
        this.a = sameTagDialog;
        this.b = hVar;
        this.c = lp0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        BookCoverView bookCoverView = ((pc5) holder.getDataBinding()).q;
        ViewGroup.LayoutParams layoutParams = bookCoverView.getLayoutParams();
        layoutParams.width = ((Number) this.c.invoke()).intValue();
        layoutParams.height = -2;
        bookCoverView.setLayoutParams(layoutParams);
        int position = getPosition(holder);
        BookCoverView bookCoverView2 = ((pc5) holder.getDataBinding()).q;
        bookCoverView2.getClass();
        BookCoverView.u(bookCoverView2, hallBookBean, true, false, R.drawable.bg_rs_fills_backgrounds_bg_3_r12, 4);
        bookCoverView2.w(hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        jr0.L(new qb(this, holder, hallBookBean, position, 13), bookCoverView2);
        PvPage pvPage = PvPage.SameTag;
        h hVar = this.b;
        pvPage.setSceneName(hVar.p);
        String str = hVar.n;
        if (str == null) {
            str = "";
        }
        pvPage.setPageName(str);
        ExecutorService executorService = od8.a;
        od8.b(pvPage, 0, null, getMLifecycleOwner(), new lh1(position, hallBookBean, this, 10), 22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        BookCoverView bookCoverView = ((pc5) holderOnCreateViewHolder.getDataBinding()).q;
        ViewGroup.LayoutParams layoutParams = bookCoverView.getLayoutParams();
        layoutParams.width = ((Number) this.c.invoke()).intValue();
        layoutParams.height = -2;
        bookCoverView.setLayoutParams(layoutParams);
        return holderOnCreateViewHolder;
    }
}

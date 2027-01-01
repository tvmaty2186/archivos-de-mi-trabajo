package defpackage;

import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.view.BookCoverView;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n08 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ p08 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n08(p08 p08Var, SameCastDialog sameCastDialog) {
        super(sameCastDialog, 4, R.layout.item_playing_detail_book_v2);
        this.a = p08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        int position = getPosition(holder);
        BookCoverView bookCoverView = ((pc5) holder.getDataBinding()).q;
        bookCoverView.getClass();
        BookCoverView.u(bookCoverView, hallBookBean, true, false, R.drawable.bg_rs_fills_backgrounds_bg_3_r12, 4);
        bookCoverView.w(hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        p08 p08Var = this.a;
        jr0.L(new qb(holder, p08Var, hallBookBean, position, 11), bookCoverView);
        q bindingAdapter = holder.getBindingAdapter();
        l08 l08Var = bindingAdapter instanceof l08 ? (l08) bindingAdapter : null;
        Cast cast = l08Var != null ? l08Var.f3541i : null;
        PvPage pvPage = PvPage.SameActor;
        g gVar = p08Var.b;
        pvPage.setSceneName(gVar.n);
        String str = gVar.o;
        if (str == null) {
            str = "";
        }
        pvPage.setPageName(str);
        ExecutorService executorService = od8.a;
        od8.b(pvPage, 0, null, p08Var.getMLifecycleOwner(), new lr7(position, hallBookBean, p08Var, cast, 1), 22);
    }
}

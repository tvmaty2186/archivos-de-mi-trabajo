package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.d;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wt2 extends QuickMultiTypeViewHolder2 {
    public d a;
    public final /* synthetic */ com.newleaf.app.android.victor.hall.discover.d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt2(com.newleaf.app.android.victor.hall.discover.d dVar, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_ranking_child_v2_layout);
        this.b = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        e85 e85Var = (e85) holder.getDataBinding();
        e85Var.t.setText(this.b.b.format(hallBookBean.getScore() < -1 ? 9999999999L : hallBookBean.getScore()));
        AppCompatTextView appCompatTextView = e85Var.s;
        String book_title = hallBookBean.getBook_title();
        Lazy lazy = qy9.a;
        if (book_title == null) {
            book_title = "";
        }
        appCompatTextView.setText(book_title);
        f6c.A(e85Var.r, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(48.0f)), Integer.valueOf(z69.a(64.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(48.0f)), 5304);
        goa.n(new we(this, 20, holder, hallBookBean), e85Var.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ConstraintLayout constraintLayout = ((e85) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        u8b.r(goa.e(8.0f), constraintLayout);
        return holderOnCreateViewHolder;
    }
}

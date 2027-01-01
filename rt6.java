package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rt6 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ MyListFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt6(MyListFragment myListFragment) {
        super(myListFragment, 4, R.layout.item_my_list_view_all);
        this.a = myListFragment;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, w5b w5bVar) {
        holder.getClass();
        w5bVar.getClass();
        super.onBindViewHolder(holder, w5bVar);
        if (holder.getDataBinding() instanceof fb5) {
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            fb5 fb5Var = (fb5) dataBinding;
            fb5Var.r.setScaleX(ji1.x() ? -1.0f : 1.0f);
            goa.n(new it6(this.a, 8), fb5Var.q);
        }
    }
}

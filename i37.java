package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i37 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ NewMyListFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i37(NewMyListFragment newMyListFragment) {
        super(newMyListFragment, 4, R.layout.item_new_my_list_view_all);
        this.a = newMyListFragment;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, w5b w5bVar) {
        holder.getClass();
        w5bVar.getClass();
        super.onBindViewHolder(holder, w5bVar);
        if (holder.getDataBinding() instanceof qb5) {
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            goa.n(new e37(this.a, 7), ((qb5) dataBinding).q);
        }
    }
}

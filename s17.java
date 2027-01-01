package defpackage;

import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s17 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ t17 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s17(t17 t17Var, ForYouNewBookFragment forYouNewBookFragment) {
        super(forYouNewBookFragment, 4, R.layout.item_foryou_newbook_theme);
        this.a = t17Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, oba obaVar) {
        holder.getClass();
        obaVar.getClass();
        super.onBindViewHolder(holder, obaVar);
        if (holder.getDataBinding() instanceof y85) {
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            y85 y85Var = (y85) dataBinding;
            TextView textView = y85Var.q;
            textView.setText(obaVar.a);
            goa.n(new ft6(y85Var, 1, obaVar, this.a), textView);
        }
    }
}

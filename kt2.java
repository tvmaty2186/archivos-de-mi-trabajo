package defpackage;

import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kt2 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ mt2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt2(mt2 mt2Var, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_tag_child_v2_layout);
        this.a = mt2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, lt2 lt2Var) {
        holder.getClass();
        lt2Var.getClass();
        n85 n85Var = (n85) holder.getDataBinding();
        AppCompatTextView appCompatTextView = n85Var.q;
        String tagName = lt2Var.a.getTagName();
        if (tagName == null) {
            tagName = "";
        }
        appCompatTextView.setText(tagName);
        goa.n(new ts2(this.a, n85Var, lt2Var, this, holder, 1), n85Var.d);
    }
}

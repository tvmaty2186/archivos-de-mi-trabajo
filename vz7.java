package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.TagBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vz7 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ wz7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz7(wz7 wz7Var, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_tag);
        this.a = wz7Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, TagBean tagBean) {
        holder.getClass();
        tagBean.getClass();
        if (holder.getDataBinding() instanceof oe5) {
            w7b dataBinding = holder.getDataBinding();
            oe5 oe5Var = dataBinding instanceof oe5 ? (oe5) dataBinding : null;
            if (oe5Var != null) {
                oe5Var.q.setText(tagBean.getTagName());
                goa.n(new vb(this.a, tagBean, getPosition(holder), 13), oe5Var.d);
            }
        }
    }
}

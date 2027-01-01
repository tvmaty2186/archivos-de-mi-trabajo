package defpackage;

import android.view.View;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.view.KoLevelTagView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rm5 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ KoLevelTagView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm5(KoLevelTagView koLevelTagView, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_ko_level_tag_line_layout);
        this.a = koLevelTagView;
    }

    public final void a(QuickMultiTypeViewHolder.Holder holder, int i2) {
        holder.getClass();
        super.onBindViewHolder(holder, Integer.valueOf(i2));
        w7b dataBinding = holder.getDataBinding();
        v95 v95Var = dataBinding instanceof v95 ? (v95) dataBinding : null;
        if (v95Var != null) {
            int i3 = this.a.s ? R.color.texticon_quaternary : R.color.texticon_fixed_primary;
            View view = v95Var.q;
            view.setBackgroundColor(pq1.getColor(view.getContext(), i3));
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder.Holder) c0Var, ((Number) obj).intValue());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, Object obj) {
        a(holder, ((Number) obj).intValue());
    }
}

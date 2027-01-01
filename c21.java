package defpackage;

import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.category.CategoryFilterView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c21 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ CategoryFilterView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c21(CategoryFilterView categoryFilterView, AppCompatActivity appCompatActivity) {
        super(appCompatActivity, 0, R.layout.item_category_group_expand_view);
        this.a = categoryFilterView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, a21 a21Var) {
        holder.getClass();
        a21Var.getClass();
        super.onBindViewHolder(holder, a21Var);
        if (a21Var.a) {
            ((c75) holder.getDataBinding()).q.setRotation(180.0f);
            ((c75) holder.getDataBinding()).s.setText(ji1.o(R.string.collapse));
        } else {
            ((c75) holder.getDataBinding()).q.setRotation(0.0f);
            ((c75) holder.getDataBinding()).s.setText(ji1.o(R.string.expand));
        }
        LinearLayout linearLayout = ((c75) holder.getDataBinding()).r;
        linearLayout.getClass();
        jr0.K(100, linearLayout, new c0(20, a21Var, this.a));
    }
}

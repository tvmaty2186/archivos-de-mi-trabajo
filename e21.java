package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.category.CategoryFilterView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e21 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ CategoryFilterView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e21(CategoryFilterView categoryFilterView, AppCompatActivity appCompatActivity) {
        super(appCompatActivity, 0, R.layout.item_category_view);
        this.a = categoryFilterView;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(QuickMultiTypeViewHolder2.Holder holder, z11 z11Var) {
        AppCompatTextView appCompatTextView = ((f75) holder.getDataBinding()).q;
        appCompatTextView.getClass();
        String str = z11Var.c;
        if (str == null) {
            str = "";
        }
        appCompatTextView.setText(str);
        z11 z11Var2 = z11Var.d.d;
        if (z11Var2 == null && z11Var.a == 0) {
            appCompatTextView.setTextColor(ji1.g(R.color.texticon_primary));
            appCompatTextView.setBackgroundResource(R.drawable.bg_tag_tertiary_normal_r4_border_texticon_primary);
        } else {
            if (Intrinsics.b(z11Var2 != null ? z11Var2.b : null, z11Var.b)) {
                appCompatTextView.setTextColor(ji1.g(R.color.texticon_primary));
                appCompatTextView.setBackgroundResource(R.drawable.bg_tag_tertiary_normal_r4_border_texticon_primary);
            } else {
                appCompatTextView.setTextColor(ji1.g(R.color.texticon_secondary));
                appCompatTextView.setBackgroundResource(R.drawable.bg_tag_tertiary_normal_r4);
            }
        }
        jr0.K(100, appCompatTextView, new we(z11Var, 11, holder, this.a));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        z11 z11Var = (z11) obj;
        holder.getClass();
        z11Var.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, z11Var, list);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.b(it.next(), "update")) {
                a(holder, z11Var);
            } else {
                super.onBindViewHolder(holder, z11Var);
                a(holder, z11Var);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        z11 z11Var = (z11) obj;
        holder.getClass();
        z11Var.getClass();
        super.onBindViewHolder(holder, z11Var);
        a(holder, z11Var);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        z11 z11Var = (z11) obj;
        holder.getClass();
        z11Var.getClass();
        super.onBindViewHolder(holder, z11Var);
        a(holder, z11Var);
    }
}

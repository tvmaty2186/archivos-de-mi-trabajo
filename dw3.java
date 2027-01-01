package defpackage;

import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dw3 extends QuickMultiTypeViewHolder {
    public static void a(QuickMultiTypeViewHolder.Holder holder, qf0 qf0Var) {
        holder.getClass();
        qf0Var.getClass();
        o57 o57Var = qf0Var.a;
        if (holder.getDataBinding() instanceof rv3) {
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            TextView textView = ((rv3) dataBinding).q;
            textView.setText(o57Var.a);
            Integer num = o57Var.b;
            textView.setTextColor(num != null ? num.intValue() : 0);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder.Holder) c0Var, (qf0) obj);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, Object obj) {
        a(holder, (qf0) obj);
    }
}

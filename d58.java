package defpackage;

import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d58 extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, i58 i58Var) {
        holder.getClass();
        i58Var.getClass();
        ((ad5) holder.getDataBinding()).r.setText(i58Var.a);
        ((ad5) holder.getDataBinding()).q.setText(i58Var.b);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (i58) obj);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (i58) obj);
    }
}

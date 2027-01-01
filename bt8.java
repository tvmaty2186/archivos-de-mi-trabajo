package defpackage;

import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bt8 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ReportActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt8(ReportActivity reportActivity) {
        super(reportActivity, 0, R.layout.item_report_reason);
        this.a = reportActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        zt8 zt8Var = (zt8) obj;
        holder.getClass();
        zt8Var.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, zt8Var, list);
        } else {
            ReportActivity.K(this.a, (md5) holder.getDataBinding(), zt8Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        zt8 zt8Var = (zt8) obj;
        holder.getClass();
        zt8Var.getClass();
        ReportActivity.K(this.a, (md5) holder.getDataBinding(), zt8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        zt8 zt8Var = (zt8) obj;
        holder.getClass();
        zt8Var.getClass();
        ReportActivity.K(this.a, (md5) holder.getDataBinding(), zt8Var);
    }
}

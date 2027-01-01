package defpackage;

import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BillRecordTitleModel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class el0 extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        BillRecordTitleModel billRecordTitleModel = (BillRecordTitleModel) obj;
        holder.getClass();
        billRecordTitleModel.getClass();
        TextView textView = ((o65) holder.getDataBinding()).q;
        String title = billRecordTitleModel.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        BillRecordTitleModel billRecordTitleModel = (BillRecordTitleModel) obj;
        holder.getClass();
        billRecordTitleModel.getClass();
        TextView textView = ((o65) holder.getDataBinding()).q;
        String title = billRecordTitleModel.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
    }
}

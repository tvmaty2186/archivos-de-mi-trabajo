package defpackage;

import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BillRecordFirstContentModel;
import com.newleaf.app.android.victor.bean.BillRecordInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class al0 extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, BillRecordFirstContentModel billRecordFirstContentModel) {
        holder.getClass();
        billRecordFirstContentModel.getClass();
        try {
            BillRecordInfo info = billRecordFirstContentModel.getInfo();
            f6c.A(((l65) holder.getDataBinding()).q, info.getIcon(), Integer.valueOf(R.drawable.icon_bill_record_history_bg), null, null, null, false, null, 8184);
            TextView textView = ((l65) holder.getDataBinding()).u;
            String title = info.getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            TextView textView2 = ((l65) holder.getDataBinding()).s;
            textView2.getClass();
            w34.M(textView2, info.getSubtitle());
            ((l65) holder.getDataBinding()).r.setText(mq5.f0(info.getOptime() * 1000));
            TextView textView3 = ((l65) holder.getDataBinding()).t;
            String num = info.getNum();
            textView3.setText(num != null ? num : "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (BillRecordFirstContentModel) obj);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (BillRecordFirstContentModel) obj);
    }
}

package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BillRecordInfo;
import com.newleaf.app.android.victor.bean.BillRecordMiddleContentModel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dl0 extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, BillRecordMiddleContentModel billRecordMiddleContentModel) {
        holder.getClass();
        billRecordMiddleContentModel.getClass();
        try {
            BillRecordInfo info = billRecordMiddleContentModel.getInfo();
            if (info.getIsOnlyItem()) {
                View view = ((n65) holder.getDataBinding()).w;
                view.getClass();
                view.setVisibility(8);
                ((n65) holder.getDataBinding()).q.setBackgroundResource(R.drawable.bg_141414_corner_4);
            } else {
                View view2 = ((n65) holder.getDataBinding()).w;
                view2.getClass();
                view2.setVisibility(0);
                ((n65) holder.getDataBinding()).q.setBackgroundResource(R.color.backgrounds_background_2);
            }
            f6c.A(((n65) holder.getDataBinding()).r, info.getIcon(), Integer.valueOf(R.drawable.icon_bill_record_history_bg), null, null, null, false, null, 8184);
            TextView textView = ((n65) holder.getDataBinding()).v;
            String title = info.getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            TextView textView2 = ((n65) holder.getDataBinding()).t;
            textView2.getClass();
            w34.M(textView2, info.getSubtitle());
            ((n65) holder.getDataBinding()).s.setText(mq5.f0(info.getOptime() * 1000));
            TextView textView3 = ((n65) holder.getDataBinding()).u;
            String num = info.getNum();
            textView3.setText(num != null ? num : "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (BillRecordMiddleContentModel) obj);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (BillRecordMiddleContentModel) obj);
    }
}

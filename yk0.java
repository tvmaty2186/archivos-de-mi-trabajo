package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BillFilterOptionInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yk0 extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BillFilterOptionInfo billFilterOptionInfo) {
        holder.getClass();
        billFilterOptionInfo.getClass();
        String icon = billFilterOptionInfo.getIcon();
        if (icon == null || icon.length() <= 0) {
            ImageView imageView = ((k65) holder.getDataBinding()).q;
            imageView.getClass();
            imageView.setVisibility(8);
        } else {
            f6c.A(((k65) holder.getDataBinding()).q, billFilterOptionInfo.getIcon(), Integer.valueOf(R.drawable.icon_bill_record_history_bg), null, null, null, false, null, 8184);
            ImageView imageView2 = ((k65) holder.getDataBinding()).q;
            imageView2.getClass();
            jr0.E(imageView2, 0, z69.a(1.0f), 0, z69.a(2.0f));
            ImageView imageView3 = ((k65) holder.getDataBinding()).q;
            imageView3.getClass();
            imageView3.setVisibility(0);
        }
        TextView textView = ((k65) holder.getDataBinding()).s;
        String name = billFilterOptionInfo.getName();
        if (name == null) {
            name = "";
        }
        textView.setText(name);
        if (billFilterOptionInfo.isSelected()) {
            ((k65) holder.getDataBinding()).r.setBackgroundResource(R.drawable.bg_292929_corner_4_stroke1_white90);
        } else {
            ((k65) holder.getDataBinding()).r.setBackgroundResource(R.drawable.bg_292929_corner_4);
        }
        goa.n(new c0(13, this, billFilterOptionInfo), ((k65) holder.getDataBinding()).d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        BillFilterOptionInfo billFilterOptionInfo = (BillFilterOptionInfo) obj;
        holder.getClass();
        billFilterOptionInfo.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, billFilterOptionInfo, list);
        } else if (billFilterOptionInfo.isClicked()) {
            ((k65) holder.getDataBinding()).r.setBackgroundResource(R.drawable.bg_292929_corner_4_stroke1_white90);
        } else {
            ((k65) holder.getDataBinding()).r.setBackgroundResource(R.drawable.bg_292929_corner_4);
        }
    }
}

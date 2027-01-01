package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.profile.record.RecordDetail;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class khb extends SupperMultiViewBinder {
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        jhb jhbVar = (jhb) c0Var;
        RecordDetail recordDetail = (RecordDetail) obj;
        jhbVar.getClass();
        recordDetail.getClass();
        w7b dataBinding = jhbVar.getDataBinding();
        fg5 fg5Var = dataBinding instanceof fg5 ? (fg5) dataBinding : null;
        if (fg5Var != null) {
            TextView textView = fg5Var.r;
            TextView textView2 = fg5Var.t;
            String type_name = recordDetail.getType_name();
            if (type_name == null) {
                type_name = "";
            }
            textView2.setText(type_name);
            fg5Var.q.setText(mq5.A(recordDetail.getOptime()));
            String str = recordDetail.getOpt() == 1 ? Marker.ANY_NON_NULL_MARKER : "-";
            fg5Var.s.setText(str + recordDetail.getNum());
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            int expires_on = recordDetail.getExpires_on();
            long j = (long) expires_on;
            textView.setText(jCurrentTimeMillis > j ? textView.getContext().getString(R.string.expired, new Object[0]) : js1.i(textView.getContext().getString(R.string.expires, new Object[0]), " ", mq5.A(expires_on)));
            textView.setTextColor(jCurrentTimeMillis > j ? pq1.getColor(textView.getContext(), R.color.texticon_secondary) : pq1.getColor(textView.getContext(), R.color.texticon_brand_normal));
            if (jCurrentTimeMillis <= j || recordDetail.getOpt() == 1) {
                goa.s(textView);
            } else {
                goa.i(textView);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        w7b w7bVarC = z02.c(layoutInflater, R.layout.item_vip_points_history_layout, viewGroup, false);
        fg5 fg5Var = (fg5) w7bVarC;
        fg5Var.s(getMLifecycleOwner());
        w7bVarC.getClass();
        return new jhb(fg5Var);
    }
}

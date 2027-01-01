package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.bumptech.glide.a;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.myprops.UsePropsDetail;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class za8 extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, UsePropsDetail usePropsDetail) {
        holder.getClass();
        usePropsDetail.getClass();
        id5 id5Var = (id5) holder.getDataBinding();
        TextView textView = id5Var.u;
        ImageView imageView = id5Var.q;
        TextView textView2 = id5Var.t;
        TextView textView3 = id5Var.s;
        String title = usePropsDetail.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        int flowType = usePropsDetail.getFlowType();
        TextView textView4 = id5Var.r;
        if (flowType == 1) {
            textView4.setText(mq5.A(usePropsDetail.getAddTime()));
            textView2.setText(Marker.ANY_NON_NULL_MARKER + usePropsDetail.getNum());
            textView3.getClass();
            textView3.setVisibility(8);
        } else {
            textView4.setText(mq5.A(usePropsDetail.getUsedAt()));
            textView2.setText("-" + usePropsDetail.getNum());
            if (usePropsDetail.isExpired()) {
                textView3.getClass();
                textView3.setVisibility(0);
                textView3.setText(ji1.o(R.string.item_expired));
            } else {
                textView3.getClass();
                textView3.setVisibility(8);
            }
        }
        a.d(imageView.getContext()).r(usePropsDetail.getIcon()).M(imageView);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (UsePropsDetail) obj);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (UsePropsDetail) obj);
    }
}

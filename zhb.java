package defpackage;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.bean.CurrentVipInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zhb extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, lx1 lx1Var) {
        holder.getClass();
        lx1Var.getClass();
        super.onBindViewHolder(holder, lx1Var);
        float fB = z69.b(4.0f);
        ImageView imageView = ((z55) holder.getDataBinding()).q;
        Context context = ((z55) holder.getDataBinding()).q.getContext();
        context.getClass();
        float f = 0.0f;
        if (ji1.x()) {
            f = fB;
        }
        imageView.setBackground(new ea1(context, R.drawable.icon_upgrade_ad_vip_v, f, ji1.x() ? 0.0f : fB, ji1.x() ? 0.0f : fB, ji1.x() ? fB : 0.0f));
        AppCompatTextView appCompatTextView = ((z55) holder.getDataBinding()).s;
        String str = lx1Var.a;
        CurrentVipInfo currentVipInfo = lx1Var.b;
        appCompatTextView.setText(str);
        ((z55) holder.getDataBinding()).u.setText(currentVipInfo.getVipName());
        ((z55) holder.getDataBinding()).t.setText(ji1.p(R.string.v_vip_valid_title, mq5.e0(((long) currentVipInfo.getVipExpire()) * 1000)));
        TextView textView = ((z55) holder.getDataBinding()).r;
        String statusTitle = currentVipInfo.getStatusTitle();
        if (statusTitle == null) {
            statusTitle = "";
        }
        textView.setText(statusTitle);
    }
}

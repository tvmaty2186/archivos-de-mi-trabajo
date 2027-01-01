package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.vip.VipAisExpiredEntry;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ph extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, VipAisExpiredEntry vipAisExpiredEntry) {
        holder.getClass();
        vipAisExpiredEntry.getClass();
        ImageView imageView = ((vf5) holder.getDataBinding()).r;
        imageView.getClass();
        imageView.setVisibility(8);
        ((vf5) holder.getDataBinding()).s.setText(ji1.o(R.string.ais_vip_expired_des));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (VipAisExpiredEntry) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ConstraintLayout constraintLayout = ((vf5) holderOnCreateViewHolder.getDataBinding()).q;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(goa.e(4.0f));
        gradientDrawable.setColor(Color.parseColor("#1B120C"));
        constraintLayout.setBackground(gradientDrawable);
        return holderOnCreateViewHolder;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (VipAisExpiredEntry) obj);
    }
}

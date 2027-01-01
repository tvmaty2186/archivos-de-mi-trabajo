package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.vip.VipAisActivateEntry;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.vip.v2.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nh extends QuickMultiTypeViewHolder2 {
    public final a a;

    public nh(VipMainActivityV2 vipMainActivityV2, a aVar) {
        super(vipMainActivityV2, 0, R.layout.item_vip_ais_activate_entry_layout);
        this.a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipAisActivateEntry vipAisActivateEntry) {
        holder.getClass();
        vipAisActivateEntry.getClass();
        super.onBindViewHolder(holder, vipAisActivateEntry);
        ((uf5) holder.getDataBinding()).r.setScaleX(ji1.x() ? -1.0f : 1.0f);
        a.l(this.a, "carrier_activate_show", null, null, null, null, null, 62);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ConstraintLayout constraintLayout = ((uf5) holderOnCreateViewHolder.getDataBinding()).q;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(goa.e(4.0f));
        gradientDrawable.setColor(Color.parseColor("#1B120C"));
        constraintLayout.setBackground(gradientDrawable);
        goa.n(new c0(5, this, holderOnCreateViewHolder), ((uf5) holderOnCreateViewHolder.getDataBinding()).q);
        return holderOnCreateViewHolder;
    }
}

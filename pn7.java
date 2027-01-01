package defpackage;

import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pn7 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ln7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn7(ds5 ds5Var, ln7 ln7Var) {
        super(ds5Var, 4, R.layout.item_vip_list_benefits_list_layout);
        this.a = ln7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipBenefitsList vipBenefitsList) {
        holder.getClass();
        vipBenefitsList.getClass();
        sq4 sq4Var = this.a.f3577i;
        if (sq4Var != null) {
            ((zf5) holder.getDataBinding()).r.setTextColor(sq4Var.y());
        }
        ((zf5) holder.getDataBinding()).r.setText(vipBenefitsList.getName());
        Set set = x94.a;
        String img = vipBenefitsList.getImg();
        ImageView imageView = ((zf5) holder.getDataBinding()).q;
        imageView.getClass();
        x94.g(img, imageView, Integer.valueOf(R.drawable.icon_defualt_benefits), null, null, null, false, false, false, null, 8184);
    }
}

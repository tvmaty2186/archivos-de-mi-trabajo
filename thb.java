package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class thb extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipBenefitsList vipBenefitsList) {
        holder.getClass();
        vipBenefitsList.getClass();
        TextView textView = ((ag5) holder.getDataBinding()).r;
        String name = vipBenefitsList.getName();
        if (name == null) {
            name = "";
        }
        textView.setText(name);
        String img = vipBenefitsList.getImg();
        if (img == null || img.length() <= 0) {
            ImageView imageView = ((ag5) holder.getDataBinding()).q;
            imageView.getClass();
            imageView.setVisibility(8);
            return;
        }
        ImageView imageView2 = ((ag5) holder.getDataBinding()).q;
        imageView2.getClass();
        imageView2.setVisibility(0);
        Set set = x94.a;
        String img2 = vipBenefitsList.getImg();
        String str = img2 == null ? "" : img2;
        ImageView imageView3 = ((ag5) holder.getDataBinding()).q;
        imageView3.getClass();
        x94.g(str, imageView3, Integer.valueOf(R.drawable.icon_defualt_benefits), null, null, null, false, false, false, null, 8184);
    }
}

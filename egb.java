package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.vip.v2.a;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class egb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ fgb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egb(fgb fgbVar, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_vip_interest_content_layout);
        this.a = fgbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, InterestDetail interestDetail) {
        a aVar;
        String desc;
        String desc2;
        fgb fgbVar = this.a;
        boolean z = fgbVar.b;
        holder.getClass();
        interestDetail.getClass();
        super.onBindViewHolder(holder, interestDetail);
        ((yf5) holder.getDataBinding()).q.setScaleX(ji1.x() ? -1.0f : 1.0f);
        ((yf5) holder.getDataBinding()).v.setText(interestDetail.getName());
        TextView textView = ((yf5) holder.getDataBinding()).u;
        textView.getClass();
        textView.setVisibility((interestDetail.getBenefitType() == 1 || (desc2 = interestDetail.getDesc()) == null || desc2.length() == 0) ? 8 : 0);
        if (interestDetail.getBenefitType() != 1 && (desc = interestDetail.getDesc()) != null && desc.length() != 0) {
            ((yf5) holder.getDataBinding()).u.setText(interestDetail.getDesc());
        }
        Set set = x94.a;
        String img = interestDetail.getImg();
        ImageView imageView = ((yf5) holder.getDataBinding()).r;
        imageView.getClass();
        x94.g(img, imageView, Integer.valueOf(R.drawable.icon_defualt_benefits), null, null, new Pair(Integer.valueOf(z69.a(54.0f)), Integer.valueOf(z69.a(54.0f))), false, false, false, null, 8152);
        TextView textView2 = ((yf5) holder.getDataBinding()).t;
        textView2.getClass();
        textView2.setVisibility((interestDetail.getBenefitType() == 1 && z && (aVar = fgbVar.a) != null && aVar.m()) ? 0 : 8);
        ((yf5) holder.getDataBinding()).s.setOnClickListener(null);
        if (interestDetail.getBenefitType() == 1) {
            ImageView imageView2 = ((yf5) holder.getDataBinding()).q;
            imageView2.getClass();
            imageView2.setVisibility(z ? 0 : 8);
            if (z) {
                goa.n(new dgb(fgbVar, holder, interestDetail), ((yf5) holder.getDataBinding()).s);
                return;
            }
            return;
        }
        if (!z) {
            ImageView imageView3 = ((yf5) holder.getDataBinding()).q;
            imageView3.getClass();
            imageView3.setVisibility(8);
        } else {
            ImageView imageView4 = ((yf5) holder.getDataBinding()).q;
            imageView4.getClass();
            imageView4.setVisibility((Intrinsics.b(interestDetail.getType(), "1") || Intrinsics.b(interestDetail.getType(), "2")) ? 0 : 8);
            goa.n(new dgb(interestDetail, fgbVar, holder), ((yf5) holder.getDataBinding()).s);
        }
    }
}

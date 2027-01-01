package defpackage;

import android.view.View;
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
public final class oh4 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ph4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh4(ph4 ph4Var, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_have_vip_interest_content_layout);
        this.a = ph4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, InterestDetail interestDetail) {
        a aVar;
        String desc;
        String desc2;
        ph4 ph4Var = this.a;
        boolean z = ph4Var.b;
        holder.getClass();
        interestDetail.getClass();
        int position = getPosition(holder);
        if (ji1.x()) {
            ((r95) holder.getDataBinding()).q.setScaleX(-1.0f);
        }
        View view = ((r95) holder.getDataBinding()).r;
        view.getClass();
        int i2 = 8;
        view.setVisibility(position != getAdapter().getItems().size() - 1 ? 0 : 8);
        ((r95) holder.getDataBinding()).w.setText(interestDetail.getName());
        TextView textView = ((r95) holder.getDataBinding()).v;
        textView.getClass();
        textView.setVisibility((interestDetail.getBenefitType() == 1 || (desc2 = interestDetail.getDesc()) == null || desc2.length() == 0) ? 8 : 0);
        if (interestDetail.getBenefitType() != 1 && (desc = interestDetail.getDesc()) != null && desc.length() != 0) {
            ((r95) holder.getDataBinding()).v.setText(interestDetail.getDesc());
        }
        Set set = x94.a;
        String img = interestDetail.getImg();
        ImageView imageView = ((r95) holder.getDataBinding()).s;
        imageView.getClass();
        x94.g(img, imageView, Integer.valueOf(R.drawable.icon_defualt_benefits), null, null, new Pair(Integer.valueOf(z69.a(54.0f)), Integer.valueOf(z69.a(54.0f))), false, false, false, null, 8152);
        ((r95) holder.getDataBinding()).t.setOnClickListener(null);
        if (interestDetail.getBenefitType() == 1) {
            ImageView imageView2 = ((r95) holder.getDataBinding()).q;
            imageView2.getClass();
            imageView2.setVisibility(z ? 0 : 8);
            View view2 = ((r95) holder.getDataBinding()).u;
            view2.getClass();
            if (z && (aVar = ph4Var.a) != null && aVar.m()) {
                i2 = 0;
            }
            view2.setVisibility(i2);
            if (z) {
                goa.n(new mh4(ph4Var, holder, interestDetail), ((r95) holder.getDataBinding()).t);
                return;
            }
            return;
        }
        if (!z) {
            ImageView imageView3 = ((r95) holder.getDataBinding()).q;
            imageView3.getClass();
            imageView3.setVisibility(8);
            View view3 = ((r95) holder.getDataBinding()).u;
            view3.getClass();
            view3.setVisibility(8);
            return;
        }
        ImageView imageView4 = ((r95) holder.getDataBinding()).q;
        imageView4.getClass();
        imageView4.setVisibility((Intrinsics.b(interestDetail.getType(), "1") || Intrinsics.b(interestDetail.getType(), "2")) ? 0 : 8);
        View view4 = ((r95) holder.getDataBinding()).u;
        view4.getClass();
        ImageView imageView5 = ((r95) holder.getDataBinding()).q;
        imageView5.getClass();
        view4.setVisibility(imageView5.getVisibility() == 0 ? 0 : 8);
        goa.n(new mh4(interestDetail, ph4Var, holder), ((r95) holder.getDataBinding()).t);
    }
}

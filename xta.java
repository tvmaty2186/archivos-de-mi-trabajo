package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xta extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ r55 b;
    public final /* synthetic */ c47 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xta(ds5 ds5Var, r55 r55Var, c47 c47Var) {
        super(ds5Var, 4, R.layout.item_layout_sku_details);
        this.a = ds5Var;
        this.b = r55Var;
        this.c = c47Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SkuDetail skuDetail) {
        holder.getClass();
        skuDetail.getClass();
        ga5 ga5Var = (ga5) holder.getDataBinding();
        ConstraintLayout constraintLayout = ga5Var.q;
        View view = ga5Var.x;
        LinearLayout linearLayout = ga5Var.r;
        AppCompatTextView appCompatTextView = ga5Var.s;
        CountDownText countDownText = ga5Var.u;
        Context context = constraintLayout.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || !u8b.m(activity)) {
            constraintLayout.getClass();
            u8b.a(constraintLayout, -1, Integer.valueOf(goa.e(78.0f)));
        } else {
            constraintLayout.getClass();
            u8b.a(constraintLayout, Integer.valueOf(goa.e(167.5f)), Integer.valueOf(goa.e(78.0f)));
        }
        ga5Var.t.setTextColor(ji1.g(R.color.color_white90));
        appCompatTextView.setTextColor(ji1.g(R.color.rs_texticon_default_tertiary));
        ga5Var.v.setTextColor(ji1.g(R.color.rs_texticon_default_tertiary));
        constraintLayout.setBackgroundResource(R.drawable.bg_fill_bg2_corner_4);
        if (skuDetail.getBonus() > 0) {
            appCompatTextView.setVisibility(0);
            w34.K(appCompatTextView, String.valueOf(skuDetail.getBonus()));
        } else {
            appCompatTextView.setVisibility(8);
        }
        linearLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
        String mark = skuDetail.getMark();
        if (mark == null || mark.length() == 0) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            SkuDetail skuDetailC = tm9.c(skuDetail);
            skuDetail.setCount_down(skuDetailC != null ? skuDetailC.getCount_down() : skuDetail.getCount_down());
            if (skuDetail.getCount_down() > 0) {
                countDownText.setText(mq5.f(skuDetail.getCount_down()));
                countDownText.getClass();
                CountDownText.h(countDownText, this.a, skuDetail.getCount_down());
                countDownText.setDownOverAction(this.b);
                view.getClass();
                view.setVisibility(0);
                countDownText.setVisibility(0);
            } else {
                view.getClass();
                view.setVisibility(8);
                countDownText.getClass();
                countDownText.setVisibility(8);
            }
        }
        goa.n(new wta(this.c, skuDetail, 0), ga5Var.d);
        super.onBindViewHolder(holder, skuDetail);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        TextView textView = ((ga5) holderOnCreateViewHolder.getDataBinding()).v;
        textView.getClass();
        w34.P(textView, null);
        return holderOnCreateViewHolder;
    }
}

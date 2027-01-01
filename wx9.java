package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.view.CountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wx9 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ StoreOldFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx9(StoreOldFragment storeOldFragment, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_layout_sku_details);
        this.a = storeOldFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SkuDetail skuDetail) {
        holder.getClass();
        skuDetail.getClass();
        ga5 ga5Var = (ga5) holder.getDataBinding();
        if (skuDetail.getHighlight()) {
            ga5Var.t.setTextColor(ji1.g(R.color.color_e5ffe9be));
            ga5Var.s.setTextColor(ji1.g(R.color.color_e5ffe9be));
            ga5Var.v.setTextColor(ji1.g(R.color.color_e5ffe9be));
            ga5Var.q.setBackground(new ws7());
        } else {
            ga5Var.t.setTextColor(ji1.g(R.color.color_white90));
            ga5Var.s.setTextColor(ji1.g(R.color.color_white50));
            ga5Var.v.setTextColor(ji1.g(R.color.color_white50));
            ga5Var.q.setBackgroundResource(R.drawable.bg_292929_corner_4);
        }
        if (skuDetail.getBonus() > 0) {
            AppCompatTextView appCompatTextView = ga5Var.s;
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            AppCompatTextView appCompatTextView2 = ga5Var.s;
            appCompatTextView2.getClass();
            w34.K(appCompatTextView2, String.valueOf(skuDetail.getBonus()));
        } else {
            AppCompatTextView appCompatTextView3 = ga5Var.s;
            appCompatTextView3.getClass();
            appCompatTextView3.setVisibility(8);
        }
        LinearLayout linearLayout = ga5Var.r;
        CountDownText countDownText = ga5Var.u;
        View view = ga5Var.x;
        linearLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
        String mark = skuDetail.getMark();
        StoreOldFragment storeOldFragment = this.a;
        if (mark == null || mark.length() == 0) {
            linearLayout.getClass();
            linearLayout.setVisibility(8);
        } else {
            linearLayout.getClass();
            linearLayout.setVisibility(0);
            SkuDetail skuDetailC = tm9.c(skuDetail);
            skuDetail.setCount_down(skuDetailC != null ? skuDetailC.getCount_down() : skuDetail.getCount_down());
            if (skuDetail.getCount_down() > 0) {
                countDownText.setText(mq5.f(skuDetail.getCount_down()));
                if (skuDetail.getCount_down() > 0) {
                    countDownText.getClass();
                    ds5 viewLifecycleOwner = storeOldFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    CountDownText.h(countDownText, viewLifecycleOwner, skuDetail.getCount_down());
                }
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
        goa.n(new vx9(storeOldFragment, skuDetail, 0), ga5Var.d);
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

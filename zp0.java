package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zp0 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ rp0 b;
    public final /* synthetic */ pp0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp0(ds5 ds5Var, rp0 rp0Var, pp0 pp0Var) {
        super(ds5Var, 4, R.layout.item_layout_sku_details_v3);
        this.a = ds5Var;
        this.b = rp0Var;
        this.c = pp0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SkuDetail skuDetail) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        LinearLayout linearLayout;
        CountDownText countDownText;
        zp0 zp0Var;
        holder.getClass();
        skuDetail.getClass();
        ka5 ka5Var = (ka5) holder.getDataBinding();
        ka5Var.u(5, 1000);
        ImageView imageView = ka5Var.r;
        View view = ka5Var.z;
        ImageView imageView2 = ka5Var.q;
        AppCompatTextView appCompatTextView3 = ka5Var.w;
        AppCompatTextView appCompatTextView4 = ka5Var.t;
        LinearLayout linearLayout2 = ka5Var.s;
        CountDownText countDownText2 = ka5Var.v;
        int i2 = skuDetail.getType() == 19 ? R.drawable.icon_coins_package : R.drawable.icon_coins_16;
        String product_image = skuDetail.getProduct_image();
        if (product_image == null || product_image.length() == 0) {
            appCompatTextView = appCompatTextView3;
            appCompatTextView2 = appCompatTextView4;
            linearLayout = linearLayout2;
            countDownText = countDownText2;
            imageView.setImageResource(i2);
        } else {
            Set set = x94.a;
            String product_image2 = skuDetail.getProduct_image();
            imageView.getClass();
            linearLayout = linearLayout2;
            appCompatTextView = appCompatTextView3;
            countDownText = countDownText2;
            appCompatTextView2 = appCompatTextView4;
            x94.g(product_image2, imageView, Integer.valueOf(i2), null, null, null, false, false, false, null, 8184);
        }
        ka5Var.u.setText(String.valueOf(skuDetail.getCoins()));
        appCompatTextView2.setText(String.valueOf(skuDetail.getBonus()));
        if (skuDetail.getBonus() <= 0) {
            appCompatTextView2.setVisibility(8);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            imageView2.getClass();
            imageView2.setVisibility(8);
        } else {
            AppCompatTextView appCompatTextView5 = appCompatTextView;
            appCompatTextView2.setVisibility(0);
            appCompatTextView5.getClass();
            appCompatTextView5.setVisibility(0);
            imageView2.getClass();
            imageView2.setVisibility(xxa.a.n0() ? 0 : 8);
        }
        linearLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
        String mark = skuDetail.getMark();
        if (mark == null || mark.length() == 0) {
            zp0Var = this;
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            SkuDetail skuDetailC = tm9.c(skuDetail);
            skuDetail.setCount_down(skuDetailC != null ? skuDetailC.getCount_down() : skuDetail.getCount_down());
            if (skuDetail.getCount_down() > 0) {
                CountDownText countDownText3 = countDownText;
                countDownText3.setText(mq5.f(skuDetail.getCount_down()));
                if (skuDetail.getCount_down() > 0) {
                    countDownText3.getClass();
                    zp0Var = this;
                    CountDownText.h(countDownText3, zp0Var.a, skuDetail.getCount_down());
                    countDownText3.setDownOverAction(zp0Var.b);
                } else {
                    zp0Var = this;
                }
                view.getClass();
                view.setVisibility(0);
                countDownText3.setVisibility(0);
            } else {
                zp0Var = this;
                CountDownText countDownText4 = countDownText;
                view.getClass();
                view.setVisibility(8);
                countDownText4.getClass();
                countDownText4.setVisibility(8);
            }
        }
        goa.n(new c0(17, zp0Var.c, skuDetail), ka5Var.d);
        super.onBindViewHolder(holder, skuDetail);
    }
}

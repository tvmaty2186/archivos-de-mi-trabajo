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
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nua extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ Function1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nua(ds5 ds5Var, Function0 function0, Function1 function1) {
        super(ds5Var, 4, R.layout.item_layout_sku_details_v2);
        this.a = ds5Var;
        this.b = function0;
        this.c = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SkuDetail skuDetail) {
        holder.getClass();
        skuDetail.getClass();
        ia5 ia5Var = (ia5) holder.getDataBinding();
        int i2 = skuDetail.getType() == 19 ? R.drawable.icon_coins_package : R.drawable.icon_coins_56;
        String product_image = skuDetail.getProduct_image();
        if (product_image == null || product_image.length() == 0) {
            ia5Var.q.setImageResource(i2);
        } else {
            Set set = x94.a;
            String product_image2 = skuDetail.getProduct_image();
            ImageView imageView = ia5Var.q;
            imageView.getClass();
            x94.g(product_image2, imageView, Integer.valueOf(i2), null, null, new Pair(Integer.valueOf(z69.a(56.0f)), Integer.valueOf(z69.a(56.0f))), false, false, false, null, 8152);
        }
        AppCompatTextView appCompatTextView = ia5Var.t;
        CountDownText countDownText = ia5Var.v;
        View view = ia5Var.y;
        LinearLayout linearLayout = ia5Var.r;
        AppCompatTextView appCompatTextView2 = ia5Var.s;
        AppCompatTextView appCompatTextView3 = ia5Var.u;
        appCompatTextView.setText(String.valueOf(skuDetail.getBonus() + skuDetail.getCoins()));
        String immediately_text = skuDetail.getImmediately_text();
        if (immediately_text == null || immediately_text.length() == 0) {
            appCompatTextView3.getClass();
            appCompatTextView3.setVisibility(8);
        } else {
            appCompatTextView3.getClass();
            appCompatTextView3.setVisibility(0);
            String immediately_text2 = skuDetail.getImmediately_text();
            if (immediately_text2 == null) {
                immediately_text2 = "";
            }
            appCompatTextView3.setText(immediately_text2);
        }
        String sign_reward_total_text = skuDetail.getSign_reward_total_text();
        if (sign_reward_total_text == null || sign_reward_total_text.length() == 0) {
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(8);
        } else {
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(0);
            String sign_reward_total_text2 = skuDetail.getSign_reward_total_text();
            appCompatTextView2.setText(sign_reward_total_text2 != null ? sign_reward_total_text2 : "");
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
                if (skuDetail.getCount_down() > 0) {
                    countDownText.getClass();
                    CountDownText.h(countDownText, this.a, skuDetail.getCount_down());
                    countDownText.setDownOverAction(this.b);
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
        goa.n(new kua(this.c, skuDetail, 2), ia5Var.d);
        super.onBindViewHolder(holder, skuDetail);
    }
}

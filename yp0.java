package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.IAPGiftSkuDetail;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yp0 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ rp0 b;
    public final /* synthetic */ pp0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp0(ds5 ds5Var, rp0 rp0Var, pp0 pp0Var) {
        super(ds5Var, 4, R.layout.item_layout_novel_paywall_sku_iap_bag);
        this.a = ds5Var;
        this.b = rp0Var;
        this.c = pp0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, IAPGiftSkuDetail iAPGiftSkuDetail) {
        yp0 yp0Var;
        holder.getClass();
        iAPGiftSkuDetail.getClass();
        super.onBindViewHolder(holder, iAPGiftSkuDetail);
        da5 da5Var = (da5) holder.getDataBinding();
        da5Var.u(5, 1000);
        View view = da5Var.F;
        AppCompatTextView appCompatTextView = da5Var.B;
        AppCompatTextView appCompatTextView2 = da5Var.w;
        AppCompatTextView appCompatTextView3 = da5Var.D;
        LinearLayout linearLayout = da5Var.v;
        ImageView imageView = da5Var.t;
        TextView textView = da5Var.z;
        CountDownText countDownText = da5Var.y;
        ConstraintLayout constraintLayout = da5Var.s;
        constraintLayout.getClass();
        jr0.O(constraintLayout, goa.g(4.0f));
        View view2 = da5Var.r;
        ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#00000000"), 1.0f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
        view2.setBackground(new xx1(cd1.k(new rx1(arrayListK, customBackgroundLinearDrawable$Angle)), z69.a(4.0f), new rx1(cd1.k(new qx1(Color.parseColor("#692500"), 0.0f), new qx1(Color.parseColor("#00692500"), 1.0f)), customBackgroundLinearDrawable$Angle), z69.a(1.0f), 0.0f, null, 0.0f, 0.0f, 496));
        da5Var.q.setScaleX(ji1.x() ? -1.0f : 1.0f);
        da5Var.u.setScaleX(ji1.x() ? -1.0f : 1.0f);
        TextView textView2 = da5Var.E;
        String sign_reward_total_text = iAPGiftSkuDetail.getSign_reward_total_text();
        if (sign_reward_total_text == null) {
            sign_reward_total_text = "";
        }
        textView2.setText(sign_reward_total_text);
        TextView textView3 = da5Var.A;
        String immediately_text = iAPGiftSkuDetail.getImmediately_text();
        if (immediately_text == null) {
            immediately_text = "";
        }
        textView3.setText(immediately_text);
        String extra_daily_check_in_text = iAPGiftSkuDetail.getExtra_daily_check_in_text();
        textView.setText(extra_daily_check_in_text != null ? extra_daily_check_in_text : "");
        da5Var.x.setText(String.valueOf(iAPGiftSkuDetail.getCoins()));
        appCompatTextView2.setText(String.valueOf(iAPGiftSkuDetail.getBonus()));
        if (iAPGiftSkuDetail.getBonus() <= 0) {
            appCompatTextView2.setVisibility(8);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            imageView.getClass();
            imageView.setVisibility(8);
            textView.setVisibility(8);
        } else {
            appCompatTextView2.setVisibility(0);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            imageView.getClass();
            imageView.setVisibility(0);
            imageView.setImageResource(xxa.a.n0() ? R.drawable.icon_bonus_16 : R.drawable.icon_coins_16);
            textView.setVisibility(0);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F26118"));
        int[] iArr = ji1.x() ? new int[]{4, 4, 0, 0, 4, 4, 0, 0} : new int[]{0, 0, 4, 4, 0, 0, 4, 4};
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i2 : iArr) {
            arrayList.add(Float.valueOf(goa.e(i2)));
        }
        gradientDrawable.setCornerRadii(CollectionsKt.n0(arrayList));
        linearLayout.setBackground(gradientDrawable);
        String mark = iAPGiftSkuDetail.getMark();
        if (mark == null || mark.length() == 0) {
            yp0Var = this;
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            String mark2 = iAPGiftSkuDetail.getMark();
            if (mark2 == null || mark2.length() == 0) {
                appCompatTextView3.getClass();
                appCompatTextView3.setVisibility(8);
            } else {
                appCompatTextView3.getClass();
                appCompatTextView3.setVisibility(0);
                appCompatTextView3.setText(mq5.u(iAPGiftSkuDetail.getMark()));
            }
            SkuDetail skuDetailC = tm9.c(iAPGiftSkuDetail);
            iAPGiftSkuDetail.setCount_down(skuDetailC != null ? skuDetailC.getCount_down() : iAPGiftSkuDetail.getCount_down());
            if (iAPGiftSkuDetail.getCount_down() > 0) {
                countDownText.setText(mq5.f(iAPGiftSkuDetail.getCount_down()));
                if (iAPGiftSkuDetail.getCount_down() > 0) {
                    countDownText.getClass();
                    yp0Var = this;
                    CountDownText.h(countDownText, yp0Var.a, iAPGiftSkuDetail.getCount_down());
                    countDownText.setDownOverAction(yp0Var.b);
                } else {
                    yp0Var = this;
                }
                view.getClass();
                view.setVisibility(0);
                countDownText.setVisibility(0);
            } else {
                yp0Var = this;
                view.getClass();
                view.setVisibility(8);
                countDownText.getClass();
                countDownText.setVisibility(8);
            }
        }
        goa.n(new c0(16, yp0Var.c, iAPGiftSkuDetail), da5Var.d);
    }
}

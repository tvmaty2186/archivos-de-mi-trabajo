package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pua extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pua(ds5 ds5Var, boolean z, boolean z2, Function0 function0, Function1 function1) {
        super(ds5Var, 4, R.layout.item_layout_sku_details_v4);
        this.a = ds5Var;
        this.b = z;
        this.c = z2;
        this.d = function0;
        this.e = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SkuDetail skuDetail) {
        String strValueOf;
        int iE;
        int i2;
        holder.getClass();
        skuDetail.getClass();
        la5 la5Var = (la5) holder.getDataBinding();
        boolean z = skuDetail.getType() == 19;
        boolean highlight = skuDetail.getHighlight();
        int color = highlight ? Color.parseColor("#F7D8AC") : pq1.getColor(la5Var.d.getContext(), R.color.texticon_primary);
        if (skuDetail.getBonus() > 0) {
            strValueOf = skuDetail.getCoins() + " + " + skuDetail.getBonus();
        } else {
            strValueOf = String.valueOf(skuDetail.getCoins());
        }
        ConstraintLayout constraintLayout = la5Var.q;
        CountDownText countDownText = la5Var.A;
        View view = la5Var.H;
        ImageView imageView = la5Var.w;
        View view2 = la5Var.d;
        AppCompatTextView appCompatTextView = la5Var.C;
        AppCompatTextView appCompatTextView2 = la5Var.E;
        AppCompatTextView appCompatTextView3 = la5Var.z;
        View view3 = la5Var.I;
        boolean z2 = z;
        AppCompatTextView appCompatTextView4 = la5Var.G;
        ConstraintLayout constraintLayout2 = la5Var.y;
        AppCompatTextView appCompatTextView5 = la5Var.B;
        AppCompatTextView appCompatTextView6 = la5Var.D;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (this.b) {
            iE = -1;
        } else {
            iE = z2 ? goa.e(240.0f) : goa.e(144.0f);
        }
        layoutParams.width = iE;
        layoutParams.height = goa.e(160.0f);
        constraintLayout.setLayoutParams(layoutParams);
        ImageView imageView2 = la5Var.x;
        imageView2.getClass();
        imageView2.setVisibility(highlight ? 0 : 8);
        view3.setBackground(new kn7());
        view3.setVisibility(highlight ? 0 : 8);
        Group group = la5Var.s;
        group.getClass();
        group.setVisibility(z2 ? 0 : 8);
        Group group2 = la5Var.t;
        group2.getClass();
        group2.setVisibility(!z2 ? 0 : 8);
        appCompatTextView3.setTextColor(color);
        appCompatTextView2.setTextColor(color);
        appCompatTextView.setTextColor(color);
        appCompatTextView6.setTextColor(color);
        appCompatTextView5.setTextColor(color);
        la5Var.F.setTextColor(highlight ? Color.parseColor("#B3F7D8AC") : pq1.getColor(view2.getContext(), R.color.texticon_secondary));
        int i3 = skuDetail.getType() == 19 ? R.drawable.icon_coins_package : R.drawable.icon_pile_coins_56;
        ee1 ee1Var = new ee1(17, skuDetail, new Pair(Integer.valueOf(z69.a(56.0f)), Integer.valueOf(z69.a(56.0f))));
        ImageView imageView3 = la5Var.u;
        imageView3.getClass();
        ee1Var.invoke(imageView3, Integer.valueOf(i3));
        if (z2) {
            String extra_daily_check_in_text = skuDetail.getExtra_daily_check_in_text();
            if (extra_daily_check_in_text == null || extra_daily_check_in_text.length() == 0) {
                extra_daily_check_in_text = null;
            }
            boolean z3 = skuDetail.getBonus() > 0;
            ImageView imageView4 = la5Var.v;
            imageView4.getClass();
            ee1Var.invoke(imageView4, Integer.valueOf(R.drawable.icon_coins_package));
            appCompatTextView2.setText(extra_daily_check_in_text);
            appCompatTextView.setText(String.valueOf(skuDetail.getCoins()));
            ConstraintLayout constraintLayout3 = la5Var.r;
            ViewGroup.LayoutParams layoutParams2 = constraintLayout3.getLayoutParams();
            layoutParams2.width = z3 ? goa.e(146.0f) : goa.e(56.0f);
            constraintLayout3.setLayoutParams(layoutParams2);
            if (z3) {
                imageView.getClass();
                i2 = 0;
                imageView.setVisibility(0);
                appCompatTextView6.setVisibility(0);
                appCompatTextView5.setVisibility(0);
                imageView.setImageResource(xxa.a.n0() ? R.drawable.icon_pocket_bouns_star : R.drawable.icon_pocket_bouns);
                appCompatTextView6.setText(String.valueOf(skuDetail.getBonus()));
            } else {
                i2 = 0;
                imageView.getClass();
                imageView.setVisibility(8);
                appCompatTextView6.setVisibility(8);
                appCompatTextView5.setVisibility(8);
            }
        } else {
            i2 = 0;
            appCompatTextView3.setText(strValueOf);
        }
        constraintLayout2.setBackgroundResource(R.drawable.bg_item_sku_mark);
        SkuDetail skuDetailC = tm9.c(skuDetail);
        int count_down = skuDetailC != null ? skuDetailC.getCount_down() : skuDetail.getCount_down();
        String mark = skuDetail.getMark();
        int i4 = (mark == null || mark.length() == 0) ? 1 : i2;
        int i5 = count_down > 0 ? 1 : i2;
        constraintLayout2.setVisibility((i4 == 0 || i5 != 0) ? i2 : 8);
        if (constraintLayout2.getVisibility() == 0) {
            skuDetail.setCount_down(count_down);
            appCompatTextView4.getClass();
            appCompatTextView4.setVisibility(i4 == 0 ? i2 : 8);
            if (i4 == 0) {
                appCompatTextView4.setText(skuDetail.getMark());
            }
            countDownText.getClass();
            countDownText.setVisibility(i5 != 0 ? i2 : 8);
            if (i5 != 0) {
                countDownText.setText(mq5.f(count_down));
                countDownText.getClass();
                CountDownText.h(countDownText, this.a, count_down);
                countDownText.setDownOverAction(this.d);
            }
            view.getClass();
            view.setVisibility((i4 != 0 || i5 == 0) ? 8 : i2);
        } else {
            appCompatTextView4.getClass();
            appCompatTextView4.setVisibility(8);
            countDownText.getClass();
            countDownText.setVisibility(8);
            view.getClass();
            view.setVisibility(8);
        }
        goa.n(new kua(this.e, skuDetail, 4), view2);
        super.onBindViewHolder(holder, skuDetail);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        if (this.b) {
            ConstraintLayout constraintLayout = ((la5) holderOnCreateViewHolder.getDataBinding()).q;
            ViewGroup.LayoutParams layoutParams = ((la5) holderOnCreateViewHolder.getDataBinding()).q.getLayoutParams();
            layoutParams.width = -1;
            constraintLayout.setLayoutParams(layoutParams);
        }
        if (this.c) {
            ((la5) holderOnCreateViewHolder.getDataBinding()).q.setBackgroundResource(R.drawable.bg_292929_corner_4);
        }
        return holderOnCreateViewHolder;
    }
}

package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.newleaf.app.android.victor.vip.v2.VipListViewV4;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wgb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ VipListViewV4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wgb(VipListViewV4 vipListViewV4, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_vip_subscribe_layout_v4);
        this.a = vipListViewV4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipSkuDetail vipSkuDetail) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ConstraintLayout constraintLayout;
        String mark;
        Integer num;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        holder.getClass();
        vipSkuDetail.getClass();
        hg5 hg5Var = (hg5) holder.getDataBinding();
        VipListViewV4 vipListViewV4 = this.a;
        VipListViewV4.e(vipListViewV4, hg5Var);
        View view = hg5Var.y;
        ObliqueLineTextView obliqueLineTextView = hg5Var.w;
        AppCompatTextView appCompatTextView = hg5Var.v;
        ConstraintLayout constraintLayout2 = hg5Var.q;
        AppCompatTextView appCompatTextView2 = hg5Var.x;
        TextView textView = hg5Var.u;
        CountDownText countDownText = hg5Var.t;
        int position = getPosition(holder);
        int is_select = vipSkuDetail.getIs_select();
        LinearLayout linearLayout = hg5Var.s;
        if (is_select == 1) {
            linearLayout.getClass();
            ViewGroup.LayoutParams layoutParams5 = linearLayout.getLayoutParams();
            if (!(layoutParams5 instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams5 = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = uo5.b(1);
                num = 1;
                layoutParams3 = marginLayoutParams;
            } else {
                ViewGroup.LayoutParams layoutParams6 = linearLayout.getLayoutParams();
                int i2 = layoutParams6 != null ? layoutParams6.width : 0;
                ViewGroup.LayoutParams layoutParams7 = linearLayout.getLayoutParams();
                Object[] objArr = {new ViewGroup.LayoutParams(i2, layoutParams7 != null ? layoutParams7.height : 0)};
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(objArr[0].getClass());
                num = 1;
                Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
                Object objC = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)), true, objArr, 1);
                ((ViewGroup.MarginLayoutParams) objC).topMargin = uo5.b(1);
                layoutParams3 = (ViewGroup.LayoutParams) objC;
            }
            linearLayout.setLayoutParams(layoutParams3);
            ViewGroup.LayoutParams layoutParams8 = linearLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) (layoutParams8 instanceof ViewGroup.MarginLayoutParams ? layoutParams8 : null);
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginEnd(uo5.b(num));
                layoutParams4 = marginLayoutParams2;
            } else {
                ViewGroup.LayoutParams layoutParams9 = linearLayout.getLayoutParams();
                int i3 = layoutParams9 != null ? layoutParams9.width : 0;
                ViewGroup.LayoutParams layoutParams10 = linearLayout.getLayoutParams();
                Object[] objArr2 = {new ViewGroup.LayoutParams(i3, layoutParams10 != null ? layoutParams10.height : 0)};
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(objArr2[0].getClass());
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Object objC2 = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length)), true, objArr2, 1);
                ((ViewGroup.MarginLayoutParams) objC2).setMarginEnd(uo5.b(num));
                layoutParams4 = (ViewGroup.LayoutParams) objC2;
            }
            linearLayout.setLayoutParams(layoutParams4);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(goa.e(4.0f));
            gradientDrawable.setStroke(goa.e(1.0f), Color.parseColor("#FFECC5"), goa.e(0.0f), goa.e(0.0f));
            ArrayList arrayListE = cd1.e("#885337", "#2A1304");
            ArrayList arrayList3 = new ArrayList(dd1.o(arrayListE, 10));
            int size = arrayListE.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListE.get(i4);
                i4++;
                arrayList3.add(Integer.valueOf(Color.parseColor((String) obj)));
                arrayListE = arrayListE;
            }
            gradientDrawable.setColors(CollectionsKt.p0(arrayList3));
            constraintLayout2.setBackground(gradientDrawable);
            appCompatTextView.setTextColor(Color.parseColor("#E5FEE0B8"));
            appCompatTextView2.setTextColor(Color.parseColor("#FEE0B8"));
        } else {
            linearLayout.getClass();
            ViewGroup.LayoutParams layoutParams11 = linearLayout.getLayoutParams();
            if (!(layoutParams11 instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams11 = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams11;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = uo5.b(0);
                layoutParams = marginLayoutParams3;
            } else {
                ViewGroup.LayoutParams layoutParams12 = linearLayout.getLayoutParams();
                int i5 = layoutParams12 != null ? layoutParams12.width : 0;
                ViewGroup.LayoutParams layoutParams13 = linearLayout.getLayoutParams();
                Object[] objArr3 = {new ViewGroup.LayoutParams(i5, layoutParams13 != null ? layoutParams13.height : 0)};
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add(objArr3[0].getClass());
                Class[] clsArr3 = (Class[]) arrayList4.toArray(new Class[0]);
                Object objC3 = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr3, clsArr3.length)), true, objArr3, 1);
                ((ViewGroup.MarginLayoutParams) objC3).topMargin = uo5.b(0);
                layoutParams = (ViewGroup.LayoutParams) objC3;
            }
            linearLayout.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams14 = linearLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) (layoutParams14 instanceof ViewGroup.MarginLayoutParams ? layoutParams14 : null);
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.setMarginEnd(uo5.b(0));
                layoutParams2 = marginLayoutParams4;
            } else {
                ViewGroup.LayoutParams layoutParams15 = linearLayout.getLayoutParams();
                int i6 = layoutParams15 != null ? layoutParams15.width : 0;
                ViewGroup.LayoutParams layoutParams16 = linearLayout.getLayoutParams();
                Object[] objArr4 = {new ViewGroup.LayoutParams(i6, layoutParams16 != null ? layoutParams16.height : 0)};
                ArrayList arrayList5 = new ArrayList(1);
                arrayList5.add(objArr4[0].getClass());
                Class[] clsArr4 = (Class[]) arrayList5.toArray(new Class[0]);
                Object objC4 = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr4, clsArr4.length)), true, objArr4, 1);
                ((ViewGroup.MarginLayoutParams) objC4).setMarginEnd(uo5.b(0));
                layoutParams2 = (ViewGroup.LayoutParams) objC4;
            }
            linearLayout.setLayoutParams(layoutParams2);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(goa.e(4.0f));
            gradientDrawable2.setColor(Color.parseColor("#482410"));
            constraintLayout2.setBackground(gradientDrawable2);
            appCompatTextView.setTextColor(Color.parseColor("#B2FFFFFF"));
            appCompatTextView2.setTextColor(Color.parseColor("#E5FFFFFF"));
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        int[] iArr = ji1.x() ? new int[]{4, 4, 0, 0, 4, 4, 0, 0} : new int[]{0, 0, 4, 4, 0, 0, 4, 4};
        ArrayList arrayList6 = new ArrayList(iArr.length);
        int length = iArr.length;
        int i7 = 0;
        while (i7 < length) {
            int[] iArr2 = iArr;
            arrayList6.add(Float.valueOf(goa.e(iArr2[i7])));
            i7++;
            iArr = iArr2;
        }
        gradientDrawable3.setCornerRadii(CollectionsKt.n0(arrayList6));
        gradientDrawable3.setColor(Color.parseColor("#E52E2E"));
        linearLayout.setBackground(gradientDrawable3);
        String vipTitle = vipSkuDetail.getVipTitle();
        if (vipTitle == null) {
            vipTitle = "";
        }
        appCompatTextView.setText(vipTitle);
        b bVar = na4.a;
        String strM = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
        if (strM == null) {
            strM = mq5.u("$ " + vipSkuDetail.getPrice());
        }
        if (vipSkuDetail.getDiscount_off() > 0) {
            constraintLayout = constraintLayout2;
            String strM2 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
            if (strM2 == null) {
                strM2 = mq5.u("$ " + vipSkuDetail.getPromotion_price());
            }
            appCompatTextView2.setText(strM2);
            obliqueLineTextView.getClass();
            obliqueLineTextView.setVisibility(0);
            obliqueLineTextView.setText(strM);
            if (vipSkuDetail.getCount_down() > 0 || !((mark = vipSkuDetail.getMark()) == null || mark.length() == 0)) {
                linearLayout.setVisibility(0);
                if (vipSkuDetail.getCount_down() > 0) {
                    countDownText.getClass();
                    countDownText.setVisibility(0);
                    if (vipSkuDetail.getDiscountScene() == 1) {
                        p pVar = p.a;
                        String strF = mq5.f(pVar.i());
                        lb0.L(countDownText, strF);
                        countDownText.setText(strF);
                        ds5 mLifecycleOwner = getMLifecycleOwner();
                        if (mLifecycleOwner != null) {
                            pVar.b(countDownText.hashCode(), mLifecycleOwner, new l7a(hg5Var, 19));
                            Unit unit = Unit.a;
                        }
                    } else {
                        int realCountDown = vipSkuDetail.getRealCountDown();
                        countDownText.setText(mq5.f(realCountDown));
                        ds5 mLifecycleOwner2 = getMLifecycleOwner();
                        if (mLifecycleOwner2 != null) {
                            countDownText.getClass();
                            CountDownText.h(countDownText, mLifecycleOwner2, realCountDown);
                            Unit unit2 = Unit.a;
                        }
                    }
                } else {
                    countDownText.getClass();
                    countDownText.setVisibility(8);
                    Unit unit3 = Unit.a;
                }
                String mark2 = vipSkuDetail.getMark();
                if (mark2 == null || mark2.length() == 0 || !StringsKt.M(vipSkuDetail.getMark(), "-rateN-", false)) {
                    view.getClass();
                    view.setVisibility(8);
                    textView.getClass();
                    textView.setVisibility(8);
                } else {
                    try {
                        textView.setText(d.u(vipSkuDetail.getMark(), "-rateN-", String.valueOf(vipSkuDetail.getRealRate()), false));
                        textView.setVisibility(0);
                        if (vipSkuDetail.getCount_down() > 0) {
                            view.getClass();
                            view.setVisibility(0);
                        } else {
                            view.getClass();
                            view.setVisibility(8);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } else {
                linearLayout.setVisibility(8);
            }
        } else {
            constraintLayout = constraintLayout2;
            obliqueLineTextView.getClass();
            obliqueLineTextView.setVisibility(8);
            countDownText.getClass();
            countDownText.setVisibility(8);
            appCompatTextView2.setText(strM);
            String mark3 = vipSkuDetail.getMark();
            if (mark3 == null || mark3.length() == 0) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                textView.getClass();
                textView.setVisibility(0);
                view.getClass();
                view.setVisibility(8);
                textView.setText(vipSkuDetail.getMark());
            }
        }
        goa.n(new vb(vipSkuDetail, vipListViewV4, position, 19), constraintLayout);
        Unit unit4 = Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        VipListViewV4.e(this.a, (hg5) holderOnCreateViewHolder.getDataBinding());
        return holderOnCreateViewHolder;
    }
}

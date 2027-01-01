package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.IaaVipOutDisplayRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class iua extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ c47 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iua(ds5 ds5Var, IaaVipOutDisplayRecyclerView iaaVipOutDisplayRecyclerView, c47 c47Var) {
        super(ds5Var, 0, R.layout.item_transition_free_vip_child_layout);
        this.a = iaaVipOutDisplayRecyclerView;
        this.b = c47Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipSkuDetail vipSkuDetail) {
        String mark;
        String str;
        String str2;
        boolean z;
        holder.getClass();
        vipSkuDetail.getClass();
        ze5 ze5Var = (ze5) holder.getDataBinding();
        RecyclerView recyclerView = this.a;
        Context context = recyclerView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || !u8b.m(activity)) {
            ConstraintLayout constraintLayout = ze5Var.q;
            constraintLayout.getClass();
            u8b.a(constraintLayout, -1, Integer.valueOf(goa.e(76.0f)));
        } else {
            ConstraintLayout constraintLayout2 = ze5Var.q;
            constraintLayout2.getClass();
            u8b.a(constraintLayout2, Integer.valueOf(goa.e(311.0f)), Integer.valueOf(goa.e(76.0f)));
        }
        AppCompatTextView appCompatTextView = ze5Var.v;
        CountDownText countDownText = ze5Var.s;
        AppCompatTextView appCompatTextView2 = ze5Var.t;
        ConstraintLayout constraintLayout3 = ze5Var.q;
        View view = ze5Var.y;
        ObliqueLineTextView obliqueLineTextView = ze5Var.w;
        AppCompatTextView appCompatTextView3 = ze5Var.x;
        LinearLayout linearLayout = ze5Var.r;
        AppCompatTextView appCompatTextView4 = ze5Var.u;
        String vipTitle = vipSkuDetail.getVipTitle();
        if (vipTitle == null) {
            vipTitle = "";
        }
        appCompatTextView.setText(vipTitle);
        AppCompatTextView appCompatTextView5 = ze5Var.v;
        appCompatTextView5.getClass();
        lb0.d(appCompatTextView5, 14.0f, 5.0f, 2);
        String vipSubtitle = vipSkuDetail.getVipSubtitle();
        if (vipSubtitle == null || vipSubtitle.length() == 0) {
            recyclerView = recyclerView;
            constraintLayout3 = constraintLayout3;
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(8);
        } else {
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(0);
            String vipSubtitle2 = vipSkuDetail.getVipSubtitle();
            Lazy lazy = qy9.a;
            if (vipSubtitle2 == null) {
                vipSubtitle2 = "";
            }
            String vipSubtitle3 = vipSkuDetail.getVipSubtitle();
            if (vipSubtitle3 == null) {
                str = "";
                str2 = str;
            } else {
                str = vipSubtitle3;
                str2 = "";
            }
            if (StringsKt.M(str, "-F_P-", false)) {
                z = false;
                String strM = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
                if (strM == null) {
                    strM = jl5.h("$ ", vipSkuDetail.getPromotion_price());
                }
                vipSubtitle2 = d.u(vipSubtitle2, "-F_P-", strM, false);
            } else {
                z = false;
            }
            String vipSubtitle4 = vipSkuDetail.getVipSubtitle();
            if (StringsKt.M(vipSubtitle4 == null ? str2 : vipSubtitle4, "-S_P-", z)) {
                String strM2 = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
                if (strM2 == null) {
                    strM2 = jl5.h("$ ", vipSkuDetail.getPrice());
                }
                vipSubtitle2 = d.u(vipSubtitle2, "-S_P-", strM2, false);
            }
            appCompatTextView2.setText(vipSubtitle2);
            appCompatTextView2.getClass();
            lb0.d(appCompatTextView2, 10.0f, 5.0f, 2);
        }
        appCompatTextView3.getClass();
        appCompatTextView3.setVisibility(0);
        b bVar = na4.a;
        String strM3 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
        if (strM3 == null) {
            strM3 = mq5.u("$ " + vipSkuDetail.getPrice());
        }
        if (vipSkuDetail.getDiscount_off() > 0) {
            String strM4 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
            if (strM4 == null) {
                strM4 = mq5.u("$ " + vipSkuDetail.getPromotion_price());
            }
            appCompatTextView3.setText(strM4);
            obliqueLineTextView.getClass();
            obliqueLineTextView.setVisibility(0);
            obliqueLineTextView.setText(strM3);
            if (vipSkuDetail.getCount_down() > 0 || ((mark = vipSkuDetail.getMark()) != null && mark.length() > 0)) {
                linearLayout.getClass();
                linearLayout.setVisibility(0);
                if (vipSkuDetail.getCount_down() > 0) {
                    countDownText.getClass();
                    countDownText.setVisibility(0);
                    if (vipSkuDetail.getDiscountScene() == 1) {
                        p pVar = p.a;
                        String strF = mq5.f(pVar.i());
                        try {
                            countDownText.getLayoutParams().width = ((int) countDownText.getPaint().measureText(strF)) + countDownText.getPaddingLeft() + countDownText.getPaddingRight() + z69.a(0.25f);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        countDownText.setText(strF);
                        ds5 mLifecycleOwner = getMLifecycleOwner();
                        if (mLifecycleOwner != null) {
                            pVar.b(countDownText.hashCode(), mLifecycleOwner, new l7a(ze5Var, 7));
                        }
                    } else {
                        int realCountDown = vipSkuDetail.getRealCountDown();
                        countDownText.setText(mq5.f(realCountDown));
                        ds5 mLifecycleOwner2 = getMLifecycleOwner();
                        if (mLifecycleOwner2 != null) {
                            countDownText.getClass();
                            CountDownText.h(countDownText, mLifecycleOwner2, realCountDown);
                        }
                    }
                } else {
                    countDownText.getClass();
                    countDownText.setVisibility(8);
                }
                String mark2 = vipSkuDetail.getMark();
                if (mark2 == null || mark2.length() <= 0 || !StringsKt.M(vipSkuDetail.getMark(), "-rateN-", false)) {
                    view.getClass();
                    view.setVisibility(8);
                    appCompatTextView4.getClass();
                    appCompatTextView4.setVisibility(8);
                } else {
                    try {
                        appCompatTextView4.setText(d.u(vipSkuDetail.getMark(), "-rateN-", String.valueOf(vipSkuDetail.getRealRate()), false));
                        appCompatTextView4.setVisibility(0);
                        if (vipSkuDetail.getCount_down() > 0) {
                            view.getClass();
                            view.setVisibility(0);
                        } else {
                            view.getClass();
                            view.setVisibility(8);
                        }
                        Unit unit = Unit.a;
                    } catch (Exception unused) {
                    }
                }
            } else {
                linearLayout.getClass();
                linearLayout.setVisibility(8);
            }
        } else {
            obliqueLineTextView.getClass();
            obliqueLineTextView.setVisibility(8);
            countDownText.getClass();
            countDownText.setVisibility(8);
            appCompatTextView3.setText(strM3);
            String mark3 = vipSkuDetail.getMark();
            if (mark3 == null || mark3.length() <= 0) {
                linearLayout.getClass();
                linearLayout.setVisibility(8);
            } else {
                linearLayout.getClass();
                linearLayout.setVisibility(0);
                appCompatTextView4.getClass();
                appCompatTextView4.setVisibility(0);
                view.getClass();
                view.setVisibility(8);
                appCompatTextView4.setText(vipSkuDetail.getMark());
            }
        }
        ConstraintLayout constraintLayout4 = constraintLayout3;
        goa.n(new vr9(9, this.b, vipSkuDetail), constraintLayout4);
        Context context2 = recyclerView.getContext();
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity2 == null || !u8b.m(activity2) || getAdapter().getItemCount() <= 1) {
            return;
        }
        constraintLayout4.post(new bw4(recyclerView, 28, ze5Var, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
        holder.getClass();
        vipSkuDetail.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, vipSkuDetail, list);
            return;
        }
        MultiTypeAdapter adapter = getAdapter();
        aua auaVar = adapter instanceof aua ? (aua) adapter : null;
        int i2 = auaVar != null ? auaVar.f298i : 0;
        if (i2 > 0) {
            ConstraintLayout constraintLayout = ((ze5) holder.getDataBinding()).q;
            constraintLayout.getClass();
            Context context = this.a.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            u8b.a(constraintLayout, Integer.valueOf((activity == null || !u8b.m(activity)) ? -1 : goa.e(311.0f)), Integer.valueOf(i2));
        }
    }
}

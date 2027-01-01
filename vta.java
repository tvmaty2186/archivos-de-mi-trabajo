package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipBenefit;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.player.view.SafeGridLayoutManager;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.IaaVipOutDisplayRecyclerView;
import com.newleaf.app.android.victor.view.NoTouchRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vta extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ c47 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vta(ds5 ds5Var, IaaVipOutDisplayRecyclerView iaaVipOutDisplayRecyclerView, c47 c47Var) {
        super(ds5Var, 0, R.layout.item_player_iaa_unlock_panel_vip_child_layout);
        this.a = iaaVipOutDisplayRecyclerView;
        this.b = c47Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipSkuDetail vipSkuDetail) {
        int i2;
        String mark;
        boolean z;
        holder.getClass();
        vipSkuDetail.getClass();
        Lazy lazy = mhb.a;
        sq4 sq4VarA = mhb.a(vipSkuDetail.getVipCategory());
        jc5 jc5Var = (jc5) holder.getDataBinding();
        RecyclerView recyclerView = this.a;
        Context context = recyclerView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || !u8b.m(activity)) {
            LinearLayout linearLayout = jc5Var.r;
            linearLayout.getClass();
            u8b.a(linearLayout, -1, -2);
        } else {
            LinearLayout linearLayout2 = jc5Var.r;
            linearLayout2.getClass();
            u8b.a(linearLayout2, Integer.valueOf(goa.e(311.0f)), -2);
        }
        ConstraintLayout constraintLayout = jc5Var.B;
        CountDownText countDownText = jc5Var.v;
        NoTouchRecyclerView noTouchRecyclerView = jc5Var.u;
        AppCompatTextView appCompatTextView = jc5Var.y;
        FrameLayout frameLayout = jc5Var.q;
        View view = jc5Var.C;
        AppCompatTextView appCompatTextView2 = jc5Var.w;
        ObliqueLineTextView obliqueLineTextView = jc5Var.z;
        AppCompatTextView appCompatTextView3 = jc5Var.A;
        AppCompatTextView appCompatTextView4 = jc5Var.x;
        LinearLayout linearLayout3 = jc5Var.t;
        constraintLayout.getClass();
        u8b.a(constraintLayout, -1, -2);
        constraintLayout.setBackground(sq4VarA.B());
        jc5Var.s.setBackground(sq4VarA.i());
        appCompatTextView.setTextColor(sq4VarA.k());
        appCompatTextView3.setTextColor(sq4VarA.k());
        obliqueLineTextView.setTextColor(sq4VarA.r());
        appCompatTextView2.setTextColor(sq4VarA.r());
        String vipTitle = vipSkuDetail.getVipTitle();
        if (vipTitle == null) {
            vipTitle = "";
        }
        appCompatTextView.setText(vipTitle);
        String vipSubtitle = vipSkuDetail.getVipSubtitle();
        int i3 = 0;
        if (vipSubtitle == null || vipSubtitle.length() == 0) {
            sq4VarA = sq4VarA;
            constraintLayout = constraintLayout;
            frameLayout = frameLayout;
            appCompatTextView2.setVisibility(8);
        } else {
            appCompatTextView2.setVisibility(0);
            String vipSubtitle2 = vipSkuDetail.getVipSubtitle();
            Lazy lazy2 = qy9.a;
            if (vipSubtitle2 == null) {
                vipSubtitle2 = "";
            }
            String vipSubtitle3 = vipSkuDetail.getVipSubtitle();
            if (StringsKt.M(vipSubtitle3 == null ? "" : vipSubtitle3, "-F_P-", false)) {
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
            if (vipSubtitle4 == null) {
                vipSubtitle4 = "";
            }
            if (StringsKt.M(vipSubtitle4, "-S_P-", z)) {
                String strM2 = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
                if (strM2 == null) {
                    strM2 = jl5.h("$ ", vipSkuDetail.getPrice());
                }
                i3 = 0;
                vipSubtitle2 = d.u(vipSubtitle2, "-S_P-", strM2, false);
            } else {
                i3 = 0;
            }
            appCompatTextView2.setText(vipSubtitle2);
        }
        appCompatTextView3.setVisibility(i3);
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
            obliqueLineTextView.setVisibility(0);
            obliqueLineTextView.setText(strM3);
            if (vipSkuDetail.getCount_down() > 0 || ((mark = vipSkuDetail.getMark()) != null && mark.length() > 0)) {
                linearLayout3.getClass();
                linearLayout3.setVisibility(0);
                linearLayout3.setBackgroundResource(R.drawable.bg_item_sku_mark);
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
                            pVar.b(countDownText.hashCode(), mLifecycleOwner, new l7a(jc5Var, 6));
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
                    i2 = 8;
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
                    i2 = 8;
                }
            } else {
                linearLayout3.getClass();
                i2 = 8;
                linearLayout3.setVisibility(8);
            }
        } else {
            obliqueLineTextView.setVisibility(8);
            countDownText.getClass();
            countDownText.setVisibility(8);
            appCompatTextView3.setText(strM3);
            String mark3 = vipSkuDetail.getMark();
            if (mark3 == null || mark3.length() <= 0) {
                i2 = 8;
                linearLayout3.getClass();
                linearLayout3.setVisibility(8);
            } else {
                linearLayout3.getClass();
                linearLayout3.setVisibility(0);
                linearLayout3.setBackgroundResource(R.drawable.bg_item_sku_mark);
                appCompatTextView4.getClass();
                appCompatTextView4.setVisibility(0);
                view.getClass();
                i2 = 8;
                view.setVisibility(8);
                appCompatTextView4.setText(vipSkuDetail.getMark());
            }
        }
        goa.n(new vr9(i2, this.b, vipSkuDetail), jc5Var.r);
        q adapter = noTouchRecyclerView.getAdapter();
        qta qtaVar = adapter instanceof qta ? (qta) adapter : null;
        if (qtaVar != null) {
            VipBenefit vipBenefits = vipSkuDetail.getVipBenefits();
            List<VipBenefitsList> list = vipBenefits != null ? vipBenefits.getList() : null;
            List<VipBenefitsList> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                FrameLayout frameLayout2 = frameLayout;
                frameLayout2.getClass();
                frameLayout2.setVisibility(8);
            } else {
                frameLayout.getClass();
                FrameLayout frameLayout3 = frameLayout;
                frameLayout3.setVisibility(0);
                frameLayout3.setBackground(sq4VarA.m());
                qtaVar.f3990i = sq4VarA;
                v layoutManager = noTouchRecyclerView.getLayoutManager();
                GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                if (gridLayoutManager != null) {
                    gridLayoutManager.I(list.size() > 1 ? 2 : 1);
                }
                qtaVar.setItems(list);
                qtaVar.notifyItemRangeChanged(0, qtaVar.getItems().size());
            }
        }
        Context context2 = recyclerView.getContext();
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity2 == null || !u8b.m(activity2) || getAdapter().getItemCount() <= 1) {
            return;
        }
        constraintLayout.post(new bw4(recyclerView, 27, jc5Var, this));
        ((jc5) holder.getDataBinding()).r.post(new iw9(17, holder, this));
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
            ConstraintLayout constraintLayout = ((jc5) holder.getDataBinding()).B;
            constraintLayout.getClass();
            u8b.a(constraintLayout, -1, Integer.valueOf(i2));
        }
        ((jc5) holder.getDataBinding()).r.post(new iw9(17, holder, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        LinearLayout linearLayout = ((jc5) holderOnCreateViewHolder.getDataBinding()).r;
        linearLayout.getClass();
        u8b.r(goa.e(4.0f), linearLayout);
        NoTouchRecyclerView noTouchRecyclerView = ((jc5) holderOnCreateViewHolder.getDataBinding()).u;
        noTouchRecyclerView.getClass();
        try {
            noTouchRecyclerView.setItemAnimator(null);
            Context context = noTouchRecyclerView.getContext();
            context.getClass();
            noTouchRecyclerView.setLayoutManager(new SafeGridLayoutManager(context, 2));
            lb0.Y(noTouchRecyclerView, new ql9(goa.e(8.0f), 0, 0, goa.e(5.0f), 0, 0, null, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
            qta qtaVar = new qta();
            qtaVar.register(VipBenefitsList.class, (ItemViewDelegate) new uta(qtaVar, xz8.D(noTouchRecyclerView)));
            noTouchRecyclerView.setAdapter(qtaVar);
            return holderOnCreateViewHolder;
        } catch (Exception e) {
            e.printStackTrace();
            return holderOnCreateViewHolder;
        }
    }
}

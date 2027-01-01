package defpackage;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.player.newunlock.SkuListViewStyle3;
import com.newleaf.app.android.victor.player.newunlock.VipListViewStyle3;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.newleaf.app.android.victor.view.PriceAnimTextView;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;
import java.util.Set;
import kotlin.Lazy;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xm9 extends SupperMultiViewBinder {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ RecyclerView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm9(SkuListViewStyle3 skuListViewStyle3) {
        super(skuListViewStyle3.getLifecycleOwner());
        this.b = skuListViewStyle3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        int i2;
        String strU;
        int i3 = this.a;
        RecyclerView recyclerView = this.b;
        int i4 = 0;
        switch (i3) {
            case 0:
                wm9 wm9Var = (wm9) c0Var;
                SkuDetail skuDetail = (SkuDetail) obj;
                wm9Var.getClass();
                skuDetail.getClass();
                SkuListViewStyle3 skuListViewStyle3 = (SkuListViewStyle3) recyclerView;
                ac5 ac5Var = (ac5) wm9Var.getDataBinding();
                ac5Var.w(skuDetail);
                ImageView imageView = ac5Var.r;
                AppCompatTextView appCompatTextView = ac5Var.v;
                AppCompatTextView appCompatTextView2 = ac5Var.x;
                String iapTitle = skuDetail.getIapTitle();
                if (iapTitle == null || iapTitle.length() == 0) {
                    i2 = 0;
                    appCompatTextView2.getClass();
                    appCompatTextView2.setVisibility(8);
                } else {
                    appCompatTextView2.getClass();
                    i2 = 0;
                    appCompatTextView2.setVisibility(0);
                    appCompatTextView2.setText(skuDetail.getIapTitle());
                }
                appCompatTextView.getClass();
                appCompatTextView.setVisibility(i2);
                appCompatTextView.setText(skuDetail.getIapSubtitle());
                appCompatTextView2.getClass();
                lb0.d(appCompatTextView2, 14.0f, 5.0f, 2);
                String product_image = skuDetail.getProduct_image();
                if (product_image == null || product_image.length() == 0) {
                    imageView.setImageResource(R.drawable.icon_pile_coins_56);
                } else {
                    Set set = x94.a;
                    String product_image2 = skuDetail.getProduct_image();
                    imageView.getClass();
                    x94.g(product_image2, imageView, Integer.valueOf(R.drawable.icon_pile_coins_56), null, null, null, false, false, false, null, 8184);
                }
                String strN = b.n(na4.a, skuDetail.getProduct_id(), null, null, 6);
                if (strN == null) {
                    strN = mq5.u("$" + skuDetail.getPrice());
                }
                ac5Var.u.setText(strN);
                CountDownText countDownText = ac5Var.t;
                countDownText.getClass();
                AppCompatTextView appCompatTextView3 = ac5Var.w;
                appCompatTextView3.getClass();
                View view = ac5Var.y;
                view.getClass();
                ConstraintLayout constraintLayout = ac5Var.s;
                constraintLayout.getClass();
                SkuListViewStyle3.d(skuListViewStyle3, skuDetail, countDownText, appCompatTextView3, view, constraintLayout);
                goa.n(new qv7(28, skuListViewStyle3, skuDetail), ac5Var.q);
                break;
            default:
                mgb mgbVar = (mgb) c0Var;
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                mgbVar.getClass();
                vipSkuDetail.getClass();
                VipListViewStyle3 vipListViewStyle3 = (VipListViewStyle3) recyclerView;
                bc5 bc5Var = (bc5) mgbVar.getDataBinding();
                Lazy lazy = mhb.a;
                sq4 sq4VarA = mhb.a(vipSkuDetail.getVipCategory());
                RoundConstraintLayout roundConstraintLayout = bc5Var.s;
                AppCompatTextView appCompatTextView4 = bc5Var.w;
                ObliqueLineTextView obliqueLineTextView = bc5Var.z;
                roundConstraintLayout.setBackground(sq4VarA.B());
                FrameLayout frameLayout = bc5Var.q;
                frameLayout.setBackground(sq4VarA.m());
                AppCompatTextView appCompatTextView5 = bc5Var.u;
                appCompatTextView5.setTextColor(sq4VarA.k());
                PriceAnimTextView priceAnimTextView = bc5Var.v;
                priceAnimTextView.setTextColor(sq4VarA.k());
                AppCompatTextView appCompatTextView6 = bc5Var.y;
                appCompatTextView6.setTextColor(sq4VarA.r());
                appCompatTextView5.setText(vipSkuDetail.getUnlockBenefitsTitle());
                String vipTitle = vipSkuDetail.getVipTitle();
                if (vipTitle == null || vipTitle.length() == 0) {
                    appCompatTextView6.setVisibility(8);
                } else {
                    appCompatTextView6.setVisibility(0);
                    appCompatTextView6.setText(vipSkuDetail.getVipTitle());
                }
                int i5 = VipListViewStyle3.c;
                String vipSubtitle = vipSkuDetail.getVipSubtitle();
                Lazy lazy2 = qy9.a;
                if (vipSubtitle == null) {
                    vipSubtitle = "";
                }
                if (vipSubtitle.length() == 0) {
                    vipListViewStyle3 = vipListViewStyle3;
                    strU = null;
                } else {
                    if (StringsKt.M(vipSubtitle, "-F_P-", false)) {
                        String strM = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
                        if (strM == null) {
                            strM = mq5.u("$" + vipSkuDetail.getPromotion_price());
                        }
                        strU = d.u(vipSubtitle, "-F_P-", strM, false);
                    } else {
                        strU = vipSubtitle;
                    }
                    if (StringsKt.M(strU, "-S_P-", false)) {
                        String strM2 = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
                        if (strM2 == null) {
                            strM2 = mq5.u("$" + vipSkuDetail.getPrice());
                        }
                        i4 = 0;
                        strU = d.u(strU, "-S_P-", strM2, false);
                    }
                }
                if (strU == null || strU.length() == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    frameLayout.setVisibility(i4);
                    appCompatTextView4.setText(strU);
                }
                lb0.d(appCompatTextView5, 14.0f, 5.0f, 2);
                appCompatTextView4.getClass();
                lb0.d(appCompatTextView4, 10.0f, 5.0f, 2);
                b bVar = na4.a;
                String strM3 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
                if (strM3 == null) {
                    strM3 = mq5.u("$" + vipSkuDetail.getPrice());
                }
                if (vipSkuDetail.getDiscount_off() > 0) {
                    String strM4 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
                    if (strM4 == null) {
                        strM4 = mq5.u("$" + vipSkuDetail.getPromotion_price());
                    }
                    priceAnimTextView.setText(strM4);
                    priceAnimTextView.i(strM4, vipSkuDetail.getPriceChangeAnimate());
                    obliqueLineTextView.getClass();
                    obliqueLineTextView.setVisibility(0);
                    obliqueLineTextView.setText(strM3);
                } else {
                    priceAnimTextView.setText(strM3);
                    obliqueLineTextView.getClass();
                    obliqueLineTextView.setVisibility(8);
                }
                boolean z = vipSkuDetail.getDiscount_off() > 0;
                CountDownText countDownText2 = bc5Var.t;
                countDownText2.getClass();
                TextView textView = bc5Var.x;
                textView.getClass();
                View view2 = bc5Var.A;
                view2.getClass();
                LinearLayout linearLayout = bc5Var.r;
                linearLayout.getClass();
                VipListViewStyle3 vipListViewStyle4 = vipListViewStyle3;
                VipListViewStyle3.d(vipListViewStyle4, vipSkuDetail, z, countDownText2, textView, view2, linearLayout);
                if (!mgbVar.d) {
                    if (vipSkuDetail.getFlowing_light()) {
                        ((bc5) mgbVar.getDataBinding()).s.post(new rz9(mgbVar, vipListViewStyle4));
                    } else {
                        ObjectAnimator objectAnimator = mgbVar.c;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        mgbVar.c = null;
                        View view3 = ((bc5) mgbVar.getDataBinding()).B;
                        view3.getClass();
                        view3.setVisibility(8);
                    }
                }
                goa.n(new vr9(12, vipListViewStyle4, vipSkuDetail), bc5Var.s);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2 = this.a;
        RecyclerView recyclerView = this.b;
        switch (i2) {
            case 0:
                layoutInflater.getClass();
                viewGroup.getClass();
                ac5 ac5Var = (ac5) z02.c(layoutInflater, R.layout.item_paywall_iap_card_style3, viewGroup, false);
                ac5Var.s(((SkuListViewStyle3) recyclerView).getLifecycleOwner());
                return new wm9(ac5Var);
            default:
                layoutInflater.getClass();
                viewGroup.getClass();
                bc5 bc5Var = (bc5) z02.c(layoutInflater, R.layout.item_paywall_vip_card_style3, viewGroup, false);
                bc5Var.s(((VipListViewStyle3) recyclerView).getLifecycleOwner());
                return new mgb(bc5Var);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onViewDetachedFromWindow(c0 c0Var) {
        switch (this.a) {
            case 1:
                mgb mgbVar = (mgb) c0Var;
                mgbVar.getClass();
                super.onViewDetachedFromWindow(mgbVar);
                ObjectAnimator objectAnimator = mgbVar.c;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                mgbVar.c = null;
                View view = ((bc5) mgbVar.getDataBinding()).B;
                view.getClass();
                goa.i(view);
                mgbVar.d = false;
                break;
            default:
                super.onViewDetachedFromWindow(c0Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm9(VipListViewStyle3 vipListViewStyle3) {
        super(vipListViewStyle3.getLifecycleOwner());
        this.b = vipListViewStyle3;
    }
}

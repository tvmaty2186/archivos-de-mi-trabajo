package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.bean.VipBenefit;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.player.view.SafeGridLayoutManager;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.NoTouchRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.newleaf.app.android.victor.view.PriceAnimTextView;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class on7 extends SupperMultiViewBinder {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final Function1 d;

    public on7(ds5 ds5Var, boolean z, int i2, boolean z2, Function1 function1) {
        super(ds5Var);
        this.a = z;
        this.b = i2;
        this.c = z2;
        this.d = function1;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        VipSkuDetail vipSkuDetail;
        String mark;
        nn7 nn7Var = (nn7) c0Var;
        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
        nn7Var.getClass();
        vipSkuDetail2.getClass();
        kg5 kg5Var = (kg5) nn7Var.getDataBinding();
        try {
            Lazy lazy = mhb.a;
            sq4 sq4VarA = mhb.a(vipSkuDetail2.getVipCategory());
            rn7.b(kg5Var, sq4VarA);
            CountDownText countDownText = kg5Var.v;
            AppCompatTextView appCompatTextView = kg5Var.w;
            TextView textView = kg5Var.x;
            PriceAnimTextView priceAnimTextView = kg5Var.A;
            ObliqueLineTextView obliqueLineTextView = kg5Var.z;
            LinearLayout linearLayout = kg5Var.t;
            AppCompatTextView appCompatTextView2 = kg5Var.y;
            String vipTitle = vipSkuDetail2.getVipTitle();
            String str = "";
            if (vipTitle == null) {
                vipTitle = "";
            }
            appCompatTextView2.setText(vipTitle);
            String vipSubtitle = vipSkuDetail2.getVipSubtitle();
            if (vipSubtitle == null || vipSubtitle.length() == 0) {
                nn7Var = nn7Var;
                vipSkuDetail = vipSkuDetail2;
                textView = textView;
                appCompatTextView.getClass();
                appCompatTextView.setVisibility(8);
            } else {
                appCompatTextView.getClass();
                appCompatTextView.setVisibility(0);
                String vipSubtitle2 = vipSkuDetail2.getVipSubtitle();
                Lazy lazy2 = qy9.a;
                if (vipSubtitle2 == null) {
                    vipSubtitle2 = "";
                }
                String vipSubtitle3 = vipSkuDetail2.getVipSubtitle();
                if (vipSubtitle3 != null) {
                    str = vipSubtitle3;
                }
                if (StringsKt.M(str, "-F_P-", false)) {
                    vipSkuDetail = vipSkuDetail2;
                    String strM = na4.a.m(vipSkuDetail2.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
                    if (strM == null) {
                        strM = "$" + vipSkuDetail.getPromotion_price();
                    }
                    vipSubtitle2 = d.u(vipSubtitle2, "-F_P-", mq5.u(strM), false);
                } else {
                    vipSkuDetail = vipSkuDetail2;
                }
                String vipSubtitle4 = vipSkuDetail.getVipSubtitle();
                if (StringsKt.M(vipSubtitle4 == null ? "" : vipSubtitle4, "-S_P-", false)) {
                    String strM2 = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
                    if (strM2 == null) {
                        strM2 = "$" + vipSkuDetail.getPrice();
                    }
                    vipSubtitle2 = d.u(vipSubtitle2, "-S_P-", mq5.u(strM2), false);
                }
                appCompatTextView.setText(vipSubtitle2);
                lb0.d(appCompatTextView, 10.0f, 5.0f, 2);
            }
            b bVar = na4.a;
            String strM3 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
            if (strM3 == null) {
                strM3 = "$" + vipSkuDetail.getPrice();
            }
            String strU = mq5.u(strM3);
            if (vipSkuDetail.getDiscount_off() > 0) {
                String strM4 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
                if (strM4 == null) {
                    strM4 = "$" + vipSkuDetail.getPromotion_price();
                }
                priceAnimTextView.i(mq5.u(strM4), vipSkuDetail.getPriceChangeAnimate());
                obliqueLineTextView.getClass();
                obliqueLineTextView.setVisibility(0);
                obliqueLineTextView.setText(strU);
                if (vipSkuDetail.getCount_down() > 0 || ((mark = vipSkuDetail.getMark()) != null && mark.length() > 0)) {
                    linearLayout.getClass();
                    linearLayout.setVisibility(0);
                    linearLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
                    if (vipSkuDetail.getCount_down() > 0) {
                        countDownText.getClass();
                        countDownText.setVisibility(0);
                        if (vipSkuDetail.getDiscountScene() == 1) {
                            String strF = mq5.f(p.a.i());
                            try {
                                countDownText.getLayoutParams().width = ((int) countDownText.getPaint().measureText(strF)) + countDownText.getPaddingLeft() + countDownText.getPaddingRight() + z69.a(0.25f);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            kg5Var.v.setText(strF);
                            ds5 mLifecycleOwner = getMLifecycleOwner();
                            if (mLifecycleOwner != null) {
                                p.a.b(kg5Var.v.hashCode(), mLifecycleOwner, new mn7(kg5Var, 0));
                            }
                        } else {
                            int realCountDown = vipSkuDetail.getRealCountDown();
                            countDownText.setText(mq5.f(realCountDown));
                            ds5 mLifecycleOwner2 = getMLifecycleOwner();
                            if (mLifecycleOwner2 != null) {
                                CountDownText.h(countDownText, mLifecycleOwner2, realCountDown);
                            }
                        }
                    } else {
                        countDownText.getClass();
                        countDownText.setVisibility(8);
                    }
                    String mark2 = vipSkuDetail.getMark();
                    if (mark2 == null || mark2.length() <= 0 || !StringsKt.M(vipSkuDetail.getMark(), "-rateN-", false)) {
                        View view = kg5Var.B;
                        view.getClass();
                        view.setVisibility(8);
                        TextView textView2 = kg5Var.x;
                        textView2.getClass();
                        textView2.setVisibility(8);
                    } else {
                        try {
                            kg5Var.x.setText(d.u(vipSkuDetail.getMark(), "-rateN-", String.valueOf(vipSkuDetail.getRealRate()), false));
                            TextView textView3 = kg5Var.x;
                            textView3.getClass();
                            textView3.setVisibility(0);
                            int count_down = vipSkuDetail.getCount_down();
                            View view2 = kg5Var.B;
                            if (count_down > 0) {
                                view2.getClass();
                                view2.setVisibility(0);
                            } else {
                                view2.getClass();
                                view2.setVisibility(8);
                            }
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
                priceAnimTextView.i(strU, vipSkuDetail.getPriceChangeAnimate());
                String mark3 = vipSkuDetail.getMark();
                if (mark3 == null || mark3.length() <= 0) {
                    linearLayout.getClass();
                    linearLayout.setVisibility(8);
                } else {
                    linearLayout.getClass();
                    linearLayout.setVisibility(0);
                    linearLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
                    textView.getClass();
                    TextView textView4 = textView;
                    textView4.setVisibility(0);
                    View view3 = kg5Var.B;
                    view3.getClass();
                    view3.setVisibility(8);
                    textView4.setText(vipSkuDetail.getMark());
                }
            }
            nn7 nn7Var2 = nn7Var;
            ks6 ks6Var = new ks6(nn7Var2, 19);
            if (!nn7Var2.d) {
                kg5 kg5Var2 = (kg5) nn7Var2.getDataBinding();
                if (vipSkuDetail.getFlowing_light()) {
                    kg5Var2.r.post(new bw4(kg5Var2, 17, nn7Var2, ks6Var));
                } else {
                    ObjectAnimator objectAnimator = nn7Var2.c;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                    nn7Var2.c = null;
                    Unit unit = Unit.a;
                }
            }
            VipSkuDetail vipSkuDetail3 = vipSkuDetail;
            rn7.a(nn7Var2, vipSkuDetail3);
            goa.n(new r55(25, this, vipSkuDetail3), kg5Var.r);
            q adapter = kg5Var.u.getAdapter();
            ln7 ln7Var = adapter instanceof ln7 ? (ln7) adapter : null;
            if (ln7Var != null) {
                VipBenefit vipBenefits = vipSkuDetail3.getVipBenefits();
                List<VipBenefitsList> list = vipBenefits != null ? vipBenefits.getList() : null;
                List<VipBenefitsList> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    ConstraintLayout constraintLayout = kg5Var.q;
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(8);
                } else {
                    kg5Var.q.setBackground(sq4VarA.m());
                    ln7Var.f3577i = sq4VarA;
                    ln7Var.setItems(list);
                    ln7Var.notifyItemRangeChanged(0, ln7Var.getItems().size());
                }
                Unit unit2 = Unit.a;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Unit unit3 = Unit.a;
        }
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
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        kg5 kg5Var = (kg5) z02.c(layoutInflater, R.layout.item_vip_subscribe_play_layout_v2_large, viewGroup, false);
        kg5Var.s(getMLifecycleOwner());
        if (this.b == 0) {
            c6b.a(kg5Var.d, Integer.valueOf(goa.e(320.0f)), Integer.valueOf(this.c ? z69.a(110.0f) : z69.a(80.0f)));
        }
        ConstraintLayout constraintLayout = kg5Var.q;
        NoTouchRecyclerView noTouchRecyclerView = kg5Var.u;
        constraintLayout.getClass();
        boolean z = this.a;
        constraintLayout.setVisibility(z ? 0 : 8);
        if (z) {
            RoundConstraintLayout roundConstraintLayout = kg5Var.r;
            roundConstraintLayout.getClass();
            u8b.r(goa.e(4.0f), roundConstraintLayout);
            ds5 mLifecycleOwner = getMLifecycleOwner();
            Context context = noTouchRecyclerView.getContext();
            context.getClass();
            noTouchRecyclerView.setLayoutManager(new SafeGridLayoutManager(context, 2));
            e05 it = jg8.j(0, noTouchRecyclerView.getItemDecorationCount()).iterator();
            while (it.c) {
                noTouchRecyclerView.removeItemDecoration(noTouchRecyclerView.getItemDecorationAt(it.nextInt()));
            }
            noTouchRecyclerView.addItemDecoration(new rl9(goa.e(8.0f), 0, 0, goa.e(5.0f)));
            ln7 ln7Var = new ln7();
            ln7Var.register(VipBenefitsList.class, (ItemViewDelegate) new pn7(mLifecycleOwner, ln7Var));
            noTouchRecyclerView.setAdapter(ln7Var);
        }
        return new nn7(kg5Var);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewDetachedFromWindow(c0 c0Var) {
        nn7 nn7Var = (nn7) c0Var;
        nn7Var.getClass();
        super.onViewDetachedFromWindow(nn7Var);
        kg5 kg5Var = (kg5) nn7Var.getDataBinding();
        ObjectAnimator objectAnimator = nn7Var.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = kg5Var.C;
        LottieAnimationView lottieAnimationView = kg5Var.D;
        view.getClass();
        goa.i(view);
        lottieAnimationView.d();
        goa.i(lottieAnimationView);
    }
}

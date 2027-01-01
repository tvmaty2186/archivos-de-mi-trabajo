package defpackage;

import android.content.Context;
import android.text.BidiFormatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.bean.VipBenefit;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import com.newleaf.app.android.victor.player.view.SafeGridLayoutManager;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.NoTouchRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.newleaf.app.android.victor.view.PriceAnimTextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i57 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ NewVipListView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i57(NewVipListView newVipListView, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_vip_subscribe_play_layout_new);
        this.a = newVipListView;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, VipSkuDetail vipSkuDetail) {
        ConstraintLayout constraintLayout;
        String mark;
        int i2;
        CharSequence text;
        String string;
        holder.getClass();
        vipSkuDetail.getClass();
        try {
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            final jg5 jg5Var = (jg5) dataBinding;
            CountDownText countDownText = jg5Var.w;
            ConstraintLayout constraintLayout2 = jg5Var.q;
            AppCompatTextView appCompatTextView = jg5Var.z;
            ConstraintLayout constraintLayout3 = jg5Var.r;
            View view = jg5Var.C;
            ObliqueLineTextView obliqueLineTextView = jg5Var.A;
            PriceAnimTextView priceAnimTextView = jg5Var.B;
            AppCompatTextView appCompatTextView2 = jg5Var.x;
            TextView textView = jg5Var.y;
            LinearLayout linearLayout = jg5Var.t;
            final NewVipListView newVipListView = this.a;
            Lazy lazy = mhb.a;
            sq4 sq4VarA = mhb.a(vipSkuDetail.getVipCategory());
            NewVipListView.d(newVipListView, jg5Var, sq4VarA);
            String vipTitle = vipSkuDetail.getVipTitle();
            String str = "";
            if (vipTitle == null) {
                vipTitle = "";
            }
            appCompatTextView.setText(vipTitle);
            try {
                if (!ji1.x() || (text = appCompatTextView.getText()) == null || (string = text.toString()) == null || string.length() <= 0) {
                    i2 = 8388611;
                } else {
                    BidiFormatter bidiFormatter = BidiFormatter.getInstance();
                    CharSequence text2 = appCompatTextView.getText();
                    if (bidiFormatter.isRtl(text2 != null ? text2.toString() : null)) {
                        i2 = 8388611;
                    } else {
                        i2 = 8388613;
                    }
                }
                appCompatTextView.setGravity(i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
            String vipSubtitle = vipSkuDetail.getVipSubtitle();
            if (vipSubtitle == null || vipSubtitle.length() == 0) {
                constraintLayout2 = constraintLayout2;
                constraintLayout3 = constraintLayout3;
                appCompatTextView2.getClass();
                appCompatTextView2.setVisibility(8);
            } else {
                appCompatTextView2.getClass();
                appCompatTextView2.setVisibility(0);
                String vipSubtitle2 = vipSkuDetail.getVipSubtitle();
                Lazy lazy2 = qy9.a;
                if (vipSubtitle2 == null) {
                    vipSubtitle2 = "";
                }
                String vipSubtitle3 = vipSkuDetail.getVipSubtitle();
                if (vipSubtitle3 != null) {
                    str = vipSubtitle3;
                }
                if (StringsKt.M(str, newVipListView.f2218i, false)) {
                    String strM = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
                    if (strM == null) {
                        strM = "$ " + vipSkuDetail.getPromotion_price();
                    }
                    vipSubtitle2 = d.u(vipSubtitle2, newVipListView.f2218i, strM, false);
                }
                String vipSubtitle4 = vipSkuDetail.getVipSubtitle();
                if (StringsKt.M(vipSubtitle4 == null ? "" : vipSubtitle4, newVipListView.j, false)) {
                    String strM2 = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
                    if (strM2 == null) {
                        strM2 = "$ " + vipSkuDetail.getPrice();
                    }
                    vipSubtitle2 = d.u(vipSubtitle2, newVipListView.j, strM2, false);
                }
                appCompatTextView2.setText(vipSubtitle2);
            }
            priceAnimTextView.setVisibility(0);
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
                priceAnimTextView.i(strM4, vipSkuDetail.getPriceChangeAnimate());
                obliqueLineTextView.getClass();
                obliqueLineTextView.setVisibility(0);
                obliqueLineTextView.setText(strM3);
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
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            countDownText.setText(strF);
                            ds5 mLifecycleOwner = getMLifecycleOwner();
                            if (mLifecycleOwner != null) {
                                p.a.b(countDownText.hashCode(), mLifecycleOwner, new ks6(jg5Var, 11));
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
                    if (mark2 == null || mark2.length() <= 0 || !StringsKt.M(vipSkuDetail.getMark(), newVipListView.k, false)) {
                        view.getClass();
                        view.setVisibility(8);
                        textView.getClass();
                        textView.setVisibility(8);
                    } else {
                        try {
                            textView.setText(d.u(vipSkuDetail.getMark(), newVipListView.k, String.valueOf(vipSkuDetail.getRealRate()), false));
                            textView.setVisibility(0);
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
                if (vipSkuDetail.getVipCategory() != 2) {
                    final int i3 = 0;
                    Runnable runnable = new Runnable() { // from class: h57
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i3;
                            NewVipListView newVipListView2 = newVipListView;
                            jg5 jg5Var2 = jg5Var;
                            switch (i4) {
                                case 0:
                                    View view2 = jg5Var2.D;
                                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                    ConstraintLayout constraintLayout4 = jg5Var2.r;
                                    layoutParams.height = constraintLayout4.getHeight();
                                    view2.setLayoutParams(layoutParams);
                                    view2.setTag("discount");
                                    int width = constraintLayout4.getWidth();
                                    int i5 = NewVipListView.q;
                                    newVipListView2.g(width, view2);
                                    break;
                                default:
                                    View view3 = jg5Var2.D;
                                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                                    ConstraintLayout constraintLayout5 = jg5Var2.r;
                                    layoutParams2.height = constraintLayout5.getHeight();
                                    view3.setLayoutParams(layoutParams2);
                                    view3.setTag("un_discount");
                                    int width2 = constraintLayout5.getWidth();
                                    int i6 = NewVipListView.q;
                                    newVipListView2.g(width2, view3);
                                    break;
                            }
                        }
                    };
                    constraintLayout = constraintLayout3;
                    constraintLayout.post(runnable);
                } else {
                    constraintLayout = constraintLayout3;
                    newVipListView.i();
                }
            } else {
                constraintLayout = constraintLayout3;
                obliqueLineTextView.getClass();
                obliqueLineTextView.setVisibility(8);
                countDownText.getClass();
                countDownText.setVisibility(8);
                priceAnimTextView.i(strM3, vipSkuDetail.getPriceChangeAnimate());
                String mark3 = vipSkuDetail.getMark();
                if (mark3 == null || mark3.length() <= 0) {
                    linearLayout.getClass();
                    linearLayout.setVisibility(8);
                } else {
                    linearLayout.getClass();
                    linearLayout.setVisibility(0);
                    linearLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
                    textView.getClass();
                    textView.setVisibility(0);
                    view.getClass();
                    view.setVisibility(8);
                    textView.setText(vipSkuDetail.getMark());
                }
                if (vipSkuDetail.getVipCategory() != 2) {
                    final int i4 = 1;
                    constraintLayout.post(new Runnable() { // from class: h57
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i4;
                            NewVipListView newVipListView2 = newVipListView;
                            jg5 jg5Var2 = jg5Var;
                            switch (i5) {
                                case 0:
                                    View view2 = jg5Var2.D;
                                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                    ConstraintLayout constraintLayout4 = jg5Var2.r;
                                    layoutParams.height = constraintLayout4.getHeight();
                                    view2.setLayoutParams(layoutParams);
                                    view2.setTag("discount");
                                    int width = constraintLayout4.getWidth();
                                    int i6 = NewVipListView.q;
                                    newVipListView2.g(width, view2);
                                    break;
                                default:
                                    View view3 = jg5Var2.D;
                                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                                    ConstraintLayout constraintLayout5 = jg5Var2.r;
                                    layoutParams2.height = constraintLayout5.getHeight();
                                    view3.setLayoutParams(layoutParams2);
                                    view3.setTag("un_discount");
                                    int width2 = constraintLayout5.getWidth();
                                    int i7 = NewVipListView.q;
                                    newVipListView2.g(width2, view3);
                                    break;
                            }
                        }
                    });
                } else {
                    newVipListView.i();
                }
            }
            goa.n(new r55(21, newVipListView, vipSkuDetail), constraintLayout);
            q adapter = jg5Var.v.getAdapter();
            f57 f57Var = adapter instanceof f57 ? (f57) adapter : null;
            if (f57Var != null) {
                VipBenefit vipBenefits = vipSkuDetail.getVipBenefits();
                List<VipBenefitsList> list = vipBenefits != null ? vipBenefits.getList() : null;
                List<VipBenefitsList> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    ConstraintLayout constraintLayout4 = constraintLayout2;
                    constraintLayout4.getClass();
                    constraintLayout4.setVisibility(8);
                } else {
                    constraintLayout2.setBackground(sq4VarA.m());
                    f57Var.f2740i = sq4VarA;
                    f57Var.setItems(list);
                    f57Var.notifyItemRangeChanged(0, f57Var.getItems().size());
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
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
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        w7b dataBinding = holderOnCreateViewHolder.getDataBinding();
        if (dataBinding instanceof jg5) {
            jg5 jg5Var = (jg5) dataBinding;
            NoTouchRecyclerView noTouchRecyclerView = jg5Var.v;
            ConstraintLayout constraintLayout = jg5Var.r;
            constraintLayout.getClass();
            u8b.r(goa.e(4.0f), constraintLayout);
            NewVipListView newVipListView = this.a;
            if (newVipListView.getCom.tapjoy.TJAdUnitConstants.String.ORIENTATION java.lang.String() == 0) {
                ViewGroup.LayoutParams layoutParams = jg5Var.d.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.width = goa.e(320.0f);
                }
            }
            PriceAnimTextView priceAnimTextView = jg5Var.B;
            priceAnimTextView.getClass();
            w34.N(priceAnimTextView, null);
            ConstraintLayout constraintLayout2 = jg5Var.q;
            constraintLayout2.getClass();
            constraintLayout2.setVisibility(!Intrinsics.b(newVipListView.getPageName(), "my_vip") ? 0 : 8);
            if (!Intrinsics.b(newVipListView.getPageName(), "my_vip")) {
                Context context = newVipListView.getContext();
                context.getClass();
                noTouchRecyclerView.setLayoutManager(new SafeGridLayoutManager(context, 2));
                e05 it = jg8.j(0, noTouchRecyclerView.getItemDecorationCount()).iterator();
                while (it.c) {
                    noTouchRecyclerView.removeItemDecoration(noTouchRecyclerView.getItemDecorationAt(it.nextInt()));
                }
                noTouchRecyclerView.addItemDecoration(new rl9(goa.e(8.0f), 0, 0, goa.e(5.0f)));
                f57 f57Var = new f57();
                f57Var.register(VipBenefitsList.class, (ItemViewDelegate) new g57(f57Var, xz8.D(newVipListView)));
                noTouchRecyclerView.setAdapter(f57Var);
            }
        }
        return holderOnCreateViewHolder;
    }
}

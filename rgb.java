package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.q;
import com.bumptech.glide.a;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipBenefit;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV2;
import com.newleaf.app.android.victor.player.view.SafeGridLayoutManager;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.NoTouchRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.newleaf.app.android.victor.view.PriceAnimTextView;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;
import java.util.List;
import jp.wasabeef.glide.transformations.CropTransformation;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rgb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ VipListViewV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rgb(VipListViewV2 vipListViewV2, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_vip_subscribe_play_layout_v2_large);
        this.a = vipListViewV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipSkuDetail vipSkuDetail) {
        RoundConstraintLayout roundConstraintLayout;
        final VipListViewV2 vipListViewV2;
        String mark;
        holder.getClass();
        vipSkuDetail.getClass();
        super.onBindViewHolder(holder, vipSkuDetail);
        final kg5 kg5Var = (kg5) holder.getDataBinding();
        Lazy lazy = mhb.a;
        sq4 sq4VarA = mhb.a(vipSkuDetail.getVipCategory());
        int i2 = VipListViewV2.p;
        VipListViewV2 vipListViewV3 = this.a;
        vipListViewV3.getClass();
        String str = vipListViewV3.l;
        String str2 = vipListViewV3.k;
        String str3 = vipListViewV3.j;
        RoundConstraintLayout roundConstraintLayout2 = kg5Var.r;
        ConstraintLayout constraintLayout = kg5Var.q;
        AppCompatTextView appCompatTextView = kg5Var.y;
        View view = kg5Var.B;
        PriceAnimTextView priceAnimTextView = kg5Var.A;
        AppCompatTextView appCompatTextView2 = kg5Var.w;
        ObliqueLineTextView obliqueLineTextView = kg5Var.z;
        TextView textView = kg5Var.x;
        CountDownText countDownText = kg5Var.v;
        LinearLayout linearLayout = kg5Var.t;
        roundConstraintLayout2.setBackground(sq4VarA.B());
        ImageView imageView = kg5Var.s;
        imageView.getClass();
        if (!imageView.isLaidOut() || imageView.isLayoutRequested()) {
            imageView.addOnLayoutChangeListener(new qn7(kg5Var, sq4VarA, 1));
        } else {
            int measuredWidth = imageView.getMeasuredWidth();
            int measuredHeight = imageView.getMeasuredHeight();
            Drawable drawableI = sq4VarA.i();
            int intrinsicWidth = drawableI.getIntrinsicWidth();
            ((wu8) a.e(imageView).n(drawableI).B(new CropTransformation(intrinsicWidth, (measuredHeight * intrinsicWidth) / measuredWidth, CropTransformation.CropType.TOP))).M(imageView);
        }
        appCompatTextView.setTextColor(sq4VarA.k());
        priceAnimTextView.setTextColor(sq4VarA.k());
        obliqueLineTextView.setTextColor(sq4VarA.r());
        appCompatTextView2.setTextColor(sq4VarA.r());
        String vipTitle = vipSkuDetail.getVipTitle();
        if (vipTitle == null) {
            vipTitle = "";
        }
        appCompatTextView.setText(vipTitle);
        String vipSubtitle = vipSkuDetail.getVipSubtitle();
        final int i3 = 0;
        if (vipSubtitle == null || vipSubtitle.length() == 0) {
            appCompatTextView2.setVisibility(8);
        } else {
            appCompatTextView2.setVisibility(0);
            String vipSubtitle2 = vipSkuDetail.getVipSubtitle();
            Lazy lazy2 = qy9.a;
            if (vipSubtitle2 == null) {
                vipSubtitle2 = "";
            }
            String vipSubtitle3 = vipSkuDetail.getVipSubtitle();
            if (vipSubtitle3 == null) {
                vipSubtitle3 = "";
            }
            if (StringsKt.M(vipSubtitle3, str3, false)) {
                String strM = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
                if (strM == null) {
                    strM = jl5.h("$ ", vipSkuDetail.getPromotion_price());
                }
                vipSubtitle2 = d.u(vipSubtitle2, str3, mq5.u(strM), false);
            }
            String vipSubtitle4 = vipSkuDetail.getVipSubtitle();
            if (vipSubtitle4 == null) {
                vipSubtitle4 = "";
            }
            if (StringsKt.M(vipSubtitle4, str2, false)) {
                String strM2 = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
                if (strM2 == null) {
                    strM2 = jl5.h("$ ", vipSkuDetail.getPrice());
                }
                vipSubtitle2 = d.u(vipSubtitle2, str2, mq5.u(strM2), false);
            }
            appCompatTextView2.setText(vipSubtitle2);
            appCompatTextView2.getClass();
            lb0.d(appCompatTextView2, 10.0f, 5.0f, 2);
        }
        b bVar = na4.a;
        String strM3 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
        if (strM3 == null) {
            strM3 = jl5.h("$ ", vipSkuDetail.getPrice());
        }
        String strU = mq5.u(strM3);
        if (vipSkuDetail.getDiscount_off() > 0) {
            String strM4 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
            if (strM4 == null) {
                strM4 = jl5.h("$ ", vipSkuDetail.getPromotion_price());
            }
            priceAnimTextView.i(mq5.u(strM4), vipSkuDetail.getPriceChangeAnimate());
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
                        countDownText.setText(strF);
                        ds5 mLifecycleOwner = getMLifecycleOwner();
                        if (mLifecycleOwner != null) {
                            p.a.b(countDownText.hashCode(), mLifecycleOwner, new mn7(kg5Var, 1));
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
                if (mark2 == null || mark2.length() <= 0 || !StringsKt.M(vipSkuDetail.getMark(), str, false)) {
                    view.getClass();
                    view.setVisibility(8);
                    textView.getClass();
                    textView.setVisibility(8);
                } else {
                    try {
                        textView.setText(d.u(vipSkuDetail.getMark(), str, String.valueOf(vipSkuDetail.getRealRate()), false));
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
                vipListViewV2 = vipListViewV3;
                roundConstraintLayout = roundConstraintLayout2;
                roundConstraintLayout.post(new Runnable() { // from class: qgb
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i3;
                        VipListViewV2 vipListViewV4 = vipListViewV2;
                        kg5 kg5Var2 = kg5Var;
                        switch (i4) {
                            case 0:
                                View view2 = kg5Var2.C;
                                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                RoundConstraintLayout roundConstraintLayout3 = kg5Var2.r;
                                layoutParams.height = roundConstraintLayout3.getHeight();
                                view2.setLayoutParams(layoutParams);
                                view2.setTag("discount");
                                int width = roundConstraintLayout3.getWidth();
                                int i5 = VipListViewV2.p;
                                vipListViewV4.f(width, view2);
                                break;
                            default:
                                View view3 = kg5Var2.C;
                                ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                                RoundConstraintLayout roundConstraintLayout4 = kg5Var2.r;
                                layoutParams2.height = roundConstraintLayout4.getHeight();
                                view3.setLayoutParams(layoutParams2);
                                view3.setTag("un_discount");
                                int width2 = roundConstraintLayout4.getWidth();
                                int i6 = VipListViewV2.p;
                                vipListViewV4.f(width2, view3);
                                break;
                        }
                    }
                });
            } else {
                roundConstraintLayout = roundConstraintLayout2;
                vipListViewV2 = vipListViewV3;
                vipListViewV2.h();
            }
        } else {
            roundConstraintLayout = roundConstraintLayout2;
            vipListViewV2 = vipListViewV3;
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
                textView.setVisibility(0);
                view.getClass();
                view.setVisibility(8);
                textView.setText(vipSkuDetail.getMark());
            }
            if (getPosition(holder) == 0) {
                final int i4 = 1;
                roundConstraintLayout.post(new Runnable() { // from class: qgb
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5 = i4;
                        VipListViewV2 vipListViewV4 = vipListViewV2;
                        kg5 kg5Var2 = kg5Var;
                        switch (i5) {
                            case 0:
                                View view2 = kg5Var2.C;
                                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                RoundConstraintLayout roundConstraintLayout3 = kg5Var2.r;
                                layoutParams.height = roundConstraintLayout3.getHeight();
                                view2.setLayoutParams(layoutParams);
                                view2.setTag("discount");
                                int width = roundConstraintLayout3.getWidth();
                                int i6 = VipListViewV2.p;
                                vipListViewV4.f(width, view2);
                                break;
                            default:
                                View view3 = kg5Var2.C;
                                ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                                RoundConstraintLayout roundConstraintLayout4 = kg5Var2.r;
                                layoutParams2.height = roundConstraintLayout4.getHeight();
                                view3.setLayoutParams(layoutParams2);
                                view3.setTag("un_discount");
                                int width2 = roundConstraintLayout4.getWidth();
                                int i7 = VipListViewV2.p;
                                vipListViewV4.f(width2, view3);
                                break;
                        }
                    }
                });
            } else {
                vipListViewV2.h();
            }
        }
        goa.n(new vr9(13, vipListViewV2, vipSkuDetail), roundConstraintLayout);
        q adapter = kg5Var.u.getAdapter();
        ogb ogbVar = adapter instanceof ogb ? (ogb) adapter : null;
        if (ogbVar != null) {
            VipBenefit vipBenefits = vipSkuDetail.getVipBenefits();
            List<VipBenefitsList> list = vipBenefits != null ? vipBenefits.getList() : null;
            List<VipBenefitsList> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                constraintLayout.getClass();
                constraintLayout.setVisibility(8);
                return;
            }
            constraintLayout.setBackground(sq4VarA.m());
            ogbVar.f3811i = sq4VarA;
            if (list.size() > 2) {
                list = list.subList(0, 2);
            }
            ogbVar.setItems(list);
            ogbVar.notifyItemRangeChanged(0, ogbVar.getItems().size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ConstraintLayout constraintLayout = ((kg5) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        VipListViewV2 vipListViewV2 = this.a;
        constraintLayout.setVisibility(!Intrinsics.b(vipListViewV2.getPageName(), "my_vip") ? 0 : 8);
        if (!Intrinsics.b(vipListViewV2.getPageName(), "my_vip")) {
            kg5 kg5Var = (kg5) holderOnCreateViewHolder.getDataBinding();
            NoTouchRecyclerView noTouchRecyclerView = kg5Var.u;
            Context context = vipListViewV2.getContext();
            context.getClass();
            noTouchRecyclerView.setLayoutManager(new SafeGridLayoutManager(context, 2));
            NoTouchRecyclerView noTouchRecyclerView2 = kg5Var.u;
            e05 it = jg8.j(0, noTouchRecyclerView2.getItemDecorationCount()).iterator();
            while (it.c) {
                noTouchRecyclerView2.removeItemDecoration(noTouchRecyclerView2.getItemDecorationAt(it.nextInt()));
            }
            noTouchRecyclerView2.addItemDecoration(new rl9(goa.e(8.0f), 0, 0, goa.e(5.0f)));
            ogb ogbVar = new ogb();
            ogbVar.register(VipBenefitsList.class, (ItemViewDelegate) new pgb(ogbVar, xz8.D(vipListViewV2)));
            noTouchRecyclerView2.setAdapter(ogbVar);
        }
        return holderOnCreateViewHolder;
    }
}

package com.newleaf.app.android.victor.vip.v2;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import com.tapjoy.TJAdUnitConstants;
import defpackage.cd1;
import defpackage.do3;
import defpackage.goa;
import defpackage.ldb;
import defpackage.nd5;
import defpackage.oz;
import defpackage.p25;
import defpackage.pq1;
import defpackage.tx1;
import defpackage.ux1;
import defpackage.w34;
import defpackage.wx1;
import defpackage.z02;
import defpackage.z69;
import defpackage.zo0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/vip/v2/ResumeSubscriptionModuleView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", TJAdUnitConstants.String.HEIGHT, "", "setActionCouponHeight", "(I)V", "paddingTop", "setTitleTopPadding", "", TJAdUnitConstants.String.VISIBLE, "setTitleVisible", "(Z)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ResumeSubscriptionModuleView extends FrameLayout {
    public static final /* synthetic */ int d = 0;
    public final ldb a;
    public final ArrayList b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResumeSubscriptionModuleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i3 = ldb.t;
        ldb ldbVar = (ldb) z02.c(layoutInflaterFrom, R.layout.view_resume_subscription_module, this, true);
        ldbVar.getClass();
        this.a = ldbVar;
        this.b = new ArrayList();
        this.c = goa.e(121.0f);
    }

    public final void a() {
        AppCompatTextView appCompatTextView = this.a.s;
        appCompatTextView.getClass();
        w34.J(appCompatTextView, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
    }

    public final void b(nd5 nd5Var, boolean z) {
        ConstraintLayout constraintLayout = nd5Var.r;
        AppCompatTextView appCompatTextView = nd5Var.t;
        AppCompatTextView appCompatTextView2 = nd5Var.u;
        ArrayList arrayListK = z ? cd1.k(new tx1(Color.parseColor("#885337"), 0.0f), new tx1(Color.parseColor("#2A1304"), 1.0f)) : cd1.k(new tx1(Color.parseColor("#3E2012"), 0.0f));
        CustomBackgroundLinearDrawable2$Angle customBackgroundLinearDrawable2$Angle = CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM;
        constraintLayout.setBackground(new wx1(cd1.k(new ux1(arrayListK, customBackgroundLinearDrawable2$Angle)), z69.a(4.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_ALL, z ? new ux1(cd1.k(new tx1(Color.parseColor("#FFECC5"), 0.0f)), customBackgroundLinearDrawable2$Angle) : null, z ? z69.a(1.0f) : 0.0f, 32));
        AppCompatTextView appCompatTextView3 = nd5Var.w;
        if (z) {
            appCompatTextView3.setTextColor(Color.parseColor("#FFFFFFFF"));
            appCompatTextView2.setTextColor(Color.parseColor("#FFFFF4E5"));
            appCompatTextView.setTextColor(Color.parseColor("#B3FFF4E5"));
        } else {
            appCompatTextView3.setTextColor(pq1.getColor(getContext(), R.color.texticon_primary));
            appCompatTextView2.setTextColor(pq1.getColor(getContext(), R.color.texticon_primary));
            appCompatTextView.setTextColor(pq1.getColor(getContext(), R.color.texticon_tertiary));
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
    public final void c(List list, boolean z, SubscriptionCouponInfo subscriptionCouponInfo, Function1 function1) {
        char c;
        boolean z2;
        ArrayList arrayList;
        List list2 = list == null ? EmptyList.INSTANCE : list;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (((SubscriptionCouponInfo) obj).getType() == 2) {
                arrayList2.add(obj);
            }
        }
        boolean z3 = false;
        setVisibility(!arrayList2.isEmpty() ? 0 : 8);
        ldb ldbVar = this.a;
        LinearLayout linearLayout = ldbVar.q;
        LinearLayout linearLayout2 = ldbVar.q;
        linearLayout.removeAllViews();
        ArrayList arrayList3 = this.b;
        arrayList3.clear();
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            int i4 = i3 + 1;
            int i5 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            SubscriptionCouponInfo subscriptionCouponInfo2 = (SubscriptionCouponInfo) obj2;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            int i6 = nd5.x;
            nd5 nd5Var = (nd5) z02.c(layoutInflaterFrom, R.layout.item_resume_subscription_coupon, linearLayout2, z3);
            nd5Var.getClass();
            boolean zB = Intrinsics.b(subscriptionCouponInfo2, subscriptionCouponInfo);
            AppCompatTextView appCompatTextView = nd5Var.w;
            View view = nd5Var.d;
            ConstraintLayout constraintLayout = nd5Var.r;
            ArrayList arrayList4 = arrayList2;
            AppCompatTextView appCompatTextView2 = nd5Var.v;
            int i7 = size;
            AppCompatTextView appCompatTextView3 = nd5Var.q;
            int i8 = i2;
            AppCompatTextView appCompatTextView4 = nd5Var.u;
            AppCompatTextView appCompatTextView5 = nd5Var.t;
            String discount_text = subscriptionCouponInfo2.getDiscount_text();
            String str = (discount_text == null || StringsKt.V(discount_text)) ? null : discount_text;
            String promotion_text = subscriptionCouponInfo2.getPromotion_text();
            CharSequence charSequenceU = CollectionsKt.U(oz.v(new String[]{str, (promotion_text == null || StringsKt.V(promotion_text)) ? null : promotion_text}), " ", null, null, null, 62);
            if (StringsKt.V(charSequenceU) && (charSequenceU = subscriptionCouponInfo2.getVip_text()) == null) {
                charSequenceU = "";
            }
            if (!z && str != null) {
                String str2 = str;
                SpannableString spannableString = new SpannableString(charSequenceU);
                spannableString.setSpan(new ForegroundColorSpan(pq1.getColor(getContext(), R.color.texticon_yellow_normal)), 0, str2.length(), 33);
                charSequenceU = spannableString;
            }
            appCompatTextView.setText(charSequenceU);
            appCompatTextView2.setText(subscriptionCouponInfo2.getAmount_desc());
            String strI = do3.i(subscriptionCouponInfo2.getCurrency_symbol(), subscriptionCouponInfo2.getDiscount_amount());
            String str3 = subscriptionCouponInfo2.getCurrency_symbol() + subscriptionCouponInfo2.getAmount();
            appCompatTextView4.setText(strI);
            if (z) {
                appCompatTextView5.setPaintFlags(appCompatTextView5.getPaintFlags() | 16);
                appCompatTextView5.setText(str3);
                appCompatTextView3.setBackground(new wx1(cd1.k(new ux1(cd1.k(new tx1(Color.parseColor("#412F1F"), 0.0f), new tx1(Color.parseColor("#261B0F"), 0.75f)), CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM)), z69.a(4.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_ALL, null, 0.0f, 56));
                appCompatTextView3.setOnClickListener(new zo0(8, function1, subscriptionCouponInfo2));
                c = 2;
                z2 = false;
            } else {
                appCompatTextView3.getClass();
                appCompatTextView3.setVisibility(8);
                ImageView imageView = nd5Var.s;
                imageView.getClass();
                imageView.setVisibility(0);
                appCompatTextView2.setVisibility(8);
                constraintLayout.setPadding(goa.e(16.0f), 0, goa.e(16.0f), 0);
                appCompatTextView5.setPaintFlags(appCompatTextView5.getPaintFlags() & (-17));
                appCompatTextView5.setText(String.valueOf(subscriptionCouponInfo2.getAmount_desc()));
                appCompatTextView.setTextAppearance(R.style.body_bold);
                appCompatTextView4.setTextAppearance(R.style.rs_body_semibold);
                appCompatTextView5.setTextAppearance(R.style.rs_caption_regular);
                ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
                    layoutParams2.setMarginEnd(goa.e(8.0f));
                    layoutParams2.u = R.id.price_details_start_barrier;
                    layoutParams2.f198i = 0;
                    layoutParams2.l = 0;
                    layoutParams2.E = 0.0f;
                    layoutParams2.F = 0.5f;
                    appCompatTextView.setLayoutParams(layoutParams2);
                }
                c = 2;
                appCompatTextView.setMaxLines(2);
                ViewGroup.LayoutParams layoutParams3 = appCompatTextView4.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.f198i = 0;
                    layoutParams4.k = R.id.tv_original_price;
                    layoutParams4.K = 2;
                    appCompatTextView4.setLayoutParams(layoutParams4);
                }
                ViewGroup.LayoutParams layoutParams5 = appCompatTextView5.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams6 = layoutParams5 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    layoutParams6.j = R.id.tv_price;
                    z2 = false;
                    layoutParams6.l = 0;
                    appCompatTextView5.setLayoutParams(layoutParams6);
                } else {
                    z2 = false;
                }
                b(nd5Var, zB);
                constraintLayout.setOnClickListener(new p25(this, 3, subscriptionCouponInfo2, function1));
            }
            ViewGroup.LayoutParams layoutParams7 = view.getLayoutParams();
            LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams8 != null) {
                layoutParams8.width = -1;
                layoutParams8.height = z ? this.c : goa.e(65.0f);
                if (i8 > 0) {
                    layoutParams8.topMargin = goa.e(8.0f);
                }
            }
            if (z) {
                arrayList = arrayList3;
            } else {
                arrayList = arrayList3;
                arrayList.add(new Pair(subscriptionCouponInfo2, nd5Var));
            }
            linearLayout2 = linearLayout2;
            linearLayout2.addView(view);
            arrayList3 = arrayList;
            z3 = z2;
            size = i7;
            i3 = i4;
            i2 = i5;
            arrayList2 = arrayList4;
        }
    }

    public final void d(SubscriptionCouponInfo subscriptionCouponInfo) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Pair pair = (Pair) obj;
            SubscriptionCouponInfo subscriptionCouponInfo2 = (SubscriptionCouponInfo) pair.component1();
            nd5 nd5Var = (nd5) pair.component2();
            b(nd5Var, Intrinsics.b(subscriptionCouponInfo2, subscriptionCouponInfo));
            View view = nd5Var.d;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = goa.e(65.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    public final void setActionCouponHeight(int height) {
        this.c = height;
        ldb ldbVar = this.a;
        int childCount = ldbVar.q.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ldbVar.q.getChildAt(i2);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.height = height;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void setTitleTopPadding(int paddingTop) {
        ldb ldbVar = this.a;
        AppCompatTextView appCompatTextView = ldbVar.s;
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), paddingTop, ldbVar.s.getPaddingRight(), ldbVar.s.getPaddingBottom());
    }

    public final void setTitleVisible(boolean visible) {
        ldb ldbVar = this.a;
        AppCompatTextView appCompatTextView = ldbVar.s;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(visible ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = ldbVar.q.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = visible ? goa.e(12.0f) : 0;
            ldbVar.q.setLayoutParams(layoutParams2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResumeSubscriptionModuleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResumeSubscriptionModuleView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ResumeSubscriptionModuleView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}

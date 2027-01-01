package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fd8 extends QuickMultiTypeViewHolder2 {
    public final String a;
    public final Function0 b;

    public fd8(ds5 ds5Var, String str, Function0 function0) {
        super(ds5Var, 4, R.layout.item_push_permission_layout);
        this.a = str;
        this.b = function0;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x020e A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ed8 ed8Var) {
        ViewGroup.LayoutParams layoutParams;
        String string;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        holder.getClass();
        ed8Var.getClass();
        jd5 jd5Var = (jd5) holder.getDataBinding();
        ConstraintLayout constraintLayout = jd5Var.q;
        AppCompatTextView appCompatTextView = jd5Var.r;
        AppCompatTextView appCompatTextView2 = jd5Var.s;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(goa.e(4.0f));
        String str = this.a;
        int iHashCode = str.hashCode();
        String str2 = "#292929";
        if (iHashCode == 419405914) {
            str.equals("scene_coupons");
        } else if (iHashCode == 1730188004 ? str.equals("scene_coins_history") : iHashCode == 2004767458 && str.equals("scene_coins_validity")) {
            str2 = "#141414";
        }
        gradientDrawable.setColor(Color.parseColor(str2));
        constraintLayout.setBackground(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(goa.e(4.0f));
        gradientDrawable2.setColor(Color.parseColor("#E52E2E"));
        appCompatTextView.setBackground(gradientDrawable2);
        if (str.equals("scene_coins_history")) {
            constraintLayout.getClass();
            ViewGroup.LayoutParams layoutParams4 = constraintLayout.getLayoutParams();
            if (!(layoutParams4 instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams4 = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(uo5.b(16));
                marginLayoutParams.setMarginStart(uo5.b(16));
                layoutParams2 = marginLayoutParams;
            } else {
                ViewGroup.LayoutParams layoutParams5 = constraintLayout.getLayoutParams();
                int i2 = layoutParams5 != null ? layoutParams5.width : 0;
                ViewGroup.LayoutParams layoutParams6 = constraintLayout.getLayoutParams();
                Object[] objArr = {new ViewGroup.LayoutParams(i2, layoutParams6 != null ? layoutParams6.height : 0)};
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(objArr[0].getClass());
                Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
                Object objC = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)), true, objArr, 1);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) objC;
                marginLayoutParams2.setMarginEnd(uo5.b(16));
                marginLayoutParams2.setMarginStart(uo5.b(16));
                layoutParams2 = (ViewGroup.LayoutParams) objC;
            }
            constraintLayout.setLayoutParams(layoutParams2);
            ViewGroup.LayoutParams layoutParams7 = constraintLayout.getLayoutParams();
            if (!(layoutParams7 instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams7 = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams7;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = uo5.b(16);
                layoutParams3 = marginLayoutParams3;
            } else {
                ViewGroup.LayoutParams layoutParams8 = constraintLayout.getLayoutParams();
                int i3 = layoutParams8 != null ? layoutParams8.width : 0;
                ViewGroup.LayoutParams layoutParams9 = constraintLayout.getLayoutParams();
                Object[] objArr2 = {new ViewGroup.LayoutParams(i3, layoutParams9 != null ? layoutParams9.height : 0)};
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(objArr2[0].getClass());
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Object objC2 = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length)), true, objArr2, 1);
                ((ViewGroup.MarginLayoutParams) objC2).topMargin = uo5.b(16);
                layoutParams3 = (ViewGroup.LayoutParams) objC2;
            }
            constraintLayout.setLayoutParams(layoutParams3);
        } else if (str.equals("scene_coins_validity")) {
            constraintLayout.getClass();
            ViewGroup.LayoutParams layoutParams10 = constraintLayout.getLayoutParams();
            if (!(layoutParams10 instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams10 = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams10;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.bottomMargin = uo5.b(16);
                layoutParams = marginLayoutParams4;
            } else {
                ViewGroup.LayoutParams layoutParams11 = constraintLayout.getLayoutParams();
                int i4 = layoutParams11 != null ? layoutParams11.width : 0;
                ViewGroup.LayoutParams layoutParams12 = constraintLayout.getLayoutParams();
                Object[] objArr3 = {new ViewGroup.LayoutParams(i4, layoutParams12 != null ? layoutParams12.height : 0)};
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add(objArr3[0].getClass());
                Class[] clsArr3 = (Class[]) arrayList3.toArray(new Class[0]);
                Object objC3 = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr3, clsArr3.length)), true, objArr3, 1);
                ((ViewGroup.MarginLayoutParams) objC3).bottomMargin = uo5.b(16);
                layoutParams = (ViewGroup.LayoutParams) objC3;
            }
            constraintLayout.setLayoutParams(layoutParams);
        }
        int iHashCode2 = str.hashCode();
        if (iHashCode2 != 419405914) {
            if (iHashCode2 != 1730188004) {
                if (iHashCode2 == 2004767458 && !str.equals("scene_coins_validity")) {
                    string = appCompatTextView2.getContext().getString(R.string.urn_on_notifications_to_claim_your_coins);
                } else {
                    string = appCompatTextView2.getContext().getString(R.string.urn_on_notifications_to_claim_your_coins);
                }
            } else if (str.equals("scene_coins_history")) {
                string = appCompatTextView2.getContext().getString(R.string.urn_on_notifications_to_claim_your_coins);
            } else {
                string = appCompatTextView2.getContext().getString(R.string.urn_on_notifications_to_claim_your_coins);
            }
        } else if (str.equals("scene_coupons")) {
            string = appCompatTextView2.getContext().getString(R.string.coupons_expiring_soon_turn_on_notifications);
        } else {
            string = appCompatTextView2.getContext().getString(R.string.urn_on_notifications_to_claim_your_coins);
        }
        appCompatTextView2.setText(string);
        goa.n(new u58(this, 5), appCompatTextView);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        lt8.a.N0("show");
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }
}

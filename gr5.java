package defpackage;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.library.bean.LibraryVipSubBean;
import com.newleaf.app.android.victor.library.bean.VipSubCfg;
import com.newleaf.app.android.victor.library.fragment.LibraryFragment;
import com.newleaf.app.android.victor.paylib.iap.b;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gr5 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ LibraryFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr5(LibraryFragment libraryFragment) {
        super(libraryFragment, 4, R.layout.item_library_vip_sub);
        this.a = libraryFragment;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007a A[PHI: r5
      0x007a: PHI (r5v5 java.lang.String) = (r5v2 java.lang.String), (r5v13 java.lang.String) binds: [B:32:0x0092, B:19:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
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
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, LibraryVipSubBean libraryVipSubBean) {
        CharSequence perkPromotionText;
        String strM;
        String strH;
        holder.getClass();
        libraryVipSubBean.getClass();
        VipSubCfg data = libraryVipSubBean.getData();
        w7b dataBinding = holder.getDataBinding();
        va5 va5Var = dataBinding instanceof va5 ? (va5) dataBinding : null;
        if (va5Var != null) {
            AppCompatTextView appCompatTextView = va5Var.r;
            String perkPromotionText2 = data.getPerkPromotionText();
            if (perkPromotionText2 == null || perkPromotionText2.length() == 0) {
                perkPromotionText = null;
            } else {
                VipSkuDetail product = data.getProduct();
                if (data.getSubStatus() == 1) {
                    if (data.isVipRenew() == 0) {
                        strH = String.valueOf(data.getNumberTime());
                    } else if (product != null) {
                        strM = b.n(na4.a, product.getProduct_id(), null, product.getIdentifier(), 10);
                        if (strM == null) {
                            String promotion_price = product.getPromotion_price();
                            strH = jl5.h("$", (promotion_price == null || promotion_price.length() == 0) ? product.getPrice() : product.getPromotion_price());
                        } else {
                            strH = strM;
                        }
                    } else {
                        strH = "";
                    }
                } else if (product != null) {
                    strM = na4.a.m(product.getProduct_id(), product.getBasePlanId(), product.getIdentifier(), false);
                    if (strM == null) {
                        String promotion_price2 = product.getPromotion_price();
                        strH = jl5.h("$", (promotion_price2 == null || promotion_price2.length() == 0) ? product.getPrice() : product.getPromotion_price());
                    } else {
                        strH = strM;
                    }
                } else {
                    strH = "";
                }
                try {
                    perkPromotionText = StringsKt.M(data.getPerkPromotionText(), "-F_P-", false) ? d.u(data.getPerkPromotionText(), "-F_P-", strH, false) : data.getPerkPromotionText();
                    int iT = StringsKt.T(perkPromotionText, strH, 0, false, 6);
                    int length = strH.length();
                    if (iT != -1) {
                        IntRange intRange = new IntRange(iT, length + iT, 1);
                        SpannableString spannableString = new SpannableString(perkPromotionText);
                        spannableString.setSpan(new StyleSpan(1), iT, intRange.b, 17);
                        perkPromotionText = spannableString;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    perkPromotionText = data.getPerkPromotionText();
                }
            }
            appCompatTextView.setText(perkPromotionText != null ? perkPromotionText : "");
            if (ji1.x()) {
                va5Var.q.setScaleX(-1.0f);
                va5Var.t.setScaleX(-1.0f);
            }
            goa.n(new dr5(this.a, 4), va5Var.d);
            lt8.a.j1("appEntry_show", "library_main", null);
        }
    }
}

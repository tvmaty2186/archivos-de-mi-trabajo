package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.vote.VoteEntranceView;
import com.newleaf.app.android.victor.library.bean.VipSubCfg;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LibraryHistoryRecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kt6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MyListFragment b;

    public /* synthetic */ kt6(MyListFragment myListFragment, int i2) {
        this.a = i2;
        this.b = myListFragment;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0110 A[PHI: r10
      0x0110: PHI (r10v6 java.lang.String) = (r10v3 java.lang.String), (r10v13 java.lang.String) binds: [B:46:0x0128, B:33:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentActivity activity;
        CharSequence perkPromotionText;
        String strM;
        String price;
        String strH;
        int i2 = this.a;
        int i3 = 4;
        int i4 = 0;
        MyListFragment myListFragment = this.b;
        switch (i2) {
            case 0:
                UIStatus uIStatus = (UIStatus) obj;
                if ((uIStatus != null ? pt6.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1) == 1) {
                    ((x04) myListFragment.k()).C.s();
                    ((x04) myListFragment.k()).C.r(true);
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    Context context = myListFragment.getContext();
                    if (context != null && myListFragment.f2106h == null) {
                        myListFragment.f2106h = new xw5(context);
                    }
                    xw5 xw5Var = myListFragment.f2106h;
                    if (xw5Var != null) {
                        xw5Var.show();
                    }
                } else {
                    Context context2 = myListFragment.getContext();
                    if (context2 != null && myListFragment.f2106h == null) {
                        myListFragment.f2106h = new xw5(context2);
                    }
                    xw5 xw5Var2 = myListFragment.f2106h;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                }
                break;
            case 2:
                ((v69) obj).getClass();
                if (!z69.c && ((activity = myListFragment.getActivity()) == null || !u8b.n(activity))) {
                    i3 = 3;
                }
                myListFragment.f2107i = i3;
                try {
                    v layoutManager = ((x04) myListFragment.k()).A.getLayoutManager();
                    GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                    if (gridLayoutManager != null) {
                        gridLayoutManager.I(myListFragment.f2107i);
                    }
                    q adapter = ((x04) myListFragment.k()).A.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                    ((x04) myListFragment.k()).A.post(new lt6(myListFragment, 0));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 3:
                if (((d) myListFragment.l()).s) {
                    ImageView imageView = ((x04) myListFragment.k()).w;
                    imageView.getClass();
                    imageView.setVisibility(8);
                    TextView textView = ((x04) myListFragment.k()).I;
                    textView.getClass();
                    textView.setVisibility(8);
                    ConstraintLayout constraintLayout = ((x04) myListFragment.k()).q;
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(0);
                    LibraryHistoryRecyclerView libraryHistoryRecyclerView = ((x04) myListFragment.k()).z;
                    libraryHistoryRecyclerView.getClass();
                    libraryHistoryRecyclerView.setVisibility(8);
                    TextView textView2 = ((x04) myListFragment.k()).E;
                    textView2.getClass();
                    textView2.setVisibility(8);
                } else {
                    LibraryHistoryRecyclerView libraryHistoryRecyclerView2 = ((x04) myListFragment.k()).z;
                    libraryHistoryRecyclerView2.getClass();
                    libraryHistoryRecyclerView2.setVisibility(0);
                    ConstraintLayout constraintLayout2 = ((x04) myListFragment.k()).q;
                    constraintLayout2.getClass();
                    constraintLayout2.setVisibility(8);
                    if (((d) myListFragment.l()).o.isEmpty()) {
                        ImageView imageView2 = ((x04) myListFragment.k()).w;
                        imageView2.getClass();
                        imageView2.setVisibility(8);
                        TextView textView3 = ((x04) myListFragment.k()).I;
                        textView3.getClass();
                        textView3.setVisibility(8);
                        TextView textView4 = ((x04) myListFragment.k()).E;
                        textView4.getClass();
                        textView4.setVisibility(0);
                    } else {
                        ImageView imageView3 = ((x04) myListFragment.k()).w;
                        imageView3.getClass();
                        imageView3.setVisibility(0);
                        TextView textView5 = ((x04) myListFragment.k()).I;
                        textView5.getClass();
                        textView5.setVisibility(0);
                        TextView textView6 = ((x04) myListFragment.k()).E;
                        textView6.getClass();
                        textView6.setVisibility(8);
                    }
                }
                if (((d) myListFragment.l()).p.isEmpty()) {
                    TextView textView7 = ((x04) myListFragment.k()).s.q;
                    textView7.getClass();
                    textView7.setVisibility(8);
                } else {
                    TextView textView8 = ((x04) myListFragment.k()).s.q;
                    textView8.getClass();
                    textView8.setVisibility(0);
                }
                break;
            case 4:
                ((x04) myListFragment.k()).K.s();
                break;
            case 5:
                Boolean bool = (Boolean) obj;
                SmartRefreshLayout smartRefreshLayout = ((x04) myListFragment.k()).C;
                bool.getClass();
                smartRefreshLayout.A(bool.booleanValue());
                break;
            case 6:
                VipSubCfg vipSubCfg = (VipSubCfg) obj;
                String perkPromotionText2 = vipSubCfg != null ? vipSubCfg.getPerkPromotionText() : null;
                if (perkPromotionText2 == null || perkPromotionText2.length() == 0) {
                    ConstraintLayout constraintLayout3 = ((x04) myListFragment.k()).t;
                    constraintLayout3.getClass();
                    constraintLayout3.setVisibility(8);
                } else {
                    ConstraintLayout constraintLayout4 = ((x04) myListFragment.k()).t;
                    constraintLayout4.getClass();
                    constraintLayout4.setVisibility(0);
                    String perkPromotionText3 = vipSubCfg.getPerkPromotionText();
                    if (perkPromotionText3 == null || perkPromotionText3.length() == 0) {
                        perkPromotionText = null;
                    } else {
                        VipSkuDetail product = vipSubCfg.getProduct();
                        if (vipSubCfg.getSubStatus() == 1) {
                            if (vipSubCfg.isVipRenew() == 0) {
                                strH = String.valueOf(vipSubCfg.getNumberTime());
                            } else if (product != null) {
                                strM = b.n(na4.a, product.getProduct_id(), null, product.getIdentifier(), 10);
                                if (strM == null) {
                                    String promotion_price = product.getPromotion_price();
                                    price = (promotion_price == null || promotion_price.length() == 0) ? product.getPrice() : product.getPromotion_price();
                                    strH = jl5.h("$", price);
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
                                price = (promotion_price2 == null || promotion_price2.length() == 0) ? product.getPrice() : product.getPromotion_price();
                                strH = jl5.h("$", price);
                            } else {
                                strH = strM;
                            }
                        } else {
                            strH = "";
                        }
                        try {
                            perkPromotionText = StringsKt.M(vipSubCfg.getPerkPromotionText(), "-F_P-", false) ? kotlin.text.d.u(vipSubCfg.getPerkPromotionText(), "-F_P-", strH, false) : vipSubCfg.getPerkPromotionText();
                            int iT = StringsKt.T(perkPromotionText, strH, 0, false, 6);
                            int length = strH.length();
                            if (iT != -1) {
                                IntRange intRange = new IntRange(iT, length + iT, 1);
                                SpannableString spannableString = new SpannableString(perkPromotionText);
                                spannableString.setSpan(new StyleSpan(1), iT, intRange.b, 17);
                                perkPromotionText = spannableString;
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            perkPromotionText = vipSubCfg.getPerkPromotionText();
                        }
                    }
                    ((x04) myListFragment.k()).J.setText(perkPromotionText != null ? perkPromotionText : "");
                    if (ji1.x()) {
                        ((x04) myListFragment.k()).v.setScaleX(-1.0f);
                        ((x04) myListFragment.k()).L.setScaleX(-1.0f);
                    }
                    c cVar = lt8.a;
                    c.m0(28, cVar, null, "vip_entry_show", "library_main", null, null);
                    goa.n(new it6(myListFragment, i3), ((x04) myListFragment.k()).t);
                    cVar.j1("appEntry_show", "library_main", null);
                }
                break;
            default:
                VoteNextSeasonBean voteNextSeasonBean = (VoteNextSeasonBean) obj;
                if (voteNextSeasonBean != null) {
                    ConstraintLayout constraintLayout5 = ((x04) myListFragment.k()).t;
                    constraintLayout5.getClass();
                    if (constraintLayout5.getVisibility() == 0) {
                        VoteEntranceView voteEntranceView = ((x04) myListFragment.k()).M;
                        voteEntranceView.getClass();
                        voteEntranceView.setVisibility(8);
                    } else {
                        VoteEntranceView voteEntranceView2 = ((x04) myListFragment.k()).M;
                        voteEntranceView2.getClass();
                        voteEntranceView2.setVisibility(0);
                        ((x04) myListFragment.k()).M.setData(voteNextSeasonBean);
                        c.w(lt8.a, "show", null, "library_main", ji1.D(voteNextSeasonBean), null, null, 0, null, 0, 0, 0, 0, null, null, null, null, null, null, null, 524274);
                        goa.n(new mt6(voteNextSeasonBean, myListFragment, i4), ((x04) myListFragment.k()).M);
                    }
                } else {
                    VoteEntranceView voteEntranceView3 = ((x04) myListFragment.k()).M;
                    voteEntranceView3.getClass();
                    voteEntranceView3.setVisibility(8);
                }
                break;
        }
        return Unit.a;
    }
}

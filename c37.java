package defpackage;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.vote.VoteEntranceView;
import com.newleaf.app.android.victor.library.bean.NewMyListTabInfo;
import com.newleaf.app.android.victor.library.bean.VipSubCfg;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LibraryHistoryRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c37 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewMyListFragment b;

    public /* synthetic */ c37(NewMyListFragment newMyListFragment, int i2) {
        this.a = i2;
        this.b = newMyListFragment;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02ac A[PHI: r9
      0x02ac: PHI (r9v7 java.lang.String) = (r9v4 java.lang.String), (r9v14 java.lang.String) binds: [B:115:0x02c4, B:102:0x028f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:167:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x021b  */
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
        NewMyListWatchListFragment newMyListWatchListFragment;
        CharSequence perkPromotionText;
        String strM;
        String price;
        String strH;
        FragmentActivity activity;
        int i2 = this.a;
        int i3 = -1;
        int i4 = 0;
        int i5 = 1;
        NewMyListFragment newMyListFragment = this.b;
        switch (i2) {
            case 0:
                newMyListFragment.J();
                break;
            case 1:
                newMyListFragment.J();
                break;
            case 2:
                String str = (String) obj;
                if (Intrinsics.b(str, newMyListFragment.k)) {
                    newMyListFragment.H();
                    newMyListFragment.J();
                    ct6 ct6VarM = newMyListFragment.z().m(str);
                    if (ct6VarM == null || !ct6VarM.f2570h) {
                        xw5 xw5VarB = newMyListFragment.B();
                        if (xw5VarB != null) {
                            xw5VarB.dismiss();
                        }
                    } else {
                        xw5 xw5VarB2 = newMyListFragment.B();
                        if (xw5VarB2 != null) {
                            xw5VarB2.show();
                        }
                    }
                }
                break;
            case 3:
                Boolean bool = (Boolean) obj;
                if (newMyListFragment.n == null) {
                    if (bool.booleanValue()) {
                        ((a14) newMyListFragment.k()).C.s();
                    } else {
                        ((a14) newMyListFragment.k()).C.r(true);
                    }
                }
                yi0 yi0Var = newMyListFragment.j;
                if (yi0Var != null) {
                    ArrayList arrayList = (ArrayList) yi0Var.s;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj2 = arrayList.get(i6);
                        i6++;
                        if (Intrinsics.b(((NewMyListTabInfo) obj2).getTabKey(), "200")) {
                            i3 = i4;
                            break;
                        }
                        i4++;
                    }
                    Fragment fragmentH = (i3 < 0 || i3 >= arrayList.size()) ? null : yi0Var.h(i3);
                    if (fragmentH instanceof NewMyListWatchListFragment) {
                        newMyListWatchListFragment = (NewMyListWatchListFragment) fragmentH;
                    } else {
                        newMyListWatchListFragment = null;
                    }
                } else {
                    newMyListWatchListFragment = null;
                }
                if (newMyListWatchListFragment != null) {
                    RecyclerView recyclerView = newMyListWatchListFragment.getView() != null ? ((c14) newMyListWatchListFragment.k()).r : null;
                    if (recyclerView != null) {
                        recyclerView.invalidateItemDecorations();
                    }
                }
                newMyListFragment.H();
                break;
            case 4:
                VipSubCfg vipSubCfg = (VipSubCfg) obj;
                String perkPromotionText2 = vipSubCfg != null ? vipSubCfg.getPerkPromotionText() : null;
                if (perkPromotionText2 == null || perkPromotionText2.length() == 0) {
                    ConstraintLayout constraintLayout = ((a14) newMyListFragment.k()).t;
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(8);
                } else {
                    ConstraintLayout constraintLayout2 = ((a14) newMyListFragment.k()).t;
                    constraintLayout2.getClass();
                    constraintLayout2.setVisibility(0);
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
                            perkPromotionText = StringsKt.M(vipSubCfg.getPerkPromotionText(), "-F_P-", false) ? d.u(vipSubCfg.getPerkPromotionText(), "-F_P-", strH, false) : vipSubCfg.getPerkPromotionText();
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
                            perkPromotionText = vipSubCfg.getPerkPromotionText();
                        }
                    }
                    ((a14) newMyListFragment.k()).J.setText(perkPromotionText != null ? perkPromotionText : "");
                    if (ji1.x()) {
                        ((a14) newMyListFragment.k()).v.setScaleX(-1.0f);
                        ((a14) newMyListFragment.k()).N.setScaleX(-1.0f);
                    }
                    c cVar = lt8.a;
                    c.m0(28, cVar, null, "vip_entry_show", "library_main", null, null);
                    goa.n(new e37(newMyListFragment, 2), ((a14) newMyListFragment.k()).t);
                    cVar.j1("appEntry_show", "library_main", null);
                }
                break;
            case 5:
                VoteNextSeasonBean voteNextSeasonBean = (VoteNextSeasonBean) obj;
                if (voteNextSeasonBean != null) {
                    ConstraintLayout constraintLayout3 = ((a14) newMyListFragment.k()).t;
                    constraintLayout3.getClass();
                    if (constraintLayout3.getVisibility() == 0) {
                        VoteEntranceView voteEntranceView = ((a14) newMyListFragment.k()).O;
                        voteEntranceView.getClass();
                        voteEntranceView.setVisibility(8);
                    } else {
                        VoteEntranceView voteEntranceView2 = ((a14) newMyListFragment.k()).O;
                        voteEntranceView2.getClass();
                        voteEntranceView2.setVisibility(0);
                        ((a14) newMyListFragment.k()).O.setData(voteNextSeasonBean);
                        c.w(lt8.a, "show", null, "library_main", ji1.D(voteNextSeasonBean), null, null, 0, null, 0, 0, 0, 0, null, null, null, null, null, null, null, 524274);
                        goa.n(new mt6(voteNextSeasonBean, newMyListFragment, i5), ((a14) newMyListFragment.k()).O);
                    }
                } else {
                    VoteEntranceView voteEntranceView3 = ((a14) newMyListFragment.k()).O;
                    voteEntranceView3.getClass();
                    voteEntranceView3.setVisibility(8);
                }
                break;
            case 6:
                String str2 = (String) obj;
                MyListBooksEditView myListBooksEditView = ((a14) newMyListFragment.k()).K;
                str2.getClass();
                myListBooksEditView.getClass();
                if (str2.equals(myListBooksEditView.w) && myListBooksEditView.getVisibility() == 0) {
                    myListBooksEditView.r(true);
                }
                if (NewMyListFragment.C(str2)) {
                    ((e) newMyListFragment.l()).C++;
                }
                break;
            case 7:
                newMyListFragment.y();
                break;
            case 8:
                List list = (List) obj;
                list.getClass();
                newMyListFragment.F(list, newMyListFragment.l);
                newMyListFragment.l = true;
                break;
            case 9:
                if (((e) newMyListFragment.l()).H) {
                    ImageView imageView = ((a14) newMyListFragment.k()).w;
                    imageView.getClass();
                    imageView.setVisibility(8);
                    ConstraintLayout constraintLayout4 = ((a14) newMyListFragment.k()).q;
                    constraintLayout4.getClass();
                    constraintLayout4.setVisibility(0);
                    LibraryHistoryRecyclerView libraryHistoryRecyclerView = ((a14) newMyListFragment.k()).A;
                    libraryHistoryRecyclerView.getClass();
                    libraryHistoryRecyclerView.setVisibility(8);
                    ((a14) newMyListFragment.k()).F.f();
                } else {
                    LibraryHistoryRecyclerView libraryHistoryRecyclerView2 = ((a14) newMyListFragment.k()).A;
                    libraryHistoryRecyclerView2.getClass();
                    libraryHistoryRecyclerView2.setVisibility(0);
                    ConstraintLayout constraintLayout5 = ((a14) newMyListFragment.k()).q;
                    constraintLayout5.getClass();
                    constraintLayout5.setVisibility(8);
                    if (((e) newMyListFragment.l()).u.isEmpty()) {
                        ImageView imageView2 = ((a14) newMyListFragment.k()).w;
                        imageView2.getClass();
                        imageView2.setVisibility(8);
                        ((a14) newMyListFragment.k()).F.h();
                    } else {
                        ImageView imageView3 = ((a14) newMyListFragment.k()).w;
                        imageView3.getClass();
                        imageView3.setVisibility(0);
                        ((a14) newMyListFragment.k()).F.f();
                    }
                }
                newMyListFragment.H();
                break;
            case 10:
                ((v69) obj).getClass();
                int i7 = (z69.c || ((activity = newMyListFragment.getActivity()) != null && u8b.n(activity))) ? 4 : 3;
                try {
                    yi0 yi0Var2 = newMyListFragment.j;
                    if (yi0Var2 != null) {
                        yi0Var2.i(i7);
                    }
                    ((a14) newMyListFragment.k()).x.post(new zo6(newMyListFragment, 13));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                break;
            case 11:
                UIStatus uIStatus = (UIStatus) obj;
                if ((uIStatus != null ? g37.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1) == 1) {
                    if (newMyListFragment.n == null) {
                        ((a14) newMyListFragment.k()).C.s();
                        ((a14) newMyListFragment.k()).C.r(true);
                    }
                    RecyclerView recyclerViewA = newMyListFragment.A();
                    if (recyclerViewA != null) {
                        recyclerViewA.invalidateItemDecorations();
                    }
                }
                break;
            case 12:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    xw5 xw5VarB3 = newMyListFragment.B();
                    if (xw5VarB3 != null) {
                        xw5VarB3.show();
                    }
                } else {
                    xw5 xw5VarB4 = newMyListFragment.B();
                    if (xw5VarB4 != null) {
                        xw5VarB4.dismiss();
                    }
                }
                break;
            default:
                newMyListFragment.v(false);
                newMyListFragment.H();
                break;
        }
        return Unit.a;
    }
}

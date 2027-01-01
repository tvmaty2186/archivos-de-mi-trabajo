package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.NoTouchRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class uhb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ Integer b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uhb(ds5 ds5Var, Integer num, Function2 function2, Function0 function0, Function1 function1) {
        super(ds5Var, 4, R.layout.item_vip_subscribe_play_layout_v3);
        this.a = ds5Var;
        this.b = num;
        this.c = function2;
        this.d = function0;
        this.e = function1;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0273 A[Catch: Exception -> 0x0347, TRY_ENTER, TryCatch #1 {Exception -> 0x0347, blocks: (B:3:0x0016, B:8:0x0041, B:11:0x004d, B:14:0x005b, B:16:0x0068, B:18:0x007b, B:21:0x0084, B:26:0x0092, B:28:0x0098, B:30:0x00b3, B:31:0x00c3, B:33:0x00cf, B:38:0x00db, B:40:0x00e1, B:42:0x00f6, B:43:0x0106, B:44:0x010b, B:46:0x0117, B:48:0x0133, B:49:0x0143, B:52:0x0150, B:54:0x0163, B:55:0x0173, B:57:0x0186, B:59:0x018c, B:62:0x0193, B:94:0x0285, B:96:0x028e, B:108:0x02ff, B:110:0x0317, B:113:0x031d, B:115:0x0323, B:117:0x032d, B:119:0x0333, B:120:0x0335, B:121:0x0344, B:97:0x029a, B:63:0x019d, B:65:0x01ad, B:67:0x01ba, B:72:0x01e4, B:74:0x01ef, B:79:0x0223, B:81:0x0229, B:83:0x022f, B:85:0x023c, B:93:0x0273, B:71:0x01e1, B:75:0x0202, B:77:0x0214, B:78:0x021b, B:98:0x029e, B:100:0x02b5, B:102:0x02bb, B:104:0x02e7, B:106:0x02f0, B:107:0x02fc, B:103:0x02df, B:17:0x0072, B:45:0x010f, B:68:0x01c5), top: B:129:0x0016, inners: #0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipSkuDetail vipSkuDetail) {
        String mark;
        String str;
        String str2 = "-rateN-";
        holder.getClass();
        vipSkuDetail.getClass();
        B dataBinding = holder.getDataBinding();
        Function1 function1 = this.e;
        lg5 lg5Var = (lg5) dataBinding;
        try {
            Lazy lazy = mhb.a;
            sq4 sq4VarA = mhb.a(vipSkuDetail.getVipCategory());
            ConstraintLayout constraintLayout = lg5Var.q;
            CountDownText countDownText = lg5Var.u;
            TextView textView = lg5Var.w;
            ObliqueLineTextView obliqueLineTextView = lg5Var.y;
            AppCompatTextView appCompatTextView = lg5Var.z;
            TextView textView2 = lg5Var.v;
            LinearLayout linearLayout = lg5Var.r;
            constraintLayout.setBackground(sq4VarA.B());
            AppCompatTextView appCompatTextView2 = lg5Var.x;
            String vipTitle = vipSkuDetail.getVipTitle();
            if (vipTitle == null) {
                vipTitle = "";
            }
            appCompatTextView2.setText(vipTitle);
            String vipSubtitle = vipSkuDetail.getVipSubtitle();
            if (vipSubtitle == null || vipSubtitle.length() == 0) {
                str2 = "-rateN-";
                function1 = function1;
                textView = textView;
                textView2.getClass();
                textView2.setVisibility(8);
            } else {
                textView2.getClass();
                textView2.setVisibility(0);
                if (vipSkuDetail.getVipCategory() == 2) {
                    textView2.setBackgroundColor(Color.parseColor("#1AB96B00"));
                } else {
                    textView2.setBackgroundColor(Color.parseColor("#1AA94100"));
                }
                String vipSubtitle2 = vipSkuDetail.getVipSubtitle();
                Lazy lazy2 = qy9.a;
                if (vipSubtitle2 == null) {
                    vipSubtitle2 = "";
                }
                String vipSubtitle3 = vipSkuDetail.getVipSubtitle();
                if (vipSubtitle3 == null) {
                    vipSubtitle3 = "";
                    str = vipSubtitle3;
                } else {
                    str = "";
                }
                if (StringsKt.M(vipSubtitle3, "-F_P-", false)) {
                    String strM = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
                    if (strM == null) {
                        strM = "$ " + vipSkuDetail.getPromotion_price();
                    }
                    vipSubtitle2 = d.u(vipSubtitle2, "-F_P-", strM, false);
                }
                String vipSubtitle4 = vipSkuDetail.getVipSubtitle();
                if (StringsKt.M(vipSubtitle4 == null ? str : vipSubtitle4, "-S_P-", false)) {
                    String strM2 = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
                    if (strM2 == null) {
                        strM2 = "$ " + vipSkuDetail.getPrice();
                    }
                    vipSubtitle2 = d.u(vipSubtitle2, "-S_P-", strM2, false);
                }
                textView2.setText(vipSubtitle2);
            }
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            b bVar = na4.a;
            String strM3 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
            if (strM3 == null) {
                strM3 = "$ " + vipSkuDetail.getPrice();
            }
            int discount_off = vipSkuDetail.getDiscount_off();
            Function2 function2 = this.c;
            Function0 function0 = this.d;
            if (discount_off > 0) {
                String strM4 = bVar.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
                if (strM4 == null) {
                    strM4 = "$ " + vipSkuDetail.getPromotion_price();
                }
                appCompatTextView.setText(strM4);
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
                                countDownText.getLayoutParams().width = (int) countDownText.getPaint().measureText(strF);
                                countDownText.getPaddingLeft();
                                countDownText.getPaddingRight();
                                z69.a(0.25f);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            lg5Var.u.setText(strF);
                            ds5 mLifecycleOwner = getMLifecycleOwner();
                            if (mLifecycleOwner != null) {
                                p.a.b(lg5Var.u.hashCode(), mLifecycleOwner, new l7a(lg5Var, 20));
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
                    if (mark2 == null || mark2.length() <= 0) {
                        View view = lg5Var.A;
                        view.getClass();
                        view.setVisibility(8);
                        TextView textView3 = lg5Var.w;
                        textView3.getClass();
                        textView3.setVisibility(8);
                    } else {
                        String str3 = str2;
                        if (StringsKt.M(vipSkuDetail.getMark(), str3, false)) {
                            try {
                                lg5Var.w.setText(d.u(vipSkuDetail.getMark(), str3, String.valueOf(vipSkuDetail.getRealRate()), false));
                                TextView textView4 = lg5Var.w;
                                textView4.getClass();
                                textView4.setVisibility(0);
                                int count_down = vipSkuDetail.getCount_down();
                                View view2 = lg5Var.A;
                                if (count_down > 0) {
                                    view2.getClass();
                                    view2.setVisibility(0);
                                } else {
                                    view2.getClass();
                                    view2.setVisibility(8);
                                }
                                Unit unit = Unit.a;
                            } catch (Exception unused) {
                            }
                        } else {
                            View view3 = lg5Var.A;
                            view3.getClass();
                            view3.setVisibility(8);
                            TextView textView5 = lg5Var.w;
                            textView5.getClass();
                            textView5.setVisibility(8);
                        }
                    }
                } else {
                    linearLayout.getClass();
                    linearLayout.setVisibility(8);
                }
                if (vipSkuDetail.getVipCategory() != 2) {
                    lg5Var.q.post(new shb(lg5Var, 0, "discount", function2));
                } else {
                    function0.invoke();
                }
            } else {
                obliqueLineTextView.getClass();
                obliqueLineTextView.setVisibility(8);
                countDownText.getClass();
                countDownText.setVisibility(8);
                appCompatTextView.setText(strM3);
                String mark3 = vipSkuDetail.getMark();
                if (mark3 == null || mark3.length() <= 0) {
                    linearLayout.getClass();
                    linearLayout.setVisibility(8);
                } else {
                    linearLayout.getClass();
                    linearLayout.setVisibility(0);
                    linearLayout.setBackgroundResource(R.drawable.bg_item_sku_mark);
                    textView.getClass();
                    TextView textView6 = textView;
                    textView6.setVisibility(0);
                    View view4 = lg5Var.A;
                    view4.getClass();
                    view4.setVisibility(8);
                    textView6.setText(vipSkuDetail.getMark());
                }
                if (vipSkuDetail.getVipCategory() != 2) {
                    lg5Var.q.post(new shb(lg5Var, 0, "un_discount", function2));
                } else {
                    function0.invoke();
                }
            }
            goa.n(new vr9(function1, vipSkuDetail), lg5Var.q);
            q adapter = lg5Var.s.getAdapter();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
            if (observableListMultiTypeAdapter != null) {
                List<VipBenefitsList> rewardList = vipSkuDetail.getRewardList();
                if (rewardList != null && (!rewardList.isEmpty())) {
                    List<VipBenefitsList> rewardList2 = vipSkuDetail.getRewardList();
                    if (rewardList2 == null) {
                        rewardList2 = EmptyList.INSTANCE;
                    }
                    observableListMultiTypeAdapter.setItems(rewardList2);
                    observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItems().size());
                }
                Unit unit2 = Unit.a;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Unit unit3 = Unit.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ds5 ds5Var = this.a;
        ConstraintLayout constraintLayout = ((lg5) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        u8b.r(goa.e(4.0f), constraintLayout);
        int id = ((lg5) holderOnCreateViewHolder.getDataBinding()).v.getId();
        if (this.b.intValue() == 0) {
            ConstraintLayout constraintLayout2 = ((lg5) holderOnCreateViewHolder.getDataBinding()).q;
            constraintLayout2.getClass();
            u8b.a(constraintLayout2, Integer.valueOf(goa.e(320.0f)), Integer.valueOf(goa.e(139.0f)));
            androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
            dVar.f(((lg5) holderOnCreateViewHolder.getDataBinding()).q);
            dVar.e(id, 3);
            dVar.e(id, 4);
            dVar.g(id, 4, 0, 4);
            dVar.k(id).e.c = 0;
            dVar.g(id, 6, 0, 6);
            dVar.g(id, 7, 0, 7);
            dVar.b(((lg5) holderOnCreateViewHolder.getDataBinding()).q);
        } else {
            ConstraintLayout constraintLayout3 = ((lg5) holderOnCreateViewHolder.getDataBinding()).q;
            constraintLayout3.getClass();
            u8b.a(constraintLayout3, -1, -2);
            androidx.constraintlayout.widget.d dVar2 = new androidx.constraintlayout.widget.d();
            dVar2.f(((lg5) holderOnCreateViewHolder.getDataBinding()).q);
            dVar2.e(id, 3);
            dVar2.e(id, 4);
            dVar2.g(id, 3, ((lg5) holderOnCreateViewHolder.getDataBinding()).t.getId(), 4);
            dVar2.k(id).e.c = 0;
            dVar2.g(id, 6, 0, 6);
            dVar2.g(id, 7, 0, 7);
            dVar2.b(((lg5) holderOnCreateViewHolder.getDataBinding()).q);
        }
        try {
            NoTouchRecyclerView noTouchRecyclerView = ((lg5) holderOnCreateViewHolder.getDataBinding()).s;
            noTouchRecyclerView.setLayoutManager(new LinearLayoutManager(noTouchRecyclerView.getContext()));
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
            observableListMultiTypeAdapter.register(VipBenefitsList.class, (ItemViewDelegate) new thb(ds5Var, 4, R.layout.item_vip_list_benefits_list_layout_v3));
            noTouchRecyclerView.setAdapter(observableListMultiTypeAdapter);
            lb0.Y(noTouchRecyclerView, new ql9(0, z69.a(4.0f), 0, 0, 0, 0, cd1.e(0), 61));
            return holderOnCreateViewHolder;
        } catch (Exception e) {
            e.printStackTrace();
            return holderOnCreateViewHolder;
        }
    }
}

package defpackage;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k15 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewRechargeDialog b;

    public /* synthetic */ k15(InteractNewRechargeDialog interactNewRechargeDialog, int i2) {
        this.a = i2;
        this.b = interactNewRechargeDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LayoutInflater layoutInflater;
        String iapTitle;
        String iapSubTitle;
        LoadFailView loadFailView;
        int i2 = this.a;
        InteractNewRechargeDialog interactNewRechargeDialog = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = interactNewRechargeDialog.E;
                ((v69) obj).getClass();
                Dialog dialog = interactNewRechargeDialog.getDialog();
                if (dialog != null) {
                    FragmentActivity activity = interactNewRechargeDialog.getActivity();
                    boolean z = activity != null && u8b.n(activity);
                    bv7 bv7Var = (bv7) interactNewRechargeDialog.c;
                    boolean z2 = (bv7Var == null || (loadFailView = bv7Var.s) == null || !goa.k(loadFailView)) ? false : true;
                    FragmentActivity activity2 = interactNewRechargeDialog.getActivity();
                    if (activity2 != null && (layoutInflater = activity2.getLayoutInflater()) != null) {
                        bv7 bv7Var2 = (bv7) z02.c(layoutInflater, R.layout.player_charge_new_layout, null, false);
                        bv7Var2.s(interactNewRechargeDialog.getViewLifecycleOwner());
                        View view = bv7Var2.d;
                        dialog.setContentView(view);
                        interactNewRechargeDialog.c = bv7Var2;
                        interactNewRechargeDialog.v(false);
                        if (!z) {
                            interactNewRechargeDialog.w();
                        }
                        interactNewRechargeDialog.q = interactNewRechargeDialog.A();
                        bv7 bv7Var3 = (bv7) interactNewRechargeDialog.c;
                        int i3 = 6;
                        if (bv7Var3 != null) {
                            MaxHeightRecyclerView maxHeightRecyclerView = bv7Var3.A;
                            if (maxHeightRecyclerView.getItemDecorationCount() == 0) {
                                u8b.b((rl9) lazy.getValue());
                                maxHeightRecyclerView.addItemDecoration((rl9) lazy.getValue());
                            }
                            int i4 = 3;
                            boolean z3 = interactNewRechargeDialog.u == 3;
                            boolean z4 = interactNewRechargeDialog.B().R.getUiStyle() == 2;
                            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(interactNewRechargeDialog.j);
                            ds5 viewLifecycleOwner = interactNewRechargeDialog.getViewLifecycleOwner();
                            viewLifecycleOwner.getClass();
                            String fastPayTitle = interactNewRechargeDialog.B().R.getFastPayTitle();
                            if (fastPayTitle == null) {
                                fastPayTitle = "";
                            }
                            String balanceTitle = interactNewRechargeDialog.B().R.getUnlockPanel().getBalanceTitle();
                            if (balanceTitle == null) {
                                balanceTitle = "";
                            }
                            String balanceSubTitle = interactNewRechargeDialog.B().R.getUnlockPanel().getBalanceSubTitle();
                            if (balanceSubTitle == null) {
                                balanceSubTitle = "";
                            }
                            observableListMultiTypeAdapter.register(ac0.class, (ItemViewDelegate) ll4.C(viewLifecycleOwner, fastPayTitle, balanceTitle, balanceSubTitle));
                            ds5 viewLifecycleOwner2 = interactNewRechargeDialog.getViewLifecycleOwner();
                            viewLifecycleOwner2.getClass();
                            String str = ((z3 && z4) || (iapTitle = interactNewRechargeDialog.B().R.getIapTitle()) == null) ? "" : iapTitle;
                            String str2 = ((z3 && z4) || (iapSubTitle = interactNewRechargeDialog.B().R.getIapSubTitle()) == null) ? "" : iapSubTitle;
                            String iapViewAll = (z3 && z4) ? "" : interactNewRechargeDialog.B().R.getIapViewAll();
                            int uiStyle = interactNewRechargeDialog.B().R.getUiStyle();
                            Integer numValueOf = Integer.valueOf(uiStyle);
                            if (uiStyle == 1) {
                                numValueOf = null;
                            }
                            int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                            int i5 = 4;
                            observableListMultiTypeAdapter.register(zb0.class, (ItemViewDelegate) ll4.x(viewLifecycleOwner2, str, str2, iapViewAll, iIntValue, z3 || interactNewRechargeDialog.B().R.getUiStyle() == 0, null, new i15(interactNewRechargeDialog, 8), new k15(interactNewRechargeDialog, i5), new i15(interactNewRechargeDialog, 9)));
                            observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(interactNewRechargeDialog.getViewLifecycleOwner(), null, null, null, interactNewRechargeDialog.q, 0, new k15(interactNewRechargeDialog, 5), 190));
                            ds5 viewLifecycleOwner3 = interactNewRechargeDialog.getViewLifecycleOwner();
                            viewLifecycleOwner3.getClass();
                            String value = PopPosition.FAST_PAY.getValue();
                            String vipTitle = interactNewRechargeDialog.B().R.getVipTitle();
                            int pay_mode = interactNewRechargeDialog.B().R.getPay_mode();
                            String strC = interactNewRechargeDialog.C();
                            String vipSubTitle = interactNewRechargeDialog.B().R.getVipSubTitle();
                            int uiStyle2 = interactNewRechargeDialog.B().R.getUiStyle();
                            Integer numValueOf2 = uiStyle2 != 1 ? Integer.valueOf(uiStyle2) : null;
                            observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) ll4.N(viewLifecycleOwner3, "chap_play_scene", "player", value, vipTitle, pay_mode, strC, vipSubTitle, null, numValueOf2 != null ? numValueOf2.intValue() : 0, interactNewRechargeDialog.B().R.getVipFoldLimit(), new l15(interactNewRechargeDialog, bv7Var3, i4), new i15(interactNewRechargeDialog, 10), null, new l15(interactNewRechargeDialog, bv7Var3, i5), new k15(interactNewRechargeDialog, i3), 16896));
                            ds5 viewLifecycleOwner4 = interactNewRechargeDialog.getViewLifecycleOwner();
                            viewLifecycleOwner4.getClass();
                            observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) ll4.L(viewLifecycleOwner4));
                            ds5 viewLifecycleOwner5 = interactNewRechargeDialog.getViewLifecycleOwner();
                            viewLifecycleOwner5.getClass();
                            observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) ll4.F(viewLifecycleOwner5));
                            ds5 viewLifecycleOwner6 = interactNewRechargeDialog.getViewLifecycleOwner();
                            viewLifecycleOwner6.getClass();
                            observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) ll4.E(viewLifecycleOwner6, new i15(interactNewRechargeDialog, 11), interactNewRechargeDialog.F, new i15(interactNewRechargeDialog, 12)));
                            interactNewRechargeDialog.o = observableListMultiTypeAdapter;
                            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(interactNewRechargeDialog.requireContext()));
                            maxHeightRecyclerView.setAdapter(interactNewRechargeDialog.o);
                            maxHeightRecyclerView.addOnScrollListener(new o15(interactNewRechargeDialog, bv7Var3, 1));
                            String fastPayTitle2 = interactNewRechargeDialog.B().R.getFastPayTitle();
                            if (fastPayTitle2 == null) {
                                fastPayTitle2 = "";
                            }
                            bv7Var3.L.setText(fastPayTitle2);
                        }
                        bv7 bv7Var4 = (bv7) interactNewRechargeDialog.c;
                        if (bv7Var4 != null) {
                            LoadFailView loadFailView2 = bv7Var4.s;
                            if (z2) {
                                loadFailView2.j(true);
                            } else {
                                loadFailView2.f();
                            }
                        }
                        interactNewRechargeDialog.O(z);
                        if (!z) {
                            interactNewRechargeDialog.m(false);
                        }
                        interactNewRechargeDialog.P(z);
                        BaseBottomDialog.t(interactNewRechargeDialog, view, 6);
                    }
                }
                break;
            case 1:
                SkuDetail skuDetail = (SkuDetail) obj;
                skuDetail.getClass();
                if (interactNewRechargeDialog.B().s != null) {
                    interactNewRechargeDialog.z(skuDetail);
                    interactNewRechargeDialog.F(skuDetail, 11);
                } else {
                    rea.g(R.string.network_exception_des);
                }
                break;
            case 2:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                interactNewRechargeDialog.m = 13;
                FragmentActivity fragmentActivityRequireActivity = interactNewRechargeDialog.requireActivity();
                fragmentActivityRequireActivity.getClass();
                b.b(fragmentActivityRequireActivity, subscriptionCouponInfo, interactNewRechargeDialog.q, 0, (p15) interactNewRechargeDialog.G.getValue(), 232);
                break;
            case 3:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                interactNewRechargeDialog.F(vipSkuDetail, 13);
                break;
            case 4:
                SkuDetail skuDetail2 = (SkuDetail) obj;
                skuDetail2.getClass();
                if (interactNewRechargeDialog.B().s != null) {
                    interactNewRechargeDialog.z(skuDetail2);
                    interactNewRechargeDialog.F(skuDetail2, 11);
                } else {
                    rea.g(R.string.network_exception_des);
                }
                break;
            case 5:
                SubscriptionCouponInfo subscriptionCouponInfo2 = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo2.getClass();
                interactNewRechargeDialog.m = 13;
                FragmentActivity fragmentActivityRequireActivity2 = interactNewRechargeDialog.requireActivity();
                fragmentActivityRequireActivity2.getClass();
                b.b(fragmentActivityRequireActivity2, subscriptionCouponInfo2, interactNewRechargeDialog.q, 0, (p15) interactNewRechargeDialog.G.getValue(), 232);
                break;
            default:
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                vipSkuDetail2.getClass();
                interactNewRechargeDialog.F(vipSkuDetail2, 13);
                break;
        }
        return Unit.a;
    }
}

package com.newleaf.app.android.victor.paylib.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.PayPromotionInfo;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.bean.PayWays;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.ShowPayMethodBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import defpackage.ab6;
import defpackage.bt1;
import defpackage.cd1;
import defpackage.ct1;
import defpackage.do3;
import defpackage.dv9;
import defpackage.gj2;
import defpackage.goa;
import defpackage.jl5;
import defpackage.js1;
import defpackage.k17;
import defpackage.lt8;
import defpackage.na4;
import defpackage.oc8;
import defpackage.pk1;
import defpackage.pq1;
import defpackage.qv7;
import defpackage.qy9;
import defpackage.rv;
import defpackage.rz7;
import defpackage.s2b;
import defpackage.ts9;
import defpackage.u8b;
import defpackage.vn8;
import defpackage.wn8;
import defpackage.xn8;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yn8;
import defpackage.yu0;
import defpackage.z69;
import defpackage.zn8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/paylib/dialog/RechargeMethodDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lgj2;", "<init>", "()V", "wn8", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RechargeMethodDialog extends BaseBottomDialog<gj2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SkuDetail f2159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WebPayConfig f2160i;
    public oc8 l;
    public PayWays n;
    public final PayPromotionInfo o;
    public final ArrayList p;
    public ObservableListMultiTypeAdapter q;
    public final ArrayList r;
    public final ShowPayMethodBean s;
    public final yu0 t;
    public k17 u;
    public final LinkedHashMap v;
    public final LinkedHashMap w;
    public xw5 x;
    public final Lazy y;
    public final String j = "-F_P-";
    public final String k = "-S_P-";
    public String m = "";

    public RechargeMethodDialog() {
        k kVar = k.k;
        this.n = k.g(kVar);
        UserSysConfigInfo userSysConfigInfoT = kVar.t();
        this.o = userSysConfigInfoT != null ? userSysConfigInfoT.getThird_pay_promo() : null;
        this.p = new ArrayList();
        this.r = new ArrayList();
        this.s = new ShowPayMethodBean();
        this.t = new yu0(7, false);
        this.v = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.e = false;
        this.f = true;
        this.y = kotlin.a.b(new vn8(this, 0));
    }

    public static boolean A(PayPromotionItem payPromotionItem) {
        if (!payPromotionItem.is_countdown_enabled()) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Long start_time = payPromotionItem.getStart_time();
        if (start_time == null) {
            return false;
        }
        long jLongValue = start_time.longValue();
        Long end_time = payPromotionItem.getEnd_time();
        if (end_time != null) {
            return jLongValue <= jCurrentTimeMillis && jCurrentTimeMillis < end_time.longValue();
        }
        return false;
    }

    public static boolean B(String str) {
        return d.q(str, "bonus", true) || d.q(str, "points", true) || d.q(str, "discount", true) || d.q(str, "first_discount", true);
    }

    public static void C(AppCompatTextView appCompatTextView, String str) {
        if (appCompatTextView != null) {
            try {
                appCompatTextView.getLayoutParams().width = ((int) appCompatTextView.getPaint().measureText(str)) + appCompatTextView.getPaddingLeft() + appCompatTextView.getPaddingRight() + z69.a(0.25f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static String z(wn8 wn8Var) {
        long jCurrentTimeMillis = wn8Var.c - (System.currentTimeMillis() / 1000);
        if (jCurrentTimeMillis <= 0) {
            return null;
        }
        return do3.i(wn8Var.d, String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jCurrentTimeMillis / 3600), Long.valueOf((jCurrentTimeMillis % 3600) / 60), Long.valueOf(jCurrentTimeMillis % 60)}, 3)));
    }

    public final void D(PurchaseItem purchaseItem) {
        PayPromotionItem payPromotionItemY = y(purchaseItem);
        com.newleaf.app.android.victor.paylib.a.l.f = purchaseItem;
        WebPayConfig webPayConfig = this.f2160i;
        if (webPayConfig != null) {
            webPayConfig.setPurchaseItem(purchaseItem);
        }
        int type = purchaseItem.getType();
        PurchaseItem.Companion.getClass();
        int i2 = PurchaseItem.NATIVE;
        Lazy lazy = this.y;
        xw5 xw5Var = null;
        if (type == i2) {
            Context context = getContext();
            xw5 xw5Var2 = this.x;
            if (xw5Var2 != null) {
                xw5Var = xw5Var2;
            } else if (context != null) {
                xw5Var = new xw5(context);
                this.x = xw5Var;
            }
            if (xw5Var != null) {
                xw5Var.show();
            }
            dismissAllowingStateLoss();
            b bVar = na4.a;
            WebPayConfig webPayConfig2 = this.f2160i;
            webPayConfig2.getClass();
            bVar.w(webPayConfig2, (xn8) lazy.getValue());
            return;
        }
        WebPayConfig webPayConfig3 = this.f2160i;
        if (webPayConfig3 != null) {
            webPayConfig3.setThirdPayUrl(purchaseItem.getJump_url());
        }
        WebPayConfig webPayConfig4 = this.f2160i;
        if (webPayConfig4 != null) {
            webPayConfig4.setDiscountChannelInfo(payPromotionItemY != null ? cd1.k(payPromotionItemY) : null);
        }
        Context context2 = getContext();
        xw5 xw5Var3 = this.x;
        if (xw5Var3 != null) {
            xw5Var = xw5Var3;
        } else if (context2 != null) {
            xw5Var = new xw5(context2);
            this.x = xw5Var;
        }
        if (xw5Var != null) {
            xw5Var.show();
        }
        dismissAllowingStateLoss();
        com.newleaf.app.android.victor.paylib.webpay.a aVar = com.newleaf.app.android.victor.paylib.webpay.a.f;
        WebPayConfig webPayConfig5 = this.f2160i;
        webPayConfig5.getClass();
        aVar.g(webPayConfig5, (xn8) lazy.getValue());
    }

    public final void E(WebPayConfig webPayConfig) {
        this.f2160i = webPayConfig;
    }

    public final void F(SkuDetail skuDetail) {
        this.f2159h = skuDetail;
    }

    public final void H() {
        bt1 bt1Var;
        k17 k17Var = this.u;
        if (k17Var != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            bt1Var.d(k17Var);
        }
        this.u = null;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0381  */
    /* JADX WARN: Code duplicated, block: B:167:0x0392  */
    /* JADX WARN: Code duplicated, block: B:169:0x0396  */
    /* JADX WARN: Code duplicated, block: B:171:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    public final void I() {
        List<PurchaseItem> iap;
        RecyclerView recyclerView;
        ArrayList arrayList;
        RecyclerView recyclerView2;
        String strF;
        Window window;
        WindowManager.LayoutParams attributes;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = 0.65f;
        }
        FragmentActivity activity = getActivity();
        int i2 = 1;
        if (activity == null || !u8b.n(activity)) {
            m(false);
        }
        gj2 gj2Var = (gj2) this.c;
        if (gj2Var != null) {
            RecyclerView recyclerView3 = gj2Var.w;
            goa.n(new vn8(this, i2), gj2Var.t);
            SkuDetail skuDetail = this.f2159h;
            int vip_type = skuDetail != null ? skuDetail.getVip_type() : 0;
            PayWays payWays = this.n;
            if (vip_type > 0) {
                if (payWays != null) {
                    iap = payWays.getSubscription();
                } else {
                    iap = null;
                }
            } else if (payWays != null) {
                iap = payWays.getIap();
            } else {
                iap = null;
            }
            if (iap == null || !(!iap.isEmpty())) {
                return;
            }
            SkuDetail skuDetail2 = this.f2159h;
            ArrayList arrayList2 = this.p;
            if (skuDetail2 != null) {
                String strM = na4.a.m(skuDetail2.getProduct_id(), skuDetail2.getBasePlanId(), skuDetail2.getIdentifier(), true);
                if (strM == null) {
                    strM = jl5.h("$", skuDetail2.getPrice());
                }
                this.m = strM;
                arrayList2.clear();
                Lazy lazy = s2b.a;
                List listH = s2b.H(iap);
                int vip_type2 = skuDetail2.getVip_type();
                PayWays payWays2 = this.n;
                int i3 = 14;
                if (vip_type2 > 0) {
                    payWays2.getClass();
                    if (payWays2.getShow_more() == 1) {
                        int size = listH.size();
                        PayWays payWays3 = this.n;
                        payWays3.getClass();
                        if (size > payWays3.getShow_num()) {
                            PayWays payWays4 = this.n;
                            payWays4.getClass();
                            arrayList2.addAll(listH.subList(0, payWays4.getShow_num()));
                            gj2 gj2Var2 = (gj2) this.c;
                            if (gj2Var2 != null) {
                                TextView textView = gj2Var2.D;
                                if (textView != null) {
                                    textView.setVisibility(0);
                                }
                                if (textView != null) {
                                    goa.n(new qv7(i3, this, gj2Var2), textView);
                                }
                            }
                        } else {
                            arrayList2.addAll(listH);
                        }
                    } else {
                        arrayList2.addAll(listH);
                    }
                } else {
                    payWays2.getClass();
                    if (payWays2.getShow_more() == 1) {
                        int size2 = listH.size();
                        PayWays payWays5 = this.n;
                        payWays5.getClass();
                        if (size2 > payWays5.getShow_num()) {
                            PayWays payWays6 = this.n;
                            payWays6.getClass();
                            arrayList2.addAll(listH.subList(0, payWays6.getShow_num()));
                            gj2 gj2Var3 = (gj2) this.c;
                            if (gj2Var3 != null) {
                                TextView textView2 = gj2Var3.D;
                                if (textView2 != null) {
                                    textView2.setVisibility(0);
                                }
                                if (textView2 != null) {
                                    goa.n(new qv7(i3, this, gj2Var3), textView2);
                                }
                            }
                        } else {
                            arrayList2.addAll(listH);
                        }
                    } else {
                        arrayList2.addAll(listH);
                    }
                }
            }
            gj2 gj2Var4 = (gj2) this.c;
            if (gj2Var4 != null) {
                TextView textView3 = gj2Var4.A;
                TextView textView4 = gj2Var4.x;
                ImageView imageView = gj2Var4.s;
                TextView textView5 = gj2Var4.y;
                View view = gj2Var4.J;
                TextView textView6 = gj2Var4.H;
                TextView textView7 = gj2Var4.G;
                ConstraintLayout constraintLayout = gj2Var4.q;
                ObliqueLineTextView obliqueLineTextView = gj2Var4.F;
                ConstraintLayout constraintLayout2 = gj2Var4.r;
                AppCompatTextView appCompatTextView = gj2Var4.E;
                recyclerView = recyclerView3;
                SkuDetail skuDetail3 = this.f2159h;
                if (skuDetail3 != null) {
                    PayWays payWays7 = this.n;
                    if (payWays7 != null) {
                        arrayList = arrayList2;
                        if (payWays7.getShow_good() == 1 && skuDetail3.getType() != 18 && skuDetail3.getType() != 23 && skuDetail3.getType() != 24) {
                            if (skuDetail3.getVip_type() > 0) {
                                constraintLayout.setVisibility(8);
                                constraintLayout2.setVisibility(0);
                                textView6.setText(skuDetail3.getVipTitle());
                                if (skuDetail3.getDiscount_off() == 0) {
                                    textView7.setText(this.m);
                                    obliqueLineTextView.getClass();
                                    obliqueLineTextView.setVisibility(8);
                                    String vipSubtitle = skuDetail3.getVipSubtitle();
                                    if (vipSubtitle == null || vipSubtitle.length() == 0) {
                                        appCompatTextView.getClass();
                                        appCompatTextView.setVisibility(8);
                                        view.getClass();
                                        view.setVisibility(8);
                                    } else {
                                        appCompatTextView.setText(skuDetail3.getVipSubtitle());
                                    }
                                } else {
                                    String strM2 = na4.a.m(skuDetail3.getProduct_id(), skuDetail3.getBasePlanId(), skuDetail3.getIdentifier(), false);
                                    if (strM2 == null) {
                                        strM2 = jl5.h("$", skuDetail3.getPromotion_price());
                                    }
                                    textView7.setText(strM2);
                                    obliqueLineTextView.getClass();
                                    obliqueLineTextView.setVisibility(0);
                                    obliqueLineTextView.setText(this.m);
                                    String vipSubtitle2 = skuDetail3.getVipSubtitle();
                                    if (vipSubtitle2 == null || vipSubtitle2.length() == 0) {
                                        appCompatTextView.getClass();
                                        appCompatTextView.setVisibility(8);
                                        view.getClass();
                                        view.setVisibility(8);
                                    } else {
                                        appCompatTextView.getClass();
                                        appCompatTextView.setVisibility(0);
                                        String vipSubtitle3 = skuDetail3.getVipSubtitle();
                                        Lazy lazy2 = qy9.a;
                                        if (vipSubtitle3 == null) {
                                            vipSubtitle3 = "";
                                        }
                                        String vipSubtitle4 = skuDetail3.getVipSubtitle();
                                        if (vipSubtitle4 == null) {
                                            vipSubtitle4 = "";
                                        }
                                        String str = this.j;
                                        if (StringsKt.M(vipSubtitle4, str, false)) {
                                            vipSubtitle3 = d.u(vipSubtitle3, str, strM2, false);
                                        }
                                        String vipSubtitle5 = skuDetail3.getVipSubtitle();
                                        String str2 = vipSubtitle5 != null ? vipSubtitle5 : "";
                                        String str3 = this.k;
                                        if (StringsKt.M(str2, str3, false)) {
                                            vipSubtitle3 = d.u(vipSubtitle3, str3, this.m, false);
                                        }
                                        appCompatTextView.setText(vipSubtitle3);
                                    }
                                }
                            } else if (skuDetail3.getType() == 19) {
                                constraintLayout.setVisibility(8);
                                constraintLayout2.setVisibility(0);
                                textView7.setText(this.m);
                                obliqueLineTextView.getClass();
                                obliqueLineTextView.setVisibility(8);
                                if (skuDetail3.getBonus() > 0) {
                                    textView6.setText(String.valueOf(skuDetail3.getBonus() + skuDetail3.getCoins()));
                                } else {
                                    textView6.setText(String.valueOf(skuDetail3.getCoins()));
                                }
                                gj2Var4.u.setImageResource(R.drawable.icon_iap_gift);
                                appCompatTextView.getClass();
                                appCompatTextView.setVisibility(0);
                                SkuDetail skuDetail4 = this.f2159h;
                                appCompatTextView.setText(skuDetail4 != null ? skuDetail4.getIap_text() : null);
                            } else {
                                constraintLayout.setVisibility(0);
                                constraintLayout2.setVisibility(8);
                                gj2Var4.B.setText(this.m);
                                SkuDetail skuDetail5 = this.f2159h;
                                if (skuDetail5 != null) {
                                    if (xxa.a.n0()) {
                                        textView5.setText(String.valueOf(skuDetail5.getCoins()));
                                        if (skuDetail5.getBonus() > 0) {
                                            if (textView3 != null) {
                                                textView3.setVisibility(0);
                                            }
                                            if (imageView != null) {
                                                imageView.setVisibility(0);
                                            }
                                            if (textView4 != null) {
                                                textView4.setVisibility(0);
                                            }
                                            if (textView4 != null) {
                                                textView4.setText(String.valueOf(skuDetail5.getBonus()));
                                            }
                                        } else {
                                            if (textView3 != null) {
                                                textView3.setVisibility(8);
                                            }
                                            if (imageView != null) {
                                                imageView.setVisibility(8);
                                            }
                                            if (textView4 != null) {
                                                textView4.setVisibility(8);
                                            }
                                        }
                                    } else {
                                        if (textView3 != null) {
                                            textView3.setVisibility(8);
                                        }
                                        if (imageView != null) {
                                            imageView.setVisibility(8);
                                        }
                                        if (textView4 != null) {
                                            textView4.setVisibility(8);
                                        }
                                        if (skuDetail5.getBonus() > 0) {
                                            strF = skuDetail5.getCoins() + " + " + skuDetail5.getBonus() + " Coins";
                                        } else {
                                            strF = dv9.f(skuDetail5.getCoins(), " Coins");
                                        }
                                        textView5.setText(strF);
                                    }
                                }
                            }
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    constraintLayout.setVisibility(8);
                    constraintLayout2.setVisibility(8);
                    gj2Var4.z.setVisibility(8);
                }
                arrayList.getClass();
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayList);
                observableListMultiTypeAdapter.register(PurchaseItem.class, (ItemViewDelegate) new zn8(this, requireActivity()));
                this.q = observableListMultiTypeAdapter;
                if (recyclerView != null) {
                    recyclerView2 = recyclerView;
                    recyclerView2.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
                } else {
                    recyclerView2 = recyclerView;
                }
                if (recyclerView2 != null) {
                    recyclerView2.addItemDecoration(new ts9(pq1.getColor(requireContext(), R.color.line_divider), 1.0f, z69.a(16.0f), z69.a(16.0f)));
                }
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(this.q);
                }
            }
            recyclerView = recyclerView3;
            arrayList = arrayList2;
            arrayList.getClass();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = new ObservableListMultiTypeAdapter(arrayList);
            observableListMultiTypeAdapter2.register(PurchaseItem.class, (ItemViewDelegate) new zn8(this, requireActivity()));
            this.q = observableListMultiTypeAdapter2;
            if (recyclerView != null) {
                recyclerView2 = recyclerView;
                recyclerView2.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
            } else {
                recyclerView2 = recyclerView;
            }
            if (recyclerView2 != null) {
                recyclerView2.addItemDecoration(new ts9(pq1.getColor(requireContext(), R.color.line_divider), 1.0f, z69.a(16.0f), z69.a(16.0f)));
            }
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.q);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        this.v.clear();
        this.w.clear();
        H();
        super.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        this.v.clear();
        this.w.clear();
        H();
        super.dismissAllowingStateLoss();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        androidx.activity.b bVar;
        setCancelable(false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        v(false);
        Dialog dialog2 = getDialog();
        pk1 pk1Var = dialog2 instanceof pk1 ? (pk1) dialog2 : null;
        if (pk1Var != null && (bVar = pk1Var.c) != null) {
            bVar.b(new yn8(true, 0));
        }
        rv.Y(this, new rz7(this, 10));
        I();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_choose_pay_method_layout;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void x(w wVar) {
        List<PurchaseItem> iap;
        ReportBean reportConfig;
        ReportBean reportConfig2;
        wVar.getClass();
        super.x(wVar);
        ArrayList arrayList = this.r;
        arrayList.clear();
        SkuDetail skuDetail = this.f2159h;
        int vip_type = skuDetail != null ? skuDetail.getVip_type() : 0;
        PayWays payWays = this.n;
        List<PayPromotionItem> iap_promo = null;
        if (vip_type > 0) {
            if (payWays != null) {
                iap = payWays.getSubscription();
            } else {
                iap = null;
            }
        } else if (payWays != null) {
            iap = payWays.getIap();
        } else {
            iap = null;
        }
        Lazy lazy = s2b.a;
        Iterator it = s2b.H(iap).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((PurchaseItem) it.next()).getReport_channel()));
        }
        ShowPayMethodBean showPayMethodBean = this.s;
        showPayMethodBean.setChannel_list(arrayList);
        PayWays payWays2 = this.n;
        showPayMethodBean.setShow_num(payWays2 != null ? Integer.valueOf(payWays2.getShow_num()) : null);
        PayWays payWays3 = this.n;
        showPayMethodBean.setShow_more(payWays3 != null ? Integer.valueOf(payWays3.getShow_more()) : null);
        WebPayConfig webPayConfig = this.f2160i;
        if (webPayConfig != null && (reportConfig2 = webPayConfig.getReportConfig()) != null) {
            reportConfig2.setThirdPayUiStyle(1);
        }
        WebPayConfig webPayConfig2 = this.f2160i;
        if (webPayConfig2 == null || (reportConfig = webPayConfig2.getReportConfig()) == null) {
            return;
        }
        c cVar = lt8.a;
        String sceneName = reportConfig.getSceneName();
        String pageName = reportConfig.getPageName();
        String orderSrc = reportConfig.getOrderSrc();
        String bookId = reportConfig.getBookId();
        String chapterId = reportConfig.getChapterId();
        Integer chapterOrderId = reportConfig.getChapterOrderId();
        String tBookId = reportConfig.getTBookId();
        String clipId = reportConfig.getClipId();
        String clickClipId = reportConfig.getClickClipId();
        String playTraceId = reportConfig.getPlayTraceId();
        SkuDetail skuDetail2 = this.f2159h;
        int vip_type2 = skuDetail2 != null ? skuDetail2.getVip_type() : 0;
        PayPromotionInfo payPromotionInfo = this.o;
        if (vip_type2 > 0) {
            if (payPromotionInfo != null) {
                iap_promo = payPromotionInfo.getSub_promo();
            }
        } else if (payPromotionInfo != null) {
            iap_promo = payPromotionInfo.getIap_promo();
        }
        c.y0(cVar, "choose_page_show", sceneName, pageName, orderSrc, bookId, chapterId, chapterOrderId, tBookId, clipId, clickClipId, playTraceId, 0, this.s, iap_promo, 114688);
    }

    public final PayPromotionItem y(PurchaseItem purchaseItem) {
        List<PayPromotionItem> iap_promo;
        List<PayPromotionItem> sub_promo;
        SkuDetail skuDetail = this.f2159h;
        Object obj = null;
        if (skuDetail == null) {
            return null;
        }
        int report_channel = purchaseItem.getReport_channel();
        Integer numValueOf = Integer.valueOf(report_channel);
        if (report_channel <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : purchaseItem.getReport_channel();
        int vip_type = skuDetail.getVip_type();
        Integer numValueOf2 = Integer.valueOf(vip_type);
        if (vip_type <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : skuDetail.getType();
        int vip_type2 = skuDetail.getVip_type();
        PayPromotionInfo payPromotionInfo = this.o;
        if (vip_type2 <= 0) {
            if (payPromotionInfo == null || (iap_promo = payPromotionInfo.getIap_promo()) == null) {
                return null;
            }
            for (Object obj2 : iap_promo) {
                PayPromotionItem payPromotionItem = (PayPromotionItem) obj2;
                if (payPromotionItem.getReport_channel() == iIntValue && A(payPromotionItem) && B(payPromotionItem.getType())) {
                    obj = obj2;
                    break;
                }
            }
            return (PayPromotionItem) obj;
        }
        if (payPromotionInfo == null || (sub_promo = payPromotionInfo.getSub_promo()) == null) {
            return null;
        }
        for (Object obj3 : sub_promo) {
            PayPromotionItem payPromotionItem2 = (PayPromotionItem) obj3;
            if (payPromotionItem2.getReport_channel() == iIntValue) {
                List<Integer> vip_type3 = payPromotionItem2.getVip_type();
                List<Integer> list = vip_type3;
                if (list == null || list.isEmpty() || vip_type3.contains(Integer.valueOf(iIntValue2))) {
                    if (A(payPromotionItem2) && B(payPromotionItem2.getType())) {
                        obj = obj3;
                        break;
                    }
                }
            }
        }
        return (PayPromotionItem) obj;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}

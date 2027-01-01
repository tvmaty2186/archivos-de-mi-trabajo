package com.newleaf.app.android.victor.paylib.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.b;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.PayPromotionInfo;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.bean.PayWays;
import com.newleaf.app.android.victor.bean.PurchaseButtonStyle;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.ShowPayMethodBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import defpackage.ab6;
import defpackage.am2;
import defpackage.ao8;
import defpackage.bo8;
import defpackage.bt1;
import defpackage.co8;
import defpackage.ct1;
import defpackage.do8;
import defpackage.dv9;
import defpackage.eo8;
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
import defpackage.u8b;
import defpackage.x94;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yn8;
import defpackage.yu0;
import defpackage.z69;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/paylib/dialog/RechargeMethodV2Dialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lam2;", "<init>", "()V", "co8", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RechargeMethodV2Dialog extends BaseBottomDialog<am2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SkuDetail f2161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WebPayConfig f2162i;
    public oc8 j;
    public PayWays k;
    public final PayPromotionInfo l;
    public final ArrayList m;
    public ObservableListMultiTypeAdapter n;
    public final ShowPayMethodBean o;
    public final yu0 p;
    public final String q;
    public final String r;
    public int s;
    public k17 t;
    public final LinkedHashMap u;
    public final LinkedHashMap v;
    public xw5 w;
    public final Lazy x;

    public RechargeMethodV2Dialog() {
        k kVar = k.k;
        this.k = k.g(kVar);
        UserSysConfigInfo userSysConfigInfoT = kVar.t();
        this.l = userSysConfigInfoT != null ? userSysConfigInfoT.getThird_pay_promo() : null;
        this.m = new ArrayList();
        this.o = new ShowPayMethodBean();
        this.p = new yu0(7, false);
        this.q = "-F_P-";
        this.r = "-S_P-";
        this.u = new LinkedHashMap();
        this.v = new LinkedHashMap();
        this.e = false;
        this.f = true;
        this.x = kotlin.a.b(new ao8(this, 1));
    }

    public static String A(co8 co8Var) {
        long jCurrentTimeMillis = co8Var.c - (System.currentTimeMillis() / 1000);
        if (jCurrentTimeMillis <= 0) {
            return null;
        }
        return js1.i(co8Var.d, ": ", String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jCurrentTimeMillis / 3600), Long.valueOf((jCurrentTimeMillis % 3600) / 60), Long.valueOf(jCurrentTimeMillis % 60)}, 3)));
    }

    public static boolean B(PayPromotionItem payPromotionItem) {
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

    public static boolean C(String str) {
        return d.q(str, "bonus", true) || d.q(str, "points", true) || d.q(str, "discount", true) || d.q(str, "first_discount", true);
    }

    public static void D(ImageView imageView, String str) {
        imageView.setImageDrawable(null);
        Set set = x94.a;
        x94.g(str, imageView, null, null, null, new Pair(0, 0), false, false, false, null, 8156);
    }

    public static void E(AppCompatTextView appCompatTextView, String str) {
        if (appCompatTextView != null) {
            try {
                appCompatTextView.getLayoutParams().width = ((int) appCompatTextView.getPaint().measureText(str)) + appCompatTextView.getPaddingLeft() + appCompatTextView.getPaddingRight() + z69.a(0.25f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static String z(SkuDetail skuDetail) {
        String strM = na4.a.m(skuDetail.getProduct_id(), skuDetail.getBasePlanId(), skuDetail.getIdentifier(), true);
        return strM == null ? jl5.h("$", skuDetail.getPrice()) : strM;
    }

    public final int F(int i2, String str) {
        if (str != null) {
            try {
                if (!StringsKt.V(str)) {
                    if (!d.y(str, SubSlotAdStatusManager.SPLIT_S, false)) {
                        str = SubSlotAdStatusManager.SPLIT_S.concat(str);
                    }
                    return Color.parseColor(str);
                }
            } catch (Exception unused) {
                return pq1.getColor(requireContext(), i2);
            }
        }
        return pq1.getColor(requireContext(), i2);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    public final void H(PurchaseItem purchaseItem) {
        List<PayPromotionItem> iap_promo;
        com.newleaf.app.android.victor.paylib.a.l.f = purchaseItem;
        WebPayConfig webPayConfig = this.f2162i;
        if (webPayConfig != null) {
            webPayConfig.setPurchaseItem(purchaseItem);
        }
        int type = purchaseItem.getType();
        PurchaseItem.Companion.getClass();
        int i2 = PurchaseItem.NATIVE;
        WebPayConfig webPayConfig2 = this.f2162i;
        Lazy lazy = this.x;
        xw5 xw5Var = null;
        if (type == i2) {
            if (webPayConfig2 == null) {
                return;
            }
            Context context = getContext();
            xw5 xw5Var2 = this.w;
            if (xw5Var2 != null) {
                xw5Var = xw5Var2;
            } else if (context != null) {
                xw5Var = new xw5(context);
                this.w = xw5Var;
            }
            if (xw5Var != null) {
                xw5Var.show();
            }
            dismissAllowingStateLoss();
            na4.a.w(webPayConfig2, (do8) lazy.getValue());
            return;
        }
        if (webPayConfig2 != null) {
            webPayConfig2.setThirdPayUrl(purchaseItem.getJump_url());
        }
        WebPayConfig webPayConfig3 = this.f2162i;
        if (webPayConfig3 != null) {
            SkuDetail skuDetail = this.f2161h;
            int vip_type = skuDetail != null ? skuDetail.getVip_type() : 0;
            PayPromotionInfo payPromotionInfo = this.l;
            if (vip_type > 0) {
                if (payPromotionInfo != null) {
                    iap_promo = payPromotionInfo.getSub_promo();
                } else {
                    iap_promo = null;
                }
            } else if (payPromotionInfo != null) {
                iap_promo = payPromotionInfo.getIap_promo();
            } else {
                iap_promo = null;
            }
            webPayConfig3.setDiscountChannelInfo(iap_promo);
        }
        WebPayConfig webPayConfig4 = this.f2162i;
        if (webPayConfig4 == null) {
            return;
        }
        Context context2 = getContext();
        xw5 xw5Var3 = this.w;
        if (xw5Var3 != null) {
            xw5Var = xw5Var3;
        } else if (context2 != null) {
            xw5Var = new xw5(context2);
            this.w = xw5Var;
        }
        if (xw5Var != null) {
            xw5Var.show();
        }
        dismissAllowingStateLoss();
        com.newleaf.app.android.victor.paylib.webpay.a.f.g(webPayConfig4, (do8) lazy.getValue());
    }

    public final void I() {
        View view;
        am2 am2Var = (am2) this.c;
        if (am2Var == null) {
            return;
        }
        NestedScrollView nestedScrollView = am2Var.y;
        FragmentActivity activity = getActivity();
        if (activity != null && u8b.m(activity)) {
            u();
            return;
        }
        int iMax = Math.max(1, ((int) (z69.h() * 0.8f)) - (am2Var.d.getMeasuredHeight() - nestedScrollView.getMeasuredHeight()));
        int measuredHeight = nestedScrollView.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = nestedScrollView.getLayoutParams();
        if (measuredHeight > 0) {
            iMax = Math.min(measuredHeight, iMax);
        }
        layoutParams.height = iMax;
        nestedScrollView.setLayoutParams(layoutParams);
        nestedScrollView.requestLayout();
        am2 am2Var2 = (am2) this.c;
        if (am2Var2 == null || (view = am2Var2.d) == null) {
            return;
        }
        view.post(new bo8(this, 2));
    }

    public final void J(WebPayConfig webPayConfig) {
        this.f2162i = webPayConfig;
    }

    public final void K(PayWays payWays) {
        this.k = payWays;
    }

    public final void L(SkuDetail skuDetail) {
        this.f2161h = skuDetail;
    }

    public final void M() {
        bt1 bt1Var;
        k17 k17Var = this.t;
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
        this.t = null;
    }

    public final void O() {
        String button_color;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ArrayList arrayList = this.m;
        boolean zIsEmpty = arrayList.isEmpty();
        boolean z = !zIsEmpty;
        am2 am2Var = (am2) this.c;
        if (am2Var != null && (constraintLayout2 = am2Var.w) != null) {
            constraintLayout2.setEnabled(z);
        }
        am2 am2Var2 = (am2) this.c;
        if (am2Var2 != null && (constraintLayout = am2Var2.w) != null) {
            constraintLayout.setAlpha(!zIsEmpty ? 1.0f : 0.5f);
        }
        PurchaseItem purchaseItem = (PurchaseItem) CollectionsKt.R(this.s, arrayList);
        am2 am2Var3 = (am2) this.c;
        if (am2Var3 != null) {
            ImageView imageView = am2Var3.u;
            TextView textView = am2Var3.E;
            PurchaseButtonStyle button_style = purchaseItem != null ? purchaseItem.getButton_style() : null;
            int iF = F(R.color.texticon_primary, button_style != null ? button_style.getText_color() : null);
            ConstraintLayout constraintLayout3 = am2Var3.w;
            if (button_style == null || (button_color = button_style.getButton_color()) == null) {
                button_color = purchaseItem != null ? purchaseItem.getButton_color() : null;
            }
            int iF2 = F(R.color.button_brand_normal, button_color);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(z69.a(4.0f));
            gradientDrawable.setColor(iF2);
            constraintLayout3.setBackground(gradientDrawable);
            textView.setText(button_style != null ? button_style.getText() : null);
            textView.setTextColor(iF);
            String icon = button_style != null ? button_style.getIcon() : null;
            if (button_style != null && (icon == null || StringsKt.V(icon))) {
                imageView.getClass();
                imageView.setVisibility(8);
            } else {
                imageView.getClass();
                imageView.setVisibility(0);
                Set set = x94.a;
                x94.g(icon, imageView, null, null, null, new Pair(0, 0), false, false, false, null, 8156);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final void P() {
        List<PurchaseItem> iap;
        View view;
        View view2;
        View view3;
        MaxHeightRecyclerView maxHeightRecyclerView;
        MaxHeightRecyclerView maxHeightRecyclerView2;
        String strF;
        ConstraintLayout constraintLayout;
        LinearLayout linearLayout;
        ImageView imageView;
        Window window;
        WindowManager.LayoutParams attributes;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = 0.65f;
        }
        am2 am2Var = (am2) this.c;
        if (am2Var != null && (imageView = am2Var.t) != null) {
            goa.n(new ao8(this, 2), imageView);
        }
        am2 am2Var2 = (am2) this.c;
        if (am2Var2 != null && (linearLayout = am2Var2.x) != null) {
            goa.n(new ao8(this, 3), linearLayout);
        }
        am2 am2Var3 = (am2) this.c;
        if (am2Var3 != null && (constraintLayout = am2Var3.w) != null) {
            goa.n(new ao8(this, 4), constraintLayout);
        }
        SkuDetail skuDetail = this.f2161h;
        int vip_type = skuDetail != null ? skuDetail.getVip_type() : 0;
        PayWays payWays = this.k;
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
            O();
        } else {
            SkuDetail skuDetail2 = this.f2161h;
            ArrayList arrayList = this.m;
            if (skuDetail2 != null) {
                arrayList.clear();
                Lazy lazy = s2b.a;
                List listH = s2b.H(iap);
                PayWays payWays2 = this.k;
                int show_num = payWays2 != null ? payWays2.getShow_num() : 0;
                PayWays payWays3 = this.k;
                if (payWays3 == null || payWays3.getShow_more() != 1 || listH.size() <= show_num) {
                    arrayList.addAll(listH);
                } else {
                    arrayList.addAll(listH.subList(0, show_num));
                    am2 am2Var4 = (am2) this.c;
                    if (am2Var4 != null) {
                        TextView textView = am2Var4.J;
                        textView.setVisibility(0);
                        goa.n(new qv7(16, this, am2Var4), textView);
                    }
                }
            }
            this.s = arrayList.isEmpty() ? -1 : 0;
            am2 am2Var5 = (am2) this.c;
            if (am2Var5 != null) {
                TextView textView2 = am2Var5.G;
                TextView textView3 = am2Var5.C;
                ImageView imageView2 = am2Var5.s;
                TextView textView4 = am2Var5.D;
                View view4 = am2Var5.O;
                TextView textView5 = am2Var5.N;
                TextView textView6 = am2Var5.M;
                ConstraintLayout constraintLayout2 = am2Var5.q;
                ObliqueLineTextView obliqueLineTextView = am2Var5.L;
                ConstraintLayout constraintLayout3 = am2Var5.r;
                AppCompatTextView appCompatTextView = am2Var5.K;
                SkuDetail skuDetail3 = this.f2161h;
                if (skuDetail3 != null) {
                    PayWays payWays4 = this.k;
                    if (payWays4 == null || payWays4.getShow_good() != 1 || skuDetail3.getType() == 18 || skuDetail3.getType() == 23 || skuDetail3.getType() == 24) {
                        constraintLayout2.getClass();
                        constraintLayout2.setVisibility(8);
                        constraintLayout3.getClass();
                        constraintLayout3.setVisibility(8);
                        TextView textView7 = am2Var5.F;
                        textView7.getClass();
                        textView7.setVisibility(8);
                    } else if (skuDetail3.getVip_type() > 0) {
                        constraintLayout2.getClass();
                        constraintLayout2.setVisibility(8);
                        constraintLayout3.getClass();
                        constraintLayout3.setVisibility(0);
                        textView5.setText(skuDetail3.getVipTitle());
                        textView6.setText(z(skuDetail3));
                        if (skuDetail3.getDiscount_off() == 0) {
                            obliqueLineTextView.getClass();
                            obliqueLineTextView.setVisibility(8);
                            String vipSubtitle = skuDetail3.getVipSubtitle();
                            if (vipSubtitle == null || vipSubtitle.length() == 0) {
                                appCompatTextView.getClass();
                                appCompatTextView.setVisibility(8);
                                view4.getClass();
                                view4.setVisibility(8);
                            } else {
                                appCompatTextView.setText(skuDetail3.getVipSubtitle());
                            }
                        } else {
                            String strM = na4.a.m(skuDetail3.getProduct_id(), skuDetail3.getBasePlanId(), skuDetail3.getIdentifier(), false);
                            if (strM == null) {
                                strM = jl5.h("$", skuDetail3.getPromotion_price());
                            }
                            textView6.setText(strM);
                            obliqueLineTextView.getClass();
                            obliqueLineTextView.setVisibility(0);
                            obliqueLineTextView.setText(z(skuDetail3));
                            String vipSubtitle2 = skuDetail3.getVipSubtitle();
                            if (vipSubtitle2 == null || vipSubtitle2.length() == 0) {
                                appCompatTextView.getClass();
                                appCompatTextView.setVisibility(8);
                                view4.getClass();
                                view4.setVisibility(8);
                            } else {
                                appCompatTextView.getClass();
                                appCompatTextView.setVisibility(0);
                                String vipSubtitle3 = skuDetail3.getVipSubtitle();
                                Lazy lazy2 = qy9.a;
                                if (vipSubtitle3 == null) {
                                    vipSubtitle3 = "";
                                }
                                appCompatTextView.setText(d.u(d.u(vipSubtitle3, this.q, strM, false), this.r, z(skuDetail3), false));
                            }
                        }
                    } else if (skuDetail3.getType() == 19) {
                        constraintLayout2.getClass();
                        constraintLayout2.setVisibility(8);
                        constraintLayout3.getClass();
                        constraintLayout3.setVisibility(0);
                        textView6.setText(z(skuDetail3));
                        obliqueLineTextView.getClass();
                        obliqueLineTextView.setVisibility(8);
                        textView5.setText(skuDetail3.getBonus() > 0 ? String.valueOf(skuDetail3.getBonus() + skuDetail3.getCoins()) : String.valueOf(skuDetail3.getCoins()));
                        am2Var5.v.setImageResource(R.drawable.icon_iap_gift);
                        appCompatTextView.getClass();
                        appCompatTextView.setVisibility(0);
                        SkuDetail skuDetail4 = this.f2161h;
                        appCompatTextView.setText(skuDetail4 != null ? skuDetail4.getIap_text() : null);
                    } else {
                        constraintLayout2.getClass();
                        constraintLayout2.setVisibility(0);
                        constraintLayout3.getClass();
                        constraintLayout3.setVisibility(8);
                        TextView textView8 = am2Var5.H;
                        if (textView8 != null) {
                            textView8.setText(z(skuDetail3));
                        }
                        SkuDetail skuDetail5 = this.f2161h;
                        if (skuDetail5 != null) {
                            if (xxa.a.n0()) {
                                textView4.setText(String.valueOf(skuDetail5.getCoins()));
                                if (skuDetail5.getBonus() > 0) {
                                    textView2.getClass();
                                    textView2.setVisibility(0);
                                    imageView2.getClass();
                                    imageView2.setVisibility(0);
                                    textView3.getClass();
                                    textView3.setVisibility(0);
                                    textView3.setText(String.valueOf(skuDetail5.getBonus()));
                                } else {
                                    textView2.getClass();
                                    textView2.setVisibility(8);
                                    imageView2.getClass();
                                    imageView2.setVisibility(8);
                                    textView3.getClass();
                                    textView3.setVisibility(8);
                                }
                            } else {
                                textView2.getClass();
                                textView2.setVisibility(8);
                                imageView2.getClass();
                                imageView2.setVisibility(8);
                                textView3.getClass();
                                textView3.setVisibility(8);
                                if (skuDetail5.getBonus() > 0) {
                                    strF = skuDetail5.getCoins() + " + " + skuDetail5.getBonus() + " Coins";
                                } else {
                                    strF = dv9.f(skuDetail5.getCoins(), " Coins");
                                }
                                textView4.setText(strF);
                            }
                        }
                    }
                }
            }
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayList);
            observableListMultiTypeAdapter.register(PurchaseItem.class, (ItemViewDelegate) new eo8(this, requireActivity()));
            this.n = observableListMultiTypeAdapter;
            am2 am2Var6 = (am2) this.c;
            if (am2Var6 != null && (maxHeightRecyclerView2 = am2Var6.B) != null) {
                maxHeightRecyclerView2.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
            }
            am2 am2Var7 = (am2) this.c;
            if (am2Var7 != null && (maxHeightRecyclerView = am2Var7.B) != null) {
                maxHeightRecyclerView.setAdapter(this.n);
            }
            O();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && u8b.m(activity)) {
            am2 am2Var8 = (am2) this.c;
            ViewGroup.LayoutParams layoutParams = (am2Var8 == null || (view3 = am2Var8.z) == null) ? null : view3.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = 8388613;
                am2 am2Var9 = (am2) this.c;
                if (am2Var9 != null && (view2 = am2Var9.z) != null) {
                    view2.setLayoutParams(layoutParams2);
                }
            }
        }
        am2 am2Var10 = (am2) this.c;
        if (am2Var10 == null || (view = am2Var10.d) == null) {
            return;
        }
        view.post(new bo8(this, 1));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        this.u.clear();
        this.v.clear();
        M();
        super.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        this.u.clear();
        this.v.clear();
        M();
        super.dismissAllowingStateLoss();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        b bVar;
        setCancelable(false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        v(false);
        Dialog dialog2 = getDialog();
        pk1 pk1Var = dialog2 instanceof pk1 ? (pk1) dialog2 : null;
        if (pk1Var != null && (bVar = pk1Var.c) != null) {
            bVar.b(new yn8(true, 1));
        }
        rv.Y(this, new rz7(this, 11));
        P();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_recharge_method_v2_layout;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void x(w wVar) {
        List<PurchaseItem> iap;
        ReportBean reportConfig;
        ReportBean reportConfig2;
        wVar.getClass();
        super.x(wVar);
        ArrayList arrayList = this.m;
        arrayList.clear();
        SkuDetail skuDetail = this.f2161h;
        int vip_type = skuDetail != null ? skuDetail.getVip_type() : 0;
        PayWays payWays = this.k;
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
        ShowPayMethodBean showPayMethodBean = this.o;
        showPayMethodBean.getChannel_list().clear();
        Lazy lazy = s2b.a;
        for (PurchaseItem purchaseItem : s2b.H(iap)) {
            arrayList.add(purchaseItem);
            showPayMethodBean.getChannel_list().add(Integer.valueOf(purchaseItem.getReport_channel()));
        }
        PayWays payWays2 = this.k;
        showPayMethodBean.setShow_num(payWays2 != null ? Integer.valueOf(payWays2.getShow_num()) : null);
        PayWays payWays3 = this.k;
        showPayMethodBean.setShow_more(payWays3 != null ? Integer.valueOf(payWays3.getShow_more()) : null);
        PurchaseItem purchaseItem2 = (PurchaseItem) CollectionsKt.R(this.s, arrayList);
        WebPayConfig webPayConfig = this.f2162i;
        if (webPayConfig != null && (reportConfig2 = webPayConfig.getReportConfig()) != null) {
            reportConfig2.setThirdPayUiStyle(2);
        }
        WebPayConfig webPayConfig2 = this.f2162i;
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
        int report_channel = purchaseItem2 != null ? purchaseItem2.getReport_channel() : 0;
        SkuDetail skuDetail2 = this.f2161h;
        int vip_type2 = skuDetail2 != null ? skuDetail2.getVip_type() : 0;
        PayPromotionInfo payPromotionInfo = this.l;
        if (vip_type2 > 0) {
            if (payPromotionInfo != null) {
                iap_promo = payPromotionInfo.getSub_promo();
            }
        } else if (payPromotionInfo != null) {
            iap_promo = payPromotionInfo.getIap_promo();
        }
        c.y0(cVar, "choose_page_show", sceneName, pageName, orderSrc, bookId, chapterId, chapterOrderId, tBookId, clipId, clickClipId, playTraceId, report_channel, this.o, iap_promo, 98304);
    }

    public final PayPromotionItem y(PurchaseItem purchaseItem) {
        List<PayPromotionItem> iap_promo;
        List<PayPromotionItem> sub_promo;
        SkuDetail skuDetail = this.f2161h;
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
        PayPromotionInfo payPromotionInfo = this.l;
        if (vip_type2 <= 0) {
            if (payPromotionInfo == null || (iap_promo = payPromotionInfo.getIap_promo()) == null) {
                return null;
            }
            for (Object obj2 : iap_promo) {
                PayPromotionItem payPromotionItem = (PayPromotionItem) obj2;
                if (payPromotionItem.getReport_channel() == iIntValue && B(payPromotionItem) && C(payPromotionItem.getType())) {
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
                    if (B(payPromotionItem2) && C(payPromotionItem2.getType())) {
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

package com.newleaf.app.android.victor.paylib;

import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.appsflyer.AppsFlyerProperties;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PayEnterDirectly;
import com.newleaf.app.android.victor.bean.PayWays;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodDialog;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.SBUtil;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.b46;
import defpackage.fa4;
import defpackage.gx;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.mc8;
import defpackage.na4;
import defpackage.nc8;
import defpackage.oc8;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pc8;
import defpackage.qc4;
import defpackage.r32;
import defpackage.s2b;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yz0;
import defpackage.yzb;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final a l = mc8.a;
    public WebPayConfig a;
    public SkuDetail b;
    public nc8 c;
    public WeakReference d;
    public boolean e;
    public PurchaseItem f;
    public LinkedHashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PayWays f2155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2156i;
    public xw5 j;
    public oc8 k;

    public static String a(WebPayConfig webPayConfig) {
        String strValueOf;
        String strEncryptSrc;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AppsFlyerProperties.CHANNEL, AppConstants.CHANNEL_ID);
        l lVar = xxa.a;
        linkedHashMap.put("userId", lVar.A());
        linkedHashMap.put("sessionId", lVar.v());
        linkedHashMap.put(Keys.Auth.LANGUAGE, r32.s());
        linkedHashMap.put("apiVersion", AppConstants.API_VERSION);
        linkedHashMap.put("clientVer", gx.f());
        linkedHashMap.put("device_id", gx.g());
        if (webPayConfig != null) {
            try {
                strValueOf = SBUtil.getSystemLaunchTime(gx.b());
            } catch (Exception unused) {
                strValueOf = String.valueOf(System.currentTimeMillis());
            }
            linkedHashMap.put("clientSignature", strValueOf);
            linkedHashMap.put("externalTransactionToken", webPayConfig.getExternalTransactionToken());
            linkedHashMap.put("orderId", webPayConfig.getOrderId());
            linkedHashMap.put("complianceToken", webPayConfig.getComplianceToken());
            linkedHashMap.put("createOrderTime", webPayConfig.getCreateOrderTime());
            if (webPayConfig.getWithCoupon() != null) {
                linkedHashMap.put("with_resume_pause_coupon", webPayConfig.getWithCoupon());
            }
            WebPayConfig.WebSkuDetail webSkuDetail = webPayConfig.getWebSkuDetail();
            if (webSkuDetail != null) {
                linkedHashMap.put("coins", Integer.valueOf(webSkuDetail.getCoins()));
                linkedHashMap.put("bonus", Integer.valueOf(webSkuDetail.getBonus()));
                linkedHashMap.put("vipSubTitle", webSkuDetail.getVipSubTitle());
                linkedHashMap.put("vipType", webSkuDetail.getVipType());
                linkedHashMap.put("discountId", webSkuDetail.getOfferId());
                linkedHashMap.put("gid", Integer.valueOf(webSkuDetail.getGid()));
                linkedHashMap.put("discountPrice", webSkuDetail.getDiscountPrice());
                linkedHashMap.put("showPrice", webSkuDetail.getShowPrice());
                linkedHashMap.put("reportPrice", webSkuDetail.getReportPrice());
                linkedHashMap.put("currency", webSkuDetail.getCurrency());
                linkedHashMap.put("priceMicros", Long.valueOf(webSkuDetail.getPriceMicros()));
                linkedHashMap.put("isSubscribe", Boolean.valueOf(webSkuDetail.getIsSub()));
                linkedHashMap.put("channelSku", webSkuDetail.getProductId());
                linkedHashMap.put("promotionNum", Integer.valueOf(webSkuDetail.getPromotionNum()));
                linkedHashMap.put("payChannel", Integer.valueOf(webSkuDetail.getPayChannel()));
                linkedHashMap.put("createOrderSrc", webSkuDetail.getCreateOrderSrc());
                linkedHashMap.put("discount_config_id", webSkuDetail.getDiscountId());
            }
            ReportBean reportConfig = webPayConfig.getReportConfig();
            if (reportConfig != null) {
                linkedHashMap.put("pageName", reportConfig.getPageName());
                linkedHashMap.put("traceId", reportConfig.getTraceId());
                linkedHashMap.put("bookId", reportConfig.getBookId());
                linkedHashMap.put("chapterId", reportConfig.getChapterId());
                linkedHashMap.put("chapterOrderId", reportConfig.getChapterOrderId());
                linkedHashMap.put("tBookId", reportConfig.getTBookId());
                linkedHashMap.put("clipId", reportConfig.getClipId());
                linkedHashMap.put("clickClipId", reportConfig.getClickClipId());
                linkedHashMap.put("playTraceId", reportConfig.getPlayTraceId());
                linkedHashMap.put("orderSrc", reportConfig.getOrderSrc());
                linkedHashMap.put("screenType", reportConfig.getScreenType());
                linkedHashMap.put("pay_mode", reportConfig.getPayMode());
            }
        }
        try {
            strEncryptSrc = SBUtil.encryptSrc(qc4.a.toJson(linkedHashMap), SBUtil.PRIVATE_KEY_VERSION);
        } catch (Exception e) {
            e.printStackTrace();
            strEncryptSrc = "";
        }
        String strEncode = Uri.encode(strEncryptSrc);
        strEncode.getClass();
        return strEncode;
    }

    public static void b(a aVar, String str) {
        Integer numValueOf = Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK);
        aVar.e = false;
        aVar.f2155h = null;
        pa2 pa2Var = ow2.a;
        ki1.C(fa4.a, b46.a, null, new PurchaseManager$fail$1(aVar, 101, str, numValueOf, null), 2);
    }

    public static String c(WebPayConfig webPayConfig) {
        String thirdPayUrl = webPayConfig != null ? webPayConfig.getThirdPayUrl() : null;
        if (TextUtils.isEmpty(thirdPayUrl)) {
            k kVar = k.k;
            thirdPayUrl = !TextUtils.isEmpty(kVar.i()) ? kVar.i() : AppConstants.INSTANCE.getTHIRD_PAY_URL();
        }
        if (thirdPayUrl == null || thirdPayUrl.length() <= 0) {
            return thirdPayUrl;
        }
        if (StringsKt.M(thirdPayUrl, "?", false)) {
            return ((Object) thirdPayUrl) + "&lang=" + r32.s() + "&p=" + a(webPayConfig);
        }
        return ((Object) thirdPayUrl) + "?lang=" + r32.s() + "&p=" + a(webPayConfig);
    }

    public final void d() {
        xw5 xw5Var = this.j;
        if (xw5Var != null) {
            xw5Var.show();
        }
        b bVar = na4.a;
        WebPayConfig webPayConfig = this.a;
        webPayConfig.getClass();
        bVar.w(webPayConfig, this.k);
    }

    public final boolean e() {
        WeakReference weakReference = this.d;
        FragmentActivity fragmentActivity = weakReference != null ? (FragmentActivity) weakReference.get() : null;
        return (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) ? false : true;
    }

    public final void f(int i2, PayEnterDirectly payEnterDirectly) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("jump_status", Integer.valueOf(i2));
        if (i2 == 3) {
            linkedHashMap.put("direct_channels", payEnterDirectly != null ? Integer.valueOf(payEnterDirectly.getDirectChannel()) : null);
            linkedHashMap.put("applicable_scenes", payEnterDirectly != null ? payEnterDirectly.getApplicable_scenes() : null);
        }
        this.g = linkedHashMap;
    }

    public final void g(boolean z) {
        this.f2156i = z;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0243  */
    public final void h(FragmentActivity fragmentActivity, SkuDetail skuDetail, ReportBean reportBean, nc8 nc8Var) {
        List<PurchaseItem> iap;
        List<PurchaseItem> list;
        PurchaseItem purchaseItem;
        PayEnterDirectly enter_directly;
        List<Integer> applicable_scenes;
        Integer purchaseScene;
        Integer purchaseScene2;
        UserInfo userInfoB;
        HashMap<String, Object> additionalInfo;
        oc8 oc8Var = this.k;
        fragmentActivity.getClass();
        nc8Var.getClass();
        this.d = new WeakReference(fragmentActivity);
        if (skuDetail == null || !e()) {
            b(this, ji1.o(R.string.purchase_failed));
            return;
        }
        fragmentActivity.getLifecycle().a(new pc8(this, 1));
        this.e = true;
        this.c = nc8Var;
        this.j = new xw5(fragmentActivity);
        this.b = skuDetail;
        this.g = null;
        WebPayConfig webPayConfig = new WebPayConfig();
        webPayConfig.setWebSkuDetail(webPayConfig.convertToWebSkuDetail(skuDetail));
        webPayConfig.setSkuDetail(skuDetail);
        webPayConfig.setReportConfig(reportBean);
        k kVar = k.k;
        webPayConfig.setShowThirdPayUrl(!TextUtils.isEmpty(kVar.i()) ? kVar.i() : AppConstants.INSTANCE.getTHIRD_PAY_URL());
        webPayConfig.setThirdPayUrl(c(webPayConfig));
        this.a = webPayConfig;
        UserSysConfigInfo userSysConfigInfoT = kVar.t();
        this.f2155h = yzb.G(userSysConfigInfoT != null ? userSysConfigInfoT.getApp_pay_ways() : null, skuDetail);
        c cVar = lt8.a;
        String sceneName = reportBean != null ? reportBean.getSceneName() : null;
        String pageName = reportBean != null ? reportBean.getPageName() : null;
        Integer numValueOf = Integer.valueOf(skuDetail.getGid());
        String product_id = skuDetail.getProduct_id();
        Integer numValueOf2 = Integer.valueOf(skuDetail.calculatePriceAmount());
        String orderSrc = reportBean != null ? reportBean.getOrderSrc() : null;
        int uiStyle = reportBean != null ? reportBean.getUiStyle() : -1;
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", "click");
        linkedHashMap.put("_scene_name", sceneName);
        linkedHashMap.put("_page_name", pageName);
        linkedHashMap.put("_app_sku", numValueOf);
        linkedHashMap.put("_channel_sku", product_id);
        linkedHashMap.put("_order_amount", numValueOf2);
        linkedHashMap.put("pay_channel", 1000);
        yz0.t(linkedHashMap, "_order_src", orderSrc, uiStyle, "ui_style");
        cVar.I("m_custom_event", "sku_click", linkedHashMap);
        WebPayConfig webPayConfig2 = this.a;
        if (webPayConfig2 != null) {
            HashMap<String, Object> map = new HashMap<>();
            if (reportBean != null && (additionalInfo = reportBean.getAdditionalInfo()) != null) {
                map.putAll(additionalInfo);
            }
            map.put("is_pay_method_choose_retain", 0);
            webPayConfig2.setAdditionalInfo(map);
        }
        if (this.f2156i) {
            f(5, null);
            d();
            return;
        }
        l lVar = xxa.a;
        if (lVar.c()) {
            Lazy lazy = s2b.a;
            if (s2b.q()) {
                UserInfo userInfoB2 = lVar.B();
                if ((userInfoB2 != null ? userInfoB2.getIs_russia_user() : false) && (userInfoB = lVar.B()) != null && !userInfoB.getChecus_audit_switch()) {
                    f(1, null);
                    xw5 xw5Var = this.j;
                    if (xw5Var != null) {
                        xw5Var.show();
                    }
                    com.newleaf.app.android.victor.paylib.webpay.a aVar = com.newleaf.app.android.victor.paylib.webpay.a.f;
                    WebPayConfig webPayConfig3 = this.a;
                    webPayConfig3.getClass();
                    aVar.g(webPayConfig3, oc8Var);
                    return;
                }
            }
        }
        if (((reportBean == null || (purchaseScene2 = reportBean.getPurchaseScene()) == null) ? 0 : purchaseScene2.intValue()) > 0) {
            int iIntValue = (reportBean == null || (purchaseScene = reportBean.getPurchaseScene()) == null) ? 0 : purchaseScene.intValue();
            PayWays payWays = this.f2155h;
            if (payWays == null || (enter_directly = payWays.getEnter_directly()) == null) {
                PayWays payWaysG = k.g(kVar);
                enter_directly = payWaysG != null ? payWaysG.getEnter_directly() : null;
            }
            if (enter_directly != null && enter_directly.getDirectChannel() > 0) {
                List<Integer> applicable_scenes2 = enter_directly.getApplicable_scenes();
                if ((applicable_scenes2 != null ? applicable_scenes2.size() : 0) > 0 && (applicable_scenes = enter_directly.getApplicable_scenes()) != null && applicable_scenes.contains(Integer.valueOf(iIntValue))) {
                    xw5 xw5Var2 = this.j;
                    if (xw5Var2 != null) {
                        xw5Var2.show();
                    }
                    PayWays payWays2 = this.f2155h;
                    PayEnterDirectly enter_directly2 = payWays2 != null ? payWays2.getEnter_directly() : null;
                    f(3, enter_directly2);
                    WebPayConfig webPayConfig4 = this.a;
                    if (webPayConfig4 != null) {
                        PurchaseItem purchaseItem2 = new PurchaseItem();
                        purchaseItem2.setReport_channel(enter_directly2 != null ? enter_directly2.getDirectChannel() : 0);
                        purchaseItem2.setPayType(enter_directly2 != null ? enter_directly2.getPayType() : 0);
                        purchaseItem2.setJump_url(enter_directly2 != null ? enter_directly2.getJump_url() : null);
                        purchaseItem2.setType(enter_directly2 != null ? enter_directly2.getType() : 0);
                        webPayConfig4.setPurchaseItem(purchaseItem2);
                    }
                    WebPayConfig webPayConfig5 = this.a;
                    if (webPayConfig5 != null) {
                        webPayConfig5.setThirdPayUrl(enter_directly2 != null ? enter_directly2.getJump_url() : null);
                    }
                    com.newleaf.app.android.victor.paylib.webpay.a aVar2 = com.newleaf.app.android.victor.paylib.webpay.a.f;
                    WebPayConfig webPayConfig6 = this.a;
                    webPayConfig6.getClass();
                    aVar2.g(webPayConfig6, oc8Var);
                    return;
                }
            }
        }
        int vip_type = skuDetail.getVip_type();
        PayWays payWays3 = this.f2155h;
        if (vip_type > 0) {
            if (payWays3 != null) {
                iap = payWays3.getSubscription();
                list = iap;
            } else {
                list = null;
            }
        } else if (payWays3 != null) {
            iap = payWays3.getIap();
            list = iap;
        } else {
            list = null;
        }
        if ((list != null ? list.size() : 0) <= 1) {
            if ((list != null ? list.size() : 0) != 1) {
                f(4, null);
                d();
                return;
            }
            f(2, null);
            this.f = list != null ? list.get(0) : null;
            if (list != null && (purchaseItem = list.get(0)) != null && purchaseItem.getType() == 1) {
                d();
                return;
            }
            xw5 xw5Var3 = this.j;
            if (xw5Var3 != null) {
                xw5Var3.show();
            }
            WebPayConfig webPayConfig7 = this.a;
            if (webPayConfig7 != null) {
                webPayConfig7.setPurchaseItem(list != null ? list.get(0) : null);
            }
            WebPayConfig webPayConfig8 = this.a;
            if (webPayConfig8 != null) {
                PurchaseItem purchaseItem3 = this.f;
                webPayConfig8.setThirdPayUrl(purchaseItem3 != null ? purchaseItem3.getJump_url() : null);
            }
            com.newleaf.app.android.victor.paylib.webpay.a aVar3 = com.newleaf.app.android.victor.paylib.webpay.a.f;
            WebPayConfig webPayConfig9 = this.a;
            webPayConfig9.getClass();
            aVar3.g(webPayConfig9, oc8Var);
            return;
        }
        f(0, null);
        if (!e()) {
            b(this, ji1.o(R.string.purchase_failed));
            return;
        }
        PayWays payWays4 = this.f2155h;
        if (payWays4 == null || payWays4.getShow_style() != 2) {
            RechargeMethodDialog rechargeMethodDialog = new RechargeMethodDialog();
            rechargeMethodDialog.f2159h = this.b;
            rechargeMethodDialog.f2160i = this.a;
            rechargeMethodDialog.l = oc8Var;
            rechargeMethodDialog.n = this.f2155h;
            WeakReference weakReference = this.d;
            weakReference.getClass();
            Object obj = weakReference.get();
            obj.getClass();
            w supportFragmentManager = ((FragmentActivity) obj).getSupportFragmentManager();
            supportFragmentManager.getClass();
            rechargeMethodDialog.x(supportFragmentManager);
            return;
        }
        RechargeMethodV2Dialog rechargeMethodV2Dialog = new RechargeMethodV2Dialog();
        rechargeMethodV2Dialog.f2161h = this.b;
        rechargeMethodV2Dialog.f2162i = this.a;
        rechargeMethodV2Dialog.j = oc8Var;
        rechargeMethodV2Dialog.k = this.f2155h;
        WeakReference weakReference2 = this.d;
        weakReference2.getClass();
        Object obj2 = weakReference2.get();
        obj2.getClass();
        w supportFragmentManager2 = ((FragmentActivity) obj2).getSupportFragmentManager();
        supportFragmentManager2.getClass();
        rechargeMethodV2Dialog.x(supportFragmentManager2);
    }

    public final void i(FragmentActivity fragmentActivity, WebPayConfig webPayConfig, nc8 nc8Var) {
        oc8 oc8Var = this.k;
        this.d = new WeakReference(fragmentActivity);
        fragmentActivity.getLifecycle().a(new pc8(this, 2));
        this.e = true;
        this.g = null;
        this.a = webPayConfig;
        if (webPayConfig != null) {
            k kVar = k.k;
            webPayConfig.setShowThirdPayUrl(!TextUtils.isEmpty(kVar.i()) ? kVar.i() : AppConstants.INSTANCE.getTHIRD_PAY_URL());
        }
        this.c = nc8Var;
        xw5 xw5Var = new xw5(fragmentActivity);
        this.j = xw5Var;
        xw5Var.show();
        if (this.f2156i) {
            b bVar = na4.a;
            WebPayConfig webPayConfig2 = this.a;
            webPayConfig2.getClass();
            bVar.w(webPayConfig2, oc8Var);
            return;
        }
        com.newleaf.app.android.victor.paylib.webpay.a aVar = com.newleaf.app.android.victor.paylib.webpay.a.f;
        WebPayConfig webPayConfig3 = this.a;
        webPayConfig3.getClass();
        aVar.g(webPayConfig3, oc8Var);
    }
}

package com.newleaf.app.android.victor.paylib.iap;

import android.app.Activity;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingProgramReportingDetailsParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.crazymaple.common.base.AppConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.b46;
import defpackage.ds5;
import defpackage.fa4;
import defpackage.ji1;
import defpackage.js1;
import defpackage.ki1;
import defpackage.kw3;
import defpackage.lt8;
import defpackage.ma4;
import defpackage.nc8;
import defpackage.oa4;
import defpackage.opb;
import defpackage.os6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pa4;
import defpackage.ps6;
import defpackage.pw0;
import defpackage.r36;
import defpackage.rv;
import defpackage.xxa;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends pw0 implements LifecycleEventObserver {
    public String b;
    public nc8 c;
    public String d;
    public ArrayList e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ProductDetails f2164i;
    public PendingPurchase j;
    public WebPayConfig k;
    public BillingMode l;
    public boolean m;
    public boolean n;
    public SkuDetail o;
    public ReportBean p;

    public static final boolean a(b bVar, Map map) {
        bVar.getClass();
        try {
            return TextUtils.equals((CharSequence) map.get("owner_uid"), xxa.a.A());
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void f(b bVar, List list, int i2) {
        String product_id;
        if ((i2 & 2) != 0) {
            list = null;
        }
        ArrayList arrayList = new ArrayList();
        SkuDetail skuDetail = bVar.o;
        if (skuDetail == null || (product_id = skuDetail.getProduct_id()) == null) {
            product_id = "";
        }
        arrayList.add(product_id);
        BillingClient billingClient = a.a;
        a.l(true, arrayList, bVar.g ? "subs" : "inapp", new pa4(bVar, list, 0));
    }

    public static Activity k() {
        ps6 ps6Var = os6.a;
        Activity activityE = ps6Var.e();
        if (activityE == null || activityE.isFinishing() || activityE.isDestroyed()) {
            activityE = ps6Var.d();
        }
        if (activityE == null || activityE.isFinishing() || activityE.isDestroyed()) {
            return null;
        }
        return activityE;
    }

    public static /* synthetic */ String n(b bVar, String str, String str2, String str3, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        return bVar.m(str, str2, str3, true);
    }

    public static void t(b bVar, ArrayList arrayList, String str) {
        if (ji1.s(bVar.e)) {
            if (str.equals("inapp") && bVar.m) {
                return;
            }
            if ((str.equals("subs") && bVar.n) || ji1.s(arrayList) || TextUtils.isEmpty(str)) {
                return;
            }
            if (str.equals("inapp") && bVar.m) {
                bVar.m = true;
            }
            if (str.equals("subs") && bVar.n) {
                bVar.n = true;
            }
            BillingClient billingClient = a.a;
            arrayList.getClass();
            a.l(false, arrayList, str, new pa4(str, bVar));
        }
    }

    public static void u(b bVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, Integer num, String str10, int i3) {
        String str11;
        int iCalculatePriceAmount;
        String str12;
        String strValueOf;
        if ((i3 & 8) != 0) {
            SkuDetail skuDetail = bVar.o;
            if (skuDetail == null || (strValueOf = String.valueOf(skuDetail.getGid())) == null) {
                strValueOf = "";
            }
            str11 = strValueOf;
        } else {
            str11 = str4;
        }
        String str13 = (i3 & 16) != 0 ? "" : str5;
        String orderSrc = (i3 & 32) != 0 ? "" : str6;
        String str14 = (i3 & 64) != 0 ? "" : str7;
        String str15 = (i3 & 128) != 0 ? "" : str8;
        String str16 = (i3 & 256) != 0 ? null : str9;
        if ((i3 & 512) != 0) {
            SkuDetail skuDetail2 = bVar.o;
            iCalculatePriceAmount = skuDetail2 != null ? skuDetail2.calculatePriceAmount() : 0;
        } else {
            iCalculatePriceAmount = i2;
        }
        Integer num2 = (i3 & 1024) != 0 ? 0 : num;
        int iValueOf = 1001;
        String str17 = (i3 & 4096) != 0 ? null : str10;
        bVar.getClass();
        String playTraceId = str14;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        ReportBean reportBean = bVar.p;
        String sceneName = reportBean != null ? reportBean.getSceneName() : null;
        ReportBean reportBean2 = bVar.p;
        String pageName = reportBean2 != null ? reportBean2.getPageName() : null;
        if (TextUtils.isEmpty(orderSrc)) {
            ReportBean reportBean3 = bVar.p;
            orderSrc = reportBean3 != null ? reportBean3.getOrderSrc() : null;
        }
        Integer numValueOf = Integer.valueOf(iCalculatePriceAmount);
        ReportBean reportBean4 = bVar.p;
        String traceId = reportBean4 != null ? reportBean4.getTraceId() : null;
        ReportBean reportBean5 = bVar.p;
        String bookId = reportBean5 != null ? reportBean5.getBookId() : null;
        ReportBean reportBean6 = bVar.p;
        String chapterId = reportBean6 != null ? reportBean6.getChapterId() : null;
        ReportBean reportBean7 = bVar.p;
        Integer chapterOrderId = reportBean7 != null ? reportBean7.getChapterOrderId() : null;
        ReportBean reportBean8 = bVar.p;
        String tBookId = reportBean8 != null ? reportBean8.getTBookId() : null;
        if (str.equals("pay_start")) {
            PurchaseItem purchaseItem = com.newleaf.app.android.victor.paylib.a.l.f;
            iValueOf = Integer.valueOf(purchaseItem != null ? purchaseItem.getReport_channel() : 1000001);
        }
        Integer num3 = iValueOf;
        if (TextUtils.isEmpty(playTraceId)) {
            ReportBean reportBean9 = bVar.p;
            if (reportBean9 != null) {
                playTraceId = reportBean9.getPlayTraceId();
                str12 = playTraceId;
            } else {
                str12 = null;
            }
        } else {
            str12 = playTraceId;
        }
        ReportBean reportBean10 = bVar.p;
        String clipId = reportBean10 != null ? reportBean10.getClipId() : null;
        ReportBean reportBean11 = bVar.p;
        String clickClipId = reportBean11 != null ? reportBean11.getClickClipId() : null;
        ReportBean reportBean12 = bVar.p;
        String reportInfo = reportBean12 != null ? reportBean12.getReportInfo() : null;
        SkuDetail skuDetail3 = bVar.o;
        String promotion_id = skuDetail3 != null ? skuDetail3.getPromotion_id() : null;
        ReportBean reportBean13 = bVar.p;
        Integer screenType = reportBean13 != null ? reportBean13.getScreenType() : null;
        ReportBean reportBean14 = bVar.p;
        Integer payMode = reportBean14 != null ? reportBean14.getPayMode() : null;
        ReportBean reportBean15 = bVar.p;
        int thirdPayUiStyle = reportBean15 != null ? reportBean15.getThirdPayUiStyle() : 0;
        LinkedHashMap linkedHashMap = com.newleaf.app.android.victor.paylib.a.l.g;
        WebPayConfig webPayConfig = bVar.k;
        com.newleaf.app.android.victor.report.kissreport.c.F(cVar, str, sceneName, pageName, orderSrc, str2, str3, str11, str13, numValueOf, traceId, bookId, chapterId, chapterOrderId, tBookId, num3, str12, clipId, clickClipId, reportInfo, promotion_id, screenType, str15, str16, num2, payMode, null, null, thirdPayUiStyle, linkedHashMap, webPayConfig != null ? webPayConfig.getAdditionalInfo() : null, str17, 234881024);
    }

    public final void b() {
        try {
            if (this.l != BillingMode.US_CONTENT_PAY) {
                BillingClient billingClient = a.a;
                if (!a.f()) {
                    a.d(AppConfig.INSTANCE.getApplication(), this.l, new oa4(this, 0));
                    rv.S("cms_pay", "retry init google service");
                } else {
                    if (a.e()) {
                        return;
                    }
                    a.m(null);
                    rv.S("cms_pay", "retry connect google service");
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void c(Purchase purchase, String str) {
        String strA;
        purchase.getClass();
        HashMap map = new HashMap();
        map.put(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, str);
        AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
        accountIdentifiers.getClass();
        if (TextUtils.isEmpty(accountIdentifiers.getObfuscatedAccountId())) {
            strA = xxa.a.A();
        } else {
            AccountIdentifiers accountIdentifiers2 = purchase.getAccountIdentifiers();
            accountIdentifiers2.getClass();
            strA = accountIdentifiers2.getObfuscatedAccountId();
        }
        map.put("owner_uid", strA);
        map.put(CampaignEx.JSON_KEY_PACKAGE_NAME, AppConfig.INSTANCE.getApplication().getPackageName());
        map.put("merchant_order_id", purchase.getOrderId());
        map.put("merchant_receipt_data", purchase.getOriginalJson());
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/store/checkOrder", new GooglePayHelper$checkOrder$1(this, purchase, null), new GooglePayHelper$checkOrder$2(map, this, purchase, null));
    }

    public final void d(Purchase purchase) {
        purchase.getClass();
        HashMap map = new HashMap();
        AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
        accountIdentifiers.getClass();
        map.put(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, accountIdentifiers.getObfuscatedProfileId());
        AccountIdentifiers accountIdentifiers2 = purchase.getAccountIdentifiers();
        accountIdentifiers2.getClass();
        map.put("owner_uid", accountIdentifiers2.getObfuscatedAccountId());
        map.put(CampaignEx.JSON_KEY_PACKAGE_NAME, AppConfig.INSTANCE.getApplication().getPackageName());
        map.put("merchant_order_id", purchase.getOrderId());
        map.put("merchant_receipt_data", purchase.getOriginalJson());
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/store/checkOrder", new GooglePayHelper$checkOrder$1(this, purchase, null), new GooglePayHelper$checkOrder$2(map, this, purchase, null));
    }

    public final void e() {
        PendingPurchase pendingPurchase;
        BillingClient billingClient = a.a;
        if (!a.e() || (pendingPurchase = this.j) == null || pendingPurchase.getPendingRetryTime() >= 30) {
            return;
        }
        PendingPurchase pendingPurchase2 = this.j;
        pendingPurchase2.getClass();
        pendingPurchase2.setPendingRetryTime(pendingPurchase2.getPendingRetryTime() + 1);
        PendingPurchase pendingPurchase3 = this.j;
        pendingPurchase3.getClass();
        js1.q(pendingPurchase3.getPendingRetryTime(), "pending purchase retry time = ", "cms_pay");
        PendingPurchase pendingPurchase4 = this.j;
        pendingPurchase4.getClass();
        a.k(Intrinsics.b(pendingPurchase4.getPendingProductType(), "subs"), null);
    }

    public final void g(String str, ProductDetails productDetails, String str2, String str3, int i2) {
        b bVar;
        String strValueOf;
        b bVar2 = this;
        Integer numValueOf = Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK);
        str.getClass();
        try {
            SkuDetail skuDetail = bVar2.o;
            String product_id = skuDetail != null ? skuDetail.getProduct_id() : null;
            SkuDetail skuDetail2 = bVar2.o;
            if (skuDetail2 == null || (strValueOf = String.valueOf(skuDetail2.getGid())) == null) {
                strValueOf = "";
            }
            bVar = null;
            u(bVar2, "pay_start", str, "", strValueOf, product_id, null, null, null, null, 0, null, null, 8160);
            try {
                if (productDetails == null) {
                    h(54, ji1.o(R.string.google_pay_not_available), numValueOf);
                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                    cVar.getClass();
                    com.newleaf.app.android.victor.report.kissreport.c.s(cVar, "3009", "doGooglePay  --> productDetails is null", "pay", "", "", 0, 0, "", "", null, 512);
                    return;
                }
                try {
                    BillingClient billingClient = a.a;
                    if (a.d) {
                        l lVar = xxa.a;
                        UserInfo userInfoB = lVar.B();
                        boolean z = false;
                        if ((userInfoB != null ? userInfoB.getThird_pay_compliance_switch() : false) || lVar.f0()) {
                            UserInfo userInfoB2 = lVar.B();
                            if (Intrinsics.b(userInfoB2 != null ? userInfoB2.getLogin_country() : null, "jp")) {
                                z = true;
                            }
                        }
                        if (z) {
                            BillingProgramReportingDetailsParams billingProgramReportingDetailsParamsBuild = BillingProgramReportingDetailsParams.newBuilder().setBillingProgram(4).build();
                            billingProgramReportingDetailsParamsBuild.getClass();
                            bVar2 = this;
                            ma4 ma4Var = new ma4(bVar2, str, productDetails, str2, str3, i2);
                            BillingClient billingClient2 = a.a;
                            if (billingClient2 != null) {
                                billingClient2.createBillingProgramReportingDetailsAsync(billingProgramReportingDetailsParamsBuild, new kw3(ma4Var, 2));
                                return;
                            }
                            return;
                        }
                    }
                    Activity activityK = k();
                    String str4 = this.d;
                    String strA = xxa.a.A();
                    SkuDetail skuDetail3 = this.o;
                    String identifier = skuDetail3 != null ? skuDetail3.getIdentifier() : null;
                    SkuDetail skuDetail4 = this.o;
                    a.c(activityK, str4, strA, str, productDetails, identifier, str2, str3, i2, skuDetail4 != null ? skuDetail4.getBasePlanId() : null, 3072);
                    return;
                } catch (Exception e) {
                    e = e;
                    bVar = this;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            bVar = bVar2;
        }
        e.printStackTrace();
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        String message = e.getMessage();
        cVar2.getClass();
        com.newleaf.app.android.victor.report.kissreport.c.s(cVar2, "3001", message, "pay", "", "", 0, 0, "", "", null, 512);
        bVar.h(101, ji1.o(R.string.purchase_failed), numValueOf);
    }

    public final void h(int i2, String str, Integer num) {
        pa2 pa2Var = ow2.a;
        ki1.C(fa4.a, b46.a, null, new GooglePayHelper$fail$1(this, i2, str, num, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void j(ProductDetails productDetails, List list) {
        T string;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "";
        SkuDetail skuDetail = this.o;
        if ((skuDetail != null ? skuDetail.getVip_type() : 0) > 0) {
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        JsonArray jsonArray = new JsonArray();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Purchase purchase = (Purchase) it.next();
                            JsonObject jsonObject = new JsonObject();
                            AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
                            jsonObject.addProperty("uid", accountIdentifiers != null ? accountIdentifiers.getObfuscatedAccountId() : null);
                            jsonObject.addProperty("merchant_order_id", purchase.getOrderId());
                            jsonArray.add(jsonObject);
                        }
                        string = jsonArray.toString();
                    } else {
                        string = "";
                    }
                } catch (Exception unused) {
                }
            } else {
                string = "";
            }
            ref$ObjectRef.element = string;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "", new GooglePayHelper$generatePrepaymentOrder$1(this, null), new GooglePayHelper$generatePrepaymentOrder$2(this, ref$ObjectRef, productDetails, null, list, null));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    public final String l(String str, String str2, String str3) {
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails;
        ProductDetails.PricingPhases pricingPhases;
        List<ProductDetails.PricingPhase> pricingPhaseList;
        ProductDetails.PricingPhase pricingPhase;
        Object next;
        Object next2;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2;
        ProductDetails.PricingPhase pricingPhase2;
        ProductDetails.PricingPhases pricingPhases2;
        List<ProductDetails.PricingPhase> pricingPhaseList2;
        Object next3;
        Object next4;
        ArrayList arrayList = this.e;
        try {
            if (!ji1.s(arrayList) && !TextUtils.isEmpty(str)) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ProductDetails productDetails = (ProductDetails) obj;
                    productDetails.getClass();
                    if (TextUtils.equals(productDetails.getProductId(), str)) {
                        if (Intrinsics.b(productDetails.getProductType(), "inapp")) {
                            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                            if (oneTimePurchaseOfferDetails == null) {
                                break;
                            }
                            return oneTimePurchaseOfferDetails.getFormattedPrice();
                        }
                        if (str2 == null || str2.length() == 0) {
                            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails3 = productDetails.getSubscriptionOfferDetails();
                            if (subscriptionOfferDetails3 != null) {
                                Iterator<T> it = subscriptionOfferDetails3.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (((ProductDetails.SubscriptionOfferDetails) next).getOfferId() != null);
                                subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) next;
                            } else {
                                subscriptionOfferDetails = null;
                            }
                            if (subscriptionOfferDetails != null && (pricingPhases = subscriptionOfferDetails.getPricingPhases()) != null && (pricingPhaseList = pricingPhases.getPricingPhaseList()) != null && (pricingPhase = (ProductDetails.PricingPhase) CollectionsKt.firstOrNull(pricingPhaseList)) != null) {
                                return pricingPhase.getFormattedPrice();
                            }
                            break;
                            break;
                            break;
                            break;
                        }
                        if (str3 == null || str3.length() == 0) {
                            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails4 = productDetails.getSubscriptionOfferDetails();
                            if (subscriptionOfferDetails4 != null) {
                                Iterator<T> it2 = subscriptionOfferDetails4.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it2.next();
                                    ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails5 = (ProductDetails.SubscriptionOfferDetails) next2;
                                    if (Intrinsics.b(subscriptionOfferDetails5.getBasePlanId(), str2) && subscriptionOfferDetails5.getOfferId() == null) {
                                        break;
                                    }
                                }
                                subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) next2;
                            } else {
                                subscriptionOfferDetails2 = null;
                            }
                        } else {
                            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails6 = productDetails.getSubscriptionOfferDetails();
                            if (subscriptionOfferDetails6 != null) {
                                Iterator<T> it3 = subscriptionOfferDetails6.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        next4 = null;
                                        break;
                                    }
                                    next4 = it3.next();
                                    ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails7 = (ProductDetails.SubscriptionOfferDetails) next4;
                                    if (Intrinsics.b(subscriptionOfferDetails7.getBasePlanId(), str2) && kotlin.text.d.q(subscriptionOfferDetails7.getOfferId(), str3, false)) {
                                        break;
                                    }
                                }
                                subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) next4;
                            } else {
                                subscriptionOfferDetails2 = null;
                            }
                        }
                        if (subscriptionOfferDetails2 == null || (pricingPhases2 = subscriptionOfferDetails2.getPricingPhases()) == null || (pricingPhaseList2 = pricingPhases2.getPricingPhaseList()) == null) {
                            pricingPhase2 = null;
                        } else {
                            Iterator<T> it4 = pricingPhaseList2.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it4.next();
                            } while (((ProductDetails.PricingPhase) next3).getRecurrenceMode() != 2);
                            pricingPhase2 = (ProductDetails.PricingPhase) next3;
                        }
                        if ((pricingPhase2 != null ? pricingPhase2.getPriceAmountMicros() : 0L) <= 0) {
                            return "";
                        }
                        if (pricingPhase2 == null) {
                            break;
                        }
                        return pricingPhase2.getFormattedPrice();
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    public final String m(String str, String str2, String str3, boolean z) {
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails;
        ProductDetails.PricingPhases pricingPhases;
        List<ProductDetails.PricingPhase> pricingPhaseList;
        ProductDetails.PricingPhase pricingPhase;
        Object next;
        Object next2;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2;
        ProductDetails.PricingPhases pricingPhases2;
        List<ProductDetails.PricingPhase> pricingPhaseList2;
        Object next3;
        ProductDetails.PricingPhases pricingPhases3;
        List<ProductDetails.PricingPhase> pricingPhaseList3;
        Object next4;
        Object next5;
        ArrayList arrayList = this.e;
        try {
            if (!ji1.s(arrayList) && !TextUtils.isEmpty(str)) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ProductDetails productDetails = (ProductDetails) obj;
                    productDetails.getClass();
                    if (TextUtils.equals(productDetails.getProductId(), str)) {
                        if (!Intrinsics.b(productDetails.getProductType(), "inapp")) {
                            if (str2 != null && str2.length() != 0) {
                                if (str3 == null || str3.length() == 0) {
                                    List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails3 = productDetails.getSubscriptionOfferDetails();
                                    if (subscriptionOfferDetails3 != null) {
                                        Iterator<T> it = subscriptionOfferDetails3.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                next2 = null;
                                                break;
                                            }
                                            next2 = it.next();
                                            ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails4 = (ProductDetails.SubscriptionOfferDetails) next2;
                                            if (Intrinsics.b(subscriptionOfferDetails4.getBasePlanId(), str2) && subscriptionOfferDetails4.getOfferId() == null) {
                                                break;
                                            }
                                        }
                                        subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) next2;
                                    } else {
                                        subscriptionOfferDetails2 = null;
                                    }
                                } else {
                                    List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails5 = productDetails.getSubscriptionOfferDetails();
                                    if (subscriptionOfferDetails5 != null) {
                                        Iterator<T> it2 = subscriptionOfferDetails5.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                next5 = null;
                                                break;
                                            }
                                            next5 = it2.next();
                                            ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails6 = (ProductDetails.SubscriptionOfferDetails) next5;
                                            if (Intrinsics.b(subscriptionOfferDetails6.getBasePlanId(), str2) && kotlin.text.d.q(subscriptionOfferDetails6.getOfferId(), str3, false)) {
                                                break;
                                            }
                                        }
                                        subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) next5;
                                    } else {
                                        subscriptionOfferDetails2 = null;
                                    }
                                }
                                if (!z) {
                                    if (subscriptionOfferDetails2 != null && (pricingPhases2 = subscriptionOfferDetails2.getPricingPhases()) != null && (pricingPhaseList2 = pricingPhases2.getPricingPhaseList()) != null) {
                                        Iterator<T> it3 = pricingPhaseList2.iterator();
                                        do {
                                            if (!it3.hasNext()) {
                                                next3 = null;
                                                break;
                                            }
                                            next3 = it3.next();
                                        } while (((ProductDetails.PricingPhase) next3).getRecurrenceMode() != 2);
                                        ProductDetails.PricingPhase pricingPhase2 = (ProductDetails.PricingPhase) next3;
                                        if (pricingPhase2 == null) {
                                            break;
                                        }
                                        return pricingPhase2.getFormattedPrice();
                                    }
                                    break;
                                    break;
                                    break;
                                }
                                if (subscriptionOfferDetails2 != null && (pricingPhases3 = subscriptionOfferDetails2.getPricingPhases()) != null && (pricingPhaseList3 = pricingPhases3.getPricingPhaseList()) != null) {
                                    Iterator<T> it4 = pricingPhaseList3.iterator();
                                    do {
                                        if (!it4.hasNext()) {
                                            next4 = null;
                                            break;
                                        }
                                        next4 = it4.next();
                                    } while (((ProductDetails.PricingPhase) next4).getRecurrenceMode() != 1);
                                    ProductDetails.PricingPhase pricingPhase3 = (ProductDetails.PricingPhase) next4;
                                    if (pricingPhase3 == null) {
                                        break;
                                    }
                                    return pricingPhase3.getFormattedPrice();
                                }
                                break;
                                break;
                                break;
                            }
                            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails7 = productDetails.getSubscriptionOfferDetails();
                            if (subscriptionOfferDetails7 != null) {
                                Iterator<T> it5 = subscriptionOfferDetails7.iterator();
                                do {
                                    if (!it5.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it5.next();
                                } while (((ProductDetails.SubscriptionOfferDetails) next).getOfferId() != null);
                                subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) next;
                            } else {
                                subscriptionOfferDetails = null;
                            }
                            if (subscriptionOfferDetails != null && (pricingPhases = subscriptionOfferDetails.getPricingPhases()) != null && (pricingPhaseList = pricingPhases.getPricingPhaseList()) != null && (pricingPhase = (ProductDetails.PricingPhase) CollectionsKt.firstOrNull(pricingPhaseList)) != null) {
                                return pricingPhase.getFormattedPrice();
                            }
                            break;
                            break;
                            break;
                            break;
                        }
                        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                        if (oneTimePurchaseOfferDetails == null) {
                            break;
                        }
                        return oneTimePurchaseOfferDetails.getFormattedPrice();
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final ProductDetails.PricingPhase o(String str, String str2, String str3) {
        Object next;
        ProductDetails.PricingPhases pricingPhases;
        List<ProductDetails.PricingPhase> pricingPhaseList;
        Object next2;
        ProductDetails.PricingPhases pricingPhases2;
        List<ProductDetails.PricingPhase> pricingPhaseList2;
        Object next3;
        Object next4;
        ProductDetails.PricingPhases pricingPhases3;
        List<ProductDetails.PricingPhase> pricingPhaseList3;
        Object next5;
        ArrayList arrayList = this.e;
        try {
            if (!ji1.s(arrayList) && !TextUtils.isEmpty(str)) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ProductDetails productDetails = (ProductDetails) obj;
                    if (TextUtils.equals(productDetails.getProductId(), str)) {
                        if (!Intrinsics.b(productDetails.getProductType(), "subs")) {
                            break;
                        }
                        if (str3 != null && str3.length() != 0) {
                            if (str2 != null && str2.length() != 0) {
                                List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
                                if (subscriptionOfferDetails == null) {
                                    break;
                                }
                                Iterator<T> it = subscriptionOfferDetails.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        next4 = null;
                                        break;
                                    }
                                    next4 = it.next();
                                    ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) next4;
                                    if (Intrinsics.b(subscriptionOfferDetails2.getBasePlanId(), str3) && kotlin.text.d.q(subscriptionOfferDetails2.getOfferId(), str2, false)) {
                                        break;
                                    }
                                }
                                ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails3 = (ProductDetails.SubscriptionOfferDetails) next4;
                                if (subscriptionOfferDetails3 == null || (pricingPhases3 = subscriptionOfferDetails3.getPricingPhases()) == null || (pricingPhaseList3 = pricingPhases3.getPricingPhaseList()) == null) {
                                    break;
                                    break;
                                    break;
                                }
                                Iterator<T> it2 = pricingPhaseList3.iterator();
                                while (it2.hasNext()) {
                                    next5 = it2.next();
                                    if (((ProductDetails.PricingPhase) next5).getRecurrenceMode() == 2) {
                                        return (ProductDetails.PricingPhase) next5;
                                    }
                                }
                                next5 = null;
                                return (ProductDetails.PricingPhase) next5;
                            }
                            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails4 = productDetails.getSubscriptionOfferDetails();
                            if (subscriptionOfferDetails4 == null) {
                                break;
                            }
                            Iterator<T> it3 = subscriptionOfferDetails4.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it3.next();
                                ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails5 = (ProductDetails.SubscriptionOfferDetails) next2;
                                if (Intrinsics.b(subscriptionOfferDetails5.getBasePlanId(), str3) && subscriptionOfferDetails5.getOfferId() == null) {
                                    break;
                                }
                            }
                            ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails6 = (ProductDetails.SubscriptionOfferDetails) next2;
                            if (subscriptionOfferDetails6 == null || (pricingPhases2 = subscriptionOfferDetails6.getPricingPhases()) == null || (pricingPhaseList2 = pricingPhases2.getPricingPhaseList()) == null) {
                                break;
                                break;
                                break;
                            }
                            Iterator<T> it4 = pricingPhaseList2.iterator();
                            while (it4.hasNext()) {
                                next3 = it4.next();
                                if (((ProductDetails.PricingPhase) next3).getRecurrenceMode() == 1) {
                                    return (ProductDetails.PricingPhase) next3;
                                }
                            }
                            next3 = null;
                            return (ProductDetails.PricingPhase) next3;
                        }
                        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails7 = productDetails.getSubscriptionOfferDetails();
                        if (subscriptionOfferDetails7 == null) {
                            break;
                        }
                        Iterator<T> it5 = subscriptionOfferDetails7.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it5.next();
                        } while (((ProductDetails.SubscriptionOfferDetails) next).getOfferId() != null);
                        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails8 = (ProductDetails.SubscriptionOfferDetails) next;
                        if (subscriptionOfferDetails8 != null && (pricingPhases = subscriptionOfferDetails8.getPricingPhases()) != null && (pricingPhaseList = pricingPhases.getPricingPhaseList()) != null) {
                            return (ProductDetails.PricingPhase) CollectionsKt.firstOrNull(pricingPhaseList);
                        }
                        break;
                        break;
                        break;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            this.c = null;
        }
    }

    public final void q(BillingMode billingMode, r36 r36Var) {
        billingMode.getClass();
        zy5.a.f("cms_pay", "init google iap");
        this.l = billingMode;
        BillingClient billingClient = a.a;
        a.d(AppConfig.INSTANCE.getApplication(), this.l, r36Var);
        opb opbVarE = opb.e();
        if (((HashSet) opbVarE.b) == null) {
            opbVarE.b = new HashSet();
        }
        ((HashSet) opbVarE.b).add(this);
    }

    public final boolean r() {
        if (!ji1.s(this.e)) {
            return false;
        }
        BillingClient billingClient = a.a;
        return a.e() && this.l != BillingMode.US_CONTENT_PAY;
    }

    public final void s() {
        BillingClient billingClient = a.a;
        BillingClient billingClient2 = a.a;
        if (billingClient2 != null) {
            billingClient2.endConnection();
            a.a = null;
        }
        a.b = null;
    }

    public final void v() {
        this.b = "";
        this.o = null;
        this.p = null;
        this.f = false;
        this.g = false;
        this.k = null;
    }

    public final void w(WebPayConfig webPayConfig, nc8 nc8Var) {
        Integer numValueOf = Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK);
        webPayConfig.getClass();
        nc8Var.getClass();
        this.c = nc8Var;
        this.k = webPayConfig;
        this.p = webPayConfig.getReportConfig();
        WebPayConfig webPayConfig2 = this.k;
        SkuDetail skuDetail = webPayConfig2 != null ? webPayConfig2.getSkuDetail() : null;
        this.o = skuDetail;
        if (skuDetail == null) {
            h(56, ji1.o(R.string.purchase_failed), numValueOf);
            return;
        }
        int i2 = 1;
        this.g = skuDetail.getVip_type() > 0;
        if (this.l != BillingMode.US_CONTENT_PAY) {
            BillingClient billingClient = a.a;
            if (a.e()) {
                a.k(this.g, new oa4(this, i2));
                return;
            }
            h(103, ji1.o(R.string.google_pay_not_available), numValueOf);
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            cVar.getClass();
            com.newleaf.app.android.victor.report.kissreport.c.s(cVar, "3001", "startPay  --> google init fail", "pay", "", "", 0, 0, "", "", null, 512);
            a.d(AppConfig.INSTANCE.getApplication(), this.l, null);
            return;
        }
        BillingClient billingClient2 = d.a;
        if (billingClient2 != null && billingClient2.isReady()) {
            BillingClient billingClient3 = d.a;
            billingClient3.getClass();
            if (billingClient3.getConnectionState() == 2) {
                d.e = nc8Var;
                d.b = webPayConfig;
                d.d = webPayConfig.getReportConfig();
                WebPayConfig webPayConfig3 = d.b;
                d.c = webPayConfig3 != null ? webPayConfig3.getSkuDetail() : null;
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "", new GoogleUSPayBilling$createOrder$1(null), new GoogleUSPayBilling$createOrder$2(null));
                return;
            }
        }
        h(103, ji1.o(R.string.google_pay_not_available), numValueOf);
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        cVar2.getClass();
        com.newleaf.app.android.victor.report.kissreport.c.s(cVar2, "3001", "startPay  --> google init fail", "pay", "", "", 0, 0, "", "", null, 512);
        q(BillingMode.NORMAL, null);
    }
}

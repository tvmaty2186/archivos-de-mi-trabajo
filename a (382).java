package com.newleaf.app.android.victor.paylib.iap;

import android.app.Activity;
import android.app.Application;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.EnableBillingProgramParams;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.applovin.sdk.AppLovinEventParameters;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.b17;
import defpackage.b46;
import defpackage.eg0;
import defpackage.fa4;
import defpackage.ha4;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.jna;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.mf9;
import defpackage.opb;
import defpackage.ow2;
import defpackage.oya;
import defpackage.oz6;
import defpackage.pa2;
import defpackage.qa4;
import defpackage.s62;
import defpackage.v10;
import defpackage.xj0;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static BillingClient a;
    public static oya b;
    public static final mf9 c;
    public static boolean d;
    public static BillingMode e = BillingMode.NORMAL;

    static {
        int i2 = 11;
        b = new oya(i2);
        c = new mf9(i2);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x007d A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:4:0x0003, B:8:0x000d, B:12:0x0016, B:13:0x001c, B:15:0x0022, B:17:0x0033, B:23:0x0042, B:25:0x0046, B:28:0x004d, B:29:0x0053, B:31:0x0059, B:33:0x006a, B:37:0x0072, B:39:0x0076, B:42:0x007d, B:43:0x0083, B:45:0x0089, B:49:0x0098, B:51:0x009c), top: B:55:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0089 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:4:0x0003, B:8:0x000d, B:12:0x0016, B:13:0x001c, B:15:0x0022, B:17:0x0033, B:23:0x0042, B:25:0x0046, B:28:0x004d, B:29:0x0053, B:31:0x0059, B:33:0x006a, B:37:0x0072, B:39:0x0076, B:42:0x007d, B:43:0x0083, B:45:0x0089, B:49:0x0098, B:51:0x009c), top: B:55:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x009c A[Catch: Exception -> 0x003f, TRY_LEAVE, TryCatch #0 {Exception -> 0x003f, blocks: (B:4:0x0003, B:8:0x000d, B:12:0x0016, B:13:0x001c, B:15:0x0022, B:17:0x0033, B:23:0x0042, B:25:0x0046, B:28:0x004d, B:29:0x0053, B:31:0x0059, B:33:0x006a, B:37:0x0072, B:39:0x0076, B:42:0x007d, B:43:0x0083, B:45:0x0089, B:49:0x0098, B:51:0x009c), top: B:55:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[SYNTHETIC] */
    public static final String a(String str, String str2, List list) {
        Object next;
        Object next2;
        Iterator it;
        Object next3;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails;
        if (str2 != null) {
            try {
                if (str2.length() == 0) {
                    if (list != null) {
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it.next();
                        } while (((ProductDetails.SubscriptionOfferDetails) next3).getOfferId() != null);
                        subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) next3;
                        if (subscriptionOfferDetails != null) {
                            return subscriptionOfferDetails.getOfferToken();
                        }
                    }
                } else if (str == null || str.length() == 0) {
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) next;
                            if (Intrinsics.b(subscriptionOfferDetails2.getBasePlanId(), str2) && subscriptionOfferDetails2.getOfferId() == null) {
                                break;
                            }
                        }
                        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails3 = (ProductDetails.SubscriptionOfferDetails) next;
                        if (subscriptionOfferDetails3 != null) {
                            return subscriptionOfferDetails3.getOfferToken();
                        }
                    }
                } else if (list != null) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails4 = (ProductDetails.SubscriptionOfferDetails) next2;
                        if (Intrinsics.b(subscriptionOfferDetails4.getBasePlanId(), str2) && kotlin.text.d.q(subscriptionOfferDetails4.getOfferId(), str, false)) {
                            break;
                        }
                    }
                    ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails5 = (ProductDetails.SubscriptionOfferDetails) next2;
                    if (subscriptionOfferDetails5 != null) {
                        return subscriptionOfferDetails5.getOfferToken();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (list != null) {
            it = list.iterator();
            do {
                if (it.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it.next();
            } while (((ProductDetails.SubscriptionOfferDetails) next3).getOfferId() != null);
            subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) next3;
            if (subscriptionOfferDetails != null) {
                return subscriptionOfferDetails.getOfferToken();
            }
        }
        return null;
    }

    public static void b(Activity activity, String str, String str2, String str3, ProductDetails productDetails, String str4, String str5, String str6, int i2, String str7, String str8, String str9) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        productDetails.getClass();
        pa2 pa2Var = ow2.a;
        ki1.C(fa4.a, b46.a, null, new GoogleBillingImpl$doGooglePurchase$1(productDetails, str4, str2, str3, str5, i2, str7, activity, str, str8, str9, str6, null), 2);
    }

    public static /* synthetic */ void c(Activity activity, String str, String str2, String str3, ProductDetails productDetails, String str4, String str5, String str6, int i2, String str7, int i3) {
        b(activity, str, str2, str3, productDetails, str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? 0 : i2, str7, null, null);
    }

    public static void d(Application application, BillingMode billingMode, jna jnaVar) {
        BillingClient billingClientBuild;
        application.getClass();
        billingMode.getClass();
        if (a == null) {
            zy5.a.f("cms_pay", "cms pay init");
            int i2 = 11;
            if (b == null) {
                b = new oya(i2);
            }
            e = billingMode;
            if (billingMode != BillingMode.JP_EXTERNAL_PAY) {
                d = false;
            }
            int i3 = ha4.$EnumSwitchMapping$0[billingMode.ordinal()];
            if (i3 == 1) {
                BillingClient.Builder builderNewBuilder = BillingClient.newBuilder(application);
                oya oyaVar = b;
                oyaVar.getClass();
                billingClientBuild = builderNewBuilder.setListener(oyaVar).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).enableUserChoiceBilling(new s62(i2)).enableAutoServiceReconnection().build();
            } else if (i3 != 2) {
                BillingClient.Builder builderNewBuilder2 = BillingClient.newBuilder(application);
                oya oyaVar2 = b;
                oyaVar2.getClass();
                billingClientBuild = builderNewBuilder2.setListener(oyaVar2).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).enableAutoServiceReconnection().build();
            } else {
                BillingClient.Builder builderNewBuilder3 = BillingClient.newBuilder(application);
                oya oyaVar3 = b;
                oyaVar3.getClass();
                billingClientBuild = builderNewBuilder3.setListener(oyaVar3).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).enableAutoServiceReconnection().enableBillingProgram(EnableBillingProgramParams.newBuilder().setBillingProgram(4).setDeveloperProvidedBillingListener(c).build()).build();
            }
            a = billingClientBuild;
        }
        m(jnaVar);
    }

    public static boolean e() {
        if (!f()) {
            return false;
        }
        BillingClient billingClient = a;
        billingClient.getClass();
        return billingClient.getConnectionState() == 2;
    }

    public static boolean f() {
        BillingClient billingClient = a;
        return billingClient != null && billingClient.isReady();
    }

    public static void g(int i2, Purchase purchase, String str) {
        str.getClass();
        opb.e().g("onAcknowledgeFailBack", new b17(i2, purchase, str));
    }

    public static void h(Purchase purchase, int i2, String str, qa4 qa4Var) {
        str.getClass();
        qa4Var.f3948i.h(104, ji1.o(R.string.purchase_failed), Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        cVar.getClass();
        com.newleaf.app.android.victor.report.kissreport.c.s(cVar, "3002  code=" + i2, str, "pay", "", "", 0, 0, "", "", null, 512);
    }

    public static void i(int i2, Purchase purchase, String str) {
        str.getClass();
        zy5 zy5Var = zy5.a;
        StringBuilder sbL = v10.l(i2, "onPayFailed:", j(purchase), "====error_code:", "===reason:");
        sbL.append(str);
        zy5Var.f("cms_pay", sbL.toString());
        opb.e().g("OnPayFailedV2", new b17(i2, purchase, str));
    }

    public static final String j(Purchase purchase) {
        String obfuscatedAccountId;
        String obfuscatedProfileId;
        String developerPayload;
        if (purchase == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String str = purchase.getProducts().get(0);
            String orderId = purchase.getOrderId();
            long purchaseTime = purchase.getPurchaseTime();
            int purchaseState = purchase.getPurchaseState();
            if (purchase.getAccountIdentifiers() != null) {
                AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
                accountIdentifiers.getClass();
                obfuscatedAccountId = accountIdentifiers.getObfuscatedAccountId();
                AccountIdentifiers accountIdentifiers2 = purchase.getAccountIdentifiers();
                accountIdentifiers2.getClass();
                obfuscatedProfileId = accountIdentifiers2.getObfuscatedProfileId();
            } else {
                obfuscatedAccountId = "";
                obfuscatedProfileId = obfuscatedAccountId;
            }
            String developerPayload2 = purchase.getDeveloperPayload();
            developerPayload2.getClass();
            if (developerPayload2.length() == 0) {
                developerPayload = "";
            } else {
                developerPayload = purchase.getDeveloperPayload();
                developerPayload.getClass();
            }
            String purchaseToken = purchase.getPurchaseToken();
            purchaseToken.getClass();
            String originalJson = purchase.getOriginalJson();
            originalJson.getClass();
            String signature = purchase.getSignature();
            signature.getClass();
            jSONObject.put(AppLovinEventParameters.PRODUCT_IDENTIFIER, str);
            jSONObject.put("orderidsku", orderId);
            StringBuilder sb = new StringBuilder();
            sb.append(purchaseTime);
            jSONObject.put("purchasetime", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(purchaseState);
            jSONObject.put("purchasestate", sb2.toString());
            jSONObject.put("tranUuid", obfuscatedAccountId);
            jSONObject.put("tranOrder", obfuscatedProfileId);
            jSONObject.put("purchaseToken", purchaseToken);
            jSONObject.put("originalJson", originalJson);
            jSONObject.put(InAppPurchaseMetaData.KEY_SIGNATURE, signature);
            jSONObject.put("developerpayload", developerPayload);
            String string = jSONObject.toString();
            string.getClass();
            return string;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static void k(boolean z, jna jnaVar) {
        if (!e()) {
            b17 b17Var = new b17(51, null, "queryPurchasedInfo play severice not ready");
            if (jnaVar != null) {
                jnaVar.Q(b17Var);
                return;
            } else {
                opb.e().g("onSkuQueryFail", b17Var);
                return;
            }
        }
        eg0 eg0Var = new eg0(z, jnaVar);
        try {
            BillingClient billingClient = a;
            billingClient.getClass();
            billingClient.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(z ? "subs" : "inapp").build(), eg0Var);
        } catch (Exception e2) {
            b17 b17Var2 = new b17(5, null, jl5.h("queryPurchasedInfo 查询失败 ", e2.getMessage()));
            if (jnaVar != null) {
                jnaVar.Q(b17Var2);
            } else {
                opb.e().g("onSkuQueryFail", b17Var2);
            }
            e2.printStackTrace();
        }
    }

    public static void l(boolean z, List list, String str, jna jnaVar) {
        list.getClass();
        if (!e()) {
            jnaVar.S(new b17(2, null, ""));
            return;
        }
        BillingClient billingClient = a;
        billingClient.getClass();
        if (billingClient.isFeatureSupported(BillingClient.FeatureType.PRODUCT_DETAILS).getResponseCode() != 0) {
            jnaVar.S(new b17(103, null, "isFeatureSupported is fail "));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QueryProductDetailsParams.Product productBuild = QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(str).build();
            productBuild.getClass();
            arrayList.add(productBuild);
        }
        QueryProductDetailsParams queryProductDetailsParamsBuild = QueryProductDetailsParams.newBuilder().setProductList(arrayList).build();
        queryProductDetailsParamsBuild.getClass();
        BillingClient billingClient2 = a;
        billingClient2.getClass();
        billingClient2.queryProductDetailsAsync(queryProductDetailsParamsBuild, new xj0(z, jnaVar));
    }

    public static void m(jna jnaVar) {
        zy5.a.f("cms_pay", " begin Google Play connect 111");
        BillingClient billingClient = a;
        billingClient.getClass();
        if (billingClient.getConnectionState() != 2) {
            BillingClient billingClient2 = a;
            billingClient2.getClass();
            if (billingClient2.getConnectionState() == 1) {
                return;
            }
            BillingClient billingClient3 = a;
            billingClient3.getClass();
            billingClient3.startConnection(new oz6(jnaVar, 29));
        }
    }
}

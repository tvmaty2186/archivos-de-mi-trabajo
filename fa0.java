package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.c;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.i;
import com.facebook.appevents.k;
import com.facebook.appevents.n;
import com.facebook.appevents.p;
import com.facebook.appevents.t;
import com.facebook.g;
import com.facebook.g0;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.a0;
import com.facebook.internal.w;
import com.facebook.internal.y;
import com.facebook.j0;
import com.facebook.y0;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u0004\u0018\u00010\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b \u0010!J7\u0010)\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J7\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$2\u0006\u0010(\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010,JE\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b/\u00100R\u001c\u00103\u001a\n 1*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00102R\u0014\u00104\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u00102R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00106¨\u00068"}, d2 = {"Lfa0;", "", "<init>", "()V", "", "h", "", "activityName", "", "timeSpentInSeconds", "i", "(Ljava/lang/String;J)V", "purchase", "skuDetails", "", "isSubscription", "Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;", "billingClientVersion", "isFirstAppLaunch", "j", "(Ljava/lang/String;Ljava/lang/String;ZLcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;Z)V", "", "Lfa0$a;", "purchaseLoggingParametersList", "Landroid/os/Bundle;", "a", "(Ljava/util/List;)Landroid/os/Bundle;", "eventName", "f", "(Ljava/util/List;Ljava/lang/String;)Landroid/os/Bundle;", "g", "()Z", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;)Ljava/util/List;", "type", TJAdUnitConstants.String.BEACON_PARAMS, "Lcom/facebook/appevents/p;", "operationalData", "Lorg/json/JSONObject;", "purchaseJSON", "skuDetailsJSON", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Landroid/os/Bundle;Lcom/facebook/appevents/p;Lorg/json/JSONObject;Lorg/json/JSONObject;)Lfa0$a;", "e", "(Ljava/lang/String;Landroid/os/Bundle;Lcom/facebook/appevents/p;Lorg/json/JSONObject;)Ljava/util/List;", "", "extraParameter", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;)Ljava/util/List;", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "APP_EVENTS_IF_AUTO_LOG_SUBS", "Lcom/facebook/appevents/n;", "Lcom/facebook/appevents/n;", "internalAppEventsLogger", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class fa0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final String APP_EVENTS_IF_AUTO_LOG_SUBS = "app_events_if_auto_log_subs";

    @NotNull
    public static final fa0 a = new fa0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final String TAG = fa0.class.getCanonicalName();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final n internalAppEventsLogger = new n(j0.a());

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\f\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u0012\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lfa0$a;", "", "Ljava/math/BigDecimal;", "purchaseAmount", "Ljava/util/Currency;", "currency", "Landroid/os/Bundle;", "param", "Lcom/facebook/appevents/p;", "operationalData", "<init>", "(Ljava/math/BigDecimal;Ljava/util/Currency;Landroid/os/Bundle;Lcom/facebook/appevents/p;)V", "a", "Ljava/math/BigDecimal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/math/BigDecimal;", "h", "(Ljava/math/BigDecimal;)V", "b", "Ljava/util/Currency;", "()Ljava/util/Currency;", "e", "(Ljava/util/Currency;)V", "c", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "g", "(Landroid/os/Bundle;)V", "Lcom/facebook/appevents/p;", "()Lcom/facebook/appevents/p;", "f", "(Lcom/facebook/appevents/p;)V", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private BigDecimal purchaseAmount;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private Currency currency;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private Bundle param;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private p operationalData;

        public a(@NotNull BigDecimal bigDecimal, @NotNull Currency currency, @NotNull Bundle bundle, @NotNull p pVar) {
            bigDecimal.getClass();
            currency.getClass();
            bundle.getClass();
            pVar.getClass();
            this.purchaseAmount = bigDecimal;
            this.currency = currency;
            this.param = bundle;
            this.operationalData = pVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final p getOperationalData() {
            return this.operationalData;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Bundle getParam() {
            return this.param;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final BigDecimal getPurchaseAmount() {
            return this.purchaseAmount;
        }

        public final void e(@NotNull Currency currency) {
            currency.getClass();
            this.currency = currency;
        }

        public final void f(@NotNull p pVar) {
            pVar.getClass();
            this.operationalData = pVar;
        }

        public final void g(@NotNull Bundle bundle) {
            bundle.getClass();
            this.param = bundle;
        }

        public final void h(@NotNull BigDecimal bigDecimal) {
            bigDecimal.getClass();
            this.purchaseAmount = bigDecimal;
        }
    }

    private fa0() {
    }

    @Nullable
    public static final synchronized Bundle a(@NotNull List<a> purchaseLoggingParametersList) {
        a aVar;
        purchaseLoggingParametersList.getClass();
        aVar = purchaseLoggingParametersList.get(0);
        return i.c(kotlin.collections.a.b(new xv4("fb_mobile_purchase", aVar.getPurchaseAmount().doubleValue(), aVar.getCurrency())), System.currentTimeMillis(), true, kotlin.collections.a.b(new Pair(aVar.getParam(), aVar.getOperationalData())));
    }

    private final List<a> b(String purchase, String skuDetails, InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        return c(purchase, skuDetails, new HashMap(), billingClientVersion);
    }

    private final List<a> c(String purchase, String skuDetails, Map<String, String> extraParameter, InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        String str;
        try {
            JSONObject jSONObject = new JSONObject(purchase);
            JSONObject jSONObject2 = new JSONObject(skuDetails);
            Bundle bundle = new Bundle(1);
            p pVar = new p();
            if (billingClientVersion != null) {
                c0.p(OperationalDataEnum.IAPParameters, "fb_iap_sdk_supported_library_versions", billingClientVersion.getType(), bundle, pVar);
            }
            OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
            String string = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
            string.getClass();
            c0.p(operationalDataEnum, "fb_iap_product_id", string, bundle, pVar);
            String string2 = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
            string2.getClass();
            c0.p(operationalDataEnum, "fb_content_id", string2, bundle, pVar);
            c0.p(operationalDataEnum, "android_dynamic_ads_content_id", "client_implicit", bundle, pVar);
            String string3 = jSONObject.getString("purchaseTime");
            string3.getClass();
            c0.p(operationalDataEnum, "fb_iap_purchase_time", string3, bundle, pVar);
            String string4 = jSONObject.getString("purchaseToken");
            string4.getClass();
            c0.p(operationalDataEnum, "fb_iap_purchase_token", string4, bundle, pVar);
            String strOptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
            strOptString.getClass();
            c0.p(operationalDataEnum, "fb_iap_package_name", strOptString, bundle, pVar);
            String strOptString2 = jSONObject2.optString("title");
            strOptString2.getClass();
            c0.p(operationalDataEnum, "fb_iap_product_title", strOptString2, bundle, pVar);
            String strOptString3 = jSONObject2.optString(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
            strOptString3.getClass();
            c0.p(operationalDataEnum, "fb_iap_product_description", strOptString3, bundle, pVar);
            String strOptString4 = jSONObject2.optString("type");
            strOptString4.getClass();
            c0.p(operationalDataEnum, "fb_iap_product_type", strOptString4, bundle, pVar);
            i iVar = i.a;
            if (st1.a.contains(i.class)) {
                str = null;
            } else {
                try {
                    str = i.d;
                } catch (Throwable th) {
                    st1.a(i.class, th);
                    str = null;
                }
            }
            if (str != null) {
                Map map = p.b;
                c0.p(OperationalDataEnum.IAPParameters, "fb_iap_client_library_version", str, bundle, pVar);
            }
            for (Map.Entry<String, String> entry : extraParameter.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Map map2 = p.b;
                c0.p(OperationalDataEnum.IAPParameters, key, value, bundle, pVar);
            }
            if (jSONObject2.has("price_amount_micros")) {
                return cd1.k(d(strOptString4, bundle, pVar, jSONObject, jSONObject2));
            }
            if (jSONObject2.has("subscriptionOfferDetails") || jSONObject2.has("oneTimePurchaseOfferDetails")) {
                return e(strOptString4, bundle, pVar, jSONObject2);
            }
            return null;
        } catch (JSONException e) {
            Log.e(TAG, "Error parsing in-app purchase/subscription data.", e);
            return null;
        } catch (Exception e2) {
            Log.e(TAG, "Failed to get purchase logging parameters,", e2);
            return null;
        }
    }

    private final a d(String type, Bundle params, p operationalData, JSONObject purchaseJSON, JSONObject skuDetailsJSON) {
        if (Intrinsics.b(type, InAppPurchaseUtils.IAPProductType.SUBS.getType())) {
            Map map = p.b;
            OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
            String string = Boolean.toString(purchaseJSON.optBoolean("autoRenewing", false));
            string.getClass();
            c0.p(operationalDataEnum, "fb_iap_subs_auto_renewing", string, params, operationalData);
            String strOptString = skuDetailsJSON.optString("subscriptionPeriod");
            strOptString.getClass();
            c0.p(operationalDataEnum, "fb_iap_subs_period", strOptString, params, operationalData);
            String strOptString2 = skuDetailsJSON.optString("freeTrialPeriod");
            strOptString2.getClass();
            c0.p(operationalDataEnum, "fb_free_trial_period", strOptString2, params, operationalData);
            String strOptString3 = skuDetailsJSON.optString("introductoryPriceCycles");
            strOptString3.getClass();
            if (strOptString3.length() > 0) {
                c0.p(operationalDataEnum, "fb_intro_price_cycles", strOptString3, params, operationalData);
            }
            String strOptString4 = skuDetailsJSON.optString("introductoryPricePeriod");
            strOptString4.getClass();
            if (strOptString4.length() > 0) {
                c0.p(operationalDataEnum, "fb_intro_period", strOptString4, params, operationalData);
            }
            String strOptString5 = skuDetailsJSON.optString("introductoryPriceAmountMicros");
            strOptString5.getClass();
            if (strOptString5.length() > 0) {
                c0.p(operationalDataEnum, "fb_intro_price_amount_micros", strOptString5, params, operationalData);
            }
        }
        BigDecimal bigDecimal = new BigDecimal(skuDetailsJSON.getLong("price_amount_micros") / 1000000.0d);
        Currency currency = Currency.getInstance(skuDetailsJSON.getString("price_currency_code"));
        currency.getClass();
        return new a(bigDecimal, currency, params, operationalData);
    }

    private final List<a> e(String type, Bundle params, p operationalData, JSONObject skuDetailsJSON) throws JSONException {
        if (!Intrinsics.b(type, InAppPurchaseUtils.IAPProductType.SUBS.getType())) {
            JSONObject jSONObject = skuDetailsJSON.getJSONObject("oneTimePurchaseOfferDetails");
            if (jSONObject == null) {
                return null;
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject.getString("priceCurrencyCode"));
            currency.getClass();
            return cd1.k(new a(bigDecimal, currency, params, operationalData));
        }
        ArrayList arrayList = new ArrayList();
        String str = "subscriptionOfferDetails";
        JSONArray jSONArray = skuDetailsJSON.getJSONArray("subscriptionOfferDetails");
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        int i2 = 0;
        while (i2 < length) {
            JSONObject jSONObject2 = skuDetailsJSON.getJSONArray(str).getJSONObject(i2);
            if (jSONObject2 == null) {
                return null;
            }
            Bundle bundle = new Bundle(params);
            operationalData.getClass();
            p pVar = new p();
            LinkedHashMap linkedHashMap = operationalData.a;
            for (OperationalDataEnum operationalDataEnum : linkedHashMap.keySet()) {
                Map map = (Map) linkedHashMap.get(operationalDataEnum);
                if (map != null) {
                    for (String str2 : map.keySet()) {
                        String str3 = str;
                        int i3 = length;
                        Object obj = map.get(str2);
                        if (obj != null) {
                            pVar.a(operationalDataEnum, str2, obj);
                        }
                        length = i3;
                        str = str3;
                    }
                }
            }
            String str4 = str;
            int i4 = length;
            String string = jSONObject2.getString("basePlanId");
            Map map2 = p.b;
            OperationalDataEnum operationalDataEnum2 = OperationalDataEnum.IAPParameters;
            string.getClass();
            c0.p(operationalDataEnum2, "fb_iap_base_plan", string, bundle, pVar);
            JSONArray jSONArray2 = jSONObject2.getJSONArray("pricingPhases");
            JSONObject jSONObject3 = jSONArray2.getJSONObject(jSONArray2.length() - 1);
            if (jSONObject3 == null) {
                return null;
            }
            String strOptString = jSONObject3.optString("billingPeriod");
            strOptString.getClass();
            c0.p(operationalDataEnum2, "fb_iap_subs_period", strOptString, bundle, pVar);
            if (!jSONObject3.has("recurrenceMode") || jSONObject3.getInt("recurrenceMode") == 3) {
                c0.p(operationalDataEnum2, "fb_iap_subs_auto_renewing", TJAdUnitConstants.String.FALSE, bundle, pVar);
            } else {
                c0.p(operationalDataEnum2, "fb_iap_subs_auto_renewing", "true", bundle, pVar);
            }
            BigDecimal bigDecimal2 = new BigDecimal(jSONObject3.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency2 = Currency.getInstance(jSONObject3.getString("priceCurrencyCode"));
            currency2.getClass();
            arrayList.add(new a(bigDecimal2, currency2, bundle, pVar));
            i2++;
            length = i4;
            str = str4;
        }
        return arrayList;
    }

    @Nullable
    public static final synchronized Bundle f(@NotNull List<a> purchaseLoggingParametersList, @NotNull String eventName) {
        ArrayList arrayList;
        long jCurrentTimeMillis;
        ArrayList arrayList2;
        try {
            purchaseLoggingParametersList.getClass();
            eventName.getClass();
            arrayList = new ArrayList();
            for (a aVar : purchaseLoggingParametersList) {
                arrayList.add(new xv4(eventName, aVar.getPurchaseAmount().doubleValue(), aVar.getCurrency()));
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            List<a> list = purchaseLoggingParametersList;
            arrayList2 = new ArrayList(dd1.o(list, 10));
            for (a aVar2 : list) {
                arrayList2.add(new Pair(aVar2.getParam(), aVar2.getOperationalData()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return i.c(arrayList, jCurrentTimeMillis, true, arrayList2);
    }

    public static final boolean g() {
        a0 a0VarB = com.facebook.internal.c0.b(j0.b());
        return a0VarB != null && y0.c() && a0VarB.f912i;
    }

    public static final void h() {
        Context contextA = j0.a();
        String strB = j0.b();
        if (y0.c() && (contextA instanceof Application)) {
            Application application = (Application) contextA;
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = k.c;
            if (!j0.p.get()) {
                g0.f("The Facebook sdk must be initialized before calling activateApp");
                return;
            }
            int i2 = 1;
            if (!c.c) {
                if (k.b() == null) {
                    g.l();
                }
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = k.b();
                if (scheduledThreadPoolExecutorB == null) {
                    j2b.h("Required value was null.");
                    return;
                }
                scheduledThreadPoolExecutorB.execute(new com.appsflyer.internal.n(i2));
            }
            t tVar = t.a;
            if (!st1.a.contains(t.class)) {
                try {
                    if (!t.c.get()) {
                        t.a.b();
                    }
                } catch (Throwable th) {
                    st1.a(t.class, th);
                }
            }
            Set set = st1.a;
            if (!set.contains(j0.class)) {
                try {
                    Context applicationContext = application.getApplicationContext();
                    if (applicationContext != null) {
                        int i3 = 0;
                        if (!y.b("app_events_killswitch", j0.b(), false)) {
                            j0.d().execute(new fe7(applicationContext, strB, i2));
                        }
                        if (w.b(FeatureManager$Feature.OnDeviceEventProcessing) && ge7.a() && !set.contains(ge7.class)) {
                            try {
                                j0.d().execute(new fe7(j0.a(), strB, i3));
                            } catch (Throwable th2) {
                                st1.a(ge7.class, th2);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    st1.a(j0.class, th3);
                }
            }
            j8.c(application, strB);
            if (w.b(FeatureManager$Feature.GPSPACAProcessing)) {
                qi7 qi7Var = qi7.a;
                if (st1.a.contains(qi7Var)) {
                    return;
                }
                try {
                    if (!qi7.d) {
                        qi7.a();
                    }
                    if (qi7.c) {
                        qi7Var.c(strB, "fb_mobile_app_install");
                    }
                } catch (Throwable th4) {
                    st1.a(qi7Var, th4);
                }
            }
        }
    }

    public static final void i(@Nullable String activityName, long timeSpentInSeconds) {
        Context contextA = j0.a();
        a0 a0VarK = com.facebook.internal.c0.k(j0.b(), false);
        if (a0VarK == null || !a0VarK.g || timeSpentInSeconds <= 0) {
            return;
        }
        k kVar = new k(contextA, (String) null);
        Bundle bundle = new Bundle(1);
        bundle.putCharSequence("fb_aa_time_spent_view_name", activityName);
        double d = timeSpentInSeconds;
        if (!y0.c() || st1.a.contains(kVar)) {
            return;
        }
        try {
            k.f(kVar, "fb_aa_time_spent_on_view", Double.valueOf(d), bundle, false, j8.b());
        } catch (Throwable th) {
            st1.a(kVar, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX WARN: Code duplicated, block: B:61:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x015b  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void j(@NotNull String purchase, @NotNull String skuDetails, boolean isSubscription, @Nullable InAppPurchaseUtils.BillingClientVersion billingClientVersion, boolean isFirstAppLaunch) {
        List<a> listB;
        String str;
        String str2;
        Bundle bundleA;
        n nVar;
        BigDecimal purchaseAmount;
        Currency currency;
        Bundle param;
        p operationalData;
        k kVar;
        n nVar2;
        BigDecimal purchaseAmount2;
        Currency currency2;
        Bundle param2;
        p operationalData2;
        k kVar2;
        purchase.getClass();
        skuDetails.getClass();
        if (!g() || (listB = a.b(purchase, skuDetails, billingClientVersion)) == null || listB.isEmpty()) {
            return;
        }
        if (!isSubscription || !y.b(APP_EVENTS_IF_AUTO_LOG_SUBS, j0.b(), false)) {
            if (isFirstAppLaunch) {
                str2 = "fb_mobile_purchase_restored";
            } else {
                str = "fb_mobile_purchase";
            }
            if (!isSubscription && w.b(FeatureManager$Feature.AndroidManualImplicitSubsDedupe)) {
                bundleA = f(listB, str);
            } else if (isSubscription && w.b(FeatureManager$Feature.AndroidManualImplicitPurchaseDedupe)) {
                bundleA = a(listB);
            } else {
                bundleA = null;
            }
            List list = dw4.a;
            dw4.a(bundleA, listB.get(0).getParam(), listB.get(0).getOperationalData());
            if (!str.equals("fb_mobile_purchase")) {
                nVar = internalAppEventsLogger;
                purchaseAmount = listB.get(0).getPurchaseAmount();
                currency = listB.get(0).getCurrency();
                param = listB.get(0).getParam();
                operationalData = listB.get(0).getOperationalData();
                nVar.getClass();
                j0 j0Var = j0.a;
                if (y0.c()) {
                    kVar = nVar.a;
                    kVar.getClass();
                    if (st1.a.contains(kVar)) {
                        return;
                    }
                    try {
                        kVar.h(purchaseAmount, currency, param, true, operationalData);
                        return;
                    } catch (Throwable th) {
                        st1.a(kVar, th);
                        return;
                    }
                }
                return;
            }
            nVar2 = internalAppEventsLogger;
            purchaseAmount2 = listB.get(0).getPurchaseAmount();
            currency2 = listB.get(0).getCurrency();
            param2 = listB.get(0).getParam();
            operationalData2 = listB.get(0).getOperationalData();
            nVar2.getClass();
            j0 j0Var2 = j0.a;
            if (y0.c()) {
                kVar2 = nVar2.a;
                kVar2.getClass();
                if (!st1.a.contains(kVar2) || purchaseAmount2 == null || currency2 == null) {
                    return;
                }
                if (param2 == null) {
                    try {
                        param2 = new Bundle();
                    } catch (Throwable th2) {
                        st1.a(kVar2, th2);
                        return;
                    }
                }
                Bundle bundle = param2;
                bundle.putString("fb_currency", currency2.getCurrencyCode());
                kVar2.e(str, Double.valueOf(purchaseAmount2.doubleValue()), bundle, true, j8.b(), operationalData2);
            }
        }
        if (isFirstAppLaunch) {
            str2 = "SubscriptionRestore";
        } else {
            ew4 ew4Var = ew4.a;
            if (st1.a.contains(ew4Var)) {
                str2 = "Subscribe";
            } else {
                try {
                    String strOptString = new JSONObject(skuDetails).optString("freeTrialPeriod");
                    if (strOptString == null || strOptString.length() <= 0) {
                        str2 = "Subscribe";
                    } else {
                        str2 = "StartTrial";
                    }
                } catch (JSONException unused) {
                } catch (Throwable th3) {
                    st1.a(ew4Var, th3);
                }
            }
        }
        str = str2;
        if (!isSubscription) {
            if (isSubscription) {
                bundleA = null;
            } else {
                bundleA = null;
            }
        } else if (isSubscription) {
            bundleA = null;
        } else {
            bundleA = null;
        }
        List list2 = dw4.a;
        dw4.a(bundleA, listB.get(0).getParam(), listB.get(0).getOperationalData());
        if (!str.equals("fb_mobile_purchase")) {
            nVar = internalAppEventsLogger;
            purchaseAmount = listB.get(0).getPurchaseAmount();
            currency = listB.get(0).getCurrency();
            param = listB.get(0).getParam();
            operationalData = listB.get(0).getOperationalData();
            nVar.getClass();
            j0 j0Var3 = j0.a;
            if (y0.c()) {
                kVar = nVar.a;
                kVar.getClass();
                if (st1.a.contains(kVar)) {
                    return;
                }
                kVar.h(purchaseAmount, currency, param, true, operationalData);
                return;
            }
            return;
        }
        nVar2 = internalAppEventsLogger;
        purchaseAmount2 = listB.get(0).getPurchaseAmount();
        currency2 = listB.get(0).getCurrency();
        param2 = listB.get(0).getParam();
        operationalData2 = listB.get(0).getOperationalData();
        nVar2.getClass();
        j0 j0Var4 = j0.a;
        if (y0.c()) {
            kVar2 = nVar2.a;
            kVar2.getClass();
            if (!st1.a.contains(kVar2)) {
                return;
            }
            if (param2 == null) {
                param2 = new Bundle();
            }
            Bundle bundle2 = param2;
            bundle2.putString("fb_currency", currency2.getCurrencyCode());
            kVar2.e(str, Double.valueOf(purchaseAmount2.doubleValue()), bundle2, true, j8.b(), operationalData2);
        }
    }

    public static /* synthetic */ void k(String str, String str2, boolean z, InAppPurchaseUtils.BillingClientVersion billingClientVersion, boolean z2, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        j(str, str2, z, billingClientVersion, z2);
    }
}

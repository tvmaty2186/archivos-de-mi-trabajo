package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;
import com.facebook.AccessToken;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFa1oSDK {
    public String AFAdRevenueData;
    public final AFc1dSDK areAllFieldsValid;

    @Nullable
    public String[] component3;
    public long component4;
    public Intent getCurrencyIso4217Code;

    @Nullable
    public DeepLinkListener getMonetizationNetwork;
    public Map<String, String> getRevenue;

    @NonNull
    public List<List<String>> getMediationNetwork = new ArrayList();

    @NonNull
    public final List<String> component2 = new ArrayList();

    public AFa1oSDK(@NonNull AFc1dSDK aFc1dSDK) {
        this.areAllFieldsValid = aFc1dSDK;
    }

    private static void getMediationNetwork(String str) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFa1tSDK.getRevenue().getMonetizationNetwork;
        if (appsFlyerConversionListener != null) {
            try {
                AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(str)));
                appsFlyerConversionListener.onAttributionFailure(str);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    private boolean h_(Intent intent, AFa1jSDK aFa1jSDK) {
        String string;
        Uri uriI_;
        Uri uri = null;
        Uri data = (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) ? null : intent.getData();
        Intent intent2 = this.getCurrencyIso4217Code;
        Uri data2 = (intent2 == null || !"android.intent.action.VIEW".equals(intent2.getAction())) ? null : intent2.getData();
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (!this.getMediationNetwork.isEmpty() && extras != null) {
                for (List<String> list : this.getMediationNetwork) {
                    if (list == null) {
                        uriI_ = null;
                    } else {
                        Iterator<String> it = list.iterator();
                        if (it.hasNext() && (string = extras.getString(it.next())) != null) {
                            uriI_ = i_(string, it);
                        } else {
                            uriI_ = null;
                        }
                    }
                    if (uriI_ != null) {
                        StringBuilder sb = new StringBuilder("Found deeplink in push payload at ");
                        sb.append(list.toString());
                        AFLogger.afDebugLog(sb.toString());
                        List<List<String>> list2 = this.getMediationNetwork;
                        Map<String, Object> currencyIso4217Code = AFa1tSDK.getCurrencyIso4217Code(aFa1jSDK.getRevenue);
                        currencyIso4217Code.getClass();
                        currencyIso4217Code.put("payloadKey", list2);
                        AFa1gSDK aFa1gSDK = aFa1jSDK.getCurrencyIso4217Code;
                        if (aFa1gSDK != null) {
                            aFa1gSDK.getMediationNetwork(aFa1jSDK.getRevenue);
                        }
                        uri = uriI_;
                        break;
                    }
                }
            }
        } else {
            AFLogger.afDebugLog("Could not extract deeplink from null intent");
        }
        if (data != null) {
            AFj1jSDK aFj1jSDK = new AFj1jSDK(intent);
            if (!aFj1jSDK.AFAdRevenueData("af_consumed")) {
                aFj1jSDK.H_("af_consumed", System.currentTimeMillis());
                g_(aFa1jSDK, data);
                return true;
            }
            StringBuilder sb2 = new StringBuilder("skipping re-use of previously consumed deep link: ");
            sb2.append(data.toString());
            sb2.append(" w/af_consumed");
            AFLogger.afInfoLog(sb2.toString());
            return false;
        }
        if (data2 != null) {
            AFj1jSDK aFj1jSDK2 = new AFj1jSDK(this.getCurrencyIso4217Code);
            if (!aFj1jSDK2.AFAdRevenueData("af_consumed")) {
                aFj1jSDK2.H_("af_consumed", System.currentTimeMillis());
                g_(aFa1jSDK, data2);
                return true;
            }
            StringBuilder sb3 = new StringBuilder("skipping re-use of previously consumed trampoline deep link: ");
            sb3.append(data2.toString());
            sb3.append(" w/af_consumed");
            AFLogger.afInfoLog(sb3.toString());
            return false;
        }
        if (uri == null) {
            AFLogger.afDebugLog("No deep link detected");
            return false;
        }
        AFj1jSDK aFj1jSDK3 = new AFj1jSDK(intent);
        if (!aFj1jSDK3.AFAdRevenueData("af_consumed")) {
            aFj1jSDK3.H_("af_consumed", System.currentTimeMillis());
            g_(aFa1jSDK, uri);
            return true;
        }
        StringBuilder sb4 = new StringBuilder("skipping re-use of previously consumed deep link from push: ");
        sb4.append(uri.toString());
        sb4.append(" w/af_consumed");
        AFLogger.afInfoLog(sb4.toString());
        return false;
    }

    @Nullable
    private Uri i_(Object obj, Iterator<String> it) {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri uri = Uri.parse(obj.toString());
                if (uri == null || uri.getScheme() == null || uri.getHost() == null) {
                    return null;
                }
                return uri;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException e) {
                AFLogger.afErrorLogForExcManagerOnly("recursiveSearch error", e);
                return null;
            }
        }
        return null;
    }

    public final void AFAdRevenueData(Map<String, String> map) {
        DeepLinkResult deepLinkResult;
        if (this.getMonetizationNetwork != null) {
            try {
                DeepLink mediationNetwork = DeepLink.getMediationNetwork(map);
                mediationNetwork.getMonetizationNetwork.put("is_deferred", false);
                deepLinkResult = new DeepLinkResult(mediationNetwork, null);
                return;
            } catch (JSONException e) {
                AFLogger.INSTANCE.e(AFg1cSDK.DDL, "Error occurred", e, true);
                deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
                return;
            } finally {
                AFAdRevenueData(new DeepLinkResult(null, null));
            }
        }
        AppsFlyerConversionListener appsFlyerConversionListener = AFa1tSDK.getRevenue().getMonetizationNetwork;
        if (appsFlyerConversionListener != null) {
            try {
                StringBuilder sb = new StringBuilder("Calling onAppOpenAttribution with:\n");
                sb.append(map.toString());
                AFLogger.afDebugLog(sb.toString());
                appsFlyerConversionListener.onAppOpenAttribution(map);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }

    public final void f_(AFa1jSDK aFa1jSDK, Intent intent, Context context) {
        AFc1eSDK aFc1eSDK = (AFc1eSDK) this.areAllFieldsValid;
        if (context != null) {
            aFc1eSDK.getRevenue.getRevenue = context.getApplicationContext();
        }
        if (!h_(intent, aFa1jSDK) && this.getMonetizationNetwork != null && this.areAllFieldsValid.getMonetizationNetwork().getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0) == 0 && !this.areAllFieldsValid.component1().getMonetizationNetwork("ddl_sent", false)) {
            AFa1pSDK aFa1pSDK = new AFa1pSDK();
            AFe1lSDK aFe1lSDKEquals = this.areAllFieldsValid.equals();
            aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(new AFf1xSDK(aFa1pSDK, this.areAllFieldsValid)));
        }
        this.areAllFieldsValid.component1().AFAdRevenueData("ddl_sent", true);
    }

    public final void g_(AFa1jSDK aFa1jSDK, Uri uri) {
        AFe1aSDK aFe1aSDK = new AFe1aSDK(this, aFa1jSDK, uri, this.component2);
        AFe1lSDK aFe1lSDKEquals = this.areAllFieldsValid.equals();
        aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(aFe1aSDK));
        this.getCurrencyIso4217Code = null;
    }

    public final void getRevenue(String str, DeepLinkResult.Error error) {
        if (this.getMonetizationNetwork == null) {
            getMediationNetwork(str);
        } else {
            AFLogger.INSTANCE.d(AFg1cSDK.DDL, "Error occurred: ".concat(String.valueOf(str)));
            AFAdRevenueData(new DeepLinkResult(null, error));
        }
    }

    public final void j_(AFa1jSDK aFa1jSDK, Uri uri, @Nullable Uri uri2) {
        if (!aFa1jSDK.AFAdRevenueData("af_deeplink")) {
            String string = uri.toString();
            if (string == null) {
                string = null;
            } else if (string.matches("fb\\d*?://authorize.*") && string.contains(AccessToken.ACCESS_TOKEN_KEY)) {
                int iIndexOf = string.indexOf(63);
                String strSubstring = iIndexOf == -1 ? "" : string.substring(iIndexOf);
                if (strSubstring.length() != 0) {
                    ArrayList arrayList = new ArrayList();
                    if (strSubstring.contains("&")) {
                        arrayList = new ArrayList(Arrays.asList(strSubstring.split("&")));
                    } else {
                        arrayList.add(strSubstring);
                    }
                    StringBuilder sb = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (str.contains(AccessToken.ACCESS_TOKEN_KEY)) {
                            it.remove();
                        } else {
                            if (sb.length() != 0) {
                                sb.append("&");
                            } else if (!str.startsWith("?")) {
                                sb.append("?");
                            }
                            sb.append(str);
                        }
                    }
                    string = string.replace(strSubstring, sb.toString());
                }
            }
            String str2 = this.AFAdRevenueData;
            if (str2 != null && this.getRevenue != null && string.contains(str2)) {
                Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                Uri.Builder builderBuildUpon2 = Uri.EMPTY.buildUpon();
                for (Map.Entry<String, String> entry : this.getRevenue.entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    builderBuildUpon2.appendQueryParameter(entry.getKey(), entry.getValue());
                }
                string = builderBuildUpon.build().toString();
                aFa1jSDK.getRevenue.put("appended_query_params", builderBuildUpon2.build().getEncodedQuery());
                AFa1gSDK aFa1gSDK = aFa1jSDK.getCurrencyIso4217Code;
                if (aFa1gSDK != null) {
                    aFa1gSDK.getMediationNetwork(aFa1jSDK.getRevenue);
                }
            }
            aFa1jSDK.getRevenue.put("af_deeplink", string);
            AFa1gSDK aFa1gSDK2 = aFa1jSDK.getCurrencyIso4217Code;
            if (aFa1gSDK2 != null) {
                aFa1gSDK2.getMediationNetwork(aFa1jSDK.getRevenue);
            }
        }
        final HashMap map = new HashMap();
        map.put("link", uri.toString());
        if (uri2 != null) {
            map.put("original_link", uri2.toString());
        }
        AFj1iSDK.L_(this.areAllFieldsValid.getMonetizationNetwork().n_(), map, uri);
        AFf1ySDK aFf1ySDK = new AFf1ySDK(this.areAllFieldsValid, UUID.randomUUID(), uri);
        if (aFf1ySDK.copy()) {
            aFa1jSDK.getRevenue.put("isBrandedDomain", Boolean.TRUE);
            AFa1gSDK aFa1gSDK3 = aFa1jSDK.getCurrencyIso4217Code;
            if (aFa1gSDK3 != null) {
                aFa1gSDK3.getMediationNetwork(aFa1jSDK.getRevenue);
            }
        }
        if (!aFf1ySDK.equals()) {
            this.areAllFieldsValid.i().AFAdRevenueData(map);
            return;
        }
        aFf1ySDK.component4 = new AFf1ySDK.AFa1ySDK() { // from class: com.appsflyer.internal.AFa1oSDK.5
            @Override // com.appsflyer.internal.AFf1ySDK.AFa1ySDK
            public final void getCurrencyIso4217Code(Map<String, String> map2) {
                for (String str3 : map2.keySet()) {
                    map.put(str3, map2.get(str3));
                }
                AFa1oSDK.this.AFAdRevenueData(map);
            }

            @Override // com.appsflyer.internal.AFf1ySDK.AFa1ySDK
            public final void getMonetizationNetwork(String str3) {
                AFa1oSDK.this.getRevenue(str3, DeepLinkResult.Error.NETWORK);
            }
        };
        AFe1lSDK aFe1lSDKEquals = this.areAllFieldsValid.equals();
        aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(aFf1ySDK));
    }

    public final void AFAdRevenueData(DeepLinkResult deepLinkResult) {
        if (this.getMonetizationNetwork != null) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.DDL;
            StringBuilder sb = new StringBuilder("Calling onDeepLinking with:\n");
            sb.append(deepLinkResult.toString());
            aFLogger.d(aFg1cSDK, sb.toString());
            try {
                this.getMonetizationNetwork.onDeepLinking(deepLinkResult);
                return;
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
                return;
            }
        }
        AFLogger.INSTANCE.d(AFg1cSDK.DDL, "skipping, no callback registered");
    }
}

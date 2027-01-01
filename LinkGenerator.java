package com.appsflyer.share;

import android.content.Context;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.internal.AFa1tSDK;
import com.appsflyer.internal.AFc1dSDK;
import com.appsflyer.internal.AFe1kSDK;
import com.appsflyer.internal.AFe1lSDK;
import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;
import com.appsflyer.internal.AFj1bSDK;
import com.appsflyer.internal.AFk1wSDK;
import com.tiktok.util.UrlConst;
import defpackage.do3;
import defpackage.js1;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class LinkGenerator {
    private String AFAdRevenueData;
    private String areAllFieldsValid;
    private String component1;
    private String component2;
    private String component3;
    private String component4;
    private final Map<String, String> copydefault = new HashMap();
    private String equals;
    private String getCurrencyIso4217Code;
    String getMediationNetwork;
    private final String getMonetizationNetwork;
    String getRevenue;
    private String toString;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ResponseListener {
        void onResponse(String str);

        void onResponseError(String str);
    }

    public LinkGenerator(String str) {
        this.getMonetizationNetwork = str;
    }

    private Map<String, String> getCurrencyIso4217Code() {
        HashMap map = new HashMap();
        map.put("pid", this.getMonetizationNetwork);
        String str = this.component1;
        if (str != null) {
            map.put("af_referrer_uid", str);
        }
        String str2 = this.getCurrencyIso4217Code;
        if (str2 != null) {
            map.put(AFInAppEventParameterName.AF_CHANNEL, str2);
        }
        String str3 = this.component3;
        if (str3 != null) {
            map.put("af_referrer_customer_id", str3);
        }
        String str4 = this.AFAdRevenueData;
        if (str4 != null) {
            map.put("c", str4);
        }
        String str5 = this.component4;
        if (str5 != null) {
            map.put("af_referrer_name", str5);
        }
        String str6 = this.component2;
        if (str6 != null) {
            map.put("af_referrer_image_url", str6);
        }
        if (this.toString != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.toString);
            String str7 = this.areAllFieldsValid;
            if (str7 != null) {
                this.areAllFieldsValid = str7.replaceFirst("^[/]", "");
                sb.append(this.toString.endsWith("/") ? "" : "/");
                sb.append(this.areAllFieldsValid);
            }
            map.put("af_dp", sb.toString());
        }
        for (Map.Entry<String, String> entry : this.copydefault.entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        return AFj1bSDK.getMonetizationNetwork(map);
    }

    public LinkGenerator addParameter(String str, String str2) {
        this.copydefault.put(str, str2);
        return this;
    }

    public LinkGenerator addParameters(Map<String, String> map) {
        if (map != null) {
            this.copydefault.putAll(map);
        }
        return this;
    }

    public String generateLink() {
        StringBuilder sb = new StringBuilder();
        String str = this.getRevenue;
        if (str == null || !str.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
            sb.append(String.format(AFk1wSDK.getMediationNetwork, AppsFlyerLib.getInstance().getHostPrefix(), AFa1tSDK.getRevenue().getHostName()));
        } else {
            sb.append(this.getRevenue);
        }
        if (this.getMediationNetwork != null) {
            sb.append('/');
            sb.append(this.getMediationNetwork);
        }
        Map<String, String> currencyIso4217Code = getCurrencyIso4217Code();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : currencyIso4217Code.entrySet()) {
            if (sb2.length() == 0) {
                sb2.append('?');
            } else {
                sb2.append('&');
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    public String getBrandDomain() {
        return this.equals;
    }

    public String getCampaign() {
        return this.AFAdRevenueData;
    }

    public String getChannel() {
        return this.getCurrencyIso4217Code;
    }

    public String getMediaSource() {
        return this.getMonetizationNetwork;
    }

    public Map<String, String> getUserParams() {
        return new HashMap(this.copydefault);
    }

    public LinkGenerator setBaseDeeplink(String str) {
        this.toString = str;
        return this;
    }

    public LinkGenerator setBaseURL(String str, String str2, String str3) {
        if (str == null || str.length() <= 0) {
            this.getRevenue = do3.j(UrlConst.HTTPS, js1.i(AppsFlyerLib.getInstance().getHostPrefix(), "app.", AFa1tSDK.getRevenue().getHostName()), "/", str3);
            return this;
        }
        if (str2 == null || str2.length() < 5) {
            str2 = "go.onelink.me";
        }
        this.getRevenue = do3.j(UrlConst.HTTPS, str2, "/", str);
        return this;
    }

    public LinkGenerator setBrandDomain(String str) {
        this.equals = str;
        return this;
    }

    public LinkGenerator setCampaign(String str) {
        this.AFAdRevenueData = str;
        return this;
    }

    public LinkGenerator setChannel(String str) {
        this.getCurrencyIso4217Code = str;
        return this;
    }

    public LinkGenerator setDeeplinkPath(String str) {
        this.areAllFieldsValid = str;
        return this;
    }

    public LinkGenerator setReferrerCustomerId(String str) {
        this.component3 = str;
        return this;
    }

    public LinkGenerator setReferrerImageURL(String str) {
        this.component2 = str;
        return this;
    }

    public LinkGenerator setReferrerName(String str) {
        this.component4 = str;
        return this;
    }

    public LinkGenerator setReferrerUID(String str) {
        this.component1 = str;
        return this;
    }

    public void generateLink(Context context, ResponseListener responseListener) {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID);
        String str = this.equals;
        Map<String, String> currencyIso4217Code = getCurrencyIso4217Code();
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
            AFLogger.afInfoLog("CustomerUserId not set, generate User Invite Link is disabled", true);
            return;
        }
        AFa1tSDK revenue = AFa1tSDK.getRevenue();
        AFa1tSDK.getMediationNetwork(new Object[]{revenue, context}, 1660171219, -1660171210, System.identityHashCode(revenue));
        AFa1tSDK revenue2 = AFa1tSDK.getRevenue();
        AFc1dSDK aFc1dSDK = (AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{revenue2}, 2094756742, -2094756729, System.identityHashCode(revenue2));
        AFe1kSDK aFe1kSDK = new AFe1kSDK(aFc1dSDK, UUID.randomUUID(), string, currencyIso4217Code, str, responseListener, this);
        AFe1lSDK aFe1lSDKEquals = aFc1dSDK.equals();
        aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(aFe1kSDK));
    }

    @Deprecated
    public void generateLink(Context context, final CreateOneLinkHttpTask.ResponseListener responseListener) {
        generateLink(context, new ResponseListener() { // from class: com.appsflyer.share.LinkGenerator.2
            @Override // com.appsflyer.share.LinkGenerator.ResponseListener
            public final void onResponse(String str) {
                responseListener.onResponse(str);
            }

            @Override // com.appsflyer.share.LinkGenerator.ResponseListener
            public final void onResponseError(String str) {
                responseListener.onResponseError(str);
            }
        });
    }
}

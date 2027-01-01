package com.appsflyer.internal;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFf1vSDK extends AFe1dSDK<String> {
    private final AFh1mSDK component4;

    public AFf1vSDK(@NonNull AFh1mSDK aFh1mSDK, @NonNull AFc1dSDK aFc1dSDK) {
        AFe1mSDK aFe1mSDK = aFh1mSDK.copydefault;
        AFe1mSDK aFe1mSDK2 = aFe1mSDK == null ? AFe1mSDK.CACHED_EVENT : aFe1mSDK;
        AFe1mSDK[] aFe1mSDKArr = {AFe1mSDK.RC_CDN};
        StringBuilder sb = new StringBuilder();
        sb.append(aFh1mSDK.AFAdRevenueData);
        sb.append("-");
        sb.append(getMediationNetwork(aFh1mSDK));
        super(aFe1mSDK2, aFe1mSDKArr, aFc1dSDK, sb.toString(), aFh1mSDK.AFAdRevenueData);
        this.component4 = aFh1mSDK;
    }

    private boolean copy() {
        ResponseNetwork responseNetwork;
        AFe1mSDK aFe1mSDK = this.component4.copydefault;
        if (aFe1mSDK == null) {
            aFe1mSDK = AFe1mSDK.CACHED_EVENT;
        }
        return aFe1mSDK == AFe1mSDK.ARS_VALIDATE && (responseNetwork = ((AFe1dSDK) this).component2) != null && responseNetwork.getStatusCode() == 424;
    }

    private boolean equals() {
        ResponseNetwork responseNetwork = ((AFe1dSDK) this).component2;
        boolean z = this.getMediationNetwork == AFe1rSDK.FAILURE && responseNetwork != null && responseNetwork.getStatusCode() / 500 == 1;
        AFe1mSDK aFe1mSDK = this.getCurrencyIso4217Code;
        return z && (aFe1mSDK == AFe1mSDK.CONVERSION || aFe1mSDK == AFe1mSDK.ATTR);
    }

    private static String getMediationNetwork(AFh1mSDK aFh1mSDK) {
        try {
            return new URL(aFh1mSDK.component1).getHost();
        } catch (MalformedURLException unused) {
            return "";
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    @Nullable
    public final AppsFlyerRequestListener component3() {
        return this.component4.getMediationNetwork;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFd1nSDK<String> getCurrencyIso4217Code(@NonNull String str) {
        String strEncodeToString = Base64.encodeToString(this.component4.AFAdRevenueData(), 2);
        AFLogger.afInfoLog("cached data: ".concat(String.valueOf(strEncodeToString)));
        this.areAllFieldsValid.getCurrencyIso4217Code(this.component4.component1, strEncodeToString);
        return ((AFe1dSDK) this).component1.getRevenue(this.component4);
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return super.getCurrencyIso4217Code() || copy() || equals();
    }
}

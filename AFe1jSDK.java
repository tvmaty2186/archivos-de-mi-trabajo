package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFe1jSDK extends AFe1dSDK<String> {

    @NonNull
    private final String component4;
    private final AFc1pSDK equals;

    @Nullable
    private final AFk1rSDK hashCode;

    public AFe1jSDK(@NonNull AFc1dSDK aFc1dSDK, @NonNull String str, @Nullable AFk1rSDK aFk1rSDK) {
        super(AFe1mSDK.IMPRESSIONS, new AFe1mSDK[]{AFe1mSDK.RC_CDN, AFe1mSDK.FETCH_ADVERTISING_ID}, aFc1dSDK, str);
        this.component4 = str;
        this.hashCode = aFk1rSDK;
        this.equals = aFc1dSDK.getMonetizationNetwork();
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    @Nullable
    public final AppsFlyerRequestListener component3() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFd1nSDK<String> getCurrencyIso4217Code(@NonNull String str) {
        AFd1oSDK aFd1oSDK = ((AFe1dSDK) this).component1;
        String strComponent3 = this.equals.component3();
        boolean monetizationNetwork = AFk1ySDK.getMonetizationNetwork(strComponent3);
        String string = this.component4;
        if (!monetizationNetwork) {
            string = Uri.parse(string).buildUpon().appendQueryParameter("advertising_id", strComponent3).build().toString();
        }
        return aFd1oSDK.getMediationNetwork(string);
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final void getMediationNetwork() {
        super.getMediationNetwork();
        AFd1aSDK<Result> aFd1aSDK = ((AFe1dSDK) this).component2;
        if (aFd1aSDK != 0) {
            int statusCode = aFd1aSDK.getStatusCode();
            if (statusCode == 200) {
                StringBuilder sb = new StringBuilder("Cross promotion impressions success: ");
                sb.append(this.component4);
                AFLogger.afInfoLog(sb.toString(), false);
                return;
            }
            if (statusCode != 301 && statusCode != 302) {
                StringBuilder sb2 = new StringBuilder("call to ");
                sb2.append(this.component4);
                sb2.append(" failed: ");
                sb2.append(statusCode);
                AFLogger.afInfoLog(sb2.toString());
                return;
            }
            StringBuilder sb3 = new StringBuilder("Cross promotion redirection success: ");
            sb3.append(this.component4);
            AFLogger.afInfoLog(sb3.toString(), false);
            String revenue = aFd1aSDK.getRevenue(HttpHeaders.LOCATION);
            AFk1rSDK aFk1rSDK = this.hashCode;
            if (aFk1rSDK == null || revenue == null) {
                return;
            }
            aFk1rSDK.getRevenue = revenue;
            Context context = aFk1rSDK.getMonetizationNetwork.get();
            if (context != null) {
                try {
                    if (aFk1rSDK.getRevenue != null) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(aFk1rSDK.getRevenue)).setFlags(268435456));
                    }
                } catch (Exception e) {
                    AFLogger.afErrorLog("Failed to open cross promotion url, does OS have browser installed?".concat(String.valueOf(e)), e);
                }
            }
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }
}

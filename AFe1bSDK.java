package com.appsflyer.internal;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFe1bSDK extends AFe1sSDK<Boolean> {
    private static volatile boolean component2 = false;
    private final AFe1lSDK areAllFieldsValid;
    private Boolean component1;
    private final AFc1vSDK component3;
    private final AFc1dSDK component4;

    public AFe1bSDK(@NonNull AFc1dSDK aFc1dSDK) {
        super(AFe1mSDK.LOAD_CACHE, new AFe1mSDK[0], "LoadCachedRequests");
        this.component3 = aFc1dSDK.AFInAppEventType();
        this.areAllFieldsValid = aFc1dSDK.equals();
        this.component4 = aFc1dSDK;
    }

    private static String AFAdRevenueData(AFc1rSDK aFc1rSDK) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = Long.parseLong(aFc1rSDK.getMediationNetwork, 10);
        String str = aFc1rSDK.AFAdRevenueData;
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("isCachedRequest", "true").appendQueryParameter("timeincache", String.valueOf((jCurrentTimeMillis - j) / 1000)).toString();
        } catch (Exception e) {
            AFLogger.afErrorLogForExcManagerOnly("Couldn't parse the uri", e);
            return str;
        }
    }

    public static boolean component3() {
        return component2;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return 30000L;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    @NonNull
    public final AFe1rSDK getRevenue() throws Exception {
        for (AFc1rSDK aFc1rSDK : this.component3.getMonetizationNetwork()) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.CACHE;
            StringBuilder sb = new StringBuilder("resending request: ");
            sb.append(aFc1rSDK.AFAdRevenueData);
            aFLogger.i(aFg1cSDK, sb.toString());
            try {
                AFh1mSDK aFh1mSDK = new AFh1mSDK(AFAdRevenueData(aFc1rSDK), aFc1rSDK.AFAdRevenueData(), aFc1rSDK.getMediationNetwork, aFc1rSDK.getRevenue);
                AFe1lSDK aFe1lSDK = this.areAllFieldsValid;
                aFe1lSDK.getRevenue.execute(aFe1lSDK.new AnonymousClass5(new AFf1vSDK(aFh1mSDK, this.component4)));
            } catch (Exception e) {
                AFLogger.INSTANCE.e(AFg1cSDK.QUEUE, "Failed to resend cached request", e);
            }
        }
        this.component1 = Boolean.TRUE;
        component2 = true;
        return AFe1rSDK.SUCCESS;
    }
}

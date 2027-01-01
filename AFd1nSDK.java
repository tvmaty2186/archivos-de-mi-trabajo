package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import defpackage.j2b;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFd1nSDK<ResponseBody> {
    private final AtomicBoolean AFAdRevenueData = new AtomicBoolean(false);
    public final AFd1cSDK getCurrencyIso4217Code;
    private final AFd1jSDK getMediationNetwork;
    private final ExecutorService getMonetizationNetwork;
    private final AFe1ySDK<ResponseBody> getRevenue;

    public AFd1nSDK(AFd1cSDK aFd1cSDK, ExecutorService executorService, AFd1jSDK aFd1jSDK, AFe1ySDK<ResponseBody> aFe1ySDK) {
        this.getCurrencyIso4217Code = aFd1cSDK;
        this.getMonetizationNetwork = executorService;
        this.getMediationNetwork = aFd1jSDK;
        this.getRevenue = aFe1ySDK;
    }

    public final AFd1aSDK<ResponseBody> getMediationNetwork() throws IOException {
        if (this.AFAdRevenueData.getAndSet(true)) {
            j2b.h("Http call is already executed");
            return null;
        }
        AFd1aSDK<String> mediationNetwork = this.getMediationNetwork.getMediationNetwork(this.getCurrencyIso4217Code);
        try {
            return new AFd1aSDK<>(this.getRevenue.getCurrencyIso4217Code(mediationNetwork.getBody()), mediationNetwork.getCurrencyIso4217Code, mediationNetwork.getRevenue, mediationNetwork.getMonetizationNetwork, mediationNetwork.getMediationNetwork);
        } catch (JSONException e) {
            AFLogger.afErrorLogForExcManagerOnly("could not parse raw response - execute", e);
            throw new ParsingException(e.getMessage(), e, mediationNetwork);
        }
    }
}

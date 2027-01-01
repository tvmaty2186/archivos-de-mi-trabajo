package com.appsflyer.internal;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1lSDK {
    public final AFc1qSDK AFAdRevenueData;
    public long getCurrencyIso4217Code;

    @Nullable
    public AFi1wSDK getMediationNetwork = null;
    public AFi1wSDK getMonetizationNetwork = getMonetizationNetwork();
    public long getRevenue;

    public AFf1lSDK(AFc1qSDK aFc1qSDK) {
        this.AFAdRevenueData = aFc1qSDK;
        this.getRevenue = aFc1qSDK.getCurrencyIso4217Code("af_rc_timestamp", 0L);
        this.getCurrencyIso4217Code = aFc1qSDK.getCurrencyIso4217Code("af_rc_max_age", 0L);
    }

    @Nullable
    private AFi1wSDK getMonetizationNetwork() {
        String monetizationNetwork = this.AFAdRevenueData.getMonetizationNetwork("af_remote_config", (String) null);
        if (monetizationNetwork == null) {
            AFLogger.INSTANCE.d(AFg1cSDK.REMOTE_CONTROL, "No configuration found in cache");
            return null;
        }
        try {
            return new AFi1wSDK(new String(Base64.decode(monetizationNetwork, 2), Charset.defaultCharset()));
        } catch (Exception e) {
            AFLogger.INSTANCE.e(AFg1cSDK.REMOTE_CONTROL, "Error reading malformed configuration from cache, requires fetching from remote again", e, true);
            return null;
        }
    }
}

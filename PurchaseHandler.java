package com.appsflyer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.internal.AFc1dSDK;
import com.appsflyer.internal.AFc1pSDK;
import com.appsflyer.internal.AFe1lSDK;
import com.appsflyer.internal.AFj1cSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class PurchaseHandler {

    @NonNull
    public final AFe1lSDK AFAdRevenueData;

    @NonNull
    public final AFc1dSDK getCurrencyIso4217Code;

    @NonNull
    private final AFc1pSDK getMonetizationNetwork;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface PurchaseValidationCallback {
        void onFailure(@NonNull Throwable th);

        void onResponse(@NonNull ResponseNetwork<String> responseNetwork);
    }

    public PurchaseHandler(@NonNull AFc1dSDK aFc1dSDK) {
        this.getCurrencyIso4217Code = aFc1dSDK;
        this.getMonetizationNetwork = aFc1dSDK.getMonetizationNetwork();
        this.AFAdRevenueData = aFc1dSDK.equals();
    }

    public final boolean getCurrencyIso4217Code(Map<String, Object> map, @Nullable PurchaseValidationCallback purchaseValidationCallback, String... strArr) {
        boolean revenue = AFj1cSDK.getRevenue(map, strArr, this.getMonetizationNetwork);
        if (!revenue && purchaseValidationCallback != null) {
            purchaseValidationCallback.onFailure(new IllegalArgumentException("Invalid Request Data"));
        }
        return revenue;
    }
}

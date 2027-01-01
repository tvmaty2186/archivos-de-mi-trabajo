package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFe1hSDK extends AFe1iSDK {
    public AFe1hSDK(@NonNull Map<String, Object> map, @Nullable PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback, @NonNull AFc1dSDK aFc1dSDK) {
        super(AFe1mSDK.ARS_VALIDATE, new AFe1mSDK[]{AFe1mSDK.RC_CDN, AFe1mSDK.FETCH_ADVERTISING_ID}, aFc1dSDK, map, purchaseValidationCallback);
        this.AFAdRevenueData.add(AFe1mSDK.CONVERSION);
    }

    @Override // com.appsflyer.internal.AFe1iSDK, com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        ResponseNetwork responseNetwork = ((AFe1dSDK) this).component2;
        if (responseNetwork == null || responseNetwork.getStatusCode() != 424) {
            return super.getCurrencyIso4217Code();
        }
        return true;
    }

    @Override // com.appsflyer.internal.AFe1gSDK
    @Nullable
    public final AFd1nSDK<String> getMonetizationNetwork(@NonNull Map<String, Object> map, @NonNull String str, @Nullable String str2) {
        AFd1oSDK aFd1oSDK = ((AFe1dSDK) this).component1;
        return (AFd1nSDK) AFd1oSDK.getMediationNetwork(new Object[]{aFd1oSDK, map, str, str2}, 197630860, -197630858, System.identityHashCode(aFd1oSDK));
    }
}

package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1oSDK implements AFe1qSDK {
    private final Object AFAdRevenueData = new Object();

    @Nullable
    private AFf1nSDK areAllFieldsValid;
    private final AFf1iSDK component1;
    private final AFe1lSDK component2;

    @Nullable
    private AFi1vSDK component3;
    private final AFd1oSDK component4;
    private final AFc1pSDK getCurrencyIso4217Code;
    private final AFf1pSDK getMediationNetwork;
    private final AFf1gSDK getMonetizationNetwork;
    public final AFf1lSDK getRevenue;

    public AFf1oSDK(AFf1pSDK aFf1pSDK, AFc1pSDK aFc1pSDK, AFf1gSDK aFf1gSDK, AFf1lSDK aFf1lSDK, AFd1oSDK aFd1oSDK, AFf1iSDK aFf1iSDK, AFe1lSDK aFe1lSDK) {
        this.getMediationNetwork = aFf1pSDK;
        this.getCurrencyIso4217Code = aFc1pSDK;
        this.getMonetizationNetwork = aFf1gSDK;
        this.getRevenue = aFf1lSDK;
        this.component4 = aFd1oSDK;
        this.component1 = aFf1iSDK;
        this.component2 = aFe1lSDK;
        aFe1lSDK.getMonetizationNetwork.add(this);
    }

    private void getMediationNetwork(@NonNull AFf1nSDK aFf1nSDK, @Nullable AFf1mSDK aFf1mSDK) {
        synchronized (this.AFAdRevenueData) {
            this.areAllFieldsValid = aFf1nSDK;
        }
        if (aFf1mSDK != null) {
            aFf1mSDK.onRemoteConfigUpdateFinished(aFf1nSDK);
        }
    }

    @Nullable
    public final AFi1vSDK AFAdRevenueData() {
        AFi1vSDK aFi1vSDK;
        synchronized (this.AFAdRevenueData) {
            aFi1vSDK = this.component3;
            this.component3 = null;
        }
        return aFi1vSDK;
    }

    @Override // com.appsflyer.internal.AFe1qSDK
    public final void getCurrencyIso4217Code(AFe1sSDK<?> aFe1sSDK, AFe1rSDK aFe1rSDK) {
        if (aFe1sSDK instanceof AFf1qSDK) {
            AFf1qSDK aFf1qSDK = (AFf1qSDK) aFe1sSDK;
            AFf1nSDK aFf1nSDK = aFf1qSDK.component4;
            if (aFf1nSDK == null) {
                AFLogger.INSTANCE.w(AFg1cSDK.REMOTE_CONTROL, "update RC returned null result, something went wrong!");
                aFf1nSDK = AFf1nSDK.FAILURE;
            }
            if (aFf1nSDK != AFf1nSDK.USE_CACHED) {
                AFi1vSDK aFi1vSDK = aFf1qSDK.component2;
                synchronized (this.AFAdRevenueData) {
                    this.component3 = aFi1vSDK;
                }
            }
            getMediationNetwork(aFf1nSDK, aFf1qSDK.component1);
        }
    }

    @Override // com.appsflyer.internal.AFe1qSDK
    public final void getMonetizationNetwork(AFe1sSDK<?> aFe1sSDK) {
        if (aFe1sSDK instanceof AFf1qSDK) {
            AFf1qSDK aFf1qSDK = (AFf1qSDK) aFe1sSDK;
            synchronized (this.AFAdRevenueData) {
                this.component3 = null;
            }
            getMediationNetwork(AFf1nSDK.FAILURE, aFf1qSDK.component1);
        }
    }

    public final void getRevenue(@Nullable AFf1mSDK aFf1mSDK) {
        AFf1qSDK aFf1qSDK = new AFf1qSDK(this.getMediationNetwork, this.getCurrencyIso4217Code, this.getMonetizationNetwork, this.getRevenue, this.component4, this.component1, "v1", aFf1mSDK);
        AFe1lSDK aFe1lSDK = this.component2;
        aFe1lSDK.getRevenue.execute(aFe1lSDK.new AnonymousClass5(aFf1qSDK));
    }

    @Override // com.appsflyer.internal.AFe1qSDK
    public final void getMediationNetwork(AFe1sSDK<?> aFe1sSDK) {
    }
}

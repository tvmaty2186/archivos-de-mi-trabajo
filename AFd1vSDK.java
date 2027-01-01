package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface AFd1vSDK {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface AFa1ySDK {
        void onConfigurationChanged(boolean z);
    }

    void AFAdRevenueData(@NonNull Throwable th, @NonNull String str);

    void getCurrencyIso4217Code();

    void getMediationNetwork(@Nullable AFa1ySDK aFa1ySDK);

    void getMonetizationNetwork();
}

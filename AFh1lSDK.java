package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFAdRevenueData;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFh1lSDK extends AFh1rSDK {

    @NonNull
    public final AFAdRevenueData copydefault;

    @Nullable
    public final Map<String, Object> hashCode;

    public AFh1lSDK(@NonNull AFAdRevenueData aFAdRevenueData, @Nullable Map<String, Object> map) {
        super("adrevenue_generic", null, Boolean.TRUE);
        this.copydefault = aFAdRevenueData;
        this.hashCode = map;
    }

    @Override // com.appsflyer.internal.AFh1rSDK
    public final AFe1mSDK getMonetizationNetwork() {
        return AFe1mSDK.ADREVENUE;
    }
}

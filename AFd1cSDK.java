package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AFd1cSDK {

    @NonNull
    public final String AFAdRevenueData;
    private final boolean areAllFieldsValid;
    private boolean component1;
    private final boolean component2;

    @Nullable
    private final byte[] component3;
    public int component4;

    @NonNull
    final Map<String, String> getCurrencyIso4217Code;

    @NonNull
    final String getMediationNetwork;
    public boolean getMonetizationNetwork;
    public boolean getRevenue;

    private AFd1cSDK(@NonNull String str, @Nullable byte[] bArr, @NonNull String str2, @NonNull Map<String, String> map, boolean z, byte b) {
        this.component1 = true;
        this.getRevenue = false;
        this.getMonetizationNetwork = true;
        this.component4 = -1;
        this.AFAdRevenueData = str;
        this.component3 = bArr;
        this.getMediationNetwork = str2;
        this.getCurrencyIso4217Code = map;
        this.component2 = z;
        this.areAllFieldsValid = true;
    }

    @Nullable
    public final byte[] AFAdRevenueData() {
        return this.component3;
    }

    public final boolean component2() {
        return this.getMonetizationNetwork;
    }

    public final boolean getCurrencyIso4217Code() {
        return this.getRevenue;
    }

    public final boolean getMediationNetwork() {
        return this.component2;
    }

    public final boolean getMonetizationNetwork() {
        return this.component1;
    }

    public final boolean getRevenue() {
        return this.areAllFieldsValid;
    }

    public AFd1cSDK(@NonNull String str, @Nullable byte[] bArr, @NonNull String str2, @NonNull Map<String, String> map, boolean z) {
        this(str, bArr, str2, map, z, (byte) 0);
    }

    public AFd1cSDK(@NonNull String str, @NonNull String str2) {
        this(str, null, str2, new HashMap(), false);
    }
}

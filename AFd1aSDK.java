package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AFd1aSDK<Body> implements ResponseNetwork<Body> {

    @NonNull
    private final Body AFAdRevenueData;
    final int getCurrencyIso4217Code;

    @NonNull
    public final AFd1hSDK getMediationNetwork;

    @NonNull
    final Map<String, List<String>> getMonetizationNetwork;
    final boolean getRevenue;

    public AFd1aSDK(@NonNull Body body, int i2, boolean z, Map<String, List<String>> map, @NonNull AFd1hSDK aFd1hSDK) {
        this.AFAdRevenueData = body;
        this.getCurrencyIso4217Code = i2;
        this.getRevenue = z;
        this.getMonetizationNetwork = new HashMap(map);
        this.getMediationNetwork = aFd1hSDK;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFd1aSDK aFd1aSDK = (AFd1aSDK) obj;
        if (this.getCurrencyIso4217Code == aFd1aSDK.getCurrencyIso4217Code && this.getRevenue == aFd1aSDK.getRevenue && this.AFAdRevenueData.equals(aFd1aSDK.AFAdRevenueData) && this.getMonetizationNetwork.equals(aFd1aSDK.getMonetizationNetwork)) {
            return this.getMediationNetwork.equals(aFd1aSDK.getMediationNetwork);
        }
        return false;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    @NonNull
    public Body getBody() {
        return this.AFAdRevenueData;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    @Nullable
    public List<String> getHeaderField(@NonNull String str) {
        for (String str2 : this.getMonetizationNetwork.keySet()) {
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                return this.getMonetizationNetwork.get(str2);
            }
        }
        return null;
    }

    @Nullable
    public final String getRevenue(@NonNull String str) {
        List<String> headerField = getHeaderField(str);
        if (headerField == null || headerField.isEmpty()) {
            return null;
        }
        Iterator<String> it = headerField.iterator();
        StringBuilder sb = new StringBuilder(it.next());
        while (it.hasNext()) {
            sb.append(", ");
            sb.append(it.next());
        }
        return sb.toString();
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public int getStatusCode() {
        return this.getCurrencyIso4217Code;
    }

    public int hashCode() {
        return this.getMediationNetwork.hashCode() + ((this.getMonetizationNetwork.hashCode() + (((((this.AFAdRevenueData.hashCode() * 31) + this.getCurrencyIso4217Code) * 31) + (this.getRevenue ? 1 : 0)) * 31)) * 31);
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public boolean isSuccessful() {
        return this.getRevenue;
    }
}

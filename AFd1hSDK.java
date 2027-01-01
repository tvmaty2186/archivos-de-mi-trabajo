package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class AFd1hSDK {
    public final long getMonetizationNetwork;

    public AFd1hSDK(long j) {
        this.getMonetizationNetwork = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.getMonetizationNetwork == ((AFd1hSDK) obj).getMonetizationNetwork;
    }

    public int hashCode() {
        long j = this.getMonetizationNetwork;
        return (int) (j ^ (j >>> 32));
    }
}

package com.appsflyer.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface AFg1uSDK {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class AFa1uSDK {
        final float AFAdRevenueData;

        @Nullable
        final String getRevenue;

        public AFa1uSDK(float f, @Nullable String str) {
            this.AFAdRevenueData = f;
            this.getRevenue = str;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AFa1uSDK)) {
                return false;
            }
            AFa1uSDK aFa1uSDK = (AFa1uSDK) obj;
            return Float.compare(this.AFAdRevenueData, aFa1uSDK.AFAdRevenueData) == 0 && Intrinsics.b(this.getRevenue, aFa1uSDK.getRevenue);
        }

        public final int hashCode() {
            int iHashCode = Float.hashCode(this.AFAdRevenueData) * 31;
            String str = this.getRevenue;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public final String toString() {
            return "BatteryData(level=" + this.AFAdRevenueData + ", charging=" + this.getRevenue + ")";
        }
    }

    @NotNull
    AFa1uSDK getCurrencyIso4217Code(@NotNull Context context);
}

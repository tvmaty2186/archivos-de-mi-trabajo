package com.appsflyer.internal;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFk1ySDK {
    public static boolean getMediationNetwork(@Nullable String str) {
        return str == null || str.trim().length() == 0;
    }

    public static boolean getMonetizationNetwork(@Nullable String str) {
        return str == null || str.length() == 0;
    }
}

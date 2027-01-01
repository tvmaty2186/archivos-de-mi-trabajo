package com.appsflyer.internal;

import android.app.Activity;
import android.content.Intent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFh1qSDK {

    @NotNull
    public final String getMediationNetwork;

    @Nullable
    public final Intent getMonetizationNetwork;

    @Nullable
    public final String getRevenue;

    public AFh1qSDK(@NotNull Activity activity, @NotNull AFi1kSDK aFi1kSDK) {
        activity.getClass();
        aFi1kSDK.getClass();
        this.getMonetizationNetwork = activity.getIntent();
        this.getMediationNetwork = aFi1kSDK.getMediationNetwork(activity);
        this.getRevenue = aFi1kSDK.getCurrencyIso4217Code(activity);
    }
}

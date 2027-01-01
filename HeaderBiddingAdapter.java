package io.bidmachine;

import android.os.Build;
import androidx.annotation.NonNull;
import defpackage.eb0;
import defpackage.pra;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HeaderBiddingAdapter extends NetworkAdapter {
    public HeaderBiddingAdapter(@NonNull String str, @NonNull String str2, @NonNull String str3, int i2, @NonNull AdsType[] adsTypeArr) {
        super(str, str2, str3, i2, adsTypeArr);
    }

    public final void collectHeaderBiddingParams(@NonNull ContextProvider contextProvider, @NonNull pra praVar, @NonNull NetworkAdUnit networkAdUnit, @NonNull HeaderBiddingAdRequestParams headerBiddingAdRequestParams, @NonNull HeaderBiddingCollectParamsCallback headerBiddingCollectParamsCallback) throws Throwable {
        int adapterMinDeviceApiVersion = getAdapterMinDeviceApiVersion();
        if (Build.VERSION.SDK_INT < adapterMinDeviceApiVersion) {
            headerBiddingCollectParamsCallback.onCollectFail(eb0.a("minSdkVersion is " + adapterMinDeviceApiVersion));
        } else if (isInitialized(contextProvider)) {
            onCollectHeaderBiddingParams(contextProvider, praVar, networkAdUnit, headerBiddingAdRequestParams, headerBiddingCollectParamsCallback);
        } else {
            headerBiddingCollectParamsCallback.onCollectFail(eb0.a("Adapter SDK not initialized"));
        }
    }

    public abstract void onCollectHeaderBiddingParams(@NonNull ContextProvider contextProvider, @NonNull pra praVar, @NonNull NetworkAdUnit networkAdUnit, @NonNull HeaderBiddingAdRequestParams headerBiddingAdRequestParams, @NonNull HeaderBiddingCollectParamsCallback headerBiddingCollectParamsCallback) throws Throwable;
}

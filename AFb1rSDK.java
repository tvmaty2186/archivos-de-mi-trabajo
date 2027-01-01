package com.appsflyer.internal;

import android.content.Intent;
import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFb1rSDK {
    @Nullable
    public static Uri k_(@Nullable Intent intent) {
        if (intent == null) {
            return null;
        }
        AFj1jSDK aFj1jSDK = new AFj1jSDK(intent);
        Uri uri = (Uri) aFj1jSDK.G_("android.intent.extra.REFERRER");
        if (uri != null) {
            return uri;
        }
        String currencyIso4217Code = aFj1jSDK.getCurrencyIso4217Code("android.intent.extra.REFERRER_NAME");
        if (currencyIso4217Code != null) {
            return Uri.parse(currencyIso4217Code);
        }
        return null;
    }
}

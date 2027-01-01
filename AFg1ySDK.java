package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.FirebaseMessagingServiceListener;
import com.google.firebase.messaging.FirebaseMessagingService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFg1ySDK {
    public final AFc1qSDK getCurrencyIso4217Code;

    public AFg1ySDK(@NonNull Context context) {
        this.getCurrencyIso4217Code = AFa1tSDK.getRevenue().getCurrencyIso4217Code(context);
    }

    public static boolean getMonetizationNetwork(Context context) {
        if (AppsFlyerLib.getInstance().isStopped()) {
            return false;
        }
        try {
            String str = FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT;
            return AFj1iSDK.K_(context, new Intent("com.google.firebase.MESSAGING_EVENT", null, context, FirebaseMessagingServiceListener.class));
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.UNINSTALL, "An error occurred while trying to verify manifest declarations: ", th);
            return false;
        }
    }

    public static boolean getRevenue(@NonNull AFc1qSDK aFc1qSDK) {
        return aFc1qSDK.getMonetizationNetwork("sentRegisterRequestToAF", false);
    }

    @Nullable
    public final AFf1aSDK getMediationNetwork() {
        String string;
        String string2;
        String monetizationNetwork = this.getCurrencyIso4217Code.getMonetizationNetwork("afUninstallToken", (String) null);
        long currencyIso4217Code = this.getCurrencyIso4217Code.getCurrencyIso4217Code("afUninstallToken_received_time", 0L);
        boolean monetizationNetwork2 = this.getCurrencyIso4217Code.getMonetizationNetwork("afUninstallToken_queued", false);
        this.getCurrencyIso4217Code.AFAdRevenueData("afUninstallToken_queued", false);
        if (monetizationNetwork == null && (string2 = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            String[] strArrSplit = string2.split(",");
            monetizationNetwork = strArrSplit[strArrSplit.length - 1];
        }
        if (currencyIso4217Code == 0 && (string = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            String[] strArrSplit2 = string.split(",");
            if (strArrSplit2.length >= 2) {
                try {
                    currencyIso4217Code = Long.parseLong(strArrSplit2[strArrSplit2.length - 2]);
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (monetizationNetwork != null) {
            return new AFf1aSDK(monetizationNetwork, currencyIso4217Code, monetizationNetwork2);
        }
        return null;
    }
}

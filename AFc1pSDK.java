package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFc1pSDK {
    private static String getMonetizationNetwork = "352";
    private final Executor component2;
    private PackageInfo component4;
    public final AFc1kSDK getCurrencyIso4217Code;
    public final AFc1qSDK getMediationNetwork;
    public final AFc1iSDK getRevenue;
    private Bundle component1 = null;
    public String AFAdRevenueData = "";

    public AFc1pSDK(AFc1iSDK aFc1iSDK, AFc1qSDK aFc1qSDK, AFc1kSDK aFc1kSDK, Executor executor) {
        this.getRevenue = aFc1iSDK;
        this.getMediationNetwork = aFc1qSDK;
        this.getCurrencyIso4217Code = aFc1kSDK;
        this.component2 = executor;
    }

    public static String component4() {
        StringBuilder sb = new StringBuilder("version: 6.17.1 (build ");
        sb.append(getMonetizationNetwork);
        sb.append(")");
        return sb.toString();
    }

    public static String getMonetizationNetwork() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    @Nullable
    public final String AFAdRevenueData(String str) {
        Object obj;
        try {
            if (this.component1 == null) {
                this.component1 = ((PackageItemInfo) this.getRevenue.getRevenue.getPackageManager().getApplicationInfo(this.getRevenue.getRevenue.getPackageName(), 128)).metaData;
            }
            Bundle bundle = this.component1;
            if (bundle == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Could not load manifest metadata!");
            sb.append(th.getMessage());
            AFLogger.afErrorLog(sb.toString(), th);
            return null;
        }
    }

    public final boolean areAllFieldsValid() {
        return !this.getCurrencyIso4217Code.AFAdRevenueData();
    }

    @Nullable
    public final String component2() {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.CHANNEL);
        if (string == null) {
            string = AFAdRevenueData("CHANNEL");
        }
        if (string == null || !string.equals("")) {
            return string;
        }
        return null;
    }

    @Nullable
    public final String component3() {
        AFh1oSDK aFh1oSDK = this.getCurrencyIso4217Code.component3;
        AFb1mSDK aFb1mSDK = aFh1oSDK != null ? new AFb1mSDK(aFh1oSDK.getMediationNetwork, aFh1oSDK.component3) : null;
        if (aFb1mSDK != null) {
            return aFb1mSDK.getRevenue;
        }
        return null;
    }

    public final boolean getCurrencyIso4217Code(String str) {
        String strAFAdRevenueData = AFAdRevenueData(str);
        if (strAFAdRevenueData != null) {
            return Boolean.parseBoolean(strAFAdRevenueData);
        }
        return false;
    }

    public final boolean getMediationNetwork(Context context) {
        try {
            return (this.getRevenue.getRevenue.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 1) != 0;
        } catch (PackageManager.NameNotFoundException e) {
            AFLogger.INSTANCE.e(AFg1cSDK.PUBLIC_API, "Could not check if app is pre installed", e);
        }
    }

    @Nullable
    @SuppressLint({"DiscouragedApi"})
    public final String getRevenue(String str) {
        try {
            int identifier = this.getRevenue.getRevenue.getResources().getIdentifier(str, "string", this.getRevenue.getRevenue.getPackageName());
            if (identifier != 0) {
                return this.getRevenue.getRevenue.getString(identifier);
            }
            return null;
        } catch (Resources.NotFoundException e) {
            StringBuilder sb = new StringBuilder("Could not load string resource!");
            sb.append(e.getMessage());
            AFLogger.afErrorLog(sb.toString(), e);
            return null;
        }
    }

    @NonNull
    public final PackageInfo n_() {
        if (this.component4 == null) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                AFc1iSDK aFc1iSDK = this.getRevenue;
                if (i2 >= 33) {
                    this.component4 = aFc1iSDK.getRevenue.getPackageManager().getPackageInfo(this.getRevenue.getRevenue.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
                } else {
                    this.component4 = aFc1iSDK.getRevenue.getPackageManager().getPackageInfo(this.getRevenue.getRevenue.getPackageName(), 0);
                }
            } catch (PackageManager.NameNotFoundException e) {
                AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Exception while trying fo get PackageInfo", e, false, false, true, false);
            }
        }
        return this.component4;
    }

    @NonNull
    public static String getCurrencyIso4217Code() {
        return "6.17.1";
    }

    @NonNull
    public static String getMediationNetwork() {
        return UUID.randomUUID().toString();
    }

    public static String getRevenue() {
        return AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.APP_USER_ID);
    }

    public final String AFAdRevenueData(Context context) {
        try {
            return new AFb1kSDK(context, this.component2).getCurrencyIso4217Code();
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.PUBLIC_API, "Exception while collecting facebook's attribution ID. ", th, true, false, false);
            return null;
        }
    }
}

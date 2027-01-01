package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.appsflyer.AFLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class AFg1xSDK {

    @NotNull
    private final Map<String, Object> getCurrencyIso4217Code;

    @Nullable
    private final PackageManager getMediationNetwork;

    @NotNull
    private final String getRevenue;

    public AFg1xSDK(@NotNull AFc1iSDK aFc1iSDK, @NotNull AFc1pSDK aFc1pSDK) {
        aFc1iSDK.getClass();
        aFc1pSDK.getClass();
        this.getCurrencyIso4217Code = new LinkedHashMap();
        Context context = aFc1iSDK.getRevenue;
        this.getMediationNetwork = context != null ? context.getPackageManager() : null;
        String packageName = aFc1pSDK.getRevenue.getRevenue.getPackageName();
        packageName.getClass();
        this.getRevenue = packageName;
    }

    @NotNull
    public final Map<String, Object> getMonetizationNetwork() {
        InstallSourceInfo installSourceInfo;
        String installerPackageName;
        if (this.getCurrencyIso4217Code.isEmpty()) {
            try {
                PackageManager packageManager = this.getMediationNetwork;
                if (packageManager != null && (installerPackageName = packageManager.getInstallerPackageName(this.getRevenue)) != null) {
                    this.getCurrencyIso4217Code.put("installer_package", installerPackageName);
                }
            } catch (Exception e) {
                AFLogger.afErrorLog("Exception while getting the app's installer package. ", e);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                Map<String, Object> map = this.getCurrencyIso4217Code;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = this.getRevenue;
                PackageManager packageManager2 = this.getMediationNetwork;
                if (packageManager2 != null && (installSourceInfo = packageManager2.getInstallSourceInfo(str)) != null) {
                    linkedHashMap = new LinkedHashMap();
                    String initiatingPackageName = installSourceInfo.getInitiatingPackageName();
                    if (initiatingPackageName != null) {
                        linkedHashMap.put("initiating_package", initiatingPackageName);
                    }
                    String installingPackageName = installSourceInfo.getInstallingPackageName();
                    if (installingPackageName != null) {
                        linkedHashMap.put("installing_package", installingPackageName);
                    }
                    String originatingPackageName = installSourceInfo.getOriginatingPackageName();
                    if (originatingPackageName != null) {
                        linkedHashMap.put("originating_package", originatingPackageName);
                    }
                }
                map.put("install_source_info", linkedHashMap);
            }
        }
        return this.getCurrencyIso4217Code;
    }
}

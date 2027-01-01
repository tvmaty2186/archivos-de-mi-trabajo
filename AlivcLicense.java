package com.aliyun.common;

import android.content.Context;
import com.aliyun.aio.aio_env.AlivcEnv;
import com.aliyun.aio.keep.API;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@API
public class AlivcLicense {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements Runnable {
        final /* synthetic */ LicenseCallback a;

        public a(LicenseCallback licenseCallback) {
            this.a = licenseCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlivcBase.nativeCheckLicense(this.a);
        }
    }

    public static void checkLicense(LicenseCallback licenseCallback) {
        if (licenseCallback == null) {
            return;
        }
        AlivcBase.loadSo();
        new Thread(new a(licenseCallback)).start();
    }

    public static void configLicense(Context context, String str, String str2, AlivcEnv.GlobalEnv globalEnv, LicenseCallback licenseCallback) {
        if (AlivcBase.getEnvironmentManager().setGlobalEnvironment(globalEnv, null)) {
            configLicense(context, str, str2, licenseCallback);
            return;
        }
        if (licenseCallback != null) {
            licenseCallback.onConfigResult(false, "Env Can not change from " + AlivcBase.getEnvironmentManager().getGlobalEnvironment() + " to " + globalEnv);
        }
    }

    public static String getCurrentLicense() {
        AlivcBase.loadSo();
        return AlivcBase.nativeGetCurrentLicense();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @API
    public static abstract class LicenseCallback {
        public void onCheckResult(boolean z, String str) {
        }

        public void onConfigResult(boolean z, String str) {
        }
    }

    public static void configLicense(Context context, String str, String str2, LicenseCallback licenseCallback) {
        AlivcBase.loadSo();
        AlivcBase.nativeConfigLicense(context, str, str2, licenseCallback);
    }
}

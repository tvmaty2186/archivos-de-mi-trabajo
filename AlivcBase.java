package com.aliyun.common;

import com.aliyun.aio.aio_env.AlivcEnv;
import com.aliyun.aio.keep.CalledByNative;
import com.aliyun.player.BuildConfig;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@CalledByNative
public class AlivcBase {
    static boolean hasLoad = false;

    public static AlivcEnv getEnvironmentManager() {
        loadSo();
        AlivcEnv alivcEnv = AlivcEnv.getInstance();
        if (!hasLoad) {
            alivcEnv.setOption("prepare", TJAdUnitConstants.String.FALSE);
        }
        return alivcEnv;
    }

    public static boolean isSdkReady() {
        loadSo();
        return hasLoad;
    }

    public static void loadSo() {
        if (hasLoad) {
            return;
        }
        boolean zLoadLibrary = AlivcNativeLoader.loadLibrary("all_in_one");
        hasLoad = zLoadLibrary;
        if (!zLoadLibrary) {
            hasLoad = AlivcNativeLoader.loadLibrary(BuildConfig.PLAYER_LIB_NAME);
        }
        if (!hasLoad) {
            hasLoad = AlivcNativeLoader.loadLibrary("ugsv");
        }
        if (hasLoad) {
            return;
        }
        hasLoad = AlivcNativeLoader.loadLibrary("rtc_core");
    }

    public static native void nativeCheckLicense(Object obj);

    public static native void nativeConfigLicense(Object obj, String str, String str2, Object obj2);

    public static native String nativeGetCurrentLicense();

    private static native void nativeSetIntegrationWay(String str);

    public static void setIntegrationWay(String str) {
        loadSo();
        if (hasLoad) {
            nativeSetIntegrationWay(str);
        }
    }
}

package com.aliyun.utils;

import android.util.Log;
import com.aliyun.common.AlivcNativeLoader;
import com.aliyun.dns.DomainProcessor;
import com.aliyun.loader.MediaLoader;
import com.aliyun.loader.MediaLoaderV2;
import com.aliyun.loader.VodMediaLoader;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.aliyun.player.BuildConfig;
import com.aliyun.player.HlsKeyGenerator;
import com.aliyun.player.nativeclass.JniListPlayerBase;
import com.aliyun.player.nativeclass.JniSaasListPlayer;
import com.aliyun.player.nativeclass.JniSaasPlayer;
import com.aliyun.player.nativeclass.JniUrlListPlayer;
import com.aliyun.player.nativeclass.JniUrlPlayer;
import com.aliyun.player.nativeclass.NativeExternalPlayer;
import com.aliyun.player.nativeclass.NativePlayerBase;
import com.aliyun.private_service.PrivateService;
import com.aliyun.thumbnail.ThumbnailHelper;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.ass.AssUtils;
import com.cicada.player.utils.webVtt.WebVttUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final String a = "f";
    private static boolean b = false;
    private static boolean c = false;
    private static boolean d = false;
    private static boolean e = false;

    public static synchronized boolean a() {
        try {
            if (c()) {
                return true;
            }
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String methodName = stackTrace.length > 4 ? stackTrace[3].getMethodName() : "";
            Log.e(a, "downloader so not loaded, ignore api call: " + methodName);
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized boolean b() {
        try {
            if (d()) {
                return true;
            }
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String methodName = stackTrace.length > 4 ? stackTrace[3].getMethodName() : "";
            Log.e(a, "player so not loaded, ignore api call: " + methodName);
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized boolean c() {
        return !e && d;
    }

    public static synchronized boolean d() {
        return !c && b;
    }

    public static synchronized void e() {
        f();
        if (e) {
            Log.e(a, "Force not load downloader for test!");
        } else {
            if (d) {
                return;
            }
            d = AlivcNativeLoader.loadLibrary("saasDownloader");
        }
    }

    public static synchronized void f() {
        if (c) {
            Log.e(a, "Force not load player for test!");
            return;
        }
        if (b) {
            return;
        }
        boolean z = true;
        b = true;
        JniUrlPlayer.loadClass();
        JniSaasPlayer.loadClass();
        JniListPlayerBase.loadClass();
        JniUrlListPlayer.loadClass();
        JniSaasListPlayer.loadClass();
        PrivateService.loadClass();
        DomainProcessor.loadClass();
        MediaLoader.loadClass();
        VodMediaLoader.loadClass();
        MediaLoaderV2.loadClass();
        AliPlayerGlobalSettings.loadClass();
        HlsKeyGenerator.loadClass();
        NativeExternalPlayer.loadClass();
        NativePlayerBase.loadClass();
        ThumbnailHelper.loadClass();
        DeviceInfoUtils.loadClass();
        Logger.loadClass();
        AssUtils.loadClass();
        WebVttUtils.loadClass();
        boolean zLoadLibrary = AlivcNativeLoader.loadLibrary("alivcffmpeg");
        b = zLoadLibrary;
        if (!zLoadLibrary || !AlivcNativeLoader.loadLibrary(BuildConfig.PLAYER_LIB_NAME)) {
            z = false;
        }
        b = z;
    }
}

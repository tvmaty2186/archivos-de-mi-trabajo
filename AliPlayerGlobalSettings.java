package com.aliyun.player;

import android.content.Context;
import com.aliyun.utils.DeviceInfoUtils;
import com.aliyun.utils.f;
import com.cicada.player.utils.NativeUsed;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class AliPlayerGlobalSettings {
    public static final int ALLOW_AUDIOUNIT = 16;
    public static final int ALLOW_BOUNDS_CHANGE_ANIMATION = 10;
    public static final int ALLOW_RTS_DEGRADE = 6;
    public static final int AV3A_DECODE_MODEL_PATH = 11;
    public static final int CodecType_H265 = 0;
    public static final int DECODER_POOL_CAPACITY_CROSS_INSTANCE = 13;
    public static final int DISABLE_CAPTURE_SCALE = 8;
    public static final int DISABLE_CATCHUP_IN_LOWLATENCY_AUDIOQUEUE = 17;
    public static final int ENABLE_ANDROID_DECODE_REUSE = 4;
    public static final int ENABLE_DECODER_FAST_FIRST_FRAME = 7;
    public static final int ENABLE_DECODER_REUSE_CROSS_INSTANCE = 12;
    public static final int ENABLE_H2_MULTIPLEX = 2;
    public static final int ENABLE_PARSE_VTT_DIALOGUE_CUE_BY_JSON = 100;
    public static final int MAX_ERROR_FRAMES_HARDWARE_DECODE = 15;
    public static final int NOT_PAUSE_WHEN_PREPARING = 5;
    public static final int RENDER_IGNORE_DAR_SCALE = 14;
    public static final int SCENE_LOADER = 1;
    public static final int SCENE_PLAYER = 0;
    public static final int SET_DNS_PRIORITY_LOCAL_FIRST = 1;
    public static final int SET_EXTRA_DATA = 3;
    public static final int SET_PRE_CONNECT_DOMAIN = 0;
    private static OnGetBackupUrlCallback sOnGetBackupUrlCallback;
    private static OnGetUrlHashCallback sOnGetUrlHashCallback;
    private static OnNetworkCallback sOnNetworkCallback;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public static class CacheQueryParams {
        public CacheQueryType queryType = CacheQueryType.NONE;
        public int intValue = 0;

        public void setBandwidth(int i2) {
            this.queryType = CacheQueryType.BANDWIDTH;
            this.intValue = i2;
        }

        public void setResolution(int i2) {
            this.queryType = CacheQueryType.RESOLUTION;
            this.intValue = i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public enum CacheQueryType {
        RESOLUTION,
        BANDWIDTH,
        NONE
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public interface OnGetBackupUrlCallback {

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public enum BizScene {
            kPLAYER,
            kLOADER
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public enum CodecType {
            kH265
        }

        String getBackupUrlCallback(int i2, int i3, String str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes5.dex */
    public interface OnGetUrlHashCallback {
        String getUrlHashCallback(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public interface OnNetworkCallback {
        boolean onNetworkDataProcess(String str, ByteBuffer byteBuffer, long j, ByteBuffer byteBuffer2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public enum StreamType {
        STREAM_VOICE_CALL,
        STREAM_SYSTEM,
        STREAM_RING,
        STREAM_MUSIC,
        STREAM_ALARM,
        STREAM_NOTIFICATION
    }

    static {
        f.f();
        sOnGetUrlHashCallback = null;
        sOnGetBackupUrlCallback = null;
        sOnNetworkCallback = null;
    }

    public static void clearCaches() {
        if (f.b()) {
            nClearCaches();
        }
    }

    public static void disableCrashUpload(boolean z) {
        if (f.b()) {
            nDisableCrashUpload(z);
        }
    }

    public static void enableAdaptiveIpDegrade(boolean z) {
        if (f.b()) {
            nEnableAdaptiveIpDegrade(z);
        }
    }

    @Deprecated
    public static void enableBufferToLocalCache(boolean z) {
        if (f.b()) {
            nEnableBufferToLocalCache(z);
        }
    }

    public static void enableCodecPlugin(String str, boolean z) {
        if (f.b()) {
            nEnableCodecPlugin(str, z);
        }
    }

    public static void enableEnhancedHttpDns(boolean z) {
        if (f.b()) {
            nEnableEnhancedHttpDns(z);
        }
    }

    public static void enableEnhancedNetworkBalance(boolean z) {
        if (f.b()) {
            nEnableEnhancedNetworkBalance(z);
        }
    }

    @Deprecated
    public static void enableHttpDns(boolean z) {
        if (f.b()) {
            nEnableHttpDns(z);
        }
    }

    public static String enableLocalCache(boolean z, Context context) {
        if (!f.b()) {
            return "";
        }
        if (context == null) {
            context = DeviceInfoUtils.getSDKContext();
        }
        if (context == null) {
            nEnableLocalCache(z, 0, "");
            return "";
        }
        String string = context.getCacheDir().toString();
        nEnableLocalCache(z, 0, string);
        return string;
    }

    public static void enableNetworkBalance(boolean z) {
        if (f.b()) {
            nEnableNetworkBalance(z);
        }
    }

    public static void enableSwitchNIC(boolean z) {
        if (f.b()) {
            nEnableSwitchNIC(z);
        }
    }

    public static void forceAudioRendingFormat(boolean z, String str, int i2, int i3) {
        if (f.b()) {
            nForceAudioRendingFormat(z, str, i2, i3);
        }
    }

    public static boolean isCacheExist(String str, CacheQueryParams cacheQueryParams) {
        if (f.b()) {
            return nIsCacheExist(str, cacheQueryParams);
        }
        return false;
    }

    private static native void nClearCaches();

    private static native void nDisableCrashUpload(boolean z);

    private static native void nEnableAdaptiveIpDegrade(boolean z);

    private static native void nEnableBufferToLocalCache(boolean z);

    private static native void nEnableCodecPlugin(String str, boolean z);

    private static native void nEnableEnhancedHttpDns(boolean z);

    private static native void nEnableEnhancedNetworkBalance(boolean z);

    private static native void nEnableHttpDns(boolean z);

    private static native void nEnableLocalCache(boolean z, int i2, String str);

    private static native void nEnableNetworkBalance(boolean z);

    private static native void nEnableSwitchNIC(boolean z);

    private static native void nForceAudioRendingFormat(boolean z, String str, int i2, int i3);

    private static native boolean nIsCacheExist(String str, CacheQueryParams cacheQueryParams);

    @NativeUsed
    private static synchronized String nOnGetBackupUrlCallback(int i2, int i3, String str) {
        OnGetBackupUrlCallback onGetBackupUrlCallback = sOnGetBackupUrlCallback;
        if (onGetBackupUrlCallback == null) {
            return null;
        }
        return onGetBackupUrlCallback.getBackupUrlCallback(i2, i3, str);
    }

    @NativeUsed
    private static synchronized String nOnGetUrlHashCallback(String str) {
        OnGetUrlHashCallback onGetUrlHashCallback = sOnGetUrlHashCallback;
        if (onGetUrlHashCallback == null) {
            return null;
        }
        return onGetUrlHashCallback.getUrlHashCallback(str);
    }

    @NativeUsed
    private static synchronized boolean nOnNetworkDataProcessCallback(String str, ByteBuffer byteBuffer, long j, ByteBuffer byteBuffer2) {
        OnNetworkCallback onNetworkCallback = sOnNetworkCallback;
        if (onNetworkCallback == null) {
            return false;
        }
        return onNetworkCallback.onNetworkDataProcess(str, byteBuffer, j, byteBuffer2);
    }

    private static native void nSetAudioStreamType(int i2);

    private static native void nSetCacheFileClearConfig(long j, long j2, long j3);

    private static native void nSetCacheUrlHashCallback(boolean z);

    private static native void nSetDNSResolve(String str, String str2);

    private static native void nSetGetBackupUrlCallback(boolean z);

    private static native void nSetIPResolveType(int i2);

    private static native void nSetNetworkCallback(boolean z);

    private static native void nSetOption(int i2, int i3);

    private static native void nSetOption(int i2, String str);

    private static native void nSetUseHttp2(boolean z);

    public static synchronized void setAdaptiveDecoderGetBackupURLCallback(OnGetBackupUrlCallback onGetBackupUrlCallback) {
        if (f.b()) {
            sOnGetBackupUrlCallback = onGetBackupUrlCallback;
            nSetGetBackupUrlCallback(onGetBackupUrlCallback != null);
        }
    }

    public static void setAudioStreamType(StreamType streamType) {
        if (f.b()) {
            nSetAudioStreamType(streamType.ordinal());
        }
    }

    public static void setCacheFileClearConfig(long j, long j2, long j3) {
        if (f.b()) {
            nSetCacheFileClearConfig(j, j2, j3);
        }
    }

    public static synchronized void setCacheUrlHashCallback(OnGetUrlHashCallback onGetUrlHashCallback) {
        if (f.b()) {
            sOnGetUrlHashCallback = onGetUrlHashCallback;
            nSetCacheUrlHashCallback(onGetUrlHashCallback != null);
        }
    }

    public static void setDNSResolve(String str, String str2) {
        if (f.b()) {
            nSetDNSResolve(str, str2);
        }
    }

    public static void setIPResolveType(IPlayer.IPResolveType iPResolveType) {
        if (f.b()) {
            nSetIPResolveType(iPResolveType.ordinal());
        }
    }

    public static synchronized void setNetworkCallback(OnNetworkCallback onNetworkCallback) {
        if (f.b()) {
            sOnNetworkCallback = onNetworkCallback;
            nSetNetworkCallback(onNetworkCallback != null);
        }
    }

    public static void setOption(int i2, String str) {
        if (!f.b() || i2 == 13 || i2 == 15) {
            return;
        }
        nSetOption(i2, str);
    }

    public static void setUseHttp2(boolean z) {
        if (f.b()) {
            nSetUseHttp2(z);
        }
    }

    public static void setOption(int i2, int i3) {
        if (f.b()) {
            nSetOption(i2, i3);
        }
    }

    public static void enableLocalCache(boolean z, int i2, String str) {
        if (f.b()) {
            nEnableLocalCache(z, i2, str);
        }
    }

    public static void loadClass() {
    }
}

package com.unity3d.coherence;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class CoherenceBridge {
    static {
        System.loadLibrary("unitycoherencenative");
    }

    private CoherenceBridge() {
    }

    @Nullable
    public static native byte[] getCommonAttributes(long j, int i2, int i3);

    @Nullable
    public static native byte[] getVersions(long j);

    public static native long init(Coherence coherence, Context context, String str, int i2);

    public static native boolean isInitialized(long j);

    public static native void setExternalUserId(long j, String str);

    public static native void setLogHandler(LogHandler logHandler);

    public static native long vmCreate(long j, byte[] bArr);

    public static native void vmDrop(long j, long j2);

    public static native VmInvokeResult vmInvokeMain(long j, long j2, byte[] bArr);

    @Nullable
    public static native String vmLastError(long j);

    public static native void warmPlugins(long j);
}

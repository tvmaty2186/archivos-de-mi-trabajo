package com.aliyun.player.nativeclass;

import android.content.Context;
import com.aliyun.utils.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class JniUrlListPlayer extends JniListPlayerBase {
    private static final String TAG = "JniUrlListPlayer";

    static {
        f.f();
    }

    public JniUrlListPlayer(Context context, long j, long j2) {
        super(context, j, j2);
    }

    public void addUrl(String str, String str2) {
        if (f.b()) {
            nAddUrl(str, str2);
        }
    }

    public long getCurrentPlayerIndex() {
        if (f.b()) {
            return nGetCurrentPlayerIndex();
        }
        return 0L;
    }

    public long getPreRenderPlayerIndex() {
        if (f.b()) {
            return nGetPreRenderPlayerIndex();
        }
        return 0L;
    }

    public boolean moveTo(String str) {
        if (f.b()) {
            return nMoveTo(str);
        }
        return false;
    }

    public boolean moveToNext(boolean z) {
        if (f.b()) {
            return nMoveToNext(z);
        }
        return false;
    }

    public boolean moveToPrev() {
        if (f.b()) {
            return nMoveToPrev();
        }
        return false;
    }

    public native void nAddUrl(String str, String str2);

    public native void nAddUrl(String str, String str2, Object obj);

    public native long nGetCurrentPlayerIndex();

    public native long nGetPreRenderPlayerIndex();

    public native boolean nMoveTo(String str);

    public native boolean nMoveToNext(boolean z);

    public native boolean nMoveToPrev();

    public void addUrl(String str, String str2, PreloadConfig preloadConfig) {
        if (f.b()) {
            nAddUrl(str, str2, preloadConfig);
        }
    }

    public static void loadClass() {
    }
}

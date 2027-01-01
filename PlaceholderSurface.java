package io.bidmachine.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import defpackage.bxb;
import defpackage.jya;
import defpackage.v43;
import defpackage.zq7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class PlaceholderSurface extends Surface {
    private static final String TAG = "PlaceholderSurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final zq7 thread;
    private boolean threadReleased;

    private PlaceholderSurface(zq7 zq7Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.thread = zq7Var;
        this.secure = z;
    }

    private static int getSecureMode(Context context) {
        String strEglQueryString;
        int i2 = jya.a;
        if (i2 < 24 || ((i2 < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL))) || ((i2 < 26 && !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) || (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) == null || !strEglQueryString.contains("EGL_EXT_protected_content")))) {
            return 0;
        }
        String strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        return (strEglQueryString2 == null || !strEglQueryString2.contains("EGL_KHR_surfaceless_context")) ? 2 : 1;
    }

    public static synchronized boolean isSecureSupported(Context context) {
        try {
            if (!secureModeInitialized) {
                secureMode = getSecureMode(context);
                secureModeInitialized = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return secureMode != 0;
    }

    public static PlaceholderSurface newInstance(Context context, boolean z) {
        boolean z2 = false;
        bxb.m(!z || isSecureSupported(context));
        zq7 zq7Var = new zq7("ExoPlayer:PlaceholderSurface");
        int i2 = z ? secureMode : 0;
        zq7Var.start();
        Handler handler = new Handler(zq7Var.getLooper(), zq7Var);
        zq7Var.b = handler;
        zq7Var.a = new v43(handler, 0);
        synchronized (zq7Var) {
            zq7Var.b.obtainMessage(1, i2, 0).sendToTarget();
            while (zq7Var.e == null && zq7Var.d == null && zq7Var.c == null) {
                try {
                    zq7Var.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = zq7Var.d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = zq7Var.c;
        if (error != null) {
            throw error;
        }
        PlaceholderSurface placeholderSurface = zq7Var.e;
        placeholderSurface.getClass();
        return placeholderSurface;
    }

    @Deprecated
    public static PlaceholderSurface newInstanceV17(Context context, boolean z) {
        return newInstance(context, z);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.thread) {
            try {
                if (!this.threadReleased) {
                    zq7 zq7Var = this.thread;
                    zq7Var.b.getClass();
                    zq7Var.b.sendEmptyMessage(2);
                    this.threadReleased = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ PlaceholderSurface(zq7 zq7Var, SurfaceTexture surfaceTexture, boolean z, int i2) {
        this(zq7Var, surfaceTexture, z);
    }
}

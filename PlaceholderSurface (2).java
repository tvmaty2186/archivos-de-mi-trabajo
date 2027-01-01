package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;
import defpackage.ar7;
import defpackage.iya;
import defpackage.jna;
import defpackage.v43;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class PlaceholderSurface extends Surface {
    private static final String TAG = "PlaceholderSurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final ar7 thread;
    private boolean threadReleased;

    private PlaceholderSurface(ar7 ar7Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.thread = ar7Var;
        this.secure = z;
    }

    private static int getSecureMode(Context context) {
        String strEglQueryString;
        String strEglQueryString2;
        int i2 = iya.a;
        if (i2 >= 24 && ((i2 >= 26 || !("samsung".equals(iya.c) || "XT1650".equals(iya.d))) && ((i2 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content")))) {
            return (i2 >= 17 && (strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString2.contains("EGL_KHR_surfaceless_context")) ? 1 : 2;
        }
        return 0;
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

    public static PlaceholderSurface newInstanceV17(Context context, boolean z) {
        boolean z2 = false;
        jna.h(!z || isSecureSupported(context));
        ar7 ar7Var = new ar7("ExoPlayer:PlaceholderSurface");
        int i2 = z ? secureMode : 0;
        ar7Var.start();
        Handler handler = new Handler(ar7Var.getLooper(), ar7Var);
        ar7Var.b = handler;
        ar7Var.a = new v43(handler, 1);
        synchronized (ar7Var) {
            ar7Var.b.obtainMessage(1, i2, 0).sendToTarget();
            while (ar7Var.e == null && ar7Var.d == null && ar7Var.c == null) {
                try {
                    ar7Var.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = ar7Var.d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = ar7Var.c;
        if (error != null) {
            throw error;
        }
        PlaceholderSurface placeholderSurface = ar7Var.e;
        placeholderSurface.getClass();
        return placeholderSurface;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.thread) {
            try {
                if (!this.threadReleased) {
                    ar7 ar7Var = this.thread;
                    ar7Var.b.getClass();
                    ar7Var.b.sendEmptyMessage(2);
                    this.threadReleased = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ PlaceholderSurface(ar7 ar7Var, SurfaceTexture surfaceTexture, boolean z, int i2) {
        this(ar7Var, surfaceTexture, z);
    }
}

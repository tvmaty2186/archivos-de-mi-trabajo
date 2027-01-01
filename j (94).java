package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.Window;
import android.webkit.WebView;
import defpackage.gxb;
import defpackage.ij6;
import defpackage.ki1;
import defpackage.zg0;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j {
    public volatile Function2 a;

    public final void a(WebView webView, int i2, com.vungle.ads.internal.ui.q qVar) {
        Activity activity;
        qVar.getClass();
        this.a = qVar;
        if (webView == null) {
            boolean z = u.a;
            t.c("BlackScreenDetector", "Black screen detection failed: View not available");
            Function2 function2 = this.a;
            if (function2 != null) {
                function2.invoke(-1, "View not available");
            }
            this.a = null;
            return;
        }
        i iVar = new i(webView, this, i2);
        if (this.a == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Handler handler = y.a;
            y.a(new e(webView, iVar));
            return;
        }
        Context context = webView.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        Window window = activity != null ? activity.getWindow() : null;
        if (window == null) {
            boolean z2 = u.a;
            t.c("BlackScreenDetector", "Activity/Window not found for PixelCopy");
            iVar.invoke(null);
        } else {
            Context context2 = webView.getContext();
            context2.getClass();
            Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new f(context2));
            Handler handler2 = y.a;
            y.a(new g(webView, lazyA, this, window, iVar));
        }
    }

    public static final /* synthetic */ void a(j jVar, Window window, Rect rect, Bitmap bitmap, Function1 function1) {
        jVar.getClass();
        a(window, rect, bitmap, function1);
    }

    public static final com.vungle.ads.internal.executor.a a(Lazy lazy) {
        return (com.vungle.ads.internal.executor.a) lazy.getValue();
    }

    public static void a(Window window, Rect rect, Bitmap bitmap, Function1 function1) {
        try {
            PixelCopy.request(window, rect, bitmap, new gxb(function1, bitmap, 1), new Handler(Looper.getMainLooper()));
        } catch (Throwable th) {
            boolean z = u.a;
            t.a("BlackScreenDetector", "PixelCopy request failed", th);
            bitmap.recycle();
            function1.invoke(null);
        }
    }

    public static final void a(Function1 function1, Bitmap bitmap, int i2) {
        function1.getClass();
        bitmap.getClass();
        if (i2 == 0) {
            function1.invoke(bitmap);
            return;
        }
        boolean z = u.a;
        t.c("BlackScreenDetector", "PixelCopy failed: " + i2);
        bitmap.recycle();
        function1.invoke(null);
    }

    public static Pair a(Bitmap bitmap, int i2) {
        if (bitmap != null) {
            int iA = a(bitmap, 0.1d, i2, 0.5d);
            return new Pair(Integer.valueOf(iA), iA == -1 ? "Internal calculation error" : "");
        }
        boolean z = u.a;
        t.c("BlackScreenDetector", "Black screen detection failed: Snapshot capture failure");
        return new Pair(-1, "Snapshot capture failure");
    }

    public static int a(Bitmap bitmap, double d, int i2, double d2) {
        int i3;
        int i4;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i5 = (int) (((double) width) * d);
        int i6 = (int) (((double) height) * d);
        int i7 = width - (i5 * 2);
        int i8 = height - (i6 * 2);
        if (i7 <= 0 || i8 <= 0) {
            return -1;
        }
        long j = ((long) i7) * ((long) i8);
        if (j > 2147483647L) {
            if (d >= d2) {
                return -1;
            }
            return a(bitmap, d * 2.0d, i2, d2);
        }
        int i9 = (int) j;
        int[] iArr = new int[i9];
        bitmap.getPixels(iArr, 0, i7, i5, i6, i7, i8);
        int i10 = i9 - 1;
        if (i2 > 0) {
            int iT = ki1.t(0, i10, i2);
            if (iT >= 0) {
                int i11 = 0;
                i3 = 0;
                i4 = 0;
                while (true) {
                    i3++;
                    int i12 = iArr[i11];
                    int i13 = (i12 >> 24) & 255;
                    int i14 = (i12 >> 16) & 255;
                    int i15 = (i12 >> 8) & 255;
                    int i16 = i12 & 255;
                    if (i13 > 0 && i14 < 10 && i15 < 10 && i16 < 10) {
                        i4++;
                    }
                    if (i11 == iT) {
                        break;
                    }
                    i11 += i2;
                }
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (i3 > 0) {
                return (int) ((((long) i4) * 100) / ((long) i3));
            }
            return 0;
        }
        zg0.p(ij6.o("Step must be positive, was: ", i2, '.'));
        return 0;
    }
}

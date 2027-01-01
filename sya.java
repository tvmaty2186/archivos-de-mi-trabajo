package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import io.bidmachine.iab.utils.Logger$LogLevel;
import io.bidmachine.rendering.internal.AdActivity;
import java.io.Closeable;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class sya {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static void a(AdActivity adActivity) {
        if (Build.VERSION.SDK_INT >= 34) {
            Window window = adActivity.getWindow();
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setOnApplyWindowInsetsListener(new nya(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()));
                decorView.requestApplyInsets();
            } else {
                View viewFindViewById = adActivity.findViewById(R.id.content);
                viewFindViewById.setOnApplyWindowInsetsListener(new nya(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()));
                viewFindViewById.requestApplyInsets();
            }
        }
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                bz5 bz5Var = bi1.a;
                bz5Var.getClass();
                bz5Var.a(Logger$LogLevel.error, "Utils", th.toString(), new Object[0]);
            }
        }
    }

    public static Float c(String str) {
        return Float.valueOf(str.replace("px", ""));
    }

    public static int d(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static void e(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.flush();
            } catch (Throwable th) {
                bz5 bz5Var = bi1.a;
                bz5Var.getClass();
                bz5Var.a(Logger$LogLevel.error, "Utils", th.toString(), new Object[0]);
            }
        }
    }

    public static boolean f(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        double d = displayMetrics.widthPixels / displayMetrics.xdpi;
        double d2 = displayMetrics.heightPixels / displayMetrics.ydpi;
        return Math.sqrt((d2 * d2) + (d * d)) >= 6.6d;
    }

    public static void g(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }

    public static void h(View view) {
        if (view == null || view.getParent() == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) view.getParent()).removeView(view);
    }

    public static String i(Rect rect) {
        return rect.left + "," + rect.top + "," + rect.width() + "," + rect.height();
    }
}

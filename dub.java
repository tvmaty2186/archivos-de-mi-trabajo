package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.cicada.player.utils.webVtt.VttCssStyle;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class dub {
    public static final int a = Color.argb(230, 255, 255, 255);
    public static final int b = Color.argb(128, 27, 27, 27);
    public static boolean c;

    public static final void a(Window window) {
        rv mtbVar;
        int i2 = 0;
        abc.H(window, false);
        Context context = window.getContext();
        context.getClass();
        boolean zD = ju1.D(context);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(true);
        }
        window.setStatusBarColor(0);
        if (i3 < 29) {
            i2 = (i3 < 26 || zD) ? b : a;
        }
        window.setNavigationBarColor(i2);
        qp9 qp9Var = new qp9(window.getDecorView());
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            mtbVar = new ntb(window, qp9Var);
        } else {
            mtbVar = i4 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
        }
        mtbVar.j0(!zD);
        if (i3 >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = i3 >= 30 ? 3 : 1;
        }
    }

    public static final void b(Window window, boolean z) {
        if (z) {
            window.getDecorView().setOnApplyWindowInsetsListener(new cub());
        } else {
            window.getDecorView().setOnApplyWindowInsetsListener(null);
        }
        View decorView = window.getDecorView();
        WeakHashMap weakHashMap = d7b.a;
        p6b.c(decorView);
    }

    public static final void c(Window window, boolean z) {
        rv mtbVar;
        rv mtbVar2;
        if (z) {
            if (!c) {
                if (Build.VERSION.SDK_INT >= 30) {
                    window.getAttributes().layoutInDisplayCutoutMode = 1;
                    window.setDecorFitsSystemWindows(false);
                }
                window.addFlags(1024);
                window.clearFlags(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                return;
            }
            qp9 qp9Var = new qp9(window.getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                mtbVar2 = new ntb(window, qp9Var);
            } else {
                mtbVar2 = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
            }
            mtbVar2.m0();
            mtbVar2.R(1);
            return;
        }
        if (!c) {
            if (Build.VERSION.SDK_INT >= 30) {
                window.getAttributes().layoutInDisplayCutoutMode = 0;
                window.setDecorFitsSystemWindows(true);
            }
            window.addFlags(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
            window.clearFlags(1024);
            return;
        }
        qp9 qp9Var2 = new qp9(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            mtbVar = new ntb(window, qp9Var2);
        } else {
            mtbVar = i3 >= 26 ? new mtb(window, qp9Var2) : new ltb(window, qp9Var2);
        }
        mtbVar.m0();
        mtbVar.n0(1);
    }
}

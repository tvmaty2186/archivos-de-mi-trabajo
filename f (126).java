package com.newleaf.app.android.victor.util;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.view.WindowMetrics;
import defpackage.abc;
import defpackage.b46;
import defpackage.j2a;
import defpackage.ki1;
import defpackage.mr6;
import defpackage.mu3;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.r32;
import defpackage.rv;
import defpackage.v69;
import defpackage.z69;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final mr6 a = new mr6();
    public static boolean b;
    public static int c;
    public static int d;

    static {
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        ki1.C(abc.b(kotlin.coroutines.f.plus(j2aVarB, b46.a)), null, null, new ScreenConfigManager$1(null), 3);
    }

    public static void a(Context context) {
        context.getClass();
        boolean z = d.a().a;
        boolean z2 = d.a().c;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Object systemService = context.getSystemService("window");
                WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
                if (windowManager == null) {
                    d(context);
                    Unit unit = Unit.a;
                } else if (z && z2) {
                    WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                    maximumWindowMetrics.getClass();
                    c = maximumWindowMetrics.getBounds().width();
                    d = maximumWindowMetrics.getBounds().height();
                } else {
                    WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                    currentWindowMetrics.getClass();
                    c = currentWindowMetrics.getBounds().width();
                    d = currentWindowMetrics.getBounds().height();
                }
            } catch (Exception e) {
                Log.e("ScreenConfigManager", "Failed to get window metrics", e);
                d(context);
                Unit unit2 = Unit.a;
            }
        } else {
            d(context);
        }
        mr6 mr6Var = a;
        v69 v69Var = (v69) mr6Var.getValue();
        if (v69Var == null) {
            v69Var = v69.n;
        }
        v69 v69Var2 = v69Var;
        int i2 = v69Var2.l;
        int i3 = c;
        if (i2 == i3 && v69Var2.m == d) {
            return;
        }
        mr6Var.setValue(v69.a(v69Var2, false, null, false, false, false, i3, d, 2047));
    }

    public static int b() {
        return Math.min(c, d);
    }

    public static void c(Configuration configuration) {
        Boolean boolValueOf;
        int i2;
        mu3 mu3VarA = d.a();
        int i3 = configuration.screenWidthDp;
        if (i3 <= 0 || (i2 = configuration.screenHeightDp) <= 0) {
            boolValueOf = Boolean.valueOf(configuration.orientation == 2);
        } else {
            boolValueOf = Boolean.valueOf(i3 > i2);
        }
        r32.m = boolValueOf;
        Boolean bool = r32.m;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        mr6 mr6Var = a;
        mr6Var.setValue(new v69(zBooleanValue, !zBooleanValue, zBooleanValue ? ScreenOrientation.LANDSCAPE : ScreenOrientation.PORTRAIT, z69.c, configuration.screenWidthDp, configuration.screenHeightDp, mu3VarA.a, mu3VarA.b, mu3VarA.c, mu3VarA.d, mu3VarA.e, c, d));
        Objects.toString(mr6Var.getValue());
    }

    public static void d(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            c = displayMetrics.widthPixels;
            d = displayMetrics.heightPixels;
        } catch (Exception e) {
            Log.e("ScreenConfigManager", "Failed to get display metrics", e);
            c = 1080;
            d = 1920;
        }
    }
}

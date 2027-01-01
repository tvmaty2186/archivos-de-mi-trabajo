package com.newleaf.app.android.victor.manager;

import android.app.Application;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.config.AppConstants;
import defpackage.do3;
import defpackage.gz5;
import defpackage.mq5;
import defpackage.xxa;
import java.io.File;
import kotlin.Lazy;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static String a = "";
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static volatile gz5 e;
    public static final Object f = new Object();

    public static String a() {
        return "log_" + xxa.a.z() + "_" + AppConstants.CHANNEL_ID + "_" + mq5.g0(System.currentTimeMillis(), "yyyy-MM-dd_HH-mm-ss") + ".zip";
    }

    public static void b() {
        if (e != null) {
            return;
        }
        Application application = AppConfig.INSTANCE.getApplication();
        File file = new File(d());
        File file2 = new File(file.getParentFile(), "cache");
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        String absolutePath2 = file2.getAbsolutePath();
        absolutePath2.getClass();
        e = new gz5(application, absolutePath, absolutePath2);
    }

    public static File c() {
        return new File(new File(d()).getParentFile(), "anr");
    }

    public static String d() {
        if (!StringsKt.V(a)) {
            return a;
        }
        Application application = AppConfig.INSTANCE.getApplication();
        File externalCacheDir = application.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = application.getCacheDir();
        }
        String strI = do3.i(externalCacheDir.getAbsolutePath(), "/logger/log");
        a = strI;
        return strI;
    }

    public static void e() {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new LogManager$initLogger$1(null));
    }
}

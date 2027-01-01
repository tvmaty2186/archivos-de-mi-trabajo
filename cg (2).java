package io.adjoe.core.net;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import defpackage.a2c;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cg {
    public static final LogTag a = f7.a;

    public static Unit b(Context context) {
        try {
            io.adjoe.sdk.internal.o.b(context, (PlaytimeInitialisationListener) null);
        } catch (Exception e) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("execPermissionAllowedRequest exception");
            logDebug.withData("message", e.getMessage());
            logDebug.withTag(a);
            logDebug.log();
        }
        return null;
    }

    public final void a(Activity activity, bg bgVar) {
        z4 z4Var;
        Context applicationContext = activity.getApplicationContext();
        if (io.adjoe.sdk.internal.o.t(applicationContext)) {
            return;
        }
        try {
            z4Var = (z4) z3.G.getValue();
        } catch (Exception e) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Unable to get EventManager");
            logDebug.withData("message", e.getMessage());
            logDebug.withTag(a);
            logDebug.log();
            z4Var = null;
        }
        AppOpsManager appOpsManager = (AppOpsManager) applicationContext.getSystemService("appops");
        Intent intent = activity.getIntent();
        intent.putExtra("source", "usage_screen");
        intent.addFlags(335544320);
        ag agVar = new ag(this, PendingIntent.getActivity(applicationContext, 0, intent, 201326592), z4Var, applicationContext, bgVar, appOpsManager);
        appOpsManager.startWatchingMode("android:get_usage_stats", applicationContext.getPackageName(), agVar);
        if (z4Var != null) {
            z4Var.a(applicationContext, new c9("usage_permission_callback_watch_started", d9.USER), null);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new a2c(2, appOpsManager, agVar), 30000L);
        Intent intent2 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        if (Build.VERSION.SDK_INT >= 29) {
            intent2.setData(Uri.fromParts("package", applicationContext.getPackageName(), null));
        }
        try {
            activity.startActivity(intent2);
        } catch (Throwable th) {
            try {
                activity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Usage Permission Redirect Failed With PackageName");
                logWarn.withTag(a);
                logWarn.withError(th);
                logWarn.log();
            } catch (Throwable unused) {
                Intent intent3 = new Intent();
                intent3.setComponent(new ComponentName("com.android.settings", "com.android.settings.SubSettings"));
                try {
                    activity.startActivity(intent3);
                } catch (Throwable unused2) {
                    Intent intent4 = new Intent();
                    intent4.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$SecuritySettingsActivity"));
                    activity.startActivity(intent4);
                }
            }
        }
    }

    public static void a(Context context) {
        g9.a(new defpackage.ib(context, 22));
    }
}

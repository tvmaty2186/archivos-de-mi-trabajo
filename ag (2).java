package io.adjoe.core.net;

import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.content.Context;
import defpackage.hr5;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ag implements AppOpsManager.OnOpChangedListener {
    public final /* synthetic */ PendingIntent a;
    public final /* synthetic */ z4 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ bg d;
    public final /* synthetic */ AppOpsManager e;
    public final /* synthetic */ cg f;

    public ag(cg cgVar, PendingIntent pendingIntent, z4 z4Var, Context context, bg bgVar, AppOpsManager appOpsManager) {
        this.f = cgVar;
        this.a = pendingIntent;
        this.b = z4Var;
        this.c = context;
        this.d = bgVar;
        this.e = appOpsManager;
    }

    public final Unit a(z4 z4Var, Context context, String str, bg bgVar, AppOpsManager appOpsManager) {
        if (z4Var != null) {
            z4Var.a(context, new c9("usage_permission_callback_called", d9.USER));
        }
        if (!"android:get_usage_stats".equals(str) || !io.adjoe.sdk.internal.o.t(context)) {
            return null;
        }
        if (z4Var != null) {
            z4Var.a(context, new c9("usage_permission_accepted", d9.USER));
        }
        if (bgVar != null) {
            try {
                bgVar.a();
            } catch (Exception e) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("UsagePermissionStatusListener exception " + e.getMessage());
                logWarn.withTag(cg.a);
                logWarn.log();
            }
        }
        this.f.getClass();
        cg.a(context);
        LogTag logTag = m1.a;
        l1.a(context);
        appOpsManager.stopWatchingMode(this);
        return null;
    }

    @Override // android.app.AppOpsManager.OnOpChangedListener
    public final void onOpChanged(String str, String str2) {
        try {
            this.a.send();
        } catch (PendingIntent.CanceledException e) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("PendingIntent.CanceledException");
            logError.withData("message", e.getMessage());
            logError.withTag(cg.a);
            logError.log();
        }
        ((JoExecutorScope) g9.a.getValue()).ui(new hr5(this, this.b, this.c, str, this.d, this.e, 3));
    }
}

package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeEvent;
import io.adjoe.sdk.PlaytimeEventListener;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z4 {
    public static final y4 d = new y4();
    public static final LogTag e = f7.r;
    public static final ArrayList f = new ArrayList();
    public static volatile z4 g;
    public final c1 a;
    public PlaytimeEventListener b;
    public final LinkedHashMap c = new LinkedHashMap();

    public z4(c1 c1Var) {
        this.a = c1Var;
    }

    public final void a(Context context, c9 c9Var, r5 r5Var) {
        String str;
        context.getClass();
        c9Var.getClass();
        try {
            c1 c1Var = this.a;
            if (c1Var != null) {
                c1Var.a(context, c9Var, r5Var);
            }
            if (!this.c.containsKey(c9Var.a) || (str = (String) this.c.get(c9Var.a)) == null) {
                return;
            }
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Sending event to publisher");
            logDebug.withTag(e);
            logDebug.withData("eventName", str);
            logDebug.log();
            PlaytimeEventListener playtimeEventListener = this.b;
            if (playtimeEventListener != null) {
                LogTag logTag = io.adjoe.sdk.internal.o.a;
                playtimeEventListener.onReceive(new PlaytimeEvent(str, System.currentTimeMillis()));
            }
        } catch (PlaytimeNotInitializedException unused) {
            f.add(c9Var);
        } catch (Exception e2) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Unable to send event");
            LogTag logTag2 = e;
            logWarn.withTag(logTag2);
            logWarn.withError(e2);
            logWarn.withData("eventName", c9Var.a);
            logWarn.log();
            JoeLogger.Log logInfo = ((JoeLogger) lazy.getValue()).info("Unable to send event");
            logInfo.withTag(logTag2);
            logInfo.withData("reason", e2.getMessage());
            logInfo.log();
        }
    }

    public final void a(Context context, c9 c9Var) {
        context.getClass();
        c9Var.getClass();
        a(context, c9Var, null);
    }
}

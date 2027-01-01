package io.adjoe.core.net;

import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Timer;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class xf {
    public static final LogTag a = f7.j;
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static final mf c = new mf(new PriorityBlockingQueue(), new lf());
    public static final Timer d = new Timer("adjoe-waiter-" + Thread.currentThread().getName());

    public static void a(String str, FrameLayout frameLayout, String str2, String str3, String str4, String str5, pf pfVar, boolean z, nf nfVar) {
        if (bd.a()) {
            c.execute(new wf(str, frameLayout, str2, str3, str4, str5, pfVar, z, nfVar));
            return;
        }
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Tracking Link Loader Started on non-main process.");
        logWarn.withTag(a);
        logWarn.log();
        nfVar.onError(str2);
    }
}

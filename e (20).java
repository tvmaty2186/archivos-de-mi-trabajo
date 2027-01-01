package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.internal.AdjoeActivity;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ f d;

    public e(f fVar, long j, long j2, Context context) {
        this.d = fVar;
        this.a = j;
        this.b = j2;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.a.g.setIndeterminate(false);
        this.d.a.g.setMax((int) this.a);
        this.d.a.g.setProgress((int) this.b);
        if (this.b != this.a || ((Boolean) this.d.a.m.a("ba", Boolean.class, Boolean.FALSE)).booleanValue()) {
            return;
        }
        this.d.a.k();
        try {
            this.d.a.c(this.c);
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logError = ((JoeLogger) lazy.getValue()).error("Exception while loading web bundle");
            logError.withError(e);
            LogTag logTag = AdjoeActivity.s;
            logError.withTag(logTag);
            logError.log();
            JoeLogger.Log logInfo = ((JoeLogger) lazy.getValue()).info("Device error while loading offerwall");
            logInfo.withTag(logTag);
            logInfo.log();
            this.d.a.finish();
        }
    }
}

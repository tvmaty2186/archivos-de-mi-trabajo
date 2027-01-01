package io.adjoe.core.net;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ie {
    public static final Object a = new Object();
    public static final LogTag b = f7.a;

    public static final he a(cf cfVar) {
        cfVar.getClass();
        synchronized (a) {
            try {
                String strConcat = "semto_".concat("bf");
                cfVar.getClass();
                long j = cfVar.a.get(strConcat, 0L);
                LogTag logTag = io.adjoe.sdk.internal.o.a;
                if (j > System.currentTimeMillis()) {
                    return null;
                }
                if (j != 0) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("SemaphoreManager#getSemOrNull: Previous owner did not release sem.");
                    logWarn.withTag(b);
                    logWarn.withError(new Exception());
                    logWarn.log();
                }
                he heVar = new he(System.currentTimeMillis() + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                cfVar.a("semto_".concat("bf"), Long.valueOf(heVar.b));
                cfVar.a("sem_".concat("bf"), heVar.a);
                return heVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

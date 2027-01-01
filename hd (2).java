package io.adjoe.core.net;

import android.content.Context;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class hd {
    public static final LogTag a = f7.a;

    public static void a(Context context) {
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cf cfVar = (cf) z3.Z.getValue();
            Boolean bool = Boolean.FALSE;
            if (!((Boolean) cfVar.a("bl", Boolean.class, bool)).booleanValue()) {
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Skipping PIR Progress Check, PIR Disabled for SDK");
                logDebug.withTag(a);
                logDebug.log();
                return;
            }
            if (((Boolean) cfVar.a("w", Boolean.class, bool)).booleanValue()) {
                JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Skipping PIR Progress Check, SDK is disabled");
                logDebug2.withTag(a);
                logDebug2.log();
                return;
            }
            if (fe.b.a(context).b().isEmpty()) {
                JoeLogger.Log logDebug3 = ((JoeLogger) e7.a.getValue()).debug("Skipping PIR Progress Check, No PIR campaigns installed");
                logDebug3.withTag(a);
                logDebug3.log();
                return;
            }
            long jLongValue = ((Long) cfVar.a("bn", Long.class, 0L)).longValue() + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            if (jLongValue < jCurrentTimeMillis) {
                z3.b().c(context);
                cfVar.a("bn", Long.valueOf(jCurrentTimeMillis));
                return;
            }
            JoeLogger.Log logDebug4 = ((JoeLogger) e7.a.getValue()).debug("Skipping PIR Progress Check, we've checked too recently. Next at " + io.adjoe.sdk.internal.o.a(jLongValue));
            logDebug4.withTag(a);
            logDebug4.log();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while checking PIR progress"), new LogTag[]{a}, e);
        }
    }
}

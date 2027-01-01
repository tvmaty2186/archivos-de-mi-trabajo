package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class jf3 {
    public static ay7 a(Context context, sf3 sf3Var, boolean z) {
        MediaMetricsManager mediaMetricsManagerE = m53.e(context.getSystemService("media_metrics"));
        ge6 ge6Var = mediaMetricsManagerE == null ? null : new ge6(context, mediaMetricsManagerE.createPlaybackSession());
        if (ge6Var == null) {
            hw6.u0();
            return new ay7(LogSessionId.LOG_SESSION_ID_NONE);
        }
        if (z) {
            r52 r52Var = sf3Var.r;
            r52Var.getClass();
            r52Var.f.a(ge6Var);
        }
        return new ay7(ge6Var.c.getSessionId());
    }
}

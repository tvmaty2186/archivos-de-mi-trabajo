package defpackage;

import android.media.metrics.LogSessionId;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ac6 {
    public static void a(ob6 ob6Var, ay7 ay7Var) {
        yx7 yx7Var = ay7Var.a;
        yx7Var.getClass();
        LogSessionId logSessionId = yx7Var.a;
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        ob6Var.b.setString("log-session-id", logSessionId.getStringId());
    }
}

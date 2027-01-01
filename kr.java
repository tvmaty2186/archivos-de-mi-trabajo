package defpackage;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kr {
    public static final Lazy a = a.b(new q(28));
    public static final Lazy b = a.b(new q(29));

    public static ScheduledThreadPoolExecutor a() {
        return (ScheduledThreadPoolExecutor) b.getValue();
    }

    public static ScheduledThreadPoolExecutor b() {
        return (ScheduledThreadPoolExecutor) a.getValue();
    }
}

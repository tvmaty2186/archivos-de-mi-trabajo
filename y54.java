package defpackage;

import io.bidmachine.AdsFormat;
import java.util.EnumMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y54 {
    public static final int d = Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4));
    public final ScheduledExecutorService a = Executors.newScheduledThreadPool(d);
    public final EnumMap b = new EnumMap(AdsFormat.class);
    public final Object c = new Object();
}

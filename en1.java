package defpackage;

import java.util.concurrent.TimeUnit;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealConnectionPool;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class en1 {
    public final RealConnectionPool a;

    public en1(int i2, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.a = new RealConnectionPool(TaskRunner.INSTANCE, i2, 5L, timeUnit);
    }
}

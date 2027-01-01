package defpackage;

import com.crazymaple.common.base.AppConfig;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class by8 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        return AppConfig.INSTANCE.getThirdPartChannelNoncoroutine();
    }
}

package com.crazymaple.im.tracking;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/util/concurrent/Executor;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class CmImEventTracking$callbackExecutor$2 extends Lambda implements Function0<Executor> {
    public static final CmImEventTracking$callbackExecutor$2 INSTANCE = new CmImEventTracking$callbackExecutor$2();

    public CmImEventTracking$callbackExecutor$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Executor invoke() {
        final Handler handler = new Handler(Looper.getMainLooper());
        return new Executor() { // from class: com.crazymaple.im.tracking.b
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                CmImEventTracking$callbackExecutor$2 cmImEventTracking$callbackExecutor$2 = CmImEventTracking$callbackExecutor$2.INSTANCE;
                handler.post(runnable);
            }
        };
    }
}

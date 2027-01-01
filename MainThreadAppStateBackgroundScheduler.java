package com.crazymaple.im.core;

import android.os.Handler;
import android.os.Looper;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/crazymaple/im/core/MainThreadAppStateBackgroundScheduler;", "Lcom/crazymaple/im/core/AppStateBackgroundScheduler;", "", "delayMillis", "Lkotlin/Function0;", "", "task", "Lcom/crazymaple/im/core/AppStateBackgroundTask;", "schedule", "(JLkotlin/jvm/functions/Function0;)Lcom/crazymaple/im/core/AppStateBackgroundTask;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class MainThreadAppStateBackgroundScheduler implements AppStateBackgroundScheduler {

    @NotNull
    public static final MainThreadAppStateBackgroundScheduler INSTANCE = new MainThreadAppStateBackgroundScheduler();
    public static final Lazy a = kotlin.a.b(new Function0<Handler>() { // from class: com.crazymaple.im.core.MainThreadAppStateBackgroundScheduler$handler$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });

    public static final Handler access$getHandler(MainThreadAppStateBackgroundScheduler mainThreadAppStateBackgroundScheduler) {
        mainThreadAppStateBackgroundScheduler.getClass();
        return (Handler) a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.crazymaple.im.core.a, java.lang.Runnable] */
    @Override // com.crazymaple.im.core.AppStateBackgroundScheduler
    @NotNull
    public AppStateBackgroundTask schedule(long delayMillis, @NotNull final Function0<Unit> task) {
        task.getClass();
        final ?? r0 = new Runnable() { // from class: com.crazymaple.im.core.a
            @Override // java.lang.Runnable
            public final void run() {
                MainThreadAppStateBackgroundScheduler mainThreadAppStateBackgroundScheduler = MainThreadAppStateBackgroundScheduler.INSTANCE;
                Function0 function0 = task;
                function0.getClass();
                function0.invoke();
            }
        };
        ((Handler) a.getValue()).postDelayed(r0, delayMillis);
        return new AppStateBackgroundTask() { // from class: com.crazymaple.im.core.MainThreadAppStateBackgroundScheduler.schedule.1
            @Override // com.crazymaple.im.core.AppStateBackgroundTask
            public void cancel() {
                MainThreadAppStateBackgroundScheduler.access$getHandler(MainThreadAppStateBackgroundScheduler.INSTANCE).removeCallbacks(r0);
            }
        };
    }
}

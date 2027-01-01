package com.crazymaple.im.tracking;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        CmImEventTracking$lifecycleExecutor$2 cmImEventTracking$lifecycleExecutor$2 = CmImEventTracking$lifecycleExecutor$2.INSTANCE;
        Thread thread = new Thread(runnable, "cms-im-event-tracking-lifecycle");
        thread.setDaemon(true);
        return thread;
    }
}

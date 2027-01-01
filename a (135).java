package io.bidmachine.util.taskmanager.coroutine;

import defpackage.abc;
import defpackage.dh0;
import defpackage.ki1;
import defpackage.uq1;
import defpackage.xh5;
import defpackage.yt9;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class a extends dh0 {
    public final uq1 a;
    public final ConcurrentHashMap b;

    public a(uq1 uq1Var) {
        this.a = uq1Var;
        this.b = new ConcurrentHashMap();
    }

    @Override // defpackage.dh0
    public final void d(Runnable runnable) {
        runnable.getClass();
        xh5 xh5Var = (xh5) this.b.remove(runnable);
        if (xh5Var != null) {
            xh5Var.h(null);
        }
    }

    @Override // defpackage.dh0
    public final void e(Runnable runnable, long j) {
        runnable.getClass();
        yt9 yt9VarC = ki1.C(this.a, null, CoroutineStart.LAZY, new CoroutineTaskManager$scheduleTask$job$1(j, runnable, this, null), 1);
        this.b.put(runnable, yt9VarC);
        yt9VarC.start();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(CoroutineContext coroutineContext) {
        this(abc.b(coroutineContext));
        coroutineContext.getClass();
    }
}

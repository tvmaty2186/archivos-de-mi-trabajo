package androidx.room;

import com.moloco.sdk.acm.db.MetricsDb_Impl;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import java.util.concurrent.Callable;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(MetricsDb_Impl metricsDb_Impl, boolean z, Callable callable, ContinuationImpl continuationImpl) throws Throwable {
        CoroutinesRoom$Companion$execute$1 coroutinesRoom$Companion$execute$1;
        if (continuationImpl instanceof CoroutinesRoom$Companion$execute$1) {
            coroutinesRoom$Companion$execute$1 = (CoroutinesRoom$Companion$execute$1) continuationImpl;
            int i2 = coroutinesRoom$Companion$execute$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                coroutinesRoom$Companion$execute$1.label = i2 - Integer.MIN_VALUE;
            } else {
                coroutinesRoom$Companion$execute$1 = new CoroutinesRoom$Companion$execute$1(this, continuationImpl);
            }
        } else {
            coroutinesRoom$Companion$execute$1 = new CoroutinesRoom$Companion$execute$1(this, continuationImpl);
        }
        Object objA = coroutinesRoom$Companion$execute$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = coroutinesRoom$Companion$execute$1.label;
        if (i3 == 0) {
            kotlin.b.b(objA);
            if (metricsDb_Impl.isOpenInternal$room_runtime() && metricsDb_Impl.inTransaction()) {
                return callable.call();
            }
            coroutinesRoom$Companion$execute$1.L$0 = callable;
            coroutinesRoom$Companion$execute$1.label = 1;
            objA = androidx.room.util.a.a(metricsDb_Impl, z, coroutinesRoom$Companion$execute$1);
            if (objA != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.b.b(objA);
                return objA;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        callable = (Callable) coroutinesRoom$Companion$execute$1.L$0;
        kotlin.b.b(objA);
        CoroutinesRoom$Companion$execute$2 coroutinesRoom$Companion$execute$2 = new CoroutinesRoom$Companion$execute$2(callable, null);
        coroutinesRoom$Companion$execute$1.L$0 = null;
        coroutinesRoom$Companion$execute$1.label = 2;
        Object objS = ki1.S((CoroutineContext) objA, coroutinesRoom$Companion$execute$2, coroutinesRoom$Companion$execute$1);
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }
}

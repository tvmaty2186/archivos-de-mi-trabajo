package com.moloco.sdk.acm;

import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.l;
import com.moloco.sdk.acm.db.MetricsDb;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.uq1;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.acm.AndroidClientMetrics$initialize$1", f = "AndroidClientMetrics.kt", i = {0, 1}, l = {261, 127}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
public final class AndroidClientMetrics$a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public Object a;
    public int b;
    public final /* synthetic */ g c;
    public final /* synthetic */ b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidClientMetrics$a(g gVar, b bVar, Continuation<? super AndroidClientMetrics$a> continuation) {
        super(2, continuation);
        this.c = gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AndroidClientMetrics$a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidClientMetrics$a(this.c, null, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.b;
        try {
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    com.moloco.sdk.acm.db.f fVarB = MetricsDb.a.j(this.c.c).b();
                    l lVar = new l(14);
                    a aVar = a.a;
                    k kVar = a.d;
                    if (kVar == null) {
                        Intrinsics.h("opsConfig");
                        throw null;
                    }
                    com.facebook.d dVar = new com.facebook.d(kVar, this.c.c);
                    k kVar2 = a.d;
                    if (kVar2 == null) {
                        Intrinsics.h("opsConfig");
                        throw null;
                    }
                    uq1 uq1Var = a.g;
                    a.k = new com.moloco.sdk.acm.eventprocessing.d(dVar, kVar2, uq1Var);
                    com.facebook.d dVar2 = new com.facebook.d(this.c.c);
                    ProcessLifecycleOwner.Companion.getClass();
                    a.c = new com.moloco.sdk.acm.services.b(ProcessLifecycleOwner.newInstance.getLifecycle(), new com.moloco.sdk.acm.services.a(dVar, uq1Var, dVar2));
                    com.moloco.sdk.acm.eventprocessing.d dVar3 = a.k;
                    if (dVar3 == null) {
                        Intrinsics.h("requestScheduler");
                        throw null;
                    }
                    com.moloco.sdk.acm.services.b bVar = a.c;
                    if (bVar == null) {
                        Intrinsics.h("applicationLifecycleTracker");
                        throw null;
                    }
                    a.b = new com.moloco.sdk.acm.eventprocessing.b(fVarB, lVar, dVar3, bVar);
                    a.f1617h.set(f.INITIALIZED);
                    mutex = a.f;
                    this.a = mutex;
                    this.b = 1;
                    if (mutex.a(this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex2 = (Mutex) this.a;
                    try {
                        kotlin.b.b(obj);
                        Unit unit = Unit.a;
                        mutex = mutex2;
                        mutex.b(null);
                        ki1.C(a.g, null, null, new AndroidClientMetrics$b(null), 3);
                        return Unit.a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.b(null);
                        throw th;
                    }
                }
                Mutex mutex3 = (Mutex) this.a;
                kotlin.b.b(obj);
                mutex = mutex3;
                j jVar = a.e;
                if (jVar != null) {
                    a aVar2 = a.a;
                    a.e = null;
                    Lazy lazy = com.moloco.sdk.acm.services.c.a;
                    com.moloco.sdk.acm.services.c.b("AndroidClientMetrics", "Updating config with pending config");
                    this.a = mutex;
                    this.b = 2;
                    if (a.d(jVar, this) != coroutine_suspended) {
                        mutex2 = mutex;
                        Unit unit2 = Unit.a;
                        mutex = mutex2;
                    }
                    return coroutine_suspended;
                }
                mutex.b(null);
                ki1.C(a.g, null, null, new AndroidClientMetrics$b(null), 3);
            } catch (Throwable th3) {
                Mutex mutex4 = mutex;
                th = th3;
                mutex2 = mutex4;
                mutex2.b(null);
                throw th;
            }
        } catch (IllegalStateException e) {
            Lazy lazy2 = com.moloco.sdk.acm.services.c.a;
            com.moloco.sdk.acm.services.c.c("MetricsDb", "Unable to create metrics db", e, 8);
            a.f1617h.set(f.UNINITIALIZED);
        } catch (Exception e2) {
            Lazy lazy3 = com.moloco.sdk.acm.services.c.a;
            com.moloco.sdk.acm.services.c.c("AndroidClientMetrics", "Initialization error", e2, 8);
            a.f1617h.set(f.UNINITIALIZED);
        }
        return Unit.a;
    }
}

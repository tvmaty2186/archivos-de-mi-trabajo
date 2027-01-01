package com.newleaf.app.android.victor.hall.discover.viewmodel;

import defpackage.ex0;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverDataHelper$Companion$clearDiscoverCacheData$1", f = "DiscoverDataHelper.kt", i = {0, 0}, l = {1105}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {1106}, s = {"L$0", "I$0"}, v = 2)
final class DiscoverDataHelper$Companion$clearDiscoverCacheData$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    int label;

    public DiscoverDataHelper$Companion$clearDiscoverCacheData$1(Continuation<? super DiscoverDataHelper$Companion$clearDiscoverCacheData$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverDataHelper$Companion$clearDiscoverCacheData$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverDataHelper$Companion$clearDiscoverCacheData$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                kotlinx.coroutines.sync.a aVar = ip2.b;
                this.L$0 = aVar;
                this.I$0 = 0;
                this.label = 1;
                if (aVar.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = aVar;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex = (Mutex) this.L$0;
                kotlin.b.b(obj);
            }
            try {
                ex0.c(ex0.c);
                ex0.c(ex0.b);
            } finally {
                mutex.b(null);
            }
        } catch (Exception e) {
            rv.C("DiscoverDataHelper", "--clearDiscoverCacheData exception=" + e + " --");
        }
        return Unit.a;
    }
}

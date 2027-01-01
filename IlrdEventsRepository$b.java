package com.moloco.sdk.internal.ilrd;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$2", f = "IlrdEventsRepository.kt", i = {0, 1}, l = {499, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
public final class IlrdEventsRepository$b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public Object a;
    public Object b;
    public int c;
    public final /* synthetic */ a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IlrdEventsRepository$b(a aVar, Continuation<? super IlrdEventsRepository$b> continuation) {
        super(2, continuation);
        this.d = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((IlrdEventsRepository$b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IlrdEventsRepository$b(this.d, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar;
        Mutex mutex;
        Mutex mutex2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.c;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                aVar = this.d;
                mutex = aVar.p;
                this.a = mutex;
                this.b = aVar;
                this.c = 1;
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
                    mutex2.b(null);
                    return unit;
                } catch (Throwable th) {
                    mutex = mutex2;
                    th = th;
                    mutex.b(null);
                    throw th;
                }
            }
            aVar = (a) this.b;
            Mutex mutex3 = (Mutex) this.a;
            kotlin.b.b(obj);
            mutex = mutex3;
            this.a = mutex;
            this.b = null;
            this.c = 2;
            if (a.b(aVar, this) != coroutine_suspended) {
                mutex2 = mutex;
                Unit unit2 = Unit.a;
                mutex2.b(null);
                return unit2;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex.b(null);
            throw th;
        }
    }
}

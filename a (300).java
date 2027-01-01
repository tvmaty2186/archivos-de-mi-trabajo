package com.moloco.sdk.internal.utils;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements CoroutineContext.Element {
    public final b a;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.utils.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(c = "com.moloco.sdk.internal.utils.CoroutineUtilsKt$withReentrantLock$2", f = "CoroutineUtils.kt", i = {0, 1}, l = {54, 37}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    public final class C0327a extends SuspendLambda implements Function2<ws1, Continuation<Object>, Object> {
        public Object a;
        public Object b;
        public int c;
        public final /* synthetic */ Mutex d;
        public final /* synthetic */ Function1<Continuation<Object>, Object> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0327a(Mutex mutex, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super C0327a> continuation) {
            super(2, continuation);
            this.d = mutex;
            this.e = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<Object> continuation) {
            return ((C0327a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0327a(this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            Function1<Continuation<Object>, Object> function1;
            Throwable th;
            Mutex mutex2;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.c;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    mutex = this.d;
                    function1 = this.e;
                    this.a = mutex;
                    this.b = function1;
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
                        mutex2.b(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.b(null);
                        throw th;
                    }
                }
                function1 = (Function1) this.b;
                Mutex mutex3 = (Mutex) this.a;
                kotlin.b.b(obj);
                mutex = mutex3;
                this.a = mutex;
                this.b = null;
                this.c = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke != coroutine_suspended) {
                    Mutex mutex4 = mutex;
                    obj = objInvoke;
                    mutex2 = mutex4;
                    mutex2.b(null);
                    return obj;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                Mutex mutex5 = mutex;
                th = th3;
                mutex2 = mutex5;
                mutex2.b(null);
                throw th;
            }
        }
    }

    public a(b bVar) {
        this.a = bVar;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return f.fold(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(g gVar) {
        return f.get(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final g getKey() {
        return this.a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(g gVar) {
        return f.minusKey(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return f.plus(this, coroutineContext);
    }
}

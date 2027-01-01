package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import defpackage.bs3;
import defpackage.d94;
import defpackage.gc9;
import defpackage.j2b;
import defpackage.js1;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.qub;
import defpackage.ws1;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class e {

    @NotNull
    public static final a.C2839b Companion = new a.C2839b();
    public final String a;
    public final com.moloco.sdk.internal.ilrd.c b;
    public final boolean c;
    public final long d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdService$subscribe$1", f = "IlrdService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ m b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(m mVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            List<k> list = (List) this.b.c.getValue();
            m mVar = this.b;
            for (k kVar : list) {
                q qVar = (q) kVar.getState().getValue();
                if (qVar instanceof n) {
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, "IlrdService", "Failed to subscribe to " + kVar.a() + " ILRD: " + ((n) qVar).a, null, false, 12, null);
                } else if (qVar instanceof p) {
                    mVar.getClass();
                    Object objB = kVar.b();
                    Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objB);
                    if (thM809exceptionOrNullimpl != null) {
                        MolocoLogger.warn$default(MolocoLogger.INSTANCE, "IlrdService", "Failed to subscribe to " + kVar.a() + " ILRD: " + thM809exceptionOrNullimpl, null, false, 12, null);
                    }
                    if (Result.m813isSuccessimpl(objB)) {
                        mVar.d.add(kVar);
                        kotlinx.coroutines.flow.e.o(new bs3(kVar.c(), new c(mVar, null), 1), mVar.a);
                    }
                } else if (!(qVar instanceof o)) {
                    l2c.g();
                    return null;
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdService$subscribeToProvider$2$1", f = "IlrdService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<j, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ m c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(m mVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.c = mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j jVar, Continuation<? super Unit> continuation) {
            return ((c) create(jVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.c, continuation);
            cVar.b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            j jVar = (j) this.b;
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdService", "Revenue event: " + jVar, null, false, 12, null);
            a aVar = this.c.b;
            jVar.getClass();
            ki1.B(aVar.a, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new IlrdEventsRepository$d(aVar, jVar, null));
            return Unit.a;
        }
    }

    public e(int i2, String str, com.moloco.sdk.internal.ilrd.c cVar, boolean z, long j) {
        if (15 != (i2 & 15)) {
            d94.R(i2, 15, d.b);
            throw null;
        }
        this.a = str;
        this.b = cVar;
        this.c = z;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.b(this.a, eVar.a) && Intrinsics.b(this.b, eVar.b) && this.c == eVar.c && this.d == eVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + qub.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionData(sessionId=");
        sb.append(this.a);
        sb.append(", impressionCounts=");
        sb.append(this.b);
        sb.append(", isExpired=");
        sb.append(this.c);
        sb.append(", sessionStartTs=");
        return js1.j(sb, this.d, ')');
    }

    public e(String str, com.moloco.sdk.internal.ilrd.c cVar, boolean z, long j) {
        str.getClass();
        cVar.getClass();
        this.a = str;
        this.b = cVar;
        this.c = z;
        this.d = j;
    }
}

package com.moloco.sdk.internal.services.bidtoken;

import com.facebook.react.bridge.BaseJavaModule;
import com.tapjoy.TJAdUnitConstants;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.yt9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$bidToken$2", f = "ServerBidTokenService.kt", i = {}, l = {190, 215}, m = "invokeSuspend", n = {}, s = {})
public final class z$a extends SuspendLambda implements Function1<Continuation<? super j>, Object> {
    public int a;
    public final /* synthetic */ r b;
    public final /* synthetic */ com.moloco.sdk.acm.recorder.b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z$a(r rVar, com.moloco.sdk.acm.recorder.b bVar, Continuation<? super z$a> continuation) {
        super(1, continuation);
        this.b = rVar;
        this.c = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Continuation<? super j> continuation) {
        return ((z$a) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new z$a(this.b, this.c, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 == 0) {
            kotlin.b.b(obj);
            r rVar = this.b;
            String str = "[Thread: " + Thread.currentThread().getName() + "] Acquired lock, fetching status of current token";
            rVar.getClass();
            r.d(str);
            q qVar = this.b.c;
            this.a = 1;
            obj = qVar.b(this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        B b = (B) obj;
        r.c(this.b, "[Thread: " + Thread.currentThread().getName() + "] bidToken status: " + b);
        if (!b.b()) {
            r rVar2 = this.b;
            String str2 = "[Thread: " + Thread.currentThread().getName() + "] bidToken needs refresh, fetching new token";
            rVar2.getClass();
            r.d(str2);
            r rVar3 = this.b;
            com.moloco.sdk.acm.recorder.b bVar = this.c;
            j jVar = d.b;
            this.a = 2;
            Object objA = rVar3.a(bVar, jVar, false, false, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }
        com.moloco.sdk.acm.recorder.b bVar2 = this.c;
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ServerBidTokenCached.c());
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "true");
        dVar.a("initial_fetch", TJAdUnitConstants.String.FALSE);
        B b2 = B.EXPIRING;
        dVar.a("expiring", b != b2 ? TJAdUnitConstants.String.FALSE : "true");
        ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar);
        r rVar4 = this.b;
        j jVar2 = rVar4.c.c;
        if (b != b2) {
            r.c(rVar4, "[Thread: " + Thread.currentThread().getName() + "] bidToken doesn't need refresh, returning cached");
            return jVar2;
        }
        r.c(rVar4, "[Thread: " + Thread.currentThread().getName() + "] bidToken is expiring, returning cached, and refreshing async");
        r rVar5 = this.b;
        com.moloco.sdk.acm.recorder.b bVar3 = this.c;
        rVar5.getClass();
        bVar3.getClass();
        r.d("[Thread: " + Thread.currentThread().getName() + "] Refreshing token async");
        com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ServerBidTokenAsyncRefresh.c());
        yt9 yt9Var = rVar5.f;
        dVar2.a(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(yt9Var != null ? yt9Var.isActive() : false));
        com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar3;
        cVar.a(dVar2);
        yt9 yt9Var2 = rVar5.f;
        if (yt9Var2 != null && yt9Var2.isActive()) {
            r.d("[Thread: " + Thread.currentThread().getName() + "] Async refresh already in progress. Returning");
            return jVar2;
        }
        r.d("[Thread: " + Thread.currentThread().getName() + "] Scheduling to fetch token from server");
        rVar5.f = ki1.C(rVar5.b, null, null, new z$d(rVar5, cVar, null), 3);
        return jVar2;
    }
}

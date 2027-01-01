package com.moloco.sdk.internal.services.bidtoken;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$refreshTokenAsyncOnExpiry$1", f = "ServerBidTokenService.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
public final class z$d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ r b;
    public final /* synthetic */ com.moloco.sdk.acm.recorder.b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z$d(r rVar, com.moloco.sdk.acm.recorder.b bVar, Continuation<? super z$d> continuation) {
        super(2, continuation);
        this.b = rVar;
        this.c = bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((z$d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new z$d(this.b, this.c, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        z$d z_d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 == 0) {
            kotlin.b.b(obj);
            r rVar = this.b;
            String str = "[Thread: " + Thread.currentThread().getName() + "] Fetching token from server";
            rVar.getClass();
            r.d(str);
            r rVar2 = this.b;
            com.moloco.sdk.acm.recorder.b bVar = this.c;
            j jVar = d.b;
            this.a = 1;
            z_d = this;
            if (rVar2.a(bVar, jVar, true, true, z_d) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            z_d = this;
        }
        r rVar3 = z_d.b;
        String str2 = "[Thread: " + Thread.currentThread().getName() + "] Finished fetching token from server";
        rVar3.getClass();
        r.d(str2);
        return Unit.a;
    }
}

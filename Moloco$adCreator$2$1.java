package com.moloco.sdk.publisher;

import com.moloco.sdk.internal.h;
import com.moloco.sdk.internal.publisher.j0;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/moloco/sdk/internal/h;", "<anonymous>", "()Lcom/moloco/sdk/internal/h;"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$adCreator$2$1", f = "Moloco.kt", i = {}, l = {563}, m = "invokeSuspend", n = {}, s = {})
public final class Moloco$adCreator$2$1 extends SuspendLambda implements Function1<Continuation<? super h>, Object> {
    int label;

    public Moloco$adCreator$2$1(Continuation<? super Moloco$adCreator$2$1> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Moloco$adCreator$2$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super h> continuation) {
        return ((Moloco$adCreator$2$1) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        j0 initializationHandler = Moloco.INSTANCE.getInitializationHandler();
        this.label = 1;
        Object objC = initializationHandler.c(this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }
}

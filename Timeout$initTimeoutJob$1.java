package io.ktor.network.util;

import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.r34;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.network.util.Timeout$initTimeoutJob$1", f = "Utils.kt", i = {}, l = {55, 57, 58}, m = "invokeSuspend", n = {}, s = {})
final class Timeout$initTimeoutJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ Timeout this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Timeout$initTimeoutJob$1(Timeout timeout, Continuation<? super Timeout$initTimeoutJob$1> continuation) {
        super(2, continuation);
        this.this$0 = timeout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Timeout$initTimeoutJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((Timeout$initTimeoutJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[EDGE_INSN: B:27:0x0074->B:30:0x007d BREAK  A[LOOP:0: B:15:0x0027->B:38:?]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jLongValue;
        Function1 function1;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0 || i2 == 1) {
                b.b(obj);
                do {
                    if (this.this$0.isStarted == 0) {
                        Timeout timeout = this.this$0;
                        timeout.lastActivityTime = ((Number) timeout.a.invoke()).longValue();
                    }
                    long j = this.this$0.lastActivityTime;
                    Timeout timeout2 = this.this$0;
                    timeout2.getClass();
                    jLongValue = j - ((Number) timeout2.a.invoke()).longValue();
                    if (jLongValue <= 0 && this.this$0.isStarted != 0) {
                        this.label = 2;
                        if (r34.T(this) != coroutine_suspended) {
                            function1 = this.this$0.c;
                            this.label = 3;
                            if (function1.invoke(this) == coroutine_suspended) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        this.label = 1;
                    }
                } while (l8c.e(jLongValue, this) != coroutine_suspended);
                return coroutine_suspended;
            }
            if (i2 == 2) {
                b.b(obj);
                function1 = this.this$0.c;
                this.label = 3;
                if (function1.invoke(this) == coroutine_suspended) {
                    break;
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 3) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
        } catch (Throwable unused) {
        }
        return Unit.a;
    }
}

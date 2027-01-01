package io.ktor.client.plugins.sse;

import defpackage.cz5;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import io.ktor.util.logging.LoggerJvmKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "Lio/ktor/sse/ServerSentEvent;", "", "cause", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$2", f = "DefaultClientSSESession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DefaultClientSSESession$_incoming$2 extends SuspendLambda implements u44 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DefaultClientSSESession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession$_incoming$2(DefaultClientSSESession defaultClientSSESession, Continuation<? super DefaultClientSSESession$_incoming$2> continuation) {
        super(3, continuation);
        this.this$0 = defaultClientSSESession;
    }

    @Override // defpackage.u44
    public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
        DefaultClientSSESession$_incoming$2 defaultClientSSESession$_incoming$2 = new DefaultClientSSESession$_incoming$2(this.this$0, continuation);
        defaultClientSSESession$_incoming$2.L$0 = th;
        return defaultClientSSESession$_incoming$2.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        Throwable th = (Throwable) this.L$0;
        if (th instanceof CancellationException) {
            return Unit.a;
        }
        cz5 cz5Var = SSEKt.a;
        if (LoggerJvmKt.a(cz5Var)) {
            cz5Var.trace("Error during SSE session processing: " + th);
        }
        this.this$0.e();
        throw th;
    }
}

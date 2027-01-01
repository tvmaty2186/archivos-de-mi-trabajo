package io.ktor.network.sockets;

import defpackage.b88;
import defpackage.e88;
import defpackage.fb9;
import defpackage.j2b;
import defpackage.m55;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Le88;", "Lio/ktor/network/sockets/Datagram;", "", "<anonymous>", "(Le88;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.network.sockets.DatagramSocketImpl$receiver$1", f = "DatagramSocketImpl.kt", i = {0, 1}, l = {52, 52}, m = "invokeSuspend", n = {"$this$produce", "$this$produce"}, s = {"L$0", "L$0"})
final class DatagramSocketImpl$receiver$1 extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DatagramSocketImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramSocketImpl$receiver$1(DatagramSocketImpl datagramSocketImpl, Continuation<? super DatagramSocketImpl$receiver$1> continuation) {
        super(2, continuation);
        this.this$0 = datagramSocketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DatagramSocketImpl$receiver$1 datagramSocketImpl$receiver$1 = new DatagramSocketImpl$receiver$1(this.this$0, continuation);
        datagramSocketImpl$receiver$1.L$0 = obj;
        return datagramSocketImpl$receiver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
        return ((DatagramSocketImpl$receiver$1) create(e88Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e88 e88Var;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                b.b(obj);
                e88Var = (e88) this.L$0;
            } else if (i2 == 1) {
                fb9 fb9Var = (fb9) this.L$1;
                e88 e88Var2 = (e88) this.L$0;
                b.b(obj);
                this.L$0 = e88Var2;
                this.L$1 = null;
                this.label = 2;
                if (fb9Var.x(obj, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                e88Var = e88Var2;
            } else {
                if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e88Var = (e88) this.L$0;
                b.b(obj);
            }
            b88 b88Var = (b88) e88Var;
            b88Var.getClass();
            DatagramSocketImpl datagramSocketImpl = this.this$0;
            this.L$0 = e88Var;
            this.L$1 = b88Var;
            this.label = 1;
            DatagramSocketImpl.m(datagramSocketImpl);
            throw null;
        } catch (ClosedChannelException | IOException unused) {
            return Unit.a;
        }
    }
}

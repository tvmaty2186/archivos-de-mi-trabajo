package io.ktor.network.sockets;

import defpackage.aa9;
import defpackage.at0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.network.sockets.DatagramSendChannel$send$2$1", f = "DatagramSendChannel.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {113, 126}, m = "invokeSuspend", n = {"writeWithPool", "buffer$iv", "head$iv$iv", "bb$iv", "buffer", "$this$useInstance$iv", "instance$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"})
final class DatagramSendChannel$send$2$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Datagram $element;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ DatagramSendChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramSendChannel$send$2$1(Datagram datagram, DatagramSendChannel datagramSendChannel, Continuation<? super DatagramSendChannel$send$2$1> continuation) {
        super(2, continuation);
        this.$element = datagram;
        this.this$0 = datagramSendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DatagramSendChannel$send$2$1(this.$element, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DatagramSendChannel$send$2$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        ?? r0 = this.label;
        if (r0 == 0) {
            b.b(obj);
            throw null;
        }
        try {
            if (r0 == 1) {
                ByteBuffer byteBuffer = (ByteBuffer) this.L$4;
                ByteBuffer byteBuffer2 = (ByteBuffer) this.L$3;
                aa9 aa9Var = (aa9) this.L$2;
                at0 at0Var = (at0) this.L$1;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.L$0;
                b.b(obj);
                byteBuffer.position(byteBuffer.limit());
                int iPosition = byteBuffer2.position();
                if (iPosition != 0) {
                    if (iPosition < 0) {
                        j2b.h("Returned negative read bytes count");
                        return null;
                    }
                    if (iPosition > aa9Var.b()) {
                        j2b.h("Returned too many bytes");
                        return null;
                    }
                    at0Var.skip(iPosition);
                }
                if (ref$BooleanRef.element) {
                    throw null;
                }
            } else {
                if (r0 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Object obj2 = this.L$1;
                ObjectPool objectPool = (ObjectPool) this.L$0;
                b.b(obj);
                Unit unit = Unit.a;
                objectPool.L(obj2);
            }
            return Unit.a;
        } catch (Throwable th) {
            L(r0);
            throw th;
        }
    }
}

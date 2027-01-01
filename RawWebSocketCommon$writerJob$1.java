package io.ktor.websocket;

import defpackage.e94;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import io.ktor.util.cio.ChannelWriteException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommon$writerJob$1", f = "RawWebSocketCommon.kt", i = {1, 2}, l = {62, 64, 65, 84, 84, 84, 84}, m = "invokeSuspend", n = {"message", "message"}, s = {"L$0", "L$0"})
final class RawWebSocketCommon$writerJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RawWebSocketCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawWebSocketCommon$writerJob$1(RawWebSocketCommon rawWebSocketCommon, Continuation<? super RawWebSocketCommon$writerJob$1> continuation) {
        super(2, continuation);
        this.this$0 = rawWebSocketCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RawWebSocketCommon$writerJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RawWebSocketCommon$writerJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (this.label) {
                        case 0:
                            b.b(obj);
                            this.this$0.getClass();
                            this.L$0 = null;
                            this.label = 1;
                            throw null;
                        case 1:
                            b.b(obj);
                            if (!(obj instanceof Frame)) {
                                if (obj instanceof RawWebSocketCommon.FlushRequest) {
                                    throw null;
                                }
                                throw new IllegalArgumentException("unknown message " + obj);
                            }
                            this.this$0.getClass();
                            this.this$0.getClass();
                            this.L$0 = obj;
                            this.label = 2;
                            if (RawWebSocketCommonKt.b((Frame) obj, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.this$0.getClass();
                            this.L$0 = obj;
                            this.label = 3;
                            throw null;
                        case 2:
                            Object obj2 = this.L$0;
                            b.b(obj);
                            obj = obj2;
                            this.this$0.getClass();
                            this.L$0 = obj;
                            this.label = 3;
                            throw null;
                        case 3:
                            Object obj3 = this.L$0;
                            b.b(obj);
                            if (obj3 instanceof Frame.Close) {
                                this.this$0.getClass();
                                throw null;
                            }
                            this.this$0.getClass();
                            this.L$0 = null;
                            this.label = 1;
                            throw null;
                        case 4:
                        case 5:
                        case 6:
                            b.b(obj);
                            this.this$0.getClass();
                            throw null;
                        case 7:
                            Throwable th = (Throwable) this.L$0;
                            b.b(obj);
                            throw th;
                        default:
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (ChannelWriteException e) {
                    this.this$0.getClass();
                    e94.a("Failed to write to WebSocket.", e);
                    throw null;
                }
            } catch (Throwable unused) {
                this.this$0.getClass();
                throw null;
            }
        } catch (Throwable unused2) {
            this.this$0.getClass();
            e94.a("WebSocket closed.", null);
            throw null;
        }
    }
}

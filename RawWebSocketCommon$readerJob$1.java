package io.ktor.websocket;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.io.EOFException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommon$readerJob$1", f = "RawWebSocketCommon.kt", i = {2, 3}, l = {98, 102, 105, 109}, m = "invokeSuspend", n = {"cause", "cause"}, s = {"L$0", "L$0"})
final class RawWebSocketCommon$readerJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RawWebSocketCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawWebSocketCommon$readerJob$1(RawWebSocketCommon rawWebSocketCommon, Continuation<? super RawWebSocketCommon$readerJob$1> continuation) {
        super(2, continuation);
        this.this$0 = rawWebSocketCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RawWebSocketCommon$readerJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RawWebSocketCommon$readerJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0062 A[Catch: ProtocolViolationException -> 0x0039, FrameTooBigException -> 0x003b, all -> 0x007a, ClosedReceiveChannelException -> 0x0080, EOFException -> 0x0086, CancellationException -> 0x008c, TryCatch #4 {all -> 0x007a, blocks: (B:16:0x0035, B:24:0x0044, B:27:0x0058, B:29:0x0062, B:33:0x0070, B:32:0x006a, B:34:0x0072, B:35:0x0079, B:21:0x003d), top: B:50:0x000b, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a A[Catch: ProtocolViolationException -> 0x0039, FrameTooBigException -> 0x003b, all -> 0x007a, ClosedReceiveChannelException -> 0x0080, EOFException -> 0x0086, CancellationException -> 0x008c, TryCatch #4 {all -> 0x007a, blocks: (B:16:0x0035, B:24:0x0044, B:27:0x0058, B:29:0x0062, B:33:0x0070, B:32:0x006a, B:34:0x0072, B:35:0x0079, B:21:0x003d), top: B:50:0x000b, outer: #3 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Frame frame;
        int opcode;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            try {
                try {
                    try {
                        if (i2 != 0) {
                            if (i2 == 1) {
                                b.b(obj);
                            } else {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        b.b(obj);
                                        this.this$0.getClass();
                                        throw null;
                                    }
                                    if (i2 != 4) {
                                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    b.b(obj);
                                    this.this$0.getClass();
                                    throw null;
                                }
                                b.b(obj);
                            }
                            frame = (Frame) obj;
                            if (!frame.b.getControlFrame()) {
                                RawWebSocketCommon rawWebSocketCommon = this.this$0;
                                if (frame.a) {
                                    opcode = 0;
                                } else {
                                    opcode = frame.b.getOpcode();
                                }
                                rawWebSocketCommon.b = opcode;
                            }
                            this.this$0.getClass();
                            this.label = 2;
                            throw null;
                        }
                        b.b(obj);
                        this.this$0.getClass();
                        RawWebSocketCommon rawWebSocketCommon2 = this.this$0;
                        long j = rawWebSocketCommon2.a;
                        int i3 = rawWebSocketCommon2.b;
                        this.label = 1;
                        obj = RawWebSocketCommonKt.a(j, i3, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        frame = (Frame) obj;
                        if (!frame.b.getControlFrame()) {
                            RawWebSocketCommon rawWebSocketCommon3 = this.this$0;
                            if (frame.a) {
                                opcode = 0;
                            } else {
                                opcode = frame.b.getOpcode();
                            }
                            rawWebSocketCommon3.b = opcode;
                        }
                        this.this$0.getClass();
                        this.label = 2;
                        throw null;
                    } catch (Throwable unused) {
                        this.this$0.getClass();
                        throw null;
                    }
                } catch (FrameTooBigException e) {
                    this.this$0.getClass();
                    new Frame.Close(new CloseReason(CloseReason.Codes.TOO_BIG, e.getMessage()));
                    this.L$0 = e;
                    this.label = 3;
                    throw null;
                } catch (ClosedReceiveChannelException unused2) {
                    this.this$0.getClass();
                    throw null;
                }
            } catch (ProtocolViolationException e2) {
                this.this$0.getClass();
                new Frame.Close(new CloseReason(CloseReason.Codes.PROTOCOL_ERROR, e2.getMessage()));
                this.L$0 = e2;
                this.label = 4;
                throw null;
            } catch (EOFException unused3) {
                this.this$0.getClass();
                throw null;
            } catch (CancellationException unused4) {
                this.this$0.getClass();
                throw null;
            }
        } catch (Throwable unused5) {
            this.this$0.getClass();
            throw null;
        }
    }
}

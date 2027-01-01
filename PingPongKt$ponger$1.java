package io.ktor.websocket;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.fb9;
import defpackage.m41;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.websocket.PingPongKt$ponger$1", f = "PingPong.kt", i = {0, 1}, l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 33}, m = "invokeSuspend", n = {"$this$consume$iv$iv", "$this$consume$iv$iv"}, s = {"L$1", "L$1"})
final class PingPongKt$ponger$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ m41 $channel;
    final /* synthetic */ fb9 $outgoing;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PingPongKt$ponger$1(m41 m41Var, fb9 fb9Var, Continuation<? super PingPongKt$ponger$1> continuation) {
        super(2, continuation);
        this.$channel = m41Var;
        this.$outgoing = fb9Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PingPongKt$ponger$1(this.$channel, this.$outgoing, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PingPongKt$ponger$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001b, B:19:0x0043, B:23:0x0055, B:25:0x005d, B:28:0x0082, B:14:0x0034, B:18:0x003f), top: B:38:0x0009, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001b, B:19:0x0043, B:23:0x0055, B:25:0x005d, B:28:0x0082, B:14:0x0034, B:18:0x003f), top: B:38:0x0009, outer: #2 }] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        if (r6.x(r7, r10) == r0) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007f -> B:8:0x001e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L38
            if (r1 == r4) goto L28
            if (r1 != r3) goto L22
            java.lang.Object r1 = r10.L$2
            et0 r1 = (defpackage.et0) r1
            java.lang.Object r5 = r10.L$1
            m41 r5 = (defpackage.m41) r5
            java.lang.Object r6 = r10.L$0
            fb9 r6 = (defpackage.fb9) r6
            kotlin.b.b(r11)     // Catch: java.lang.Throwable -> L20
        L1e:
            r11 = r6
            goto L43
        L20:
            r10 = move-exception
            goto L88
        L22:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            return r2
        L28:
            java.lang.Object r1 = r10.L$2
            et0 r1 = (defpackage.et0) r1
            java.lang.Object r5 = r10.L$1
            m41 r5 = (defpackage.m41) r5
            java.lang.Object r6 = r10.L$0
            fb9 r6 = (defpackage.fb9) r6
            kotlin.b.b(r11)     // Catch: java.lang.Throwable -> L20
            goto L55
        L38:
            kotlin.b.b(r11)
            m41 r5 = r10.$channel     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
            fb9 r11 = r10.$outgoing     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
            et0 r1 = r5.iterator()     // Catch: java.lang.Throwable -> L20
        L43:
            r10.L$0 = r11     // Catch: java.lang.Throwable -> L20
            r10.L$1 = r5     // Catch: java.lang.Throwable -> L20
            r10.L$2 = r1     // Catch: java.lang.Throwable -> L20
            r10.label = r4     // Catch: java.lang.Throwable -> L20
            java.lang.Object r6 = r1.b(r10)     // Catch: java.lang.Throwable -> L20
            if (r6 != r0) goto L52
            goto L81
        L52:
            r9 = r6
            r6 = r11
            r11 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L20
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L20
            if (r11 == 0) goto L82
            java.lang.Object r11 = r1.d()     // Catch: java.lang.Throwable -> L20
            io.ktor.websocket.Frame$Ping r11 = (io.ktor.websocket.Frame.Ping) r11     // Catch: java.lang.Throwable -> L20
            cz5 r7 = io.ktor.websocket.DefaultWebSocketSessionKt.a     // Catch: java.lang.Throwable -> L20
            java.lang.String r8 = "Received ping message, sending pong message"
            r7.trace(r8)     // Catch: java.lang.Throwable -> L20
            io.ktor.websocket.Frame$Pong r7 = new io.ktor.websocket.Frame$Pong     // Catch: java.lang.Throwable -> L20
            byte[] r11 = r11.c     // Catch: java.lang.Throwable -> L20
            io.ktor.websocket.NonDisposableHandle r8 = io.ktor.websocket.NonDisposableHandle.a     // Catch: java.lang.Throwable -> L20
            r7.<init>(r11, r8)     // Catch: java.lang.Throwable -> L20
            r10.L$0 = r6     // Catch: java.lang.Throwable -> L20
            r10.L$1 = r5     // Catch: java.lang.Throwable -> L20
            r10.L$2 = r1     // Catch: java.lang.Throwable -> L20
            r10.label = r3     // Catch: java.lang.Throwable -> L20
            java.lang.Object r11 = r6.x(r7, r10)     // Catch: java.lang.Throwable -> L20
            if (r11 != r0) goto L1e
        L81:
            return r0
        L82:
            kotlin.Unit r10 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L20
            r5.h(r2)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
            goto L8e
        L88:
            throw r10     // Catch: java.lang.Throwable -> L89
        L89:
            r11 = move-exception
            defpackage.xz8.e(r5, r10)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
            throw r11     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
        L8e:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$ponger$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

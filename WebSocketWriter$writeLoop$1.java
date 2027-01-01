package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.websocket.WebSocketWriter", f = "WebSocketWriter.kt", i = {0, 1}, l = {50, 52, 67, 67, 67, 67}, m = "writeLoop", n = {"buffer", "buffer"}, s = {"L$0", "L$0"})
final class WebSocketWriter$writeLoop$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebSocketWriter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketWriter$writeLoop$1(WebSocketWriter webSocketWriter, Continuation<? super WebSocketWriter$writeLoop$1> continuation) {
        super(continuation);
        this.this$0 = webSocketWriter;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[Catch: ChannelWriteException -> 0x004a, all -> 0x00b4, PHI: r0 r2 r5
      0x0057: PHI (r0v3 java.lang.Object) = (r0v2 java.lang.Object), (r0v12 java.lang.Object) binds: [B:20:0x0054, B:35:0x0096] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r2v4 et0) = (r2v3 et0), (r2v5 et0) binds: [B:20:0x0054, B:35:0x0096] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r5v2 java.nio.ByteBuffer) = (r5v1 java.nio.ByteBuffer), (r5v3 java.nio.ByteBuffer) binds: [B:20:0x0054, B:35:0x0096] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {ChannelWriteException -> 0x004a, all -> 0x00b4, blocks: (B:15:0x0046, B:28:0x0075, B:34:0x008b, B:21:0x0057, B:23:0x005f, B:25:0x0067, B:31:0x007e, B:33:0x0082, B:37:0x0099, B:38:0x00af, B:20:0x0054), top: B:49:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005f A[Catch: ChannelWriteException -> 0x004a, all -> 0x00b4, TryCatch #3 {ChannelWriteException -> 0x004a, all -> 0x00b4, blocks: (B:15:0x0046, B:28:0x0075, B:34:0x008b, B:21:0x0057, B:23:0x005f, B:25:0x0067, B:31:0x007e, B:33:0x0082, B:37:0x0099, B:38:0x00af, B:20:0x0054), top: B:49:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007e A[Catch: ChannelWriteException -> 0x004a, all -> 0x00b4, TryCatch #3 {ChannelWriteException -> 0x004a, all -> 0x00b4, blocks: (B:15:0x0046, B:28:0x0075, B:34:0x008b, B:21:0x0057, B:23:0x005f, B:25:0x0067, B:31:0x007e, B:33:0x0082, B:37:0x0099, B:38:0x00af, B:20:0x0054), top: B:49:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0082 A[Catch: ChannelWriteException -> 0x004a, all -> 0x00b4, TryCatch #3 {ChannelWriteException -> 0x004a, all -> 0x00b4, blocks: (B:15:0x0046, B:28:0x0075, B:34:0x008b, B:21:0x0057, B:23:0x005f, B:25:0x0067, B:31:0x007e, B:33:0x0082, B:37:0x0099, B:38:0x00af, B:20:0x0054), top: B:49:0x0029 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:28:0x0075). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:34:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter$writeLoop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

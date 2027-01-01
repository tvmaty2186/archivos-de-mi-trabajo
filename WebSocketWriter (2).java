package io.ktor.websocket;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/websocket/WebSocketWriter;", "Lws1;", "FlushRequest", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSocketWriter implements ws1 {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/WebSocketWriter$FlushRequest;", "", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FlushRequest {
        public final boolean a() {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Boolean a(ContinuationImpl continuationImpl) {
        WebSocketWriter$drainQueueAndSerialize$1 webSocketWriter$drainQueueAndSerialize$1;
        if (continuationImpl instanceof WebSocketWriter$drainQueueAndSerialize$1) {
            webSocketWriter$drainQueueAndSerialize$1 = (WebSocketWriter$drainQueueAndSerialize$1) continuationImpl;
            int i2 = webSocketWriter$drainQueueAndSerialize$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                webSocketWriter$drainQueueAndSerialize$1.label = i2 - Integer.MIN_VALUE;
            } else {
                webSocketWriter$drainQueueAndSerialize$1 = new WebSocketWriter$drainQueueAndSerialize$1(this, continuationImpl);
            }
        } else {
            webSocketWriter$drainQueueAndSerialize$1 = new WebSocketWriter$drainQueueAndSerialize$1(this, continuationImpl);
        }
        Object obj = webSocketWriter$drainQueueAndSerialize$1.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = webSocketWriter$drainQueueAndSerialize$1.label;
        if (i3 == 0) {
            b.b(obj);
            new Ref$ObjectRef();
            throw null;
        }
        if (i3 == 1) {
            b.b(obj);
            throw null;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = webSocketWriter$drainQueueAndSerialize$1.I$0;
            Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) webSocketWriter$drainQueueAndSerialize$1.L$0;
            b.b(obj);
            FlushRequest flushRequest = (FlushRequest) ref$ObjectRef.element;
            if (flushRequest != null) {
                Boxing.boxBoolean(flushRequest.a());
            }
            return Boxing.boxBoolean(i4 != 0);
        }
        int i5 = webSocketWriter$drainQueueAndSerialize$1.I$0;
        FlushRequest flushRequest2 = (FlushRequest) webSocketWriter$drainQueueAndSerialize$1.L$2;
        Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) webSocketWriter$drainQueueAndSerialize$1.L$1;
        ByteBuffer byteBuffer = (ByteBuffer) webSocketWriter$drainQueueAndSerialize$1.L$0;
        b.b(obj);
        flushRequest2.a();
        ref$ObjectRef2.element = null;
        if (i5 == 0 || !byteBuffer.hasRemaining()) {
            byteBuffer.compact();
            if ((ref$ObjectRef2.element == 0 && i5 == 0) || i5 == 0) {
                throw null;
            }
            throw null;
        }
        webSocketWriter$drainQueueAndSerialize$1.L$0 = byteBuffer;
        webSocketWriter$drainQueueAndSerialize$1.L$1 = ref$ObjectRef2;
        webSocketWriter$drainQueueAndSerialize$1.L$2 = null;
        webSocketWriter$drainQueueAndSerialize$1.I$0 = i5;
        webSocketWriter$drainQueueAndSerialize$1.label = 1;
        ByteWriteChannelOperations_jvmKt.a(null, byteBuffer, webSocketWriter$drainQueueAndSerialize$1);
        throw null;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getC() {
        return null;
    }
}

package io.ktor.websocket;

import defpackage.fb9;
import defpackage.j2b;
import defpackage.m41;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/websocket/RawWebSocketCommon;", "Lio/ktor/websocket/WebSocketSession;", "FlushRequest", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RawWebSocketCommon implements WebSocketSession {
    public long a;
    public int b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/RawWebSocketCommon$FlushRequest;", "", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FlushRequest {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.websocket.WebSocketSession
    public final Object c(Continuation continuation) {
        RawWebSocketCommon$flush$1 rawWebSocketCommon$flush$1;
        FlushRequest flushRequest;
        if (continuation instanceof RawWebSocketCommon$flush$1) {
            rawWebSocketCommon$flush$1 = (RawWebSocketCommon$flush$1) continuation;
            int i2 = rawWebSocketCommon$flush$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rawWebSocketCommon$flush$1.label = i2 - Integer.MIN_VALUE;
            } else {
                rawWebSocketCommon$flush$1 = new RawWebSocketCommon$flush$1(this, continuation);
            }
        } else {
            rawWebSocketCommon$flush$1 = new RawWebSocketCommon$flush$1(this, continuation);
        }
        Object obj = rawWebSocketCommon$flush$1.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = rawWebSocketCommon$flush$1.label;
        if (i3 == 0) {
            b.b(obj);
            throw null;
        }
        if (i3 == 1) {
            FlushRequest flushRequest2 = (FlushRequest) rawWebSocketCommon$flush$1.L$1;
            FlushRequest flushRequest3 = (FlushRequest) rawWebSocketCommon$flush$1.L$0;
            try {
                b.b(obj);
                flushRequest = flushRequest3;
            } catch (ClosedSendChannelException unused) {
                flushRequest2.getClass();
                throw null;
            } catch (Throwable unused2) {
                flushRequest2.getClass();
                throw null;
            }
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    b.b(obj);
                    return Unit.a;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            flushRequest = (FlushRequest) rawWebSocketCommon$flush$1.L$0;
            b.b(obj);
        }
        rawWebSocketCommon$flush$1.L$0 = null;
        rawWebSocketCommon$flush$1.L$1 = null;
        rawWebSocketCommon$flush$1.label = 3;
        flushRequest.getClass();
        throw null;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final m41 d() {
        return null;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getC() {
        return null;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final void h0(long j) {
        this.a = j;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final fb9 n() {
        return null;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object n0(Frame.Close close, Continuation continuation) {
        throw null;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getA() {
        return this.a;
    }
}

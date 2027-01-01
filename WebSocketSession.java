package io.ktor.websocket;

import defpackage.fb9;
import defpackage.m41;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/WebSocketSession;", "Lws1;", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebSocketSession extends ws1 {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Object c(Continuation continuation);

    m41 d();

    void h0(long j);

    fb9 n();

    Object n0(Frame.Close close, Continuation continuation);

    long s();
}

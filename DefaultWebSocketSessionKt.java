package io.ktor.websocket;

import defpackage.cz5;
import defpackage.fz5;
import defpackage.ss1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-websockets"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DefaultWebSocketSessionKt {
    public static final cz5 a;
    public static final ss1 b;
    public static final ss1 c;
    public static final CloseReason d;

    static {
        cz5 cz5VarB = fz5.b("io.ktor.websocket.WebSocket");
        cz5VarB.getClass();
        a = cz5VarB;
        b = new ss1("ws-incoming-processor");
        c = new ss1("ws-outgoing-processor");
        d = new CloseReason(CloseReason.Codes.NORMAL, "OK");
    }
}

package io.ktor.websocket;

import defpackage.c81;
import defpackage.ema;
import defpackage.wq8;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/websocket/WebSocketDeflateExtension;", "Lio/ktor/websocket/WebSocketExtension;", "Lio/ktor/websocket/WebSocketDeflateExtension$Config;", "Config", "Companion", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSocketDeflateExtension implements WebSocketExtension<Config> {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/WebSocketDeflateExtension$Config;", "", "<init>", "()V", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Config {
    }

    static {
        ema emaVarC;
        new Companion(0);
        c81 c81VarA = wq8.a(WebSocketDeflateExtension.class);
        try {
            emaVarC = wq8.c(WebSocketDeflateExtension.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        new AttributeKey("WebsocketDeflateExtension", new TypeInfo(c81VarA, emaVarC));
    }

    @Override // io.ktor.websocket.WebSocketExtension
    public final Frame a(Frame frame) {
        frame.getClass();
        if ((frame instanceof Frame.Text) || (frame instanceof Frame.Binary)) {
            throw null;
        }
        return frame;
    }

    @Override // io.ktor.websocket.WebSocketExtension
    public final Frame b(Frame frame) {
        frame.getClass();
        if (frame.e) {
            boolean z = frame instanceof Frame.Text;
        }
        throw null;
    }

    @Override // io.ktor.websocket.WebSocketExtension
    public final void c(List list) {
        Object next;
        list.getClass();
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b(((WebSocketExtensionHeader) next).a, "permessage-deflate"));
        if (((WebSocketExtensionHeader) next) != null) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/websocket/WebSocketDeflateExtension$Companion;", "Lio/ktor/websocket/WebSocketExtensionFactory;", "Lio/ktor/websocket/WebSocketDeflateExtension$Config;", "Lio/ktor/websocket/WebSocketDeflateExtension;", "<init>", "()V", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements WebSocketExtensionFactory<Config, WebSocketDeflateExtension> {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}

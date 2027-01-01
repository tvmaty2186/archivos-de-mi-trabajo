package io.ktor.client.plugins.websocket;

import defpackage.c81;
import defpackage.cz5;
import defpackage.ema;
import defpackage.fz5;
import defpackage.wq8;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.WebSocketExtension;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebSocketsKt {
    public static final AttributeKey a;
    public static final cz5 b;

    static {
        ema emaVarD;
        c81 c81VarA = wq8.a(List.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            emaVarD = wq8.d(List.class, companion.invariant(wq8.d(WebSocketExtension.class, companion.getSTAR())));
        } catch (Throwable unused) {
            emaVarD = null;
        }
        a = new AttributeKey("Websocket extensions", new TypeInfo(c81VarA, emaVarD));
        cz5 cz5VarB = fz5.b("io.ktor.client.plugins.websocket.WebSockets");
        cz5VarB.getClass();
        b = cz5VarB;
    }
}

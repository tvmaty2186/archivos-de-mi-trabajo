package io.ktor.client.engine;

import defpackage.c81;
import defpackage.ema;
import defpackage.ss1;
import defpackage.wq8;
import io.ktor.client.HttpClientConfig;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpClientEngineKt {
    public static final ss1 a = new ss1("call-context");
    public static final AttributeKey b;

    static {
        ema emaVarD;
        c81 c81VarA = wq8.a(HttpClientConfig.class);
        try {
            emaVarD = wq8.d(HttpClientConfig.class, KTypeProjection.INSTANCE.getSTAR());
        } catch (Throwable unused) {
            emaVarD = null;
        }
        b = new AttributeKey("client-config", new TypeInfo(c81VarA, emaVarD));
    }
}

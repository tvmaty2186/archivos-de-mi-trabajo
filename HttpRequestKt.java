package io.ktor.client.request;

import defpackage.c81;
import defpackage.ema;
import defpackage.wq8;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpRequestKt {
    public static final AttributeKey a;

    static {
        ema emaVarC;
        c81 c81VarA = wq8.a(ResponseAdapter.class);
        try {
            emaVarC = wq8.c(ResponseAdapter.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        a = new AttributeKey("ResponseAdapterAttributeKey", new TypeInfo(c81VarA, emaVarC));
    }
}

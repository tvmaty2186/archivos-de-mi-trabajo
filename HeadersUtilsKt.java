package io.ktor.client.utils;

import defpackage.c81;
import defpackage.ema;
import defpackage.wq8;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HeadersUtilsKt {
    static {
        ema emaVarB;
        c81 c81VarA = wq8.a(List.class);
        try {
            emaVarB = wq8.b(wq8.d(List.class, KTypeProjection.INSTANCE.invariant(wq8.c(String.class))));
        } catch (Throwable unused) {
            emaVarB = null;
        }
        new AttributeKey("DecompressionListAttribute", new TypeInfo(c81VarA, emaVarB));
    }
}

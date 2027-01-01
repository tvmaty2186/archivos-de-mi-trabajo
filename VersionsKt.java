package io.ktor.http.content;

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
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VersionsKt {
    static {
        ema emaVarD;
        c81 c81VarA = wq8.a(List.class);
        try {
            emaVarD = wq8.d(List.class, KTypeProjection.INSTANCE.invariant(wq8.c(Version.class)));
        } catch (Throwable unused) {
            emaVarD = null;
        }
        new AttributeKey("VersionList", new TypeInfo(c81VarA, emaVarD));
    }
}

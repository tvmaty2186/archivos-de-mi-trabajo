package io.ktor.client.plugins.cache;

import defpackage.cz5;
import defpackage.fz5;
import defpackage.wd0;
import io.ktor.http.content.OutgoingContent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpCacheKt {
    public static final cz5 a;

    static {
        cz5 cz5VarB = fz5.b("io.ktor.client.plugins.HttpCache");
        cz5VarB.getClass();
        a = cz5VarB;
    }

    public static final wd0 a(OutgoingContent outgoingContent, Function1 function1, Function1 function2) {
        outgoingContent.getClass();
        return new wd0(outgoingContent, 9, function1, function2);
    }
}

package io.ktor.client.request;

import io.ktor.http.HttpMessageBuilder;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UtilsKt {
    public static final void a(HttpMessageBuilder httpMessageBuilder, String str, Object obj) {
        httpMessageBuilder.getClass();
        str.getClass();
        if (obj != null) {
            httpMessageBuilder.getHeaders().d(str, obj.toString());
        }
    }
}

package io.ktor.http;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpMessagePropertiesKt {
    public static final List a(HttpMessage httpMessage) {
        List listA;
        httpMessage.getClass();
        Headers f3294h = httpMessage.getE();
        HttpHeaders.a.getClass();
        String str = f3294h.get(HttpHeaders.e);
        return (str == null || (listA = HttpHeaderValueParserKt.a(str)) == null) ? EmptyList.INSTANCE : listA;
    }

    public static final Long b(HttpMessage httpMessage) {
        httpMessage.getClass();
        Headers f3294h = httpMessage.getE();
        HttpHeaders.a.getClass();
        String str = f3294h.get(HttpHeaders.f3300i);
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    public static final ContentType c(HttpMessageBuilder httpMessageBuilder) {
        httpMessageBuilder.getClass();
        HeadersBuilder c = httpMessageBuilder.getC();
        HttpHeaders.a.getClass();
        String strG = c.g(HttpHeaders.k);
        if (strG == null) {
            return null;
        }
        ContentType.f.getClass();
        return ContentType.Companion.a(strG);
    }

    public static final void d(HttpMessageBuilder httpMessageBuilder, ContentType contentType) {
        httpMessageBuilder.getClass();
        contentType.getClass();
        HeadersBuilder c = httpMessageBuilder.getC();
        HttpHeaders.a.getClass();
        c.h(HttpHeaders.k, contentType.toString());
    }
}

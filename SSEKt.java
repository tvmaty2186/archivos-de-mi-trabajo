package io.ktor.client.plugins.sse;

import defpackage.c81;
import defpackage.cz5;
import defpackage.ema;
import defpackage.fz5;
import defpackage.wq8;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.BadContentTypeFormatException;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SSEKt {
    public static final cz5 a;
    public static final ClientPlugin b;
    public static final AttributeKey c;
    public static final AttributeKey d;

    static {
        ema emaVarC;
        cz5 cz5VarB = fz5.b("io.ktor.client.plugins.sse.SSE");
        cz5VarB.getClass();
        a = cz5VarB;
        b = CreatePluginUtilsKt.a("SSE", SSEKt$SSE$1.INSTANCE, new a());
        c81 c81VarA = wq8.a(HttpClient.class);
        ema emaVarC2 = null;
        try {
            emaVarC = wq8.c(HttpClient.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        c = new AttributeKey("SSEClientForReconnection", new TypeInfo(c81VarA, emaVarC));
        c81 c81VarA2 = wq8.a(Boolean.class);
        try {
            emaVarC2 = wq8.c(Boolean.TYPE);
        } catch (Throwable unused2) {
        }
        d = new AttributeKey("SSEReconnectionRequestAttr", new TypeInfo(c81VarA2, emaVarC2));
    }

    public static final void a(HttpResponse httpResponse) throws BadContentTypeFormatException {
        ContentType contentTypeA;
        HttpStatusCode a2 = httpResponse.getC();
        Headers e = httpResponse.getE();
        HttpHeaders.a.getClass();
        String str = e.get(HttpHeaders.k);
        ContentType contentType = null;
        if (str != null) {
            ContentType.f.getClass();
            contentTypeA = ContentType.Companion.a(str);
        } else {
            contentTypeA = null;
        }
        HttpStatusCode.c.getClass();
        if (Intrinsics.b(a2, HttpStatusCode.f)) {
            cz5 cz5Var = a;
            if (LoggerJvmKt.a(cz5Var)) {
                cz5Var.trace("Receive status code NoContent for SSE request to " + httpResponse.getA().e().getB());
                return;
            }
            return;
        }
        HttpStatusCode httpStatusCode = HttpStatusCode.e;
        if (!Intrinsics.b(a2, httpStatusCode)) {
            throw new SSEClientException(httpResponse, null, "Expected status code " + httpStatusCode.a + " but was " + a2.a, 2, null);
        }
        if (contentTypeA != null) {
            contentType = contentTypeA.b.isEmpty() ? contentTypeA : new ContentType(contentTypeA.d, contentTypeA.e);
        }
        ContentType.Text.a.getClass();
        ContentType contentType2 = ContentType.Text.c;
        if (Intrinsics.b(contentType, contentType2)) {
            return;
        }
        throw new SSEClientException(httpResponse, null, "Expected Content-Type " + contentType2 + " but was " + contentTypeA, 2, null);
    }
}

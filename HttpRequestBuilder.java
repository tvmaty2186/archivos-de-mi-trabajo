package io.ktor.client.request;

import defpackage.gx8;
import defpackage.j2a;
import defpackage.qy3;
import defpackage.rv;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.utils.EmptyContent;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.StringValuesKt;
import io.ktor.util.reflect.TypeInfo;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/http/HttpMessageBuilder;", "<init>", "()V", "Companion", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpRequestBuilder implements HttpMessageBuilder {
    public static final /* synthetic */ int g = 0;
    public final URLBuilder a = new URLBuilder(0);
    public HttpMethod b;
    public final HeadersBuilder c;
    public Object d;
    public j2a e;
    public final Attributes f;

    static {
        new Companion(0);
    }

    public HttpRequestBuilder() {
        HttpMethod.b.getClass();
        this.b = HttpMethod.c;
        this.c = new HeadersBuilder(true);
        this.d = EmptyContent.a;
        this.e = rv.b();
        this.f = AttributesJvmKt.a();
    }

    public final HttpRequestData a() {
        Url urlB = this.a.b();
        HttpMethod httpMethod = this.b;
        HeadersImpl headersImplK = this.c.k();
        Object obj = this.d;
        OutgoingContent outgoingContent = obj instanceof OutgoingContent ? (OutgoingContent) obj : null;
        if (outgoingContent != null) {
            return new HttpRequestData(urlB, httpMethod, headersImplK, outgoingContent, this.e, this.f);
        }
        gx8.g(this.d, "No request transformation found: ");
        return null;
    }

    public final void b(TypeInfo typeInfo) {
        Attributes attributes = this.f;
        if (typeInfo != null) {
            attributes.a(RequestBodyKt.a, typeInfo);
        } else {
            attributes.c(RequestBodyKt.a);
        }
    }

    public final void c(HttpClientEngineCapability httpClientEngineCapability, Object obj) {
        httpClientEngineCapability.getClass();
        obj.getClass();
        ((Map) this.f.g(HttpClientEngineCapabilityKt.a, new qy3(28))).put(httpClientEngineCapability, obj);
    }

    public final void d(HttpMethod httpMethod) {
        httpMethod.getClass();
        this.b = httpMethod;
    }

    public final void e(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        this.b = httpRequestBuilder.b;
        this.d = httpRequestBuilder.d;
        Attributes attributes = httpRequestBuilder.f;
        b((TypeInfo) attributes.e(RequestBodyKt.a));
        URLBuilder uRLBuilder = httpRequestBuilder.a;
        URLBuilder uRLBuilder2 = this.a;
        URLUtilsKt.b(uRLBuilder2, uRLBuilder);
        uRLBuilder2.d(uRLBuilder2.f3303h);
        StringValuesKt.a(this.c, httpRequestBuilder.c);
        Attributes attributes2 = this.f;
        attributes2.getClass();
        attributes.getClass();
        for (AttributeKey attributeKey : attributes.b()) {
            attributeKey.getClass();
            attributes2.a(attributeKey, attributes.f(attributeKey));
        }
    }

    @Override // io.ktor.http.HttpMessageBuilder
    /* JADX INFO: renamed from: getHeaders, reason: from getter */
    public final HeadersBuilder getC() {
        return this.c;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/request/HttpRequestBuilder$Companion;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}

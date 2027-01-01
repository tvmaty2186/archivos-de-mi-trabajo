package io.ktor.client.call;

import defpackage.c81;
import defpackage.ema;
import defpackage.wq8;
import defpackage.ws1;
import io.ktor.client.HttpClient;
import io.ktor.client.request.DefaultHttpRequest;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.statement.DefaultHttpResponse;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/call/HttpClientCall;", "Lws1;", "Companion", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class HttpClientCall implements ws1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final AttributeKey e;
    public final HttpClient a;
    public HttpRequest b;
    public HttpResponse c;

    @NotNull
    private volatile /* synthetic */ int received;

    static {
        ema emaVarC;
        new Companion(0);
        c81 c81VarA = wq8.a(Object.class);
        try {
            emaVarC = wq8.c(Object.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        e = new AttributeKey("CustomResponse", new TypeInfo(c81VarA, emaVarC));
        d = AtomicIntegerFieldUpdater.newUpdater(HttpClientCall.class, "received");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpClientCall(HttpClient httpClient, HttpRequestData httpRequestData, HttpResponseData httpResponseData) {
        this(httpClient);
        httpClient.getClass();
        httpRequestData.getClass();
        httpResponseData.getClass();
        this.b = new DefaultHttpRequest(this, httpRequestData);
        this.c = new DefaultHttpResponse(this, httpResponseData);
        Attributes attributes = getAttributes();
        AttributeKey attributeKey = e;
        attributes.c(attributeKey);
        Object obj = httpResponseData.e;
        if (obj instanceof ByteReadChannel) {
            return;
        }
        getAttributes().a(attributeKey, obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00af, code lost:
    
        if (r8 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(io.ktor.util.reflect.TypeInfo r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.call.HttpClientCall.a(io.ktor.util.reflect.TypeInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public boolean b() {
        return false;
    }

    public final HttpRequest e() {
        HttpRequest httpRequest = this.b;
        if (httpRequest != null) {
            return httpRequest;
        }
        Intrinsics.h("request");
        throw null;
    }

    public final HttpResponse f() {
        HttpResponse httpResponse = this.c;
        if (httpResponse != null) {
            return httpResponse;
        }
        Intrinsics.h("response");
        throw null;
    }

    public Object g() {
        return f().getG();
    }

    public final Attributes getAttributes() {
        return e().getF();
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return f().getB();
    }

    public final String toString() {
        return "HttpClientCall[" + e().getC() + ", " + f().getC() + ']';
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/client/call/HttpClientCall$Companion;", "", "<init>", "()V", "Lio/ktor/util/AttributeKey;", "CustomResponse", "Lio/ktor/util/AttributeKey;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }

    public HttpClientCall(HttpClient httpClient) {
        httpClient.getClass();
        this.a = httpClient;
        this.received = 0;
    }
}

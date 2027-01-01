package io.ktor.client.plugins.sse;

import defpackage.d33;
import defpackage.ff2;
import defpackage.gr3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.op0;
import defpackage.ss1;
import defpackage.x39;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.sse.ServerSentEvent;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.ClosedByteChannelException;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.c;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/DefaultClientSSESession;", "Lio/ktor/client/plugins/sse/SSESession;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@ff2
public final class DefaultClientSSESession implements SSESession {
    public ByteReadChannel a;
    public final CoroutineContext b;
    public String c;
    public long d;
    public final boolean e;
    public final boolean f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HttpRequestBuilder f3288i;
    public final HttpClient j;
    public final g k;

    public DefaultClientSSESession(SSEClientContent sSEClientContent, ByteReadChannel byteReadChannel) {
        sSEClientContent.getClass();
        byteReadChannel.getClass();
        CoroutineContext coroutineContextPlus = sSEClientContent.f.plus(c.a()).plus(new ss1("DefaultClientSSESession"));
        coroutineContextPlus.getClass();
        this.a = byteReadChannel;
        this.b = coroutineContextPlus;
        this.d = d33.f(sSEClientContent.b);
        this.e = sSEClientContent.c;
        this.f = sSEClientContent.d;
        int i2 = sSEClientContent.e;
        this.g = i2;
        this.f3287h = i2 > 0;
        HttpRequestBuilder httpRequestBuilder = sSEClientContent.g;
        this.f3288i = httpRequestBuilder;
        this.j = (HttpClient) httpRequestBuilder.f.f(SSEKt.c);
        this.k = new g(new j(new x39(new DefaultClientSSESession$_incoming$1(this, null)), new DefaultClientSSESession$_incoming$2(this, null)), new DefaultClientSSESession$_incoming$3(this, null));
        c.f(coroutineContextPlus).r(new op0(this, 24));
    }

    public static final HttpRequestBuilder a(DefaultClientSSESession defaultClientSSESession) {
        defaultClientSSESession.getClass();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.e(defaultClientSSESession.f3288i);
        AttributeKey attributeKey = BuildersKt.a;
        Attributes attributes = httpRequestBuilder.f;
        attributes.c(attributeKey);
        attributes.a(SSEKt.d, Boolean.TRUE);
        String str = defaultClientSSESession.c;
        if (str != null) {
            httpRequestBuilder.c.d("Last-Event-ID", str);
        }
        return httpRequestBuilder;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(DefaultClientSSESession defaultClientSSESession, ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        DefaultClientSSESession$tryParseEvent$1 defaultClientSSESession$tryParseEvent$1;
        defaultClientSSESession.getClass();
        if (continuationImpl instanceof DefaultClientSSESession$tryParseEvent$1) {
            defaultClientSSESession$tryParseEvent$1 = (DefaultClientSSESession$tryParseEvent$1) continuationImpl;
            int i2 = defaultClientSSESession$tryParseEvent$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                defaultClientSSESession$tryParseEvent$1.label = i2 - Integer.MIN_VALUE;
            } else {
                defaultClientSSESession$tryParseEvent$1 = new DefaultClientSSESession$tryParseEvent$1(defaultClientSSESession, continuationImpl);
            }
        } else {
            defaultClientSSESession$tryParseEvent$1 = new DefaultClientSSESession$tryParseEvent$1(defaultClientSSESession, continuationImpl);
        }
        Object objF = defaultClientSSESession$tryParseEvent$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = defaultClientSSESession$tryParseEvent$1.label;
        try {
            if (i3 == 0) {
                b.b(objF);
                defaultClientSSESession$tryParseEvent$1.label = 1;
                objF = defaultClientSSESession.f(byteReadChannel, defaultClientSSESession$tryParseEvent$1);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(objF);
            }
            return (ServerSentEvent) objF;
        } catch (ClosedByteChannelException unused) {
            return null;
        }
    }

    @Override // io.ktor.client.plugins.sse.SSESession
    public final gr3 d() {
        return this.k;
    }

    public final void e() {
        c.c(this.b);
        ByteReadChannelKt.a(this.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:39:0x011a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0124  */
    /* JADX WARN: Code duplicated, block: B:43:0x013d  */
    /* JADX WARN: Code duplicated, block: B:46:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:52:0x015b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0169  */
    /* JADX WARN: Code duplicated, block: B:56:0x017b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0193  */
    /* JADX WARN: Code duplicated, block: B:60:0x0198  */
    /* JADX WARN: Code duplicated, block: B:62:0x019d  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x0211  */
    /* JADX WARN: Code duplicated, block: B:94:0x021b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.Long] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00f3 -> B:30:0x00f7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0211 -> B:91:0x0215). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(io.ktor.utils.io.ByteReadChannel r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession.f(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getB() {
        return this.b;
    }
}

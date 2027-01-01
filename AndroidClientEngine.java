package io.ktor.client.engine.android;

import defpackage.j2b;
import defpackage.m55;
import defpackage.o52;
import defpackage.oz;
import defpackage.qpa;
import defpackage.sk;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.KtorCallContextElement;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.sse.SSECapability;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpMethodKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.OutgoingContentKt;
import io.ktor.util.PlatformUtils;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/engine/android/AndroidClientEngine;", "Lio/ktor/client/engine/HttpClientEngineBase;", "ktor-client-android"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidClientEngine extends HttpClientEngineBase {
    public static final /* synthetic */ int f = 0;
    public final AndroidEngineConfig d;
    public final Set e = oz.Q(new HttpClientEngineCapability[]{HttpTimeoutCapability.a, SSECapability.a});

    public AndroidClientEngine(AndroidEngineConfig androidEngineConfig) {
        this.d = androidEngineConfig;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // io.ktor.client.engine.HttpClientEngine
    public final Object B(HttpRequestData httpRequestData, ContinuationImpl continuationImpl) throws IOException {
        AndroidClientEngine$execute$1 androidClientEngine$execute$1;
        HttpRequestData httpRequestData2;
        Object obj;
        HttpURLConnection httpURLConnection;
        Object obj2;
        String string;
        String string2;
        CoroutineContext coroutineContext;
        HttpURLConnection httpURLConnection2;
        GMTDate gMTDate;
        OutgoingContent outgoingContent;
        HttpRequestData httpRequestData3;
        CoroutineContext coroutineContext2;
        GMTDate gMTDate2;
        OutgoingContent outgoingContent2;
        HttpRequestData httpRequestData4;
        Object objA;
        if (continuationImpl instanceof AndroidClientEngine$execute$1) {
            androidClientEngine$execute$1 = (AndroidClientEngine$execute$1) continuationImpl;
            int i2 = androidClientEngine$execute$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidClientEngine$execute$1.label = i2 - Integer.MIN_VALUE;
            } else {
                androidClientEngine$execute$1 = new AndroidClientEngine$execute$1(this, continuationImpl);
            }
        } else {
            androidClientEngine$execute$1 = new AndroidClientEngine$execute$1(this, continuationImpl);
        }
        Object obj3 = androidClientEngine$execute$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = androidClientEngine$execute$1.label;
        if (i3 == 0) {
            b.b(obj3);
            httpRequestData2 = httpRequestData;
            androidClientEngine$execute$1.L$0 = httpRequestData2;
            androidClientEngine$execute$1.label = 1;
            Set set = UtilsKt.a;
            CoroutineContext.Element element = androidClientEngine$execute$1.getContext().get(KtorCallContextElement.b);
            element.getClass();
            obj = ((KtorCallContextElement) element).a;
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            HttpRequestData httpRequestData5 = (HttpRequestData) androidClientEngine$execute$1.L$0;
            b.b(obj3);
            obj = obj3;
            httpRequestData2 = httpRequestData5;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    b.b(obj3);
                    return obj3;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpURLConnection2 = (HttpURLConnection) androidClientEngine$execute$1.L$4;
            outgoingContent = (OutgoingContent) androidClientEngine$execute$1.L$3;
            gMTDate = (GMTDate) androidClientEngine$execute$1.L$2;
            coroutineContext = (CoroutineContext) androidClientEngine$execute$1.L$1;
            httpRequestData3 = (HttpRequestData) androidClientEngine$execute$1.L$0;
            b.b(obj3);
            obj2 = null;
        }
        httpURLConnection = httpURLConnection2;
        outgoingContent2 = outgoingContent;
        gMTDate2 = gMTDate;
        coroutineContext2 = coroutineContext;
        httpRequestData4 = httpRequestData3;
        sk skVar = new sk(coroutineContext2, httpRequestData4, outgoingContent2, gMTDate2, 0);
        Object obj4 = obj2;
        androidClientEngine$execute$1.L$0 = obj4;
        androidClientEngine$execute$1.L$1 = obj4;
        androidClientEngine$execute$1.L$2 = obj4;
        androidClientEngine$execute$1.L$3 = obj4;
        androidClientEngine$execute$1.L$4 = obj4;
        androidClientEngine$execute$1.label = 3;
        objA = AndroidURLConnectionUtilsKt.a(httpURLConnection, httpRequestData4, skVar, androidClientEngine$execute$1);
        if (objA == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objA;
        CoroutineContext coroutineContext3 = (CoroutineContext) obj;
        GMTDate gMTDateB = DateJvmKt.b(null);
        Url url = httpRequestData2.a;
        HeadersImpl headersImpl = httpRequestData2.c;
        OutgoingContent outgoingContent3 = httpRequestData2.d;
        HttpMethod httpMethod = httpRequestData2.b;
        String string3 = url.getUrlString();
        HttpHeaders.a.getClass();
        String str = HttpHeaders.f3300i;
        String str2 = headersImpl.get(str);
        Long lBoxLong = str2 != null ? Boxing.boxLong(Long.parseLong(str2)) : outgoingContent3.a();
        URL url2 = new URL(string3);
        AndroidEngineConfig androidEngineConfig = this.d;
        androidEngineConfig.getClass();
        URLConnection uRLConnectionOpenConnection = url2.openConnection();
        uRLConnectionOpenConnection.getClass();
        httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout(androidEngineConfig.a);
        httpURLConnection.setReadTimeout(androidEngineConfig.b);
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) httpRequestData2.a(HttpTimeoutCapability.a);
        obj2 = null;
        if (httpTimeoutConfig != null) {
            Long l = httpTimeoutConfig.b;
            if (l != null) {
                httpURLConnection.setConnectTimeout(HttpTimeoutKt.a(l.longValue()));
            }
            Long l2 = httpTimeoutConfig.c;
            if (l2 != null) {
                httpURLConnection.setReadTimeout(HttpTimeoutKt.a(l2.longValue()));
            }
            Long l3 = httpTimeoutConfig.a;
            if (l3 != null) {
                long jLongValue = l3.longValue();
                if (jLongValue != Long.MAX_VALUE && (httpURLConnection.getConnectTimeout() == 0 || httpURLConnection.getConnectTimeout() > jLongValue)) {
                    httpURLConnection.setConnectTimeout(HttpTimeoutKt.a(jLongValue));
                }
            }
        }
        if (httpURLConnection instanceof HttpsURLConnection) {
            androidEngineConfig.c.invoke(httpURLConnection);
        }
        httpURLConnection.setRequestMethod(httpMethod.a);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setInstanceFollowRedirects(false);
        Set set2 = HttpMethodKt.a;
        AndroidClientEngine$execute$lambda$1$$inlined$forEachHeader$1 androidClientEngine$execute$lambda$1$$inlined$forEachHeader$1 = new AndroidClientEngine$execute$lambda$1$$inlined$forEachHeader$1(set2.contains(httpMethod) && OutgoingContentKt.a(outgoingContent3), httpURLConnection);
        Set set3 = UtilsKt.a;
        HeadersBuilder headersBuilder = new HeadersBuilder(true);
        headersBuilder.e(headersImpl);
        headersBuilder.e(outgoingContent3.c());
        Unit unit = Unit.a;
        Long l4 = lBoxLong;
        headersBuilder.k().c(new qpa(androidClientEngine$execute$lambda$1$$inlined$forEachHeader$1, 2));
        String str3 = HttpHeaders.E;
        if (headersImpl.get(str3) == null && outgoingContent3.c().get(str3) == null) {
            PlatformUtils.a.getClass();
            if (!PlatformUtils.b) {
                androidClientEngine$execute$lambda$1$$inlined$forEachHeader$1.invoke(str3, "ktor-client");
            }
        }
        ContentType contentTypeB = outgoingContent3.getB();
        if (contentTypeB == null || (string = contentTypeB.toString()) == null) {
            Headers headersC = outgoingContent3.c();
            String str4 = HttpHeaders.k;
            string = headersC.get(str4);
            if (string == null) {
                string = headersImpl.get(str4);
            }
        }
        Long lA = outgoingContent3.a();
        if ((lA == null || (string2 = lA.toString()) == null) && (string2 = outgoingContent3.c().get(str)) == null) {
            string2 = headersImpl.get(str);
        }
        if (string != null) {
            androidClientEngine$execute$lambda$1$$inlined$forEachHeader$1.invoke(HttpHeaders.k, string);
        }
        if (string2 != null) {
            androidClientEngine$execute$lambda$1$$inlined$forEachHeader$1.invoke(str, string2);
        }
        androidEngineConfig.d.invoke(httpURLConnection);
        if (!set2.contains(httpMethod)) {
            if (l4 == null) {
                String str5 = HttpHeaders.C;
                if (httpURLConnection.getRequestProperty(str5) == null) {
                    httpURLConnection.addRequestProperty(str5, "chunked");
                }
            }
            if (l4 != null) {
                httpURLConnection.setFixedLengthStreamingMode(l4.longValue());
            } else {
                httpURLConnection.setChunkedStreamingMode(0);
            }
            httpURLConnection.setDoOutput(true);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.getClass();
            androidClientEngine$execute$1.L$0 = httpRequestData2;
            androidClientEngine$execute$1.L$1 = coroutineContext3;
            androidClientEngine$execute$1.L$2 = gMTDateB;
            androidClientEngine$execute$1.L$3 = outgoingContent3;
            androidClientEngine$execute$1.L$4 = httpURLConnection;
            androidClientEngine$execute$1.label = 2;
            if (AndroidClientEngineKt.a(outgoingContent3, outputStream, coroutineContext3, androidClientEngine$execute$1) != coroutine_suspended) {
                coroutineContext = coroutineContext3;
                httpURLConnection2 = httpURLConnection;
                gMTDate = gMTDateB;
                outgoingContent = outgoingContent3;
                httpRequestData3 = httpRequestData2;
                httpURLConnection = httpURLConnection2;
                outgoingContent2 = outgoingContent;
                gMTDate2 = gMTDate;
                coroutineContext2 = coroutineContext;
                httpRequestData4 = httpRequestData3;
                sk skVar2 = new sk(coroutineContext2, httpRequestData4, outgoingContent2, gMTDate2, 0);
                Object obj5 = obj2;
                androidClientEngine$execute$1.L$0 = obj5;
                androidClientEngine$execute$1.L$1 = obj5;
                androidClientEngine$execute$1.L$2 = obj5;
                androidClientEngine$execute$1.L$3 = obj5;
                androidClientEngine$execute$1.L$4 = obj5;
                androidClientEngine$execute$1.label = 3;
                objA = AndroidURLConnectionUtilsKt.a(httpURLConnection, httpRequestData4, skVar2, androidClientEngine$execute$1);
                if (objA == coroutine_suspended) {
                    return objA;
                }
            }
        } else {
            if (!OutgoingContentKt.a(outgoingContent3)) {
                o52.h("Request of type ", httpMethod, " couldn't send a body with the [Android] engine.");
                return null;
            }
            coroutineContext2 = coroutineContext3;
            gMTDate2 = gMTDateB;
            outgoingContent2 = outgoingContent3;
            httpRequestData4 = httpRequestData2;
            sk skVar3 = new sk(coroutineContext2, httpRequestData4, outgoingContent2, gMTDate2, 0);
            Object obj6 = obj2;
            androidClientEngine$execute$1.L$0 = obj6;
            androidClientEngine$execute$1.L$1 = obj6;
            androidClientEngine$execute$1.L$2 = obj6;
            androidClientEngine$execute$1.L$3 = obj6;
            androidClientEngine$execute$1.L$4 = obj6;
            androidClientEngine$execute$1.label = 3;
            objA = AndroidURLConnectionUtilsKt.a(httpURLConnection, httpRequestData4, skVar3, androidClientEngine$execute$1);
            if (objA == coroutine_suspended) {
                return objA;
            }
        }
        return coroutine_suspended;
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, io.ktor.client.engine.HttpClientEngine
    /* JADX INFO: renamed from: F, reason: from getter */
    public final Set getE() {
        return this.e;
    }
}

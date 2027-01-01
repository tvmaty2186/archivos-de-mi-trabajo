package io.ktor.client.plugins.cookies;

import defpackage.c81;
import defpackage.cz5;
import defpackage.dd1;
import defpackage.ema;
import defpackage.fa4;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.js1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.wq8;
import defpackage.yt9;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Cookie;
import io.ktor.http.CookieEncoding;
import io.ktor.http.CookieKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.AttributeKey;
import io.ktor.util.date.GMTDate;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Config", "Companion", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpCookies implements Closeable {
    public static final Companion d = new Companion(0);
    public static final AttributeKey e;
    public final CookiesStorage a;
    public final List b;
    public final yt9 c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @KtorDsl
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies$Config;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Config {
        public final ArrayList a = new ArrayList();
        public final AcceptAllCookiesStorage b = new AcceptAllCookiesStorage(0);
    }

    static {
        ema emaVarC;
        c81 c81VarA = wq8.a(HttpCookies.class);
        try {
            emaVarC = wq8.c(HttpCookies.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        e = new AttributeKey("HttpCookies", new TypeInfo(c81VarA, emaVarC));
    }

    public HttpCookies(CookiesStorage cookiesStorage, List list) {
        cookiesStorage.getClass();
        list.getClass();
        this.a = cookiesStorage;
        this.b = list;
        this.c = ki1.C(fa4.a, ow2.b, null, new HttpCookies$initializer$1(this, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
        HttpCookies$captureHeaderCookies$1 httpCookies$captureHeaderCookies$1;
        Iterator it;
        Url url;
        if (continuationImpl instanceof HttpCookies$captureHeaderCookies$1) {
            httpCookies$captureHeaderCookies$1 = (HttpCookies$captureHeaderCookies$1) continuationImpl;
            int i2 = httpCookies$captureHeaderCookies$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCookies$captureHeaderCookies$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(this, continuationImpl);
            }
        } else {
            httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(this, continuationImpl);
        }
        Object obj = httpCookies$captureHeaderCookies$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCookies$captureHeaderCookies$1.label;
        ArrayList arrayList = null;
        if (i3 == 0) {
            kotlin.b.b(obj);
            URLBuilder uRLBuilder = httpRequestBuilder.a;
            uRLBuilder.getClass();
            URLBuilder uRLBuilder2 = new URLBuilder(0);
            URLUtilsKt.b(uRLBuilder2, uRLBuilder);
            Url urlB = uRLBuilder2.b();
            HeadersBuilder headersBuilder = httpRequestBuilder.c;
            HttpHeaders.a.getClass();
            String strG = headersBuilder.g(HttpHeaders.l);
            if (strG != null) {
                cz5 cz5Var = HttpCookiesKt.a;
                StringBuilder sbO = js1.o("Saving cookie ", strG, " for ");
                sbO.append(httpRequestBuilder.a);
                cz5Var.trace(sbO.toString());
                Map mapC = CookieKt.c(strG, true);
                arrayList = new ArrayList(mapC.size());
                for (Map.Entry entry : mapC.entrySet()) {
                    arrayList.add(new Cookie((String) entry.getKey(), (String) entry.getValue(), CookieEncoding.RAW, (Integer) null, (GMTDate) null, (String) null, (String) null, false, false, (Map) null, 1016, (DefaultConstructorMarker) null));
                }
            }
            if (arrayList != null) {
                it = arrayList.iterator();
                url = urlB;
            }
            return Unit.a;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        it = (Iterator) httpCookies$captureHeaderCookies$1.L$1;
        url = (Url) httpCookies$captureHeaderCookies$1.L$0;
        kotlin.b.b(obj);
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            httpCookies$captureHeaderCookies$1.L$0 = url;
            httpCookies$captureHeaderCookies$1.L$1 = it;
            httpCookies$captureHeaderCookies$1.label = 1;
            if (this.a.D(url, cookie, httpCookies$captureHeaderCookies$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Url url, ContinuationImpl continuationImpl) {
        HttpCookies$get$1 httpCookies$get$1;
        if (continuationImpl instanceof HttpCookies$get$1) {
            httpCookies$get$1 = (HttpCookies$get$1) continuationImpl;
            int i2 = httpCookies$get$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCookies$get$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCookies$get$1 = new HttpCookies$get$1(this, continuationImpl);
            }
        } else {
            httpCookies$get$1 = new HttpCookies$get$1(this, continuationImpl);
        }
        Object obj = httpCookies$get$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCookies$get$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            httpCookies$get$1.L$0 = url;
            httpCookies$get$1.label = 1;
            if (this.c.m0(httpCookies$get$1) != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        url = (Url) httpCookies$get$1.L$0;
        kotlin.b.b(obj);
        httpCookies$get$1.L$0 = null;
        httpCookies$get$1.label = 2;
        Object objR = this.a.R(url, httpCookies$get$1);
        return objR == coroutine_suspended ? coroutine_suspended : objR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final Object c(HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpCookies$saveCookiesFrom$1 httpCookies$saveCookiesFrom$1;
        ?? arrayList;
        Iterator it;
        Url url;
        List listB;
        int i2;
        if (continuationImpl instanceof HttpCookies$saveCookiesFrom$1) {
            httpCookies$saveCookiesFrom$1 = (HttpCookies$saveCookiesFrom$1) continuationImpl;
            int i3 = httpCookies$saveCookiesFrom$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCookies$saveCookiesFrom$1.label = i3 - Integer.MIN_VALUE;
            } else {
                httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuationImpl);
            }
        } else {
            httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuationImpl);
        }
        Object obj = httpCookies$saveCookiesFrom$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = httpCookies$saveCookiesFrom$1.label;
        if (i4 == 0) {
            kotlin.b.b(obj);
            httpResponse.getClass();
            Url c = httpResponse.getA().e().getC();
            Headers d2 = httpResponse.getD();
            HttpHeaders.a.getClass();
            List<String> listA = d2.a(HttpHeaders.B);
            if (listA != null) {
                for (String str : listA) {
                    cz5 cz5Var = HttpCookiesKt.a;
                    StringBuilder sbO = js1.o("Received cookie ", str, " in response for ");
                    sbO.append(httpResponse.getA().e().getC());
                    cz5Var.trace(sbO.toString());
                }
            }
            Headers d3 = httpResponse.getD();
            HttpHeaders.a.getClass();
            List<String> listA2 = d3.a(HttpHeaders.B);
            if (listA2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (String str2 : listA2) {
                    str2.getClass();
                    char c2 = ',';
                    int iS = StringsKt.S(str2, ',', 0, 6);
                    if (iS == -1) {
                        listB = kotlin.collections.a.b(str2);
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        int iS2 = StringsKt.S(str2, '=', iS, 4);
                        int iS3 = StringsKt.S(str2, ';', iS, 4);
                        int i5 = iS;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= str2.length() || i5 <= 0) {
                                if (i6 >= str2.length()) {
                                    break;
                                }
                                arrayList3.add(str2.substring(i6));
                                break;
                            }
                            if (iS2 < i5) {
                                iS2 = StringsKt.S(str2, '=', i5, 4);
                            }
                            int iS4 = StringsKt.S(str2, c2, i5 + 1, 4);
                            while (true) {
                                i2 = i5;
                                i5 = iS4;
                                if (i5 < 0 || i5 >= iS2) {
                                    break;
                                }
                                iS4 = StringsKt.S(str2, c2, i5 + 1, 4);
                            }
                            if (iS3 < i2) {
                                iS3 = StringsKt.S(str2, ';', i2, 4);
                            }
                            if (iS2 < 0) {
                                arrayList3.add(str2.substring(i6));
                                break;
                            }
                            if (iS3 == -1 || iS3 > iS2) {
                                arrayList3.add(str2.substring(i6, i2));
                                i6 = i2 + 1;
                            }
                            c2 = ',';
                        }
                        listB = arrayList3;
                    }
                    hd1.s(listB, arrayList2);
                }
                arrayList = new ArrayList(dd1.o(arrayList2, 10));
                int size = arrayList2.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList2.get(i7);
                    i7++;
                    arrayList.add(CookieKt.d((String) obj2));
                }
            } else {
                arrayList = EmptyList.INSTANCE;
            }
            it = ((Iterable) arrayList).iterator();
            url = c;
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) httpCookies$saveCookiesFrom$1.L$1;
            url = (Url) httpCookies$saveCookiesFrom$1.L$0;
            kotlin.b.b(obj);
        }
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            httpCookies$saveCookiesFrom$1.L$0 = url;
            httpCookies$saveCookiesFrom$1.L$1 = it;
            httpCookies$saveCookiesFrom$1.label = 1;
            if (this.a.D(url, cookie, httpCookies$saveCookiesFrom$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
        HttpCookies$sendCookiesWith$1 httpCookies$sendCookiesWith$1;
        if (continuationImpl instanceof HttpCookies$sendCookiesWith$1) {
            httpCookies$sendCookiesWith$1 = (HttpCookies$sendCookiesWith$1) continuationImpl;
            int i2 = httpCookies$sendCookiesWith$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCookies$sendCookiesWith$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuationImpl);
            }
        } else {
            httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuationImpl);
        }
        Object objB = httpCookies$sendCookiesWith$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCookies$sendCookiesWith$1.label;
        if (i3 == 0) {
            kotlin.b.b(objB);
            URLBuilder uRLBuilder = httpRequestBuilder.a;
            uRLBuilder.getClass();
            URLBuilder uRLBuilder2 = new URLBuilder(0);
            URLUtilsKt.b(uRLBuilder2, uRLBuilder);
            Url urlB = uRLBuilder2.b();
            httpCookies$sendCookiesWith$1.L$0 = httpRequestBuilder;
            httpCookies$sendCookiesWith$1.label = 1;
            objB = b(urlB, httpCookies$sendCookiesWith$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpRequestBuilder = (HttpRequestBuilder) httpCookies$sendCookiesWith$1.L$0;
            kotlin.b.b(objB);
        }
        List list = (List) objB;
        if (list.isEmpty()) {
            HeadersBuilder headersBuilder = httpRequestBuilder.c;
            HttpHeaders.a.getClass();
            String str = HttpHeaders.l;
            headersBuilder.getClass();
            str.getClass();
            headersBuilder.b.remove(str);
        } else {
            cz5 cz5Var = HttpCookiesKt.a;
            String strU = CollectionsKt.U(list, "; ", null, null, HttpCookiesKt$renderClientCookies$1.INSTANCE, 30);
            HeadersBuilder headersBuilder2 = httpRequestBuilder.c;
            HttpHeaders.a.getClass();
            headersBuilder2.h(HttpHeaders.l, strU);
            cz5 cz5Var2 = HttpCookiesKt.a;
            StringBuilder sbO = js1.o("Sending cookie ", strU, " for ");
            sbO.append(httpRequestBuilder.a);
            cz5Var2.trace(sbO.toString());
        }
        return Unit.a;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies$Companion;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/cookies/HttpCookies$Config;", "Lio/ktor/client/plugins/cookies/HttpCookies;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements HttpClientPlugin<Config, HttpCookies> {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final Object a(Function1 function1) {
            Config config = new Config();
            function1.invoke(config);
            return new HttpCookies(config.b, config.a);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final void b(Object obj, HttpClient httpClient) {
            HttpCookies httpCookies = (HttpCookies) obj;
            httpCookies.getClass();
            httpClient.getClass();
            HttpRequestPipeline httpRequestPipeline = httpClient.e;
            HttpRequestPipeline.g.getClass();
            httpRequestPipeline.g(HttpRequestPipeline.f3291i, new HttpCookies$Companion$install$1(httpCookies, null));
            HttpSendPipeline httpSendPipeline = httpClient.g;
            HttpSendPipeline.g.getClass();
            httpSendPipeline.g(HttpSendPipeline.f3293i, new HttpCookies$Companion$install$2(httpCookies, null));
            HttpReceivePipeline httpReceivePipeline = httpClient.f3281h;
            HttpReceivePipeline.g.getClass();
            httpReceivePipeline.g(HttpReceivePipeline.f3296i, new HttpCookies$Companion$install$3(httpCookies, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: getKey */
        public final AttributeKey getC() {
            return HttpCookies.e;
        }

        private Companion() {
        }
    }
}

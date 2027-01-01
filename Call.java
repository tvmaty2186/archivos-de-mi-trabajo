package io.adjoe.johttp;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.mv;
import defpackage.px8;
import defpackage.t76;
import defpackage.y02;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.utils.JoshiKt;
import io.adjoe.utils.Time;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002(\u0010\u0011\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e`\u0010¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\rj\b\u0012\u0004\u0012\u00020\u0014`\u0010¢\u0006\u0004\b\u0015\u0010\u0013J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u001bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010\u001a\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Lio/adjoe/johttp/Call;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/adjoe/johttp/JoHttp;", "client", "Lio/adjoe/johttp/Request;", "original", "Ljava/lang/Class;", "responseType", "Lio/adjoe/johttp/RetryPolicy;", "retryPolicy", "<init>", "(Lio/adjoe/johttp/JoHttp;Lio/adjoe/johttp/Request;Ljava/lang/Class;Lio/adjoe/johttp/RetryPolicy;)V", "Lkotlin/Function1;", "Lio/adjoe/johttp/Response;", "", "Lio/adjoe/utils/Action;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "onSuccess", "(Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Call;", "Lio/adjoe/johttp/HttpError;", "onFailure", "policy", "withRetry", "(Lio/adjoe/johttp/RetryPolicy;)Lio/adjoe/johttp/Call;", "enqueue", "()V", "Lkotlin/Result;", "execute-d1pmJ48", "()Ljava/lang/Object;", "execute", "cancel", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Call<T> {
    public final JoHttp a;
    public final Request b;
    public final Class c;
    public final RetryPolicy d;
    public final AtomicReference e;
    public volatile Future f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f3077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile Function1 f3078i;
    public volatile Function1 j;

    public Call(JoHttp joHttp, Request request, Class<T> cls, RetryPolicy retryPolicy) {
        joHttp.getClass();
        request.getClass();
        cls.getClass();
        retryPolicy.getClass();
        this.a = joHttp;
        this.b = request;
        this.c = cls;
        this.d = retryPolicy;
        this.e = new AtomicReference();
        this.g = new AtomicBoolean(false);
        this.f3077h = new AtomicBoolean(false);
    }

    public static final void access$clear(Call call) {
        call.f3078i = null;
        call.j = null;
        call.f = null;
    }

    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String, java.net.HttpURLConnection] */
    public final Response a() throws HttpError {
        String strG;
        Object objFromJson;
        Request requestA = a(this.a, this.b, new j(this));
        BaseUrl baseUrl = this.a.getBaseUrl();
        ?? Resolve = baseUrl != null ? baseUrl.resolve(requestA.getUrl()) : requestA.getUrl().toString();
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(Resolve).openConnection();
                uRLConnectionOpenConnection.getClass();
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                this.e.set(httpURLConnection);
                try {
                    httpURLConnection.setInstanceFollowRedirects(true);
                    Time connectTimeout = requestA.getConnectTimeout();
                    if (connectTimeout == null) {
                        connectTimeout = this.a.getDefaultTimeout();
                    }
                    httpURLConnection.setConnectTimeout((int) connectTimeout.toMillis());
                    Time readTimeout = requestA.getReadTimeout();
                    if (readTimeout == null) {
                        readTimeout = this.a.getDefaultTimeout();
                    }
                    httpURLConnection.setReadTimeout((int) readTimeout.toMillis());
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setRequestMethod(requestA.getMethod().name());
                    if (httpURLConnection.getRequestProperty("Accept-Encoding") == null) {
                        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                    }
                    for (Map.Entry<String, String> entry : requestA.getHeaders().entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                    if (requestA instanceof Request.WithBody) {
                        if (httpURLConnection.getRequestProperty("Content-Type") == null) {
                            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=" + requestA.getCharset().name());
                        }
                        a(requestA, httpURLConnection);
                        a(httpURLConnection, ((Request.WithBody) requestA).getBody(), requestA.getCharset());
                    } else {
                        a(requestA, httpURLConnection);
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    if (headerFields == null) {
                        headerFields = kotlin.collections.b.d();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                        if (entry2.getKey() != null) {
                            linkedHashMap.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(t76.b(linkedHashMap.size()));
                    for (T t : linkedHashMap.entrySet()) {
                        Object key = ((Map.Entry) t).getKey();
                        key.getClass();
                        linkedHashMap2.put((String) key, ((Map.Entry) t).getValue());
                    }
                    Charset charsetA = z.a(httpURLConnection);
                    if (charsetA == null) {
                        charsetA = requestA.getCharset();
                    }
                    if (responseCode == 204 || responseCode == 205 || responseCode == 304 || (100 <= responseCode && responseCode < 200)) {
                        strG = "";
                    } else {
                        InputStream inputStreamA = z.a((200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream(), httpURLConnection.getContentEncoding());
                        if (inputStreamA == null) {
                            strG = "";
                        } else {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamA);
                            try {
                                InputStreamReader inputStreamReader = new InputStreamReader(bufferedInputStream, charsetA);
                                try {
                                    strG = ki1.G(inputStreamReader);
                                    inputStreamReader.close();
                                    bufferedInputStream.close();
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        l8c.b(inputStreamReader, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    l8c.b(bufferedInputStream, th3);
                                    throw th4;
                                }
                            }
                        }
                    }
                    RawResponse rawResponse = new RawResponse(responseCode, linkedHashMap2, strG);
                    if (200 > responseCode || responseCode >= 300) {
                        throw new HttpError.Http(responseCode, strG);
                    }
                    RawResponse rawResponseA = a(this.a, requestA, rawResponse, new i(this));
                    int code = rawResponseA.getCode();
                    if (200 > code || code >= 300) {
                        throw new HttpError.Http(rawResponseA.getCode(), rawResponseA.getRawBody());
                    }
                    Class cls = this.c;
                    if (Intrinsics.b(cls, Unit.class)) {
                        objFromJson = Unit.a;
                    } else if (Intrinsics.b(cls, String.class)) {
                        objFromJson = rawResponseA.getRawBody();
                        objFromJson.getClass();
                    } else {
                        try {
                            objFromJson = new JsonAdapter.C30601(this.a.getJoshi().adapter((Class) this.c)).fromJson(rawResponseA.getRawBody());
                            if (objFromJson == null) {
                                throw new HttpError.Parse(new NullPointerException("Null JSON"));
                            }
                        } catch (Throwable th5) {
                            HttpError httpError = th5 instanceof HttpError ? th5 : null;
                            if (httpError != null) {
                                throw httpError;
                            }
                            throw new HttpError.Parse(th5);
                        }
                    }
                    Response response = new Response(rawResponseA.getCode(), rawResponseA.getHeaders(), objFromJson);
                    try {
                        httpURLConnection.disconnect();
                        Unit unit = Unit.a;
                        return response;
                    } finally {
                        this.e.set(null);
                    }
                } catch (HttpError e) {
                    throw e;
                } catch (SocketTimeoutException e2) {
                    e = e2;
                    throw new HttpError.Timeout(e);
                } catch (CancellationException e3) {
                    e = e3;
                    throw new HttpError.Cancelled(e);
                } catch (Throwable th6) {
                    th = th6;
                    throw new HttpError.Network(th);
                }
            } catch (Throwable th7) {
                if (Resolve != 0) {
                    try {
                        Resolve.disconnect();
                        Unit unit2 = Unit.a;
                    } finally {
                        this.e.set(null);
                    }
                }
                throw th7;
            }
        } catch (HttpError e4) {
            throw e4;
        } catch (SocketTimeoutException e5) {
            e = e5;
        } catch (CancellationException e6) {
            e = e6;
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public final Response b() throws HttpError {
        int i2 = 1;
        while (!this.f3077h.get()) {
            try {
                return this.a();
            } catch (Throwable th) {
                HttpError httpErrorA = a(th);
                if (this.f3077h.get() || i2 >= this.d.getMaxAttempts() || !((Boolean) this.d.getShouldRetry().invoke(Integer.valueOf(i2), httpErrorA)).booleanValue()) {
                    throw httpErrorA;
                }
                try {
                    Thread.sleep(((Time) this.d.getBackoff().invoke(Integer.valueOf(i2))).toMillis());
                    i2++;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new HttpError.Cancelled(new CancellationException("Interrupted during backoff"));
                }
            }
        }
        throw new HttpError.Cancelled(new CancellationException("Cancelled"));
    }

    public final void cancel() {
        this.f3077h.set(true);
        Future future = this.f;
        if (future != null) {
            future.cancel(true);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.e.getAndSet(null);
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f3078i = null;
        this.j = null;
        this.f = null;
    }

    public final void enqueue() {
        if (this.g.compareAndSet(false, true)) {
            a(1, this.f3078i, this.j);
        } else {
            j2b.h("Already executed");
        }
    }

    /* JADX INFO: renamed from: execute-d1pmJ48, reason: not valid java name */
    public final Object m665executed1pmJ48() {
        Object objH;
        if (!this.g.compareAndSet(false, true)) {
            j2b.h("Already executed");
            return null;
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(b());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        return thM809exceptionOrNullimpl == null ? objH : Result.m806constructorimpl(new Result.Failure(a(thM809exceptionOrNullimpl)));
    }

    public final Call<T> onFailure(Function1<? super HttpError, Unit> listener) {
        listener.getClass();
        if (this.g.get()) {
            j2b.h("Cannot set listener after execution started");
            return null;
        }
        this.j = listener;
        return this;
    }

    public final Call<T> onSuccess(Function1<? super Response<T>, Unit> listener) {
        listener.getClass();
        if (this.g.get()) {
            j2b.h("Cannot set listener after execution started");
            return null;
        }
        this.f3078i = listener;
        return this;
    }

    public final Call<T> withRetry(RetryPolicy policy) {
        policy.getClass();
        Call<T> call = new Call<>(this.a, this.b, this.c, policy);
        call.f3078i = this.f3078i;
        call.j = this.j;
        return call;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Call(JoHttp joHttp, Request request, Class cls, RetryPolicy retryPolicy, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 8) != 0) {
            RetryPolicy.INSTANCE.getClass();
            retryPolicy = RetryPolicy.None;
        }
        this(joHttp, request, cls, retryPolicy);
    }

    public static final void a(Call call, Function1 function1, int i2, Function1 function2) {
        Object objH;
        call.getClass();
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(call.a());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (call.f3077h.get()) {
            return;
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl == null) {
            call.a.getExecutor().cpu(new l(function1, (Response) objH, call));
            return;
        }
        HttpError httpErrorA = a(thM809exceptionOrNullimpl);
        if (!call.f3077h.get() && i2 < call.d.getMaxAttempts() && ((Boolean) call.d.getShouldRetry().invoke(Integer.valueOf(i2), httpErrorA)).booleanValue()) {
            call.a.getExecutor().io.schedule((Time) call.d.getBackoff().invoke(Integer.valueOf(i2)), new m(call, i2, function1, function2));
        } else {
            call.a.getExecutor().cpu(new n(function2, httpErrorA, call));
        }
    }

    public final void a(int i2, Function1 function1, Function1 function2) {
        Call<T> call;
        Function1 function3;
        if (this.f3077h.get()) {
            return;
        }
        try {
            call = this;
            function3 = function2;
            try {
                call.f = this.a.getExecutor().io.submit(new mv(call, function1, i2, function3, 1));
            } catch (RejectedExecutionException e) {
                e = e;
                call.a.getExecutor().cpu(new o(function3, e, call));
            }
        } catch (RejectedExecutionException e2) {
            e = e2;
            call = this;
            function3 = function2;
        }
    }

    public final void a(HttpURLConnection httpURLConnection, Request.Body body, Charset charset) throws IOException {
        if (Intrinsics.b(body, Request.Body.Empty.INSTANCE)) {
            return;
        }
        if (body instanceof Request.Body.Bytes) {
            httpURLConnection.setDoOutput(true);
            Request.Body.Bytes bytes = (Request.Body.Bytes) body;
            String contentType = bytes.getContentType();
            if (contentType != null) {
                httpURLConnection.setRequestProperty("Content-Type", contentType);
            }
            httpURLConnection.setFixedLengthStreamingMode(bytes.getBytes().length);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            try {
                bufferedOutputStream.write(((Request.Body.Bytes) body).getBytes());
                Unit unit = Unit.a;
                bufferedOutputStream.close();
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(bufferedOutputStream, th);
                    throw th2;
                }
            }
        }
        if (body instanceof Request.Body.Json) {
            httpURLConnection.setDoOutput(true);
            Request.Body.Json json = (Request.Body.Json) body;
            String json2 = JoshiKt.toJson(this.a.getJoshi(), json.getType(), json.getValue());
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
            try {
                byte[] bytes2 = json2.getBytes(charset);
                bytes2.getClass();
                bufferedOutputStream2.write(bytes2);
                Unit unit2 = Unit.a;
                bufferedOutputStream2.close();
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    l8c.b(bufferedOutputStream2, th3);
                    throw th4;
                }
            }
        }
    }

    public static HttpError a(Throwable th) {
        if (th instanceof HttpError) {
            return (HttpError) th;
        }
        if (th instanceof CancellationException) {
            return new HttpError.Cancelled(th);
        }
        return th instanceof SocketTimeoutException ? new HttpError.Timeout(th) : new HttpError.Unknown(th);
    }

    public final void a(Request request, HttpURLConnection httpURLConnection) {
        if (this.a.getCurlLoggingEnabled()) {
            StringBuilder sb = new StringBuilder("curl -X ");
            sb.append(request.getMethod().name());
            sb.append(' ');
            Map<String, List<String>> requestProperties = httpURLConnection.getRequestProperties();
            requestProperties.getClass();
            for (Map.Entry<String, List<String>> entry : requestProperties.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                StringBuilder sb2 = new StringBuilder("-H '");
                sb2.append(key);
                sb2.append(": ");
                value.getClass();
                sb2.append(CollectionsKt.U(value, ",", null, null, k.a, 30));
                sb2.append("' ");
            }
            if (request instanceof Request.WithBody) {
                Request.Body body = ((Request.WithBody) request).getBody();
                if (!Intrinsics.b(body, Request.Body.Empty.INSTANCE)) {
                    if (body instanceof Request.Body.Bytes) {
                        StringBuilder sb3 = new StringBuilder("--data-binary '<");
                        sb3.append(((Request.Body.Bytes) body).getBytes().length);
                        sb3.append(" bytes>' ");
                    } else if (body instanceof Request.Body.Json) {
                        Request.Body.Json json = (Request.Body.Json) body;
                        String json2 = JoshiKt.toJson(this.a.getJoshi(), json.getType(), json.getValue());
                        StringBuilder sb4 = new StringBuilder("--data '");
                        sb4.append(kotlin.text.d.u(json2, "'", "\\'", false));
                        sb4.append("' ");
                    }
                }
            }
            StringBuilder sb5 = new StringBuilder("'");
            sb5.append(httpURLConnection.getURL());
            sb5.append('\'');
        }
    }

    public static Request a(JoHttp joHttp, Request request, j jVar) throws HttpError.Cancelled {
        for (AbstractC3058r abstractC3058r : joHttp.getRequestSteps$johttp_productionRelease()) {
            if (!((Boolean) jVar.invoke()).booleanValue()) {
                if (abstractC3058r instanceof q) {
                    request = ((q) abstractC3058r).a.intercept(request);
                } else if (abstractC3058r instanceof p) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    AtomicReference atomicReference = new AtomicReference(request);
                    AtomicReference atomicReference2 = new AtomicReference(null);
                    p pVar = (p) abstractC3058r;
                    e eVar = new e(atomicBoolean, atomicReference2, pVar, countDownLatch);
                    joHttp.getExecutor().cpu.schedule(pVar.a, eVar);
                    new c(atomicBoolean, atomicReference, joHttp, eVar, countDownLatch);
                    new d(atomicBoolean, atomicReference2, joHttp, eVar, countDownLatch);
                    throw null;
                }
            } else {
                throw new HttpError.Cancelled(new CancellationException("Cancelled"));
            }
        }
        return request;
    }

    public static RawResponse a(JoHttp joHttp, Request request, RawResponse rawResponse, i iVar) throws HttpError.Cancelled {
        for (u uVar : joHttp.getResponseSteps$johttp_productionRelease()) {
            if (!((Boolean) iVar.invoke()).booleanValue()) {
                if (uVar instanceof t) {
                    rawResponse = ((t) uVar).a.intercept(request, rawResponse);
                } else if (uVar instanceof s) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    AtomicReference atomicReference = new AtomicReference(rawResponse);
                    AtomicReference atomicReference2 = new AtomicReference(null);
                    s sVar = (s) uVar;
                    h hVar = new h(atomicBoolean, atomicReference2, sVar, countDownLatch);
                    joHttp.getExecutor().cpu.schedule(sVar.a, hVar);
                    new f(atomicBoolean, atomicReference, joHttp, hVar, countDownLatch);
                    new g(atomicBoolean, atomicReference2, joHttp, hVar, countDownLatch);
                    throw null;
                }
            } else {
                throw new HttpError.Cancelled(new CancellationException("Cancelled"));
            }
        }
        return rawResponse;
    }
}

package okhttp3.internal.cache;

import defpackage.bt0;
import defpackage.ex8;
import defpackage.fq9;
import defpackage.fx8;
import defpackage.fy0;
import defpackage.hn8;
import defpackage.im9;
import defpackage.kx0;
import defpackage.kx8;
import defpackage.lt0;
import defpackage.n35;
import defpackage.nc3;
import defpackage.ou8;
import defpackage.pda;
import defpackage.r35;
import defpackage.sa2;
import defpackage.zh4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlin.text.d;
import okhttp3.Protocol;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lokhttp3/internal/cache/CacheInterceptor;", "Lr35;", "Lkx0;", "cache", "<init>", "(Lkx0;)V", "Lokhttp3/internal/cache/CacheRequest;", "cacheRequest", "Lfx8;", "response", "cacheWritingResponse", "(Lokhttp3/internal/cache/CacheRequest;Lfx8;)Lfx8;", "Ln35;", "chain", "intercept", "(Ln35;)Lfx8;", "Lkx0;", "getCache$okhttp", "()Lkx0;", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CacheInterceptor implements r35 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final kx0 cache;

    public CacheInterceptor(@Nullable kx0 kx0Var) {
        this.cache = kx0Var;
    }

    private final fx8 cacheWritingResponse(final CacheRequest cacheRequest, fx8 response) throws IOException {
        if (cacheRequest == null) {
            return response;
        }
        im9 im9VarBody = cacheRequest.body();
        kx8 kx8VarD = response.d();
        kx8VarD.getClass();
        final lt0 lt0VarSource = kx8VarD.getSource();
        final hn8 hn8VarC = sa2.c(im9VarBody);
        fq9 fq9Var = new fq9() { // from class: okhttp3.internal.cache.CacheInterceptor$cacheWritingResponse$cacheWritingSource$1
            private boolean cacheRequestClosed;

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.cacheRequestClosed && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    this.cacheRequestClosed = true;
                    cacheRequest.abort();
                }
                lt0VarSource.close();
            }

            @Override // defpackage.fq9
            public long read(@NotNull bt0 sink, long byteCount) throws IOException {
                sink.getClass();
                try {
                    long j = lt0VarSource.read(sink, byteCount);
                    if (j == -1) {
                        if (!this.cacheRequestClosed) {
                            this.cacheRequestClosed = true;
                            hn8VarC.close();
                        }
                        return -1L;
                    }
                    sink.p(sink.b - j, hn8VarC.getBuffer(), j);
                    hn8VarC.emitCompleteSegments();
                    return j;
                } catch (IOException e) {
                    if (this.cacheRequestClosed) {
                        throw e;
                    }
                    this.cacheRequestClosed = true;
                    cacheRequest.abort();
                    throw e;
                }
            }

            @Override // defpackage.fq9, defpackage.im9
            @NotNull
            /* JADX INFO: renamed from: timeout */
            public pda getTimeout() {
                return lt0VarSource.getTimeout();
            }
        };
        String strP = fx8.p(response, "Content-Type");
        long jContentLength = response.d().getContentLength();
        ex8 ex8VarY = response.Y();
        ex8VarY.b(new RealResponseBody(strP, jContentLength, sa2.d(fq9Var)));
        return ex8VarY.c();
    }

    @Nullable
    /* JADX INFO: renamed from: getCache$okhttp, reason: from getter */
    public final kx0 getCache() {
        return this.cache;
    }

    @Override // defpackage.r35
    @NotNull
    public fx8 intercept(@NotNull n35 chain) throws IOException {
        nc3 eventListener;
        kx8 kx8VarD;
        kx8 kx8VarD2;
        kx8 kx8VarD3;
        chain.getClass();
        fy0 fy0VarCall = chain.call();
        kx0 kx0Var = this.cache;
        fx8 fx8VarA = kx0Var != null ? kx0Var.a(chain.request()) : null;
        CacheStrategy cacheStrategyCompute = new CacheStrategy.Factory(System.currentTimeMillis(), chain.request(), fx8VarA).compute();
        ou8 networkRequest = cacheStrategyCompute.getNetworkRequest();
        fx8 cacheResponse = cacheStrategyCompute.getCacheResponse();
        kx0 kx0Var2 = this.cache;
        if (kx0Var2 != null) {
            kx0Var2.h(cacheStrategyCompute);
        }
        RealCall realCall = fy0VarCall instanceof RealCall ? (RealCall) fy0VarCall : null;
        if (realCall == null || (eventListener = realCall.getEventListener()) == null) {
            eventListener = nc3.NONE;
        }
        if (fx8VarA != null && cacheResponse == null && (kx8VarD3 = fx8VarA.d()) != null) {
            Util.closeQuietly(kx8VarD3);
        }
        if (networkRequest == null && cacheResponse == null) {
            ex8 ex8Var = new ex8();
            ex8Var.p(chain.request());
            ex8Var.m(Protocol.HTTP_1_1);
            ex8Var.f(504);
            ex8Var.j("Unsatisfiable Request (only-if-cached)");
            ex8Var.b(Util.EMPTY_RESPONSE);
            ex8Var.q(-1L);
            ex8Var.n(System.currentTimeMillis());
            fx8 fx8VarC = ex8Var.c();
            eventListener.satisfactionFailure(fy0VarCall, fx8VarC);
            return fx8VarC;
        }
        if (networkRequest == null) {
            cacheResponse.getClass();
            ex8 ex8VarY = cacheResponse.Y();
            ex8VarY.d(INSTANCE.stripBody(cacheResponse));
            fx8 fx8VarC2 = ex8VarY.c();
            eventListener.cacheHit(fy0VarCall, fx8VarC2);
            return fx8VarC2;
        }
        if (cacheResponse != null) {
            eventListener.cacheConditionalHit(fy0VarCall, cacheResponse);
        } else if (this.cache != null) {
            eventListener.cacheMiss(fy0VarCall);
        }
        try {
            fx8 fx8VarProceed = chain.proceed(networkRequest);
            if (fx8VarProceed == null && fx8VarA != null && (kx8VarD2 = fx8VarA.d()) != null) {
                Util.closeQuietly(kx8VarD2);
            }
            if (cacheResponse != null) {
                if (fx8VarProceed != null && fx8VarProceed.m() == 304) {
                    ex8 ex8VarY2 = cacheResponse.Y();
                    Companion companion = INSTANCE;
                    ex8VarY2.i(companion.combine(cacheResponse.r(), fx8VarProceed.r()));
                    ex8VarY2.q(fx8VarProceed.h0());
                    ex8VarY2.n(fx8VarProceed.d0());
                    ex8VarY2.d(companion.stripBody(cacheResponse));
                    ex8VarY2.k(companion.stripBody(fx8VarProceed));
                    fx8 fx8VarC3 = ex8VarY2.c();
                    kx8 kx8VarD4 = fx8VarProceed.d();
                    kx8VarD4.getClass();
                    kx8VarD4.close();
                    kx0 kx0Var3 = this.cache;
                    kx0Var3.getClass();
                    kx0Var3.d();
                    this.cache.getClass();
                    kx0.i(cacheResponse, fx8VarC3);
                    eventListener.cacheHit(fy0VarCall, fx8VarC3);
                    return fx8VarC3;
                }
                kx8 kx8VarD5 = cacheResponse.d();
                if (kx8VarD5 != null) {
                    Util.closeQuietly(kx8VarD5);
                }
            }
            fx8VarProceed.getClass();
            ex8 ex8VarY3 = fx8VarProceed.Y();
            Companion companion2 = INSTANCE;
            ex8VarY3.d(companion2.stripBody(cacheResponse));
            ex8VarY3.k(companion2.stripBody(fx8VarProceed));
            fx8 fx8VarC4 = ex8VarY3.c();
            if (this.cache != null) {
                if (HttpHeaders.promisesBody(fx8VarC4) && CacheStrategy.INSTANCE.isCacheable(fx8VarC4, networkRequest)) {
                    fx8 fx8VarCacheWritingResponse = cacheWritingResponse(this.cache.b(fx8VarC4), fx8VarC4);
                    if (cacheResponse != null) {
                        eventListener.cacheMiss(fy0VarCall);
                    }
                    return fx8VarCacheWritingResponse;
                }
                if (HttpMethod.INSTANCE.invalidatesCache(networkRequest.b)) {
                    try {
                        this.cache.c(networkRequest);
                    } catch (IOException unused) {
                    }
                }
            }
            return fx8VarC4;
        } catch (Throwable th) {
            if (fx8VarA != null && (kx8VarD = fx8VarA.d()) != null) {
                Util.closeQuietly(kx8VarD);
            }
            throw th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/cache/CacheInterceptor$Companion;", "", "<init>", "()V", "Lfx8;", "response", "stripBody", "(Lfx8;)Lfx8;", "Lzh4;", "cachedHeaders", "networkHeaders", "combine", "(Lzh4;Lzh4;)Lzh4;", "", "fieldName", "", "isEndToEnd", "(Ljava/lang/String;)Z", "isContentSpecificHeader", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final zh4 combine(zh4 cachedHeaders, zh4 networkHeaders) {
            ArrayList arrayList = new ArrayList(20);
            int size = cachedHeaders.size();
            for (int i2 = 0; i2 < size; i2++) {
                String strE = cachedHeaders.e(i2);
                String strL = cachedHeaders.l(i2);
                if ((!"Warning".equalsIgnoreCase(strE) || !d.y(strL, "1", false)) && (isContentSpecificHeader(strE) || !isEndToEnd(strE) || networkHeaders.c(strE) == null)) {
                    strE.getClass();
                    strL.getClass();
                    arrayList.add(strE);
                    arrayList.add(StringsKt.x0(strL).toString());
                }
            }
            int size2 = networkHeaders.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String strE2 = networkHeaders.e(i3);
                if (!isContentSpecificHeader(strE2) && isEndToEnd(strE2)) {
                    String strL2 = networkHeaders.l(i3);
                    strE2.getClass();
                    strL2.getClass();
                    arrayList.add(strE2);
                    arrayList.add(StringsKt.x0(strL2).toString());
                }
            }
            return new zh4((String[]) arrayList.toArray(new String[0]));
        }

        private final boolean isContentSpecificHeader(String fieldName) {
            return com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(fieldName) || com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_ENCODING.equalsIgnoreCase(fieldName) || "Content-Type".equalsIgnoreCase(fieldName);
        }

        private final boolean isEndToEnd(String fieldName) {
            return ("Connection".equalsIgnoreCase(fieldName) || "Keep-Alive".equalsIgnoreCase(fieldName) || "Proxy-Authenticate".equalsIgnoreCase(fieldName) || "Proxy-Authorization".equalsIgnoreCase(fieldName) || "TE".equalsIgnoreCase(fieldName) || "Trailers".equalsIgnoreCase(fieldName) || "Transfer-Encoding".equalsIgnoreCase(fieldName) || "Upgrade".equalsIgnoreCase(fieldName)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final fx8 stripBody(fx8 response) {
            if ((response != null ? response.d() : null) == null) {
                return response;
            }
            ex8 ex8VarY = response.Y();
            ex8VarY.b(null);
            return ex8VarY.c();
        }

        private Companion() {
        }
    }
}

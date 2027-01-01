package okhttp3.internal.cache;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import defpackage.ex8;
import defpackage.fx8;
import defpackage.lx0;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.xj6;
import defpackage.yh4;
import defpackage.zh4;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.d;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u000fB\u001d\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/cache/CacheStrategy;", "", "Lou8;", "networkRequest", "Lfx8;", "cacheResponse", "<init>", "(Lou8;Lfx8;)V", "Lou8;", "getNetworkRequest", "()Lou8;", "Lfx8;", "getCacheResponse", "()Lfx8;", "Companion", "Factory", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CacheStrategy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final fx8 cacheResponse;

    @Nullable
    private final ou8 networkRequest;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u0016\u0010$\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u0016\u0010%\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0018\u0010&\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010 R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lokhttp3/internal/cache/CacheStrategy$Factory;", "", "", "nowMillis", "Lou8;", "request", "Lfx8;", "cacheResponse", "<init>", "(JLou8;Lfx8;)V", "", "isFreshnessLifetimeHeuristic", "()Z", "Lokhttp3/internal/cache/CacheStrategy;", "computeCandidate", "()Lokhttp3/internal/cache/CacheStrategy;", "computeFreshnessLifetime", "()J", "cacheResponseAge", "hasConditions", "(Lou8;)Z", "compute", "J", "Lou8;", "getRequest$okhttp", "()Lou8;", "Lfx8;", "Ljava/util/Date;", "servedDate", "Ljava/util/Date;", "", "servedDateString", "Ljava/lang/String;", "lastModified", "lastModifiedString", "expires", "sentRequestMillis", "receivedResponseMillis", DownloadModel.ETAG, "", "ageSeconds", "I", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Factory {
        private int ageSeconds;

        @Nullable
        private final fx8 cacheResponse;

        @Nullable
        private String etag;

        @Nullable
        private Date expires;

        @Nullable
        private Date lastModified;

        @Nullable
        private String lastModifiedString;
        private final long nowMillis;
        private long receivedResponseMillis;

        @NotNull
        private final ou8 request;
        private long sentRequestMillis;

        @Nullable
        private Date servedDate;

        @Nullable
        private String servedDateString;

        public Factory(long j, @NotNull ou8 ou8Var, @Nullable fx8 fx8Var) {
            ou8Var.getClass();
            this.nowMillis = j;
            this.request = ou8Var;
            this.cacheResponse = fx8Var;
            this.ageSeconds = -1;
            if (fx8Var != null) {
                this.sentRequestMillis = fx8Var.h0();
                this.receivedResponseMillis = fx8Var.d0();
                zh4 zh4VarR = fx8Var.r();
                int size = zh4VarR.size();
                for (int i2 = 0; i2 < size; i2++) {
                    String strE = zh4VarR.e(i2);
                    String strL = zh4VarR.l(i2);
                    if (d.q(strE, HttpHeaders.DATE, true)) {
                        this.servedDate = DatesKt.toHttpDateOrNull(strL);
                        this.servedDateString = strL;
                    } else if (d.q(strE, HttpHeaders.EXPIRES, true)) {
                        this.expires = DatesKt.toHttpDateOrNull(strL);
                    } else if (d.q(strE, HttpHeaders.LAST_MODIFIED, true)) {
                        this.lastModified = DatesKt.toHttpDateOrNull(strL);
                        this.lastModifiedString = strL;
                    } else if (d.q(strE, "ETag", true)) {
                        this.etag = strL;
                    } else if (d.q(strE, "Age", true)) {
                        this.ageSeconds = Util.toNonNegativeInt(strL, -1);
                    }
                }
            }
        }

        private final long cacheResponseAge() {
            Date date = this.servedDate;
            long jMax = date != null ? Math.max(0L, this.receivedResponseMillis - date.getTime()) : 0L;
            int i2 = this.ageSeconds;
            if (i2 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i2));
            }
            long j = this.receivedResponseMillis;
            return jMax + (j - this.sentRequestMillis) + (this.nowMillis - j);
        }

        private final CacheStrategy computeCandidate() {
            String str;
            int i2;
            fx8 fx8Var = this.cacheResponse;
            if (fx8Var == null) {
                return new CacheStrategy(this.request, null);
            }
            if (this.request.a.j && fx8Var.n() == null) {
                return new CacheStrategy(this.request, null);
            }
            if (!CacheStrategy.INSTANCE.isCacheable(this.cacheResponse, this.request)) {
                return new CacheStrategy(this.request, null);
            }
            lx0 lx0VarA = this.request.a();
            if (lx0VarA.a || hasConditions(this.request)) {
                return new CacheStrategy(this.request, null);
            }
            lx0 lx0VarH = this.cacheResponse.h();
            long jCacheResponseAge = cacheResponseAge();
            long jComputeFreshnessLifetime = computeFreshnessLifetime();
            int i3 = lx0VarA.c;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (i3 != -1) {
                jComputeFreshnessLifetime = Math.min(jComputeFreshnessLifetime, timeUnit.toMillis(i3));
            }
            int i4 = lx0VarA.f3605i;
            long millis = 0;
            long millis2 = i4 != -1 ? timeUnit.toMillis(i4) : 0L;
            if (!lx0VarH.g && (i2 = lx0VarA.f3604h) != -1) {
                millis = timeUnit.toMillis(i2);
            }
            if (!lx0VarH.a) {
                long j = millis2 + jCacheResponseAge;
                if (j < millis + jComputeFreshnessLifetime) {
                    ex8 ex8VarY = this.cacheResponse.Y();
                    if (j >= jComputeFreshnessLifetime) {
                        ex8VarY.a("110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jCacheResponseAge > 86400000 && isFreshnessLifetimeHeuristic()) {
                        ex8VarY.a("113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new CacheStrategy(null, ex8VarY.c());
                }
            }
            String str2 = this.etag;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.lastModified != null) {
                    str2 = this.lastModifiedString;
                } else {
                    if (this.servedDate == null) {
                        return new CacheStrategy(this.request, null);
                    }
                    str2 = this.servedDateString;
                }
                str = "If-Modified-Since";
            }
            yh4 yh4VarI = this.request.c.i();
            str2.getClass();
            yh4VarI.c(str, str2);
            mu8 mu8VarB = this.request.b();
            mu8VarB.c = yh4VarI.e().i();
            return new CacheStrategy(mu8VarB.b(), this.cacheResponse);
        }

        private final long computeFreshnessLifetime() {
            String string;
            fx8 fx8Var = this.cacheResponse;
            fx8Var.getClass();
            int i2 = fx8Var.h().c;
            if (i2 != -1) {
                return TimeUnit.SECONDS.toMillis(i2);
            }
            Date date = this.expires;
            if (date != null) {
                Date date2 = this.servedDate;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.receivedResponseMillis);
                if (time > 0) {
                    return time;
                }
            } else if (this.lastModified != null) {
                List list = this.cacheResponse.g0().a.g;
                if (list == null) {
                    string = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    xj6.u(list, sb);
                    string = sb.toString();
                }
                if (string == null) {
                    Date date3 = this.servedDate;
                    long time2 = date3 != null ? date3.getTime() : this.sentRequestMillis;
                    Date date4 = this.lastModified;
                    date4.getClass();
                    long time3 = time2 - date4.getTime();
                    if (time3 > 0) {
                        return time3 / 10;
                    }
                }
            }
            return 0L;
        }

        private final boolean hasConditions(ou8 request) {
            request.getClass();
            zh4 zh4Var = request.c;
            return (zh4Var.c("If-Modified-Since") == null && zh4Var.c("If-None-Match") == null) ? false : true;
        }

        private final boolean isFreshnessLifetimeHeuristic() {
            fx8 fx8Var = this.cacheResponse;
            fx8Var.getClass();
            return fx8Var.h().c == -1 && this.expires == null;
        }

        @NotNull
        public final CacheStrategy compute() {
            CacheStrategy cacheStrategyComputeCandidate = computeCandidate();
            return (cacheStrategyComputeCandidate.getNetworkRequest() == null || !this.request.a().j) ? cacheStrategyComputeCandidate : new CacheStrategy(null, null);
        }

        @NotNull
        /* JADX INFO: renamed from: getRequest$okhttp, reason: from getter */
        public final ou8 getRequest() {
            return this.request;
        }
    }

    public CacheStrategy(@Nullable ou8 ou8Var, @Nullable fx8 fx8Var) {
        this.networkRequest = ou8Var;
        this.cacheResponse = fx8Var;
    }

    @Nullable
    public final fx8 getCacheResponse() {
        return this.cacheResponse;
    }

    @Nullable
    public final ou8 getNetworkRequest() {
        return this.networkRequest;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/cache/CacheStrategy$Companion;", "", "<init>", "()V", "Lfx8;", "response", "Lou8;", "request", "", "isCacheable", "(Lfx8;Lou8;)Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0036  */
        public final boolean isCacheable(@NotNull fx8 response, @NotNull ou8 request) {
            response.getClass();
            request.getClass();
            int iM = response.m();
            if (iM != 200 && iM != 410 && iM != 414 && iM != 501 && iM != 203 && iM != 204) {
                if (iM == 307) {
                    if (fx8.p(response, HttpHeaders.EXPIRES) == null && response.h().c == -1 && !response.h().f && !response.h().e) {
                        return false;
                    }
                } else if (iM != 308 && iM != 404 && iM != 405) {
                    switch (iM) {
                        case 300:
                        case MRAID_ERROR_VALUE:
                            break;
                        case INVALID_IFA_STATUS_VALUE:
                            if (fx8.p(response, HttpHeaders.EXPIRES) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (response.h().b || request.a().b) ? false : true;
        }

        private Companion() {
        }
    }
}

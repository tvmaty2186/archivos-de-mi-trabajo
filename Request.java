package io.adjoe.johttp;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.util.UrlConst;
import defpackage.dv9;
import io.adjoe.utils.Time;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u001c2\u00020\u0001:\r\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&B\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\nR\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0001\u0003'()¨\u0006*"}, d2 = {"Lio/adjoe/johttp/Request;", "", "()V", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "headers", "", "", "getHeaders", "()Ljava/util/Map;", TJAdUnitConstants.String.METHOD, "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "readTimeout", "getReadTimeout", "url", "Lio/adjoe/johttp/Url;", "getUrl", "()Lio/adjoe/johttp/Url;", "Body", "BodyBuilder", "Companion", "Delete", "DeleteBuilder", "Get", "GetBuilder", "Method", "Post", "PostBuilder", "Put", "PutBuilder", "WithBody", "Lio/adjoe/johttp/Request$Delete;", "Lio/adjoe/johttp/Request$Get;", "Lio/adjoe/johttp/Request$WithBody;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class Request {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lio/adjoe/johttp/Request$Delete;", "Lio/adjoe/johttp/Request;", "url", "Lio/adjoe/johttp/Url;", "headers", "", "", "connectTimeout", "Lio/adjoe/utils/Time;", "readTimeout", "charset", "Ljava/nio/charset/Charset;", "(Lio/adjoe/johttp/Url;Ljava/util/Map;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;Ljava/nio/charset/Charset;)V", "getCharset", "()Ljava/nio/charset/Charset;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "getHeaders", "()Ljava/util/Map;", TJAdUnitConstants.String.METHOD, "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "getReadTimeout", "getUrl", "()Lio/adjoe/johttp/Url;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Delete extends Request {
        private final Charset charset;
        private final Time connectTimeout;
        private final Map<String, String> headers;
        private final Method method;
        private final Time readTimeout;
        private final Url url;

        public Delete(Url url, Map<String, String> map, Time time, Time time2, Charset charset) {
            url.getClass();
            map.getClass();
            charset.getClass();
            this.url = url;
            this.headers = map;
            this.connectTimeout = time;
            this.readTimeout = time2;
            this.charset = charset;
            this.method = Method.DELETE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Delete copy$default(Delete delete, Url url, Map map, Time time, Time time2, Charset charset, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                url = delete.url;
            }
            if ((i2 & 2) != 0) {
                map = delete.headers;
            }
            if ((i2 & 4) != 0) {
                time = delete.connectTimeout;
            }
            if ((i2 & 8) != 0) {
                time2 = delete.readTimeout;
            }
            if ((i2 & 16) != 0) {
                charset = delete.charset;
            }
            Charset charset2 = charset;
            Time time3 = time;
            return delete.copy(url, map, time3, time2, charset2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Url getUrl() {
            return this.url;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Charset getCharset() {
            return this.charset;
        }

        public final Delete copy(Url url, Map<String, String> headers, Time connectTimeout, Time readTimeout, Charset charset) {
            url.getClass();
            headers.getClass();
            charset.getClass();
            return new Delete(url, headers, connectTimeout, readTimeout, charset);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Delete)) {
                return false;
            }
            Delete delete = (Delete) other;
            return Intrinsics.b(this.url, delete.url) && Intrinsics.b(this.headers, delete.headers) && Intrinsics.b(this.connectTimeout, delete.connectTimeout) && Intrinsics.b(this.readTimeout, delete.readTimeout) && Intrinsics.b(this.charset, delete.charset);
        }

        @Override // io.adjoe.johttp.Request
        public final Charset getCharset() {
            return this.charset;
        }

        @Override // io.adjoe.johttp.Request
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        @Override // io.adjoe.johttp.Request
        public final Method getMethod() {
            return this.method;
        }

        @Override // io.adjoe.johttp.Request
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public final Url getUrl() {
            return this.url;
        }

        public final int hashCode() {
            int iB = dv9.b(this.headers, this.url.hashCode() * 31, 31);
            Time time = this.connectTimeout;
            int iHashCode = (iB + (time == null ? 0 : time.hashCode())) * 31;
            Time time2 = this.readTimeout;
            return this.charset.hashCode() + ((iHashCode + (time2 != null ? time2.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "Delete(url=" + this.url + ", headers=" + this.headers + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", charset=" + this.charset + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013J\u001a\u0010\u0011\u001a\u00020\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lio/adjoe/johttp/Request$DeleteBuilder;", "", "url", "Lio/adjoe/johttp/Url;", "(Lio/adjoe/johttp/Url;)V", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "setCharset", "(Ljava/nio/charset/Charset;)V", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "setConnectTimeout", "(Lio/adjoe/utils/Time;)V", "headers", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "readTimeout", "getReadTimeout", "setReadTimeout", "build", "Lio/adjoe/johttp/Request$Delete;", "header", "name", "value", "map", "", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DeleteBuilder {
        private Charset charset;
        private Time connectTimeout;
        private final LinkedHashMap<String, String> headers;
        private Time readTimeout;
        private final Url url;

        public DeleteBuilder(Url url) {
            url.getClass();
            this.url = url;
            this.headers = new LinkedHashMap<>();
            this.charset = Charsets.UTF_8;
        }

        public final Delete build() {
            return new Delete(this.url, kotlin.collections.b.p(this.headers), this.connectTimeout, this.readTimeout, this.charset);
        }

        public final Charset getCharset() {
            return this.charset;
        }

        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        public final DeleteBuilder header(String name, String value) {
            name.getClass();
            value.getClass();
            this.headers.put(name, value);
            return this;
        }

        public final DeleteBuilder headers(Map<String, String> map) {
            map.getClass();
            this.headers.putAll(map);
            return this;
        }

        public final void setCharset(Charset charset) {
            charset.getClass();
            this.charset = charset;
        }

        public final void setConnectTimeout(Time time) {
            this.connectTimeout = time;
        }

        public final void setReadTimeout(Time time) {
            this.readTimeout = time;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lio/adjoe/johttp/Request$Get;", "Lio/adjoe/johttp/Request;", "url", "Lio/adjoe/johttp/Url;", "headers", "", "", "connectTimeout", "Lio/adjoe/utils/Time;", "readTimeout", "charset", "Ljava/nio/charset/Charset;", "(Lio/adjoe/johttp/Url;Ljava/util/Map;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;Ljava/nio/charset/Charset;)V", "getCharset", "()Ljava/nio/charset/Charset;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "getHeaders", "()Ljava/util/Map;", TJAdUnitConstants.String.METHOD, "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "getReadTimeout", "getUrl", "()Lio/adjoe/johttp/Url;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Get extends Request {
        private final Charset charset;
        private final Time connectTimeout;
        private final Map<String, String> headers;
        private final Method method;
        private final Time readTimeout;
        private final Url url;

        public Get(Url url, Map<String, String> map, Time time, Time time2, Charset charset) {
            url.getClass();
            map.getClass();
            charset.getClass();
            this.url = url;
            this.headers = map;
            this.connectTimeout = time;
            this.readTimeout = time2;
            this.charset = charset;
            this.method = Method.GET;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Get copy$default(Get get, Url url, Map map, Time time, Time time2, Charset charset, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                url = get.url;
            }
            if ((i2 & 2) != 0) {
                map = get.headers;
            }
            if ((i2 & 4) != 0) {
                time = get.connectTimeout;
            }
            if ((i2 & 8) != 0) {
                time2 = get.readTimeout;
            }
            if ((i2 & 16) != 0) {
                charset = get.charset;
            }
            Charset charset2 = charset;
            Time time3 = time;
            return get.copy(url, map, time3, time2, charset2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Url getUrl() {
            return this.url;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Charset getCharset() {
            return this.charset;
        }

        public final Get copy(Url url, Map<String, String> headers, Time connectTimeout, Time readTimeout, Charset charset) {
            url.getClass();
            headers.getClass();
            charset.getClass();
            return new Get(url, headers, connectTimeout, readTimeout, charset);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Get)) {
                return false;
            }
            Get get = (Get) other;
            return Intrinsics.b(this.url, get.url) && Intrinsics.b(this.headers, get.headers) && Intrinsics.b(this.connectTimeout, get.connectTimeout) && Intrinsics.b(this.readTimeout, get.readTimeout) && Intrinsics.b(this.charset, get.charset);
        }

        @Override // io.adjoe.johttp.Request
        public final Charset getCharset() {
            return this.charset;
        }

        @Override // io.adjoe.johttp.Request
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        @Override // io.adjoe.johttp.Request
        public final Method getMethod() {
            return this.method;
        }

        @Override // io.adjoe.johttp.Request
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public final Url getUrl() {
            return this.url;
        }

        public final int hashCode() {
            int iB = dv9.b(this.headers, this.url.hashCode() * 31, 31);
            Time time = this.connectTimeout;
            int iHashCode = (iB + (time == null ? 0 : time.hashCode())) * 31;
            Time time2 = this.readTimeout;
            return this.charset.hashCode() + ((iHashCode + (time2 != null ? time2.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "Get(url=" + this.url + ", headers=" + this.headers + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", charset=" + this.charset + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013J\u001a\u0010\u0011\u001a\u00020\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lio/adjoe/johttp/Request$GetBuilder;", "", "url", "Lio/adjoe/johttp/Url;", "(Lio/adjoe/johttp/Url;)V", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "setCharset", "(Ljava/nio/charset/Charset;)V", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "setConnectTimeout", "(Lio/adjoe/utils/Time;)V", "headers", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "readTimeout", "getReadTimeout", "setReadTimeout", "build", "Lio/adjoe/johttp/Request$Get;", "header", "name", "value", "map", "", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class GetBuilder {
        private Charset charset;
        private Time connectTimeout;
        private final LinkedHashMap<String, String> headers;
        private Time readTimeout;
        private final Url url;

        public GetBuilder(Url url) {
            url.getClass();
            this.url = url;
            this.headers = new LinkedHashMap<>();
            this.charset = Charsets.UTF_8;
        }

        public final Get build() {
            return new Get(this.url, kotlin.collections.b.p(this.headers), this.connectTimeout, this.readTimeout, this.charset);
        }

        public final Charset getCharset() {
            return this.charset;
        }

        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        public final GetBuilder header(String name, String value) {
            name.getClass();
            value.getClass();
            this.headers.put(name, value);
            return this;
        }

        public final GetBuilder headers(Map<String, String> map) {
            map.getClass();
            this.headers.putAll(map);
            return this;
        }

        public final void setCharset(Charset charset) {
            charset.getClass();
            this.charset = charset;
        }

        public final void setConnectTimeout(Time time) {
            this.connectTimeout = time;
        }

        public final void setReadTimeout(Time time) {
            this.readTimeout = time;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/johttp/Request$Method;", "", "(Ljava/lang/String;I)V", "GET", "POST", "PUT", "DELETE", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum Method {
        GET,
        POST,
        PUT,
        DELETE;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lio/adjoe/johttp/Request$Post;", "Lio/adjoe/johttp/Request$WithBody;", "url", "Lio/adjoe/johttp/Url;", "headers", "", "", "connectTimeout", "Lio/adjoe/utils/Time;", "readTimeout", "charset", "Ljava/nio/charset/Charset;", TtmlNode.TAG_BODY, "Lio/adjoe/johttp/Request$Body;", "(Lio/adjoe/johttp/Url;Ljava/util/Map;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;Ljava/nio/charset/Charset;Lio/adjoe/johttp/Request$Body;)V", "getBody", "()Lio/adjoe/johttp/Request$Body;", "getCharset", "()Ljava/nio/charset/Charset;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "getHeaders", "()Ljava/util/Map;", TJAdUnitConstants.String.METHOD, "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "getReadTimeout", "getUrl", "()Lio/adjoe/johttp/Url;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Post extends WithBody {
        private final Body body;
        private final Charset charset;
        private final Time connectTimeout;
        private final Map<String, String> headers;
        private final Method method;
        private final Time readTimeout;
        private final Url url;

        public Post(Url url, Map<String, String> map, Time time, Time time2, Charset charset, Body body) {
            url.getClass();
            map.getClass();
            charset.getClass();
            body.getClass();
            this.url = url;
            this.headers = map;
            this.connectTimeout = time;
            this.readTimeout = time2;
            this.charset = charset;
            this.body = body;
            this.method = Method.POST;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Post copy$default(Post post, Url url, Map map, Time time, Time time2, Charset charset, Body body, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                url = post.url;
            }
            if ((i2 & 2) != 0) {
                map = post.headers;
            }
            if ((i2 & 4) != 0) {
                time = post.connectTimeout;
            }
            if ((i2 & 8) != 0) {
                time2 = post.readTimeout;
            }
            if ((i2 & 16) != 0) {
                charset = post.charset;
            }
            if ((i2 & 32) != 0) {
                body = post.body;
            }
            Charset charset2 = charset;
            Body body2 = body;
            return post.copy(url, map, time, time2, charset2, body2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Url getUrl() {
            return this.url;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Charset getCharset() {
            return this.charset;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Body getBody() {
            return this.body;
        }

        public final Post copy(Url url, Map<String, String> headers, Time connectTimeout, Time readTimeout, Charset charset, Body body) {
            url.getClass();
            headers.getClass();
            charset.getClass();
            body.getClass();
            return new Post(url, headers, connectTimeout, readTimeout, charset, body);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Post)) {
                return false;
            }
            Post post = (Post) other;
            return Intrinsics.b(this.url, post.url) && Intrinsics.b(this.headers, post.headers) && Intrinsics.b(this.connectTimeout, post.connectTimeout) && Intrinsics.b(this.readTimeout, post.readTimeout) && Intrinsics.b(this.charset, post.charset) && Intrinsics.b(this.body, post.body);
        }

        @Override // io.adjoe.johttp.Request.WithBody
        public final Body getBody() {
            return this.body;
        }

        @Override // io.adjoe.johttp.Request
        public final Charset getCharset() {
            return this.charset;
        }

        @Override // io.adjoe.johttp.Request
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        @Override // io.adjoe.johttp.Request
        public final Method getMethod() {
            return this.method;
        }

        @Override // io.adjoe.johttp.Request
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public final Url getUrl() {
            return this.url;
        }

        public final int hashCode() {
            int iB = dv9.b(this.headers, this.url.hashCode() * 31, 31);
            Time time = this.connectTimeout;
            int iHashCode = (iB + (time == null ? 0 : time.hashCode())) * 31;
            Time time2 = this.readTimeout;
            int iHashCode2 = time2 != null ? time2.hashCode() : 0;
            return this.body.hashCode() + ((this.charset.hashCode() + ((iHashCode + iHashCode2) * 31)) * 31);
        }

        public final String toString() {
            return "Post(url=" + this.url + ", headers=" + this.headers + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", charset=" + this.charset + ", body=" + this.body + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0019j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lio/adjoe/johttp/Request$PostBuilder;", "", "Lio/adjoe/johttp/Url;", "url", "<init>", "(Lio/adjoe/johttp/Url;)V", "", "name", "value", "header", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/johttp/Request$PostBuilder;", "", "map", "headers", "(Ljava/util/Map;)Lio/adjoe/johttp/Request$PostBuilder;", "Lkotlin/Function1;", "Lio/adjoe/johttp/Request$BodyBuilder;", "", "block", TtmlNode.TAG_BODY, "(Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$PostBuilder;", "Lio/adjoe/johttp/Request$Post;", "build", "()Lio/adjoe/johttp/Request$Post;", "Lio/adjoe/johttp/Url;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "bodyBuilder", "Lio/adjoe/johttp/Request$BodyBuilder;", "Lio/adjoe/utils/Time;", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "setConnectTimeout", "(Lio/adjoe/utils/Time;)V", "readTimeout", "getReadTimeout", "setReadTimeout", "Ljava/nio/charset/Charset;", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "setCharset", "(Ljava/nio/charset/Charset;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PostBuilder {
        private final BodyBuilder bodyBuilder;
        private Charset charset;
        private Time connectTimeout;
        private final LinkedHashMap<String, String> headers;
        private Time readTimeout;
        private final Url url;

        public PostBuilder(Url url) {
            url.getClass();
            this.url = url;
            this.headers = new LinkedHashMap<>();
            this.bodyBuilder = new BodyBuilder();
            this.charset = Charsets.UTF_8;
        }

        public final PostBuilder body(Function1<? super BodyBuilder, Unit> block) {
            block.getClass();
            block.invoke(this.bodyBuilder);
            return this;
        }

        public final Post build() {
            return new Post(this.url, kotlin.collections.b.p(this.headers), this.connectTimeout, this.readTimeout, this.charset, this.bodyBuilder.getBody());
        }

        public final Charset getCharset() {
            return this.charset;
        }

        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        public final PostBuilder header(String name, String value) {
            name.getClass();
            value.getClass();
            this.headers.put(name, value);
            return this;
        }

        public final PostBuilder headers(Map<String, String> map) {
            map.getClass();
            this.headers.putAll(map);
            return this;
        }

        public final void setCharset(Charset charset) {
            charset.getClass();
            this.charset = charset;
        }

        public final void setConnectTimeout(Time time) {
            this.connectTimeout = time;
        }

        public final void setReadTimeout(Time time) {
            this.readTimeout = time;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lio/adjoe/johttp/Request$Put;", "Lio/adjoe/johttp/Request$WithBody;", "url", "Lio/adjoe/johttp/Url;", "headers", "", "", "connectTimeout", "Lio/adjoe/utils/Time;", "readTimeout", "charset", "Ljava/nio/charset/Charset;", TtmlNode.TAG_BODY, "Lio/adjoe/johttp/Request$Body;", "(Lio/adjoe/johttp/Url;Ljava/util/Map;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;Ljava/nio/charset/Charset;Lio/adjoe/johttp/Request$Body;)V", "getBody", "()Lio/adjoe/johttp/Request$Body;", "getCharset", "()Ljava/nio/charset/Charset;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "getHeaders", "()Ljava/util/Map;", TJAdUnitConstants.String.METHOD, "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "getReadTimeout", "getUrl", "()Lio/adjoe/johttp/Url;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Put extends WithBody {
        private final Body body;
        private final Charset charset;
        private final Time connectTimeout;
        private final Map<String, String> headers;
        private final Method method;
        private final Time readTimeout;
        private final Url url;

        public Put(Url url, Map<String, String> map, Time time, Time time2, Charset charset, Body body) {
            url.getClass();
            map.getClass();
            charset.getClass();
            body.getClass();
            this.url = url;
            this.headers = map;
            this.connectTimeout = time;
            this.readTimeout = time2;
            this.charset = charset;
            this.body = body;
            this.method = Method.PUT;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Put copy$default(Put put, Url url, Map map, Time time, Time time2, Charset charset, Body body, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                url = put.url;
            }
            if ((i2 & 2) != 0) {
                map = put.headers;
            }
            if ((i2 & 4) != 0) {
                time = put.connectTimeout;
            }
            if ((i2 & 8) != 0) {
                time2 = put.readTimeout;
            }
            if ((i2 & 16) != 0) {
                charset = put.charset;
            }
            if ((i2 & 32) != 0) {
                body = put.body;
            }
            Charset charset2 = charset;
            Body body2 = body;
            return put.copy(url, map, time, time2, charset2, body2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Url getUrl() {
            return this.url;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Charset getCharset() {
            return this.charset;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Body getBody() {
            return this.body;
        }

        public final Put copy(Url url, Map<String, String> headers, Time connectTimeout, Time readTimeout, Charset charset, Body body) {
            url.getClass();
            headers.getClass();
            charset.getClass();
            body.getClass();
            return new Put(url, headers, connectTimeout, readTimeout, charset, body);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Put)) {
                return false;
            }
            Put put = (Put) other;
            return Intrinsics.b(this.url, put.url) && Intrinsics.b(this.headers, put.headers) && Intrinsics.b(this.connectTimeout, put.connectTimeout) && Intrinsics.b(this.readTimeout, put.readTimeout) && Intrinsics.b(this.charset, put.charset) && Intrinsics.b(this.body, put.body);
        }

        @Override // io.adjoe.johttp.Request.WithBody
        public final Body getBody() {
            return this.body;
        }

        @Override // io.adjoe.johttp.Request
        public final Charset getCharset() {
            return this.charset;
        }

        @Override // io.adjoe.johttp.Request
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        @Override // io.adjoe.johttp.Request
        public final Method getMethod() {
            return this.method;
        }

        @Override // io.adjoe.johttp.Request
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public final Url getUrl() {
            return this.url;
        }

        public final int hashCode() {
            int iB = dv9.b(this.headers, this.url.hashCode() * 31, 31);
            Time time = this.connectTimeout;
            int iHashCode = (iB + (time == null ? 0 : time.hashCode())) * 31;
            Time time2 = this.readTimeout;
            int iHashCode2 = time2 != null ? time2.hashCode() : 0;
            return this.body.hashCode() + ((this.charset.hashCode() + ((iHashCode + iHashCode2) * 31)) * 31);
        }

        public final String toString() {
            return "Put(url=" + this.url + ", headers=" + this.headers + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", charset=" + this.charset + ", body=" + this.body + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0019j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lio/adjoe/johttp/Request$PutBuilder;", "", "Lio/adjoe/johttp/Url;", "url", "<init>", "(Lio/adjoe/johttp/Url;)V", "", "name", "value", "header", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/johttp/Request$PutBuilder;", "", "map", "headers", "(Ljava/util/Map;)Lio/adjoe/johttp/Request$PutBuilder;", "Lkotlin/Function1;", "Lio/adjoe/johttp/Request$BodyBuilder;", "", "block", TtmlNode.TAG_BODY, "(Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$PutBuilder;", "Lio/adjoe/johttp/Request$Put;", "build", "()Lio/adjoe/johttp/Request$Put;", "Lio/adjoe/johttp/Url;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "bodyBuilder", "Lio/adjoe/johttp/Request$BodyBuilder;", "Lio/adjoe/utils/Time;", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "setConnectTimeout", "(Lio/adjoe/utils/Time;)V", "readTimeout", "getReadTimeout", "setReadTimeout", "Ljava/nio/charset/Charset;", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "setCharset", "(Ljava/nio/charset/Charset;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PutBuilder {
        private final BodyBuilder bodyBuilder;
        private Charset charset;
        private Time connectTimeout;
        private final LinkedHashMap<String, String> headers;
        private Time readTimeout;
        private final Url url;

        public PutBuilder(Url url) {
            url.getClass();
            this.url = url;
            this.headers = new LinkedHashMap<>();
            this.bodyBuilder = new BodyBuilder();
            this.charset = Charsets.UTF_8;
        }

        public final PutBuilder body(Function1<? super BodyBuilder, Unit> block) {
            block.getClass();
            block.invoke(this.bodyBuilder);
            return this;
        }

        public final Put build() {
            return new Put(this.url, kotlin.collections.b.p(this.headers), this.connectTimeout, this.readTimeout, this.charset, this.bodyBuilder.getBody());
        }

        public final Charset getCharset() {
            return this.charset;
        }

        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        public final PutBuilder header(String name, String value) {
            name.getClass();
            value.getClass();
            this.headers.put(name, value);
            return this;
        }

        public final PutBuilder headers(Map<String, String> map) {
            map.getClass();
            this.headers.putAll(map);
            return this;
        }

        public final void setCharset(Charset charset) {
            charset.getClass();
            this.charset = charset;
        }

        public final void setConnectTimeout(Time time) {
            this.connectTimeout = time;
        }

        public final void setReadTimeout(Time time) {
            this.readTimeout = time;
        }
    }

    private Request() {
    }

    public abstract Charset getCharset();

    public abstract Time getConnectTimeout();

    public abstract Map<String, String> getHeaders();

    public abstract Method getMethod();

    public abstract Time getReadTimeout();

    public abstract Url getUrl();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u001b\u001a\u00020\u0012\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0014\b\n\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJE\u0010\u001d\u001a\u00020\u0016\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0014\b\n\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u001f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010 J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u001f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000f\u0010!J+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u001f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0013\u0010\"J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u001f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0017\u0010#JE\u0010\u001b\u001a\u00020\u0012\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00028\u00002\u0014\b\n\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010$JE\u0010\u001d\u001a\u00020\u0016\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00028\u00002\u0014\b\n\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010%J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001f¢\u0006\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"Lio/adjoe/johttp/Request$Companion;", "", "<init>", "()V", "Lio/adjoe/johttp/Url;", "url", "Lkotlin/Function1;", "Lio/adjoe/johttp/Request$GetBuilder;", "", "block", "Lio/adjoe/johttp/Request$Get;", "get", "(Lio/adjoe/johttp/Url;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Get;", "Lio/adjoe/johttp/Request$DeleteBuilder;", "Lio/adjoe/johttp/Request$Delete;", RequestParameters.SUBRESOURCE_DELETE, "(Lio/adjoe/johttp/Url;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Delete;", "Lio/adjoe/johttp/Request$PostBuilder;", "Lio/adjoe/johttp/Request$Post;", "post", "(Lio/adjoe/johttp/Url;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Post;", "Lio/adjoe/johttp/Request$PutBuilder;", "Lio/adjoe/johttp/Request$Put;", "put", "(Lio/adjoe/johttp/Url;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Put;", "B", TtmlNode.TAG_BODY, "postJson", "(Lio/adjoe/johttp/Url;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Post;", "putJson", "(Lio/adjoe/johttp/Url;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Put;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Get;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Delete;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Post;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Put;", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Post;", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Put;", "s", "stringToUrl", "(Ljava/lang/String;)Lio/adjoe/johttp/Url;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Delete delete$default(Companion companion, Url url, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                function1 = new Function1<DeleteBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$delete$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Request.DeleteBuilder) obj2);
                        return Unit.a;
                    }

                    public final void invoke(Request.DeleteBuilder deleteBuilder) {
                        deleteBuilder.getClass();
                    }
                };
            }
            return companion.delete(url, (Function1<? super DeleteBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Get get$default(Companion companion, Url url, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                function1 = new Function1<GetBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$get$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Request.GetBuilder) obj2);
                        return Unit.a;
                    }

                    public final void invoke(Request.GetBuilder getBuilder) {
                        getBuilder.getClass();
                    }
                };
            }
            return companion.get(url, (Function1<? super GetBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Post post$default(Companion companion, Url url, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                function1 = new Function1<PostBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$post$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Request.PostBuilder) obj2);
                        return Unit.a;
                    }

                    public final void invoke(Request.PostBuilder postBuilder) {
                        postBuilder.getClass();
                    }
                };
            }
            return companion.post(url, (Function1<? super PostBuilder, Unit>) function1);
        }

        public static Post postJson$default(Companion companion, String str, Object obj, Function1 function1, int i2, Object obj2) {
            if ((i2 & 4) != 0) {
                function1 = new Function1<PostBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$postJson$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((Request.PostBuilder) obj3);
                        return Unit.a;
                    }

                    public final void invoke(Request.PostBuilder postBuilder) {
                        postBuilder.getClass();
                    }
                };
            }
            str.getClass();
            obj.getClass();
            function1.getClass();
            companion.stringToUrl(str);
            Intrinsics.g();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Put put$default(Companion companion, Url url, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                function1 = new Function1<PutBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$put$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Request.PutBuilder) obj2);
                        return Unit.a;
                    }

                    public final void invoke(Request.PutBuilder putBuilder) {
                        putBuilder.getClass();
                    }
                };
            }
            return companion.put(url, (Function1<? super PutBuilder, Unit>) function1);
        }

        public static Put putJson$default(Companion companion, String str, Object obj, Function1 function1, int i2, Object obj2) {
            if ((i2 & 4) != 0) {
                function1 = new Function1<PutBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$putJson$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((Request.PutBuilder) obj3);
                        return Unit.a;
                    }

                    public final void invoke(Request.PutBuilder putBuilder) {
                        putBuilder.getClass();
                    }
                };
            }
            str.getClass();
            obj.getClass();
            function1.getClass();
            companion.stringToUrl(str);
            Intrinsics.g();
            throw null;
        }

        public final Delete delete(Url url, Function1<? super DeleteBuilder, Unit> block) {
            url.getClass();
            block.getClass();
            DeleteBuilder deleteBuilder = new DeleteBuilder(url);
            block.invoke(deleteBuilder);
            return deleteBuilder.build();
        }

        public final Get get(Url url, Function1<? super GetBuilder, Unit> block) {
            url.getClass();
            block.getClass();
            GetBuilder getBuilder = new GetBuilder(url);
            block.invoke(getBuilder);
            return getBuilder.build();
        }

        public final Post post(Url url, Function1<? super PostBuilder, Unit> block) {
            url.getClass();
            block.getClass();
            PostBuilder postBuilder = new PostBuilder(url);
            block.invoke(postBuilder);
            return postBuilder.build();
        }

        public final <B> Post postJson(String url, B body, Function1<? super PostBuilder, Unit> block) {
            url.getClass();
            body.getClass();
            block.getClass();
            stringToUrl(url);
            Intrinsics.g();
            throw null;
        }

        public final Put put(Url url, Function1<? super PutBuilder, Unit> block) {
            url.getClass();
            block.getClass();
            PutBuilder putBuilder = new PutBuilder(url);
            block.invoke(putBuilder);
            return putBuilder.build();
        }

        public final <B> Put putJson(String url, B body, Function1<? super PutBuilder, Unit> block) {
            url.getClass();
            body.getClass();
            block.getClass();
            stringToUrl(url);
            Intrinsics.g();
            throw null;
        }

        public final Url stringToUrl(String s) {
            s.getClass();
            if (kotlin.text.d.y(s, "http://", false) || kotlin.text.d.y(s, UrlConst.HTTPS, false)) {
                Url.INSTANCE.getClass();
                Url.Builder builder = new Url.Builder();
                builder.withBase(s);
                return builder.build();
            }
            Url.INSTANCE.getClass();
            Url.Builder builder2 = new Url.Builder();
            builder2.withPath(s);
            return builder2.build();
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Delete delete$default(Companion companion, String str, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                function1 = new Function1<DeleteBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$delete$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Request.DeleteBuilder) obj2);
                        return Unit.a;
                    }

                    public final void invoke(Request.DeleteBuilder deleteBuilder) {
                        deleteBuilder.getClass();
                    }
                };
            }
            return companion.delete(str, (Function1<? super DeleteBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Get get$default(Companion companion, String str, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                function1 = new Function1<GetBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$get$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Request.GetBuilder) obj2);
                        return Unit.a;
                    }

                    public final void invoke(Request.GetBuilder getBuilder) {
                        getBuilder.getClass();
                    }
                };
            }
            return companion.get(str, (Function1<? super GetBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Post post$default(Companion companion, String str, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                function1 = new Function1<PostBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$post$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Request.PostBuilder) obj2);
                        return Unit.a;
                    }

                    public final void invoke(Request.PostBuilder postBuilder) {
                        postBuilder.getClass();
                    }
                };
            }
            return companion.post(str, (Function1<? super PostBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Put put$default(Companion companion, String str, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                function1 = new Function1<PutBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$put$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Request.PutBuilder) obj2);
                        return Unit.a;
                    }

                    public final void invoke(Request.PutBuilder putBuilder) {
                        putBuilder.getClass();
                    }
                };
            }
            return companion.put(str, (Function1<? super PutBuilder, Unit>) function1);
        }

        public final <B> Post postJson(Url url, B body, Function1<? super PostBuilder, Unit> block) {
            url.getClass();
            body.getClass();
            block.getClass();
            Intrinsics.g();
            throw null;
        }

        public final <B> Put putJson(Url url, B body, Function1<? super PutBuilder, Unit> block) {
            url.getClass();
            body.getClass();
            block.getClass();
            Intrinsics.g();
            throw null;
        }

        public final Delete delete(String url, Function1<? super DeleteBuilder, Unit> block) {
            url.getClass();
            block.getClass();
            return delete(stringToUrl(url), block);
        }

        public final Get get(String url, Function1<? super GetBuilder, Unit> block) {
            url.getClass();
            block.getClass();
            return get(stringToUrl(url), block);
        }

        public final Post post(String url, Function1<? super PostBuilder, Unit> block) {
            url.getClass();
            block.getClass();
            return post(stringToUrl(url), block);
        }

        public final Put put(String url, Function1<? super PutBuilder, Unit> block) {
            url.getClass();
            block.getClass();
            return put(stringToUrl(url), block);
        }

        public static Post postJson$default(Companion companion, Url url, Object obj, Function1 function1, int i2, Object obj2) {
            if ((i2 & 4) != 0) {
                function1 = new Function1<PostBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$postJson$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((Request.PostBuilder) obj3);
                        return Unit.a;
                    }

                    public final void invoke(Request.PostBuilder postBuilder) {
                        postBuilder.getClass();
                    }
                };
            }
            url.getClass();
            obj.getClass();
            function1.getClass();
            Intrinsics.g();
            throw null;
        }

        public static Put putJson$default(Companion companion, Url url, Object obj, Function1 function1, int i2, Object obj2) {
            if ((i2 & 4) != 0) {
                function1 = new Function1<PutBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$putJson$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((Request.PutBuilder) obj3);
                        return Unit.a;
                    }

                    public final void invoke(Request.PutBuilder putBuilder) {
                        putBuilder.getClass();
                    }
                };
            }
            url.getClass();
            obj.getClass();
            function1.getClass();
            Intrinsics.g();
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lio/adjoe/johttp/Request$WithBody;", "Lio/adjoe/johttp/Request;", "()V", TtmlNode.TAG_BODY, "Lio/adjoe/johttp/Request$Body;", "getBody", "()Lio/adjoe/johttp/Request$Body;", "Lio/adjoe/johttp/Request$Post;", "Lio/adjoe/johttp/Request$Put;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class WithBody extends Request {
        private WithBody() {
        }

        public abstract Body getBody();

        public WithBody(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public Request(DefaultConstructorMarker defaultConstructorMarker) {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/johttp/Request$Body;", "", "Bytes", "Empty", "Json", "Lio/adjoe/johttp/Request$Body$Bytes;", "Lio/adjoe/johttp/Request$Body$Empty;", "Lio/adjoe/johttp/Request$Body$Json;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Body {

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lio/adjoe/johttp/Request$Body$Empty;", "Lio/adjoe/johttp/Request$Body;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Empty implements Body {
            public static final Empty INSTANCE = new Empty();

            private Empty() {
            }

            public final boolean equals(Object other) {
                return this == other || (other instanceof Empty);
            }

            public final int hashCode() {
                return -200780696;
            }

            public final String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J.\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lio/adjoe/johttp/Request$Body$Json;", "B", "", "Lio/adjoe/johttp/Request$Body;", "value", "type", "Ljava/lang/Class;", "(Ljava/lang/Object;Ljava/lang/Class;)V", "getType", "()Ljava/lang/Class;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Class;)Lio/adjoe/johttp/Request$Body$Json;", "equals", "", "other", "hashCode", "", "toString", "", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Json<B> implements Body {
            private final Class<B> type;
            private final B value;

            public Json(B b, Class<B> cls) {
                b.getClass();
                cls.getClass();
                this.value = b;
                this.type = cls;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Json copy$default(Json json, Object obj, Class cls, int i2, Object obj2) {
                if ((i2 & 1) != 0) {
                    obj = json.value;
                }
                if ((i2 & 2) != 0) {
                    cls = json.type;
                }
                return json.copy(obj, cls);
            }

            public final B component1() {
                return this.value;
            }

            public final Class<B> component2() {
                return this.type;
            }

            public final Json<B> copy(B value, Class<B> type) {
                value.getClass();
                type.getClass();
                return new Json<>(value, type);
            }

            public final boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Json)) {
                    return false;
                }
                Json json = (Json) other;
                return Intrinsics.b(this.value, json.value) && Intrinsics.b(this.type, json.type);
            }

            public final Class<B> getType() {
                return this.type;
            }

            public final B getValue() {
                return this.value;
            }

            public final int hashCode() {
                return this.type.hashCode() + (this.value.hashCode() * 31);
            }

            public final String toString() {
                return "Json(value=" + this.value + ", type=" + this.type + ')';
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/adjoe/johttp/Request$Body$Bytes;", "Lio/adjoe/johttp/Request$Body;", "bytes", "", "contentType", "", "([BLjava/lang/String;)V", "getBytes", "()[B", "getContentType", "()Ljava/lang/String;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Bytes implements Body {
            private final byte[] bytes;
            private final String contentType;

            public Bytes(byte[] bArr, String str) {
                bArr.getClass();
                this.bytes = bArr;
                this.contentType = str;
            }

            public final byte[] getBytes() {
                return this.bytes;
            }

            public final String getContentType() {
                return this.contentType;
            }

            public /* synthetic */ Bytes(byte[] bArr, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(bArr, (i2 & 2) != 0 ? null : str);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\r\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0006J\u001a\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u000b\u001a\u00020\u0000J\"\u0010\f\u001a\u00020\u0000\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\u00012\u0006\u0010\u000e\u001a\u0002H\rH\u0086\b¢\u0006\u0002\u0010\u000fJ+\u0010\f\u001a\u00020\u0000\"\b\b\u0000\u0010\r*\u00020\u00012\u0006\u0010\u000e\u001a\u0002H\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\r0\u0011¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lio/adjoe/johttp/Request$BodyBuilder;", "", "()V", TtmlNode.TAG_BODY, "Lio/adjoe/johttp/Request$Body;", "build", "build$johttp_productionRelease", "bytes", "", "contentType", "", "empty", "json", "B", "value", "(Ljava/lang/Object;)Lio/adjoe/johttp/Request$BodyBuilder;", "type", "Ljava/lang/Class;", "(Ljava/lang/Object;Ljava/lang/Class;)Lio/adjoe/johttp/Request$BodyBuilder;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class BodyBuilder {
        private Body body = Body.Empty.INSTANCE;

        public static /* synthetic */ BodyBuilder bytes$default(BodyBuilder bodyBuilder, byte[] bArr, String str, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                str = null;
            }
            bodyBuilder.bytes(bArr, str);
            return bodyBuilder;
        }

        /* JADX INFO: renamed from: build$johttp_productionRelease, reason: from getter */
        public final Body getBody() {
            return this.body;
        }

        public final BodyBuilder bytes(byte[] bytes, String contentType) {
            bytes.getClass();
            this.body = new Body.Bytes(bytes, contentType);
            return this;
        }

        public final BodyBuilder empty() {
            this.body = Body.Empty.INSTANCE;
            return this;
        }

        public final <B> BodyBuilder json(B value, Class<B> type) {
            value.getClass();
            type.getClass();
            this.body = new Body.Json(value, type);
            return this;
        }

        public final <B> BodyBuilder json(B value) {
            value.getClass();
            Intrinsics.g();
            throw null;
        }
    }
}

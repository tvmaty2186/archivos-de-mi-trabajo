package io.adjoe.johttp;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tapjoy.TJAdUnitConstants;
import defpackage.do3;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eJ\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\bR%\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lio/adjoe/johttp/Url;", "", "", "effectiveBase", "encodedBaseAndPath$johttp_productionRelease", "(Ljava/lang/String;)Ljava/lang/String;", "encodedBaseAndPath", "encodedQuery$johttp_productionRelease", "()Ljava/lang/String;", "encodedQuery", "toString", "a", "Ljava/lang/String;", "getBase", "base", "b", "getPath", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "c", "Ljava/util/Map;", "getQueryParams", "()Ljava/util/Map;", "queryParams", "Ljava/nio/charset/Charset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "charset", "Companion", "Builder", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Url {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String path;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map queryParams;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Charset charset;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u00002\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lio/adjoe/johttp/Url$Builder;", "", "<init>", "()V", "", "base", "withBase", "(Ljava/lang/String;)Lio/adjoe/johttp/Url$Builder;", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "withPath", "extra", "appendPath", "name", "value", "withQuery", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/johttp/Url$Builder;", "", TJAdUnitConstants.String.BEACON_PARAMS, "withQueries", "(Ljava/util/Map;)Lio/adjoe/johttp/Url$Builder;", "Ljava/nio/charset/Charset;", "cs", "withCharset", "(Ljava/nio/charset/Charset;)Lio/adjoe/johttp/Url$Builder;", "Lio/adjoe/johttp/Url;", "build", "()Lio/adjoe/johttp/Url;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        public String a;
        public String b = "";
        public final LinkedHashMap c = new LinkedHashMap();
        public Charset d;

        public Builder() {
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            this.d = charset;
        }

        public final Builder appendPath(String extra) {
            extra.getClass();
            StringBuilder sb = new StringBuilder();
            String str = this.b;
            if (StringsKt.V(str)) {
                str = "/";
            }
            sb.append(StringsKt.A0(str, '/'));
            sb.append('/');
            sb.append(StringsKt.a0(extra, "/"));
            this.b = sb.toString();
            return this;
        }

        public final Url build() {
            return new Url(this.a, this.b, kotlin.collections.b.p(this.c), this.d, null);
        }

        public final Builder withBase(String base) {
            this.a = base != null ? StringsKt.A0(base, '/') : null;
            return this;
        }

        public final Builder withCharset(Charset cs) {
            cs.getClass();
            this.d = cs;
            return this;
        }

        public final Builder withPath(String path) {
            path.getClass();
            if (!kotlin.text.d.y(path, "/", false)) {
                path = "/".concat(path);
            }
            this.b = path;
            return this;
        }

        public final Builder withQueries(Map<String, String> params) {
            params.getClass();
            this.c.putAll(params);
            return this;
        }

        public final Builder withQuery(String name, String value) {
            name.getClass();
            this.c.put(name, value);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/johttp/Url$Companion;", "", "Lio/adjoe/johttp/Url$Builder;", "builder", "()Lio/adjoe/johttp/Url$Builder;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final Builder builder() {
            return new Builder();
        }
    }

    public Url(String str, String str2, Map map, Charset charset, DefaultConstructorMarker defaultConstructorMarker) {
        this.base = str;
        this.path = str2;
        this.queryParams = map;
        this.charset = charset;
    }

    public final String encodedBaseAndPath$johttp_productionRelease(String effectiveBase) {
        String strConcat;
        effectiveBase.getClass();
        String strA0 = StringsKt.A0(effectiveBase, '/');
        if (StringsKt.V(this.path)) {
            strConcat = "";
        } else {
            strConcat = this.path;
            if (!kotlin.text.d.y(strConcat, "/", false)) {
                strConcat = "/".concat(strConcat);
            }
        }
        return do3.i(strA0, strConcat);
    }

    public final String encodedQuery$johttp_productionRelease() {
        return this.queryParams.isEmpty() ? "" : "?".concat(CollectionsKt.U(this.queryParams.entrySet(), "&", null, null, new x(this), 30));
    }

    public final String getBase() {
        return this.base;
    }

    public final Charset getCharset() {
        return this.charset;
    }

    public final String getPath() {
        return this.path;
    }

    public final Map<String, String> getQueryParams() {
        return this.queryParams;
    }

    public final String toString() {
        String str = this.base;
        if (str == null) {
            str = "";
        }
        if (StringsKt.V(str)) {
            str = "";
        }
        String strEncodedBaseAndPath$johttp_productionRelease = encodedBaseAndPath$johttp_productionRelease(str);
        return StringsKt.V(strEncodedBaseAndPath$johttp_productionRelease) ? "" : strEncodedBaseAndPath$johttp_productionRelease.concat(encodedQuery$johttp_productionRelease());
    }
}

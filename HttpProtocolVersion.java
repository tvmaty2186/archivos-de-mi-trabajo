package io.ktor.http;

import defpackage.ij6;
import kotlin.Metadata;
import org.apache.http.HttpVersion;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/HttpProtocolVersion;", "", "Companion", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HttpProtocolVersion {
    public static final Companion d = new Companion(0);
    public static final HttpProtocolVersion e = new HttpProtocolVersion(HttpVersion.HTTP, 2, 0);
    public static final HttpProtocolVersion f = new HttpProtocolVersion(HttpVersion.HTTP, 1, 1);
    public static final HttpProtocolVersion g = new HttpProtocolVersion(HttpVersion.HTTP, 1, 0);
    public final String a;
    public final int b;
    public final int c;

    public HttpProtocolVersion(String str, int i2, int i3) {
        this.a = str;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpProtocolVersion)) {
            return false;
        }
        HttpProtocolVersion httpProtocolVersion = (HttpProtocolVersion) obj;
        return this.a.equals(httpProtocolVersion.a) && this.b == httpProtocolVersion.b && this.c == httpProtocolVersion.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ij6.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.a + '/' + this.b + '.' + this.c;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/HttpProtocolVersion$Companion;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}

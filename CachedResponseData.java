package io.ktor.client.plugins.cache.storage;

import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CachedResponseData {
    public final Url a;
    public final HttpStatusCode b;
    public final GMTDate c;
    public final GMTDate d;
    public final HttpProtocolVersion e;
    public final GMTDate f;
    public final Headers g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f3285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f3286i;

    public CachedResponseData(Url url, HttpStatusCode httpStatusCode, GMTDate gMTDate, GMTDate gMTDate2, HttpProtocolVersion httpProtocolVersion, GMTDate gMTDate3, Headers headers, Map map, byte[] bArr) {
        url.getClass();
        httpStatusCode.getClass();
        gMTDate.getClass();
        gMTDate2.getClass();
        httpProtocolVersion.getClass();
        gMTDate3.getClass();
        headers.getClass();
        map.getClass();
        bArr.getClass();
        this.a = url;
        this.b = httpStatusCode;
        this.c = gMTDate;
        this.d = gMTDate2;
        this.e = httpProtocolVersion;
        this.f = gMTDate3;
        this.g = headers;
        this.f3285h = map;
        this.f3286i = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CachedResponseData)) {
            return false;
        }
        CachedResponseData cachedResponseData = (CachedResponseData) obj;
        return Intrinsics.b(this.a, cachedResponseData.a) && Intrinsics.b(this.f3285h, cachedResponseData.f3285h);
    }

    public final int hashCode() {
        return this.f3285h.hashCode() + (this.a.hashCode() * 31);
    }
}

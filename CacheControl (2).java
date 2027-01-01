package io.ktor.client.plugins.cache;

import io.ktor.http.HeaderValue;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/cache/CacheControl;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CacheControl {
    public static final CacheControl a = new CacheControl();
    public static final HeaderValue b = new HeaderValue("no-store");
    public static final HeaderValue c = new HeaderValue("no-cache");
    public static final HeaderValue d = new HeaderValue("private");
    public static final HeaderValue e = new HeaderValue("only-if-cached");
    public static final HeaderValue f = new HeaderValue("must-revalidate");

    private CacheControl() {
    }
}

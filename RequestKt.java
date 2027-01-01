package io.adjoe.johttp;

import defpackage.l2c;
import io.adjoe.utils.Time;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u001a\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006\u001a;\u0010\b\u001a\u00020\u0001*\u00020\u00012*\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b0\n\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\u0010\f\u001a\"\u0010\r\u001a\u00020\u0001*\u00020\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¨\u0006\u0011"}, d2 = {"withCharset", "Lio/adjoe/johttp/Request;", "charset", "Ljava/nio/charset/Charset;", "withHeader", "name", "", "value", "withHeaders", "headers", "", "Lkotlin/Pair;", "(Lio/adjoe/johttp/Request;[Lkotlin/Pair;)Lio/adjoe/johttp/Request;", "withTimeouts", "connect", "Lio/adjoe/utils/Time;", "read", "johttp_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class RequestKt {
    public static final Request withCharset(Request request, Charset charset) {
        request.getClass();
        charset.getClass();
        if (request instanceof Request.Get) {
            return Request.Get.copy$default((Request.Get) request, null, null, null, null, charset, 15, null);
        }
        if (request instanceof Request.Delete) {
            return Request.Delete.copy$default((Request.Delete) request, null, null, null, null, charset, 15, null);
        }
        if (request instanceof Request.Post) {
            return Request.Post.copy$default((Request.Post) request, null, null, null, null, charset, null, 47, null);
        }
        if (request instanceof Request.Put) {
            return Request.Put.copy$default((Request.Put) request, null, null, null, null, charset, null, 47, null);
        }
        l2c.g();
        return null;
    }

    public static final Request withHeader(Request request, String str, String str2) {
        request.getClass();
        str.getClass();
        str2.getClass();
        if (request instanceof Request.Get) {
            return Request.Get.copy$default((Request.Get) request, null, kotlin.collections.b.l(request.getHeaders(), new Pair(str, str2)), null, null, null, 29, null);
        }
        if (request instanceof Request.Delete) {
            return Request.Delete.copy$default((Request.Delete) request, null, kotlin.collections.b.l(request.getHeaders(), new Pair(str, str2)), null, null, null, 29, null);
        }
        if (request instanceof Request.Post) {
            return Request.Post.copy$default((Request.Post) request, null, kotlin.collections.b.l(request.getHeaders(), new Pair(str, str2)), null, null, null, null, 61, null);
        }
        if (request instanceof Request.Put) {
            return Request.Put.copy$default((Request.Put) request, null, kotlin.collections.b.l(request.getHeaders(), new Pair(str, str2)), null, null, null, null, 61, null);
        }
        l2c.g();
        return null;
    }

    public static final Request withHeaders(Request request, Pair<String, String>... pairArr) {
        request.getClass();
        pairArr.getClass();
        if (request instanceof Request.Get) {
            return Request.Get.copy$default((Request.Get) request, null, kotlin.collections.b.m(request.getHeaders(), pairArr), null, null, null, 29, null);
        }
        if (request instanceof Request.Delete) {
            return Request.Delete.copy$default((Request.Delete) request, null, kotlin.collections.b.m(request.getHeaders(), pairArr), null, null, null, 29, null);
        }
        if (request instanceof Request.Post) {
            return Request.Post.copy$default((Request.Post) request, null, kotlin.collections.b.m(request.getHeaders(), pairArr), null, null, null, null, 61, null);
        }
        if (request instanceof Request.Put) {
            return Request.Put.copy$default((Request.Put) request, null, kotlin.collections.b.m(request.getHeaders(), pairArr), null, null, null, null, 61, null);
        }
        l2c.g();
        return null;
    }

    public static final Request withTimeouts(Request request, Time time, Time time2) {
        request.getClass();
        if (request instanceof Request.Get) {
            return Request.Get.copy$default((Request.Get) request, null, null, time, time2, null, 19, null);
        }
        if (request instanceof Request.Delete) {
            return Request.Delete.copy$default((Request.Delete) request, null, null, time, time2, null, 19, null);
        }
        if (request instanceof Request.Post) {
            return Request.Post.copy$default((Request.Post) request, null, null, time, time2, null, null, 51, null);
        }
        if (request instanceof Request.Put) {
            return Request.Put.copy$default((Request.Put) request, null, null, time, time2, null, null, 51, null);
        }
        l2c.g();
        return null;
    }

    public static /* synthetic */ Request withTimeouts$default(Request request, Time time, Time time2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            time = request.getConnectTimeout();
        }
        if ((i2 & 2) != 0) {
            time2 = request.getReadTimeout();
        }
        return withTimeouts(request, time, time2);
    }
}

package okhttp3.internal.http;

import defpackage.ou8;
import defpackage.vm4;
import defpackage.yz0;
import java.net.Proxy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/http/RequestLine;", "", "<init>", "()V", "Lou8;", "request", "Ljava/net/Proxy$Type;", "proxyType", "", "includeAuthorityInRequestLine", "(Lou8;Ljava/net/Proxy$Type;)Z", "", "get", "(Lou8;Ljava/net/Proxy$Type;)Ljava/lang/String;", "Lvm4;", "url", "requestPath", "(Lvm4;)Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RequestLine {

    @NotNull
    public static final RequestLine INSTANCE = new RequestLine();

    private RequestLine() {
    }

    private final boolean includeAuthorityInRequestLine(ou8 request, Proxy.Type proxyType) {
        return !request.a.j && proxyType == Proxy.Type.HTTP;
    }

    @NotNull
    public final String get(@NotNull ou8 request, @NotNull Proxy.Type proxyType) {
        request.getClass();
        proxyType.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(request.b);
        sb.append(' ');
        RequestLine requestLine = INSTANCE;
        boolean zIncludeAuthorityInRequestLine = requestLine.includeAuthorityInRequestLine(request, proxyType);
        vm4 vm4Var = request.a;
        if (zIncludeAuthorityInRequestLine) {
            sb.append(vm4Var);
        } else {
            sb.append(requestLine.requestPath(vm4Var));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    @NotNull
    public final String requestPath(@NotNull vm4 url) {
        url.getClass();
        String strB = url.b();
        String strD = url.d();
        return strD != null ? yz0.f('?', strB, strD) : strB;
    }
}

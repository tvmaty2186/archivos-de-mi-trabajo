package io.ktor.client.request;

import defpackage.ws1;
import io.ktor.client.call.HttpClientCall;
import io.ktor.http.HttpMessage;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/request/HttpRequest;", "Lio/ktor/http/HttpMessage;", "Lws1;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface HttpRequest extends HttpMessage, ws1 {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: getAttributes */
    Attributes getF();

    /* JADX INFO: renamed from: getContent */
    OutgoingContent getD();

    /* JADX INFO: renamed from: getCoroutineContext */
    CoroutineContext getB();

    /* JADX INFO: renamed from: getMethod */
    HttpMethod getB();

    /* JADX INFO: renamed from: getUrl */
    Url getC();

    /* JADX INFO: renamed from: u0 */
    HttpClientCall getA();
}

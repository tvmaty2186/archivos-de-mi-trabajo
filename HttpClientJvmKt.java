package io.ktor.client;

import defpackage.j2b;
import defpackage.nd4;
import defpackage.tb9;
import defpackage.xh5;
import defpackage.xj6;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.client.engine.android.Android;
import java.util.Iterator;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpClientJvmKt {
    public static final HttpClientEngineFactory a;

    static {
        Android a2;
        Iterator it = ServiceLoader.load(HttpClientEngineContainer.class, HttpClientEngineContainer.class.getClassLoader()).iterator();
        it.getClass();
        HttpClientEngineContainer httpClientEngineContainer = (HttpClientEngineContainer) a.g(tb9.c(it));
        if (httpClientEngineContainer == null || (a2 = httpClientEngineContainer.getA()) == null) {
            j2b.h("Failed to find HTTP client engine implementation: consider adding client engine dependency. See https://ktor.io/docs/http-client-engines.html");
        } else {
            a = a2;
        }
    }

    public static final HttpClient a(Function1 function1) {
        HttpClientEngineFactory httpClientEngineFactory = a;
        httpClientEngineFactory.getClass();
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        function1.invoke(httpClientConfig);
        HttpClientEngine httpClientEngineA = httpClientEngineFactory.a(httpClientConfig.d);
        HttpClient httpClient = new HttpClient(httpClientEngineA, httpClientConfig);
        CoroutineContext.Element element = httpClient.d.get(xj6.f4567h);
        element.getClass();
        ((xh5) element).r(new nd4(httpClientEngineA, 7));
        return httpClient;
    }
}

package io.ktor.client.plugins;

import defpackage.c81;
import defpackage.ema;
import defpackage.l2c;
import defpackage.wq8;
import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpClientPluginKt {
    public static final AttributeKey a;

    static {
        ema emaVarC;
        c81 c81VarA = wq8.a(Attributes.class);
        try {
            emaVarC = wq8.c(Attributes.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        a = new AttributeKey("ApplicationPluginRegistry", new TypeInfo(c81VarA, emaVarC));
    }

    public static final Object a(HttpClient httpClient, HttpClientPlugin httpClientPlugin) {
        httpClient.getClass();
        httpClientPlugin.getClass();
        Object objB = b(httpClient, httpClientPlugin);
        if (objB != null) {
            return objB;
        }
        StringBuilder sb = new StringBuilder("Plugin ");
        sb.append(httpClientPlugin);
        l2c.n(sb, " is not installed. Consider using `install(", httpClientPlugin.getC(), ")` in client config first.");
        return null;
    }

    public static final Object b(HttpClient httpClient, HttpClientPlugin httpClientPlugin) {
        httpClient.getClass();
        httpClientPlugin.getClass();
        Attributes attributes = (Attributes) httpClient.f3282i.e(a);
        if (attributes != null) {
            return attributes.e(httpClientPlugin.getC());
        }
        return null;
    }
}

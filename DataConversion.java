package io.ktor.client.plugins;

import defpackage.c81;
import defpackage.ema;
import defpackage.wq8;
import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/client/plugins/DataConversion;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/util/converters/DataConversion$Configuration;", "Lio/ktor/util/converters/DataConversion;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataConversion implements HttpClientPlugin<io.ktor.util.converters.DataConversion.Configuration, io.ktor.util.converters.DataConversion> {
    public static final AttributeKey a;

    static {
        ema emaVarC;
        new DataConversion();
        c81 c81VarA = wq8.a(io.ktor.util.converters.DataConversion.class);
        try {
            emaVarC = wq8.c(io.ktor.util.converters.DataConversion.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        a = new AttributeKey("DataConversion", new TypeInfo(c81VarA, emaVarC));
    }

    private DataConversion() {
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public final Object a(Function1 function1) {
        io.ktor.util.converters.DataConversion.Configuration configuration = new io.ktor.util.converters.DataConversion.Configuration();
        function1.invoke(configuration);
        return new io.ktor.util.converters.DataConversion(configuration);
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public final void b(Object obj, HttpClient httpClient) {
        ((io.ktor.util.converters.DataConversion) obj).getClass();
        httpClient.getClass();
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    /* JADX INFO: renamed from: getKey */
    public final AttributeKey getC() {
        return a;
    }
}

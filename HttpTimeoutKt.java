package io.ktor.client.plugins;

import defpackage.cz5;
import defpackage.fz5;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpTimeoutKt {
    public static final cz5 a;
    public static final ClientPlugin b;

    static {
        cz5 cz5VarB = fz5.b("io.ktor.client.plugins.HttpTimeout");
        cz5VarB.getClass();
        a = cz5VarB;
        b = CreatePluginUtilsKt.a("HttpTimeout", HttpTimeoutKt$HttpTimeout$2.INSTANCE, new a(8));
    }

    public static final int a(long j) {
        if (j == Long.MAX_VALUE) {
            return 0;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j;
    }
}

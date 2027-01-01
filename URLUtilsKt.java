package io.ktor.http;

import io.ktor.util.StringValuesKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class URLUtilsKt {
    public static final Url a(String str) {
        str.getClass();
        URLBuilder uRLBuilder = new URLBuilder(0);
        URLParserKt.b(uRLBuilder, str);
        return uRLBuilder.b();
    }

    public static final void b(URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
        uRLBuilder.getClass();
        uRLBuilder2.getClass();
        uRLBuilder.d = uRLBuilder2.d;
        String str = uRLBuilder2.a;
        str.getClass();
        uRLBuilder.a = str;
        uRLBuilder.e(uRLBuilder2.c);
        uRLBuilder.d(uRLBuilder2.f3303h);
        uRLBuilder.e = uRLBuilder2.e;
        uRLBuilder.f = uRLBuilder2.f;
        ParametersBuilderImpl parametersBuilderImplA = ParametersKt.a();
        StringValuesKt.a(parametersBuilderImplA, uRLBuilder2.f3304i);
        uRLBuilder.f3304i = parametersBuilderImplA;
        uRLBuilder.j = new UrlDecodedParametersBuilder(parametersBuilderImplA);
        String str2 = uRLBuilder2.g;
        str2.getClass();
        uRLBuilder.g = str2;
        uRLBuilder.b = uRLBuilder2.b;
    }
}

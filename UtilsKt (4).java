package io.ktor.client.engine;

import defpackage.oz;
import io.ktor.http.HttpHeaders;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UtilsKt {
    public static final Set a;

    static {
        HttpHeaders httpHeaders = HttpHeaders.a;
        httpHeaders.getClass();
        String str = HttpHeaders.m;
        httpHeaders.getClass();
        String str2 = HttpHeaders.o;
        httpHeaders.getClass();
        String str3 = HttpHeaders.u;
        httpHeaders.getClass();
        String str4 = HttpHeaders.q;
        httpHeaders.getClass();
        a = oz.Q(new String[]{str, str2, str3, str4, HttpHeaders.t});
    }
}

package io.ktor.http.auth;

import defpackage.oz;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpAuthHeaderKt {
    static {
        oz.Q(new Character[]{'!', '#', '$', '%', '&', '\'', '*', '+', '-', '.', '^', '_', '`', '|', '~'});
        oz.Q(new Character[]{'-', '.', '_', '~', '+', '/'});
        new Regex("[a-zA-Z0-9\\-._~+/]+=*");
        new Regex("\\\\.");
    }
}

package io.ktor.client.plugins;

import defpackage.lm4;
import defpackage.mm4;
import defpackage.nm4;
import defpackage.rq;
import io.ktor.utils.io.KtorDsl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/HttpRequestRetryConfig;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpRequestRetryConfig {
    public mm4 b;
    public nm4 c;
    public int f;
    public final Function2 d = new HttpRequestRetryConfig$delay$1(null);
    public Function2 e = new lm4(0);
    public rq a = new rq(1);

    public HttpRequestRetryConfig() {
        mm4 mm4Var = new mm4(false);
        this.f = 3;
        this.b = mm4Var;
        this.c = new nm4(new lm4(this), 0);
    }
}

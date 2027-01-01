package io.ktor.client.plugins.sse;

import defpackage.c33;
import defpackage.d33;
import defpackage.rv;
import kotlin.Metadata;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/sse/SSEConfig;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SSEConfig {
    public final long a;

    public SSEConfig() {
        c33 c33Var = d33.b;
        this.a = rv.p0(3000, DurationUnit.MILLISECONDS);
    }
}

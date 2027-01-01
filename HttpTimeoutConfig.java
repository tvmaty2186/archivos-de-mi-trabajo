package io.ktor.client.plugins;

import defpackage.c81;
import defpackage.ema;
import defpackage.wq8;
import defpackage.zg0;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/HttpTimeoutConfig;", "", "Companion", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpTimeoutConfig {
    public Long a = 0L;
    public Long b;
    public Long c;

    static {
        ema emaVarC;
        new Companion(0);
        c81 c81VarA = wq8.a(HttpTimeoutConfig.class);
        try {
            emaVarC = wq8.c(HttpTimeoutConfig.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        new AttributeKey("TimeoutConfiguration", new TypeInfo(c81VarA, emaVarC));
    }

    public HttpTimeoutConfig() {
        this.b = 0L;
        this.c = 0L;
        b(null);
        this.b = null;
        this.c = null;
    }

    public static void a(Long l) {
        if (l == null || l.longValue() > 0) {
            return;
        }
        zg0.p("Only positive timeout values are allowed, for infinite timeout use HttpTimeoutConfig.INFINITE_TIMEOUT_MS");
    }

    public final void b(Long l) {
        a(l);
        this.a = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || HttpTimeoutConfig.class != obj.getClass()) {
            return false;
        }
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) obj;
        return Intrinsics.b(this.a, httpTimeoutConfig.a) && Intrinsics.b(this.b, httpTimeoutConfig.b) && Intrinsics.b(this.c, httpTimeoutConfig.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l != null ? l.hashCode() : 0) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31;
        Long l3 = this.c;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/client/plugins/HttpTimeoutConfig$Companion;", "", "<init>", "()V", "", "INFINITE_TIMEOUT_MS", "J", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}

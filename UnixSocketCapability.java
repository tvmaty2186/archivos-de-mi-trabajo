package io.ktor.client.request;

import io.ktor.client.engine.HttpClientEngineCapability;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/client/request/UnixSocketCapability;", "Lio/ktor/client/engine/HttpClientEngineCapability;", "Lio/ktor/client/request/UnixSocketSettings;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UnixSocketCapability implements HttpClientEngineCapability<UnixSocketSettings> {
    static {
        new UnixSocketCapability();
    }

    private UnixSocketCapability() {
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof UnixSocketCapability);
    }

    public final int hashCode() {
        return 620284891;
    }

    public final String toString() {
        return "UnixSocketCapability";
    }
}

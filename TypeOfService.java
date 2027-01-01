package io.ktor.network.sockets;

import defpackage.pna;
import defpackage.qna;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/network/sockets/TypeOfService;", "", "Companion", "value", "Lqna;", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TypeOfService {
    static {
        new Companion(0);
    }

    public final boolean equals(Object obj) {
        return obj instanceof TypeOfService;
    }

    public final int hashCode() {
        pna pnaVar = qna.b;
        return Byte.hashCode((byte) 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypeOfService(value=");
        pna pnaVar = qna.b;
        sb.append((Object) String.valueOf(0));
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/network/sockets/TypeOfService$Companion;", "", "<init>", "()V", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}

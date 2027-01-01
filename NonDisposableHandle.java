package io.ktor.websocket;

import defpackage.dx2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/NonDisposableHandle;", "Ldx2;", "<init>", "()V", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NonDisposableHandle implements dx2 {
    public static final NonDisposableHandle a = new NonDisposableHandle();

    private NonDisposableHandle() {
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof NonDisposableHandle);
    }

    public final int hashCode() {
        return 207988788;
    }

    public final String toString() {
        return "NonDisposableHandle";
    }

    @Override // defpackage.dx2
    public final void dispose() {
    }
}

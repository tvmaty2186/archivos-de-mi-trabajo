package io.adjoe.johttp;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q extends AbstractC3058r {
    public final RequestInterceptor a;

    public q(RequestInterceptor requestInterceptor) {
        requestInterceptor.getClass();
        this.a = requestInterceptor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.b(this.a, ((q) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Sync(interceptor=" + this.a + ')';
    }
}

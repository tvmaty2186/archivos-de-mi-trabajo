package io.adjoe.johttp;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t extends u {
    public final ResponseInterceptor a;

    public t(ResponseInterceptor responseInterceptor) {
        responseInterceptor.getClass();
        this.a = responseInterceptor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.b(this.a, ((t) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Sync(interceptor=" + this.a + ')';
    }
}

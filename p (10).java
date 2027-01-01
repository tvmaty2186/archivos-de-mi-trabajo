package io.adjoe.johttp;

import io.adjoe.utils.Time;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p extends AbstractC3058r {
    public final Time a;

    public p(Time time) {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Intrinsics.b(this.a, ((p) obj).a);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "Async(interceptor=null, timeout=" + this.a + ')';
    }
}

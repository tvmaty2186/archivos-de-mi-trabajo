package defpackage;

import com.google.android.datatransport.runtime.backends.BackendResponse$Status;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v60 {
    public final BackendResponse$Status a;
    public final long b;

    public v60(BackendResponse$Status backendResponse$Status, long j) {
        if (backendResponse$Status == null) {
            j2b.o("Null status");
            throw null;
        }
        this.a = backendResponse$Status;
        this.b = j;
    }

    public static v60 a() {
        return new v60(BackendResponse$Status.FATAL_ERROR, -1L);
    }

    public static v60 d() {
        return new v60(BackendResponse$Status.INVALID_PAYLOAD, -1L);
    }

    public static v60 e(long j) {
        return new v60(BackendResponse$Status.OK, j);
    }

    public static v60 f() {
        return new v60(BackendResponse$Status.TRANSIENT_ERROR, -1L);
    }

    public final long b() {
        return this.b;
    }

    public final BackendResponse$Status c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v60) {
            v60 v60Var = (v60) obj;
            if (this.a.equals(v60Var.a) && this.b == v60Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        sb.append(this.a);
        sb.append(", nextRequestWaitMillis=");
        return jl5.g(this.b, "}", sb);
    }
}

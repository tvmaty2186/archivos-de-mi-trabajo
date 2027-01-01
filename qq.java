package defpackage;

import com.crazymaple.apm.transport.ApmConfigRefreshResult$Status;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qq {
    public final ApmConfigRefreshResult$Status a;
    public final String b;
    public final long c;

    public qq(ApmConfigRefreshResult$Status apmConfigRefreshResult$Status, String str, long j) {
        apmConfigRefreshResult$Status.getClass();
        this.a = apmConfigRefreshResult$Status;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qq)) {
            return false;
        }
        qq qqVar = (qq) obj;
        return this.a == qqVar.a && Intrinsics.b(this.b, qqVar.b) && this.c == qqVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + y02.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApmConfigRefreshResult(status=");
        sb.append(this.a);
        sb.append(", configVersion=");
        sb.append(this.b);
        sb.append(", retryAfterMs=");
        return js1.j(sb, this.c, ')');
    }
}

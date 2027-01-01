package defpackage;

import com.crazymaple.apm.crash.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ts {
    public final boolean a;
    public final Function0 b;
    public final Function0 c;
    public final b d;
    public final iq e;

    public ts(boolean z, Function0 function0, Function0 function1, b bVar, iq iqVar) {
        function0.getClass();
        function1.getClass();
        iqVar.getClass();
        this.a = z;
        this.b = function0;
        this.c = function1;
        this.d = bVar;
        this.e = iqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ts)) {
            return false;
        }
        ts tsVar = (ts) obj;
        return this.a == tsVar.a && Intrinsics.b(this.b, tsVar.b) && Intrinsics.b(this.c, tsVar.c) && Intrinsics.b(this.d, tsVar.d) && Intrinsics.b(this.e, tsVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31;
        b bVar = this.d;
        return this.e.hashCode() + ((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31);
    }

    public final String toString() {
        return "ApmStabilityOptions(enabled=" + this.a + ", logDirectory=" + this.b + ", flushLogs=" + this.c + ", crashCollector=" + this.d + ", collection=" + this.e + ')';
    }
}

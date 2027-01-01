package defpackage;

import android.os.Handler;
import com.newleaf.app.android.victor.ad.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qc {
    public final long a;
    public final int b;
    public final String c;
    public final zi1 d;
    public xw5 e;
    public a f;
    public Handler g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3952h;

    public qc(long j, int i2, String str) {
        aj1 aj1Var = new aj1();
        this.a = j;
        this.b = i2;
        this.c = str;
        this.d = aj1Var;
        this.e = null;
        this.f = null;
        this.g = null;
        this.f3952h = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc)) {
            return false;
        }
        qc qcVar = (qc) obj;
        return this.a == qcVar.a && this.b == qcVar.b && Intrinsics.b(this.c, qcVar.c) && Intrinsics.b(this.d, qcVar.d) && Intrinsics.b(this.e, qcVar.e) && Intrinsics.b(this.f, qcVar.f) && Intrinsics.b(this.g, qcVar.g) && this.f3952h == qcVar.f3952h;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + y02.d(ij6.d(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c)) * 31;
        xw5 xw5Var = this.e;
        int iHashCode2 = (iHashCode + (xw5Var == null ? 0 : xw5Var.hashCode())) * 31;
        a aVar = this.f;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Handler handler = this.g;
        return Boolean.hashCode(this.f3952h) + ((iHashCode3 + (handler != null ? handler.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ShowTask(requestId=" + this.a + ", activityHash=" + this.b + ", logInfo=" + this.c + ", deferred=" + this.d + ", loadingDialog=" + this.e + ", timeoutRunnable=" + this.f + ", timeoutHandler=" + this.g + ", timeoutNotified=" + this.f3952h + ")";
    }
}

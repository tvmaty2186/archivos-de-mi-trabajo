package defpackage;

import com.newleaf.app.android.victor.cmsrn.route.RouteParamError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j19 {
    public final RouteParamError a;
    public final String b;

    public j19(RouteParamError routeParamError, String str) {
        routeParamError.getClass();
        this.a = routeParamError;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j19)) {
            return false;
        }
        j19 j19Var = (j19) obj;
        return this.a == j19Var.a && Intrinsics.b(this.b, j19Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Failure(error=" + this.a + ", rawUri=" + this.b + ")";
    }
}

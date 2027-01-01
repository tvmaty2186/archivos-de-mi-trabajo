package defpackage;

import com.crazymaple.eventtracking.ApmUploadResponseType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xr {
    public final vm4 a;
    public final String b;
    public final byte[] c;
    public final ApmUploadResponseType d;

    public xr(vm4 vm4Var, String str, byte[] bArr, ApmUploadResponseType apmUploadResponseType) {
        bArr.getClass();
        apmUploadResponseType.getClass();
        this.a = vm4Var;
        this.b = str;
        this.c = bArr;
        this.d = apmUploadResponseType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xr)) {
            return false;
        }
        xr xrVar = (xr) obj;
        return this.a.equals(xrVar.a) && this.b.equals(xrVar.b) && Intrinsics.b(this.c, xrVar.c) && this.d == xrVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((Arrays.hashCode(this.c) + y02.d(this.a.f4393i.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "PreparedRequest(url=" + this.a + ", contentType=" + this.b + ", bodyBytes=" + Arrays.toString(this.c) + ", type=" + this.d + ')';
    }
}

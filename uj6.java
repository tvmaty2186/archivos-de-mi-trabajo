package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class uj6 {
    public final tj6[] a;
    public final long b;

    public uj6(List list) {
        this((tj6[]) list.toArray(new tj6[0]));
    }

    public final uj6 a(tj6... tj6VarArr) {
        if (tj6VarArr.length == 0) {
            return this;
        }
        int i2 = jya.a;
        tj6[] tj6VarArr2 = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(tj6VarArr2, tj6VarArr2.length + tj6VarArr.length);
        System.arraycopy(tj6VarArr, 0, objArrCopyOf, tj6VarArr2.length, tj6VarArr.length);
        return new uj6(this.b, (tj6[]) objArrCopyOf);
    }

    public final uj6 b(uj6 uj6Var) {
        return uj6Var == null ? this : a(uj6Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && uj6.class == obj.getClass()) {
            uj6 uj6Var = (uj6) obj;
            if (Arrays.equals(this.a, uj6Var.a) && this.b == uj6Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return jna.G(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    public uj6(long j, tj6... tj6VarArr) {
        this.b = j;
        this.a = tj6VarArr;
    }

    public uj6(tj6... tj6VarArr) {
        this(C.TIME_UNSET, tj6VarArr);
    }
}

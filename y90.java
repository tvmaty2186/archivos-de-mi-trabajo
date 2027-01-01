package defpackage;

import android.util.Base64;
import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class y90 {
    public final String a;
    public final byte[] b;
    public final Priority c;

    public y90(String str, byte[] bArr, Priority priority) {
        this.a = str;
        this.b = bArr;
        this.c = priority;
    }

    public static jw a() {
        jw jwVar = new jw(2);
        Priority priority = Priority.DEFAULT;
        if (priority != null) {
            jwVar.d = priority;
            return jwVar;
        }
        j2b.o("Null priority");
        return null;
    }

    public final y90 b(Priority priority) {
        jw jwVarA = a();
        jwVarA.t(this.a);
        if (priority == null) {
            j2b.o("Null priority");
            return null;
        }
        jwVarA.d = priority;
        jwVarA.c = this.b;
        return jwVarA.c();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y90) {
            y90 y90Var = (y90) obj;
            if (this.a.equals(y90Var.a)) {
                if (Arrays.equals(this.b, y90Var instanceof y90 ? y90Var.b : y90Var.b) && this.c.equals(y90Var.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return dv9.l(sb, strEncodeToString, ")");
    }
}

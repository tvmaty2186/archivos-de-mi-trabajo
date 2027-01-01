package defpackage;

import io.bidmachine.rendering.model.ScriptConfig$Type;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a79 {
    public final String a;
    public final int b;
    public final ScriptConfig$Type c;
    public final boolean d;
    public final String e;

    public a79(String str, int i2, ScriptConfig$Type scriptConfig$Type, boolean z, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i2;
        this.c = scriptConfig$Type;
        this.d = z;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a79)) {
            return false;
        }
        a79 a79Var = (a79) obj;
        return Intrinsics.b(this.a, a79Var.a) && this.b == a79Var.b && this.c == a79Var.c && this.d == a79Var.d && Intrinsics.b(this.e, a79Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final int hashCode() {
        int iD = ij6.d(this.b, this.a.hashCode() * 31, 31);
        ScriptConfig$Type scriptConfig$Type = this.c;
        int iHashCode = (iD + (scriptConfig$Type == null ? 0 : scriptConfig$Type.hashCode())) * 31;
        boolean z = this.d;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return y02.d((iHashCode + r2) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScriptConfig(scriptId=");
        sb.append(this.a);
        sb.append(", priority=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", forMainFrameOnly=");
        sb.append(this.d);
        sb.append(", source=");
        return dv9.l(sb, this.e, ", messageHandler=null)");
    }
}

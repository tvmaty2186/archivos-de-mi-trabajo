package defpackage;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class nf9 {
    public final String a;
    public final boolean b;
    public final JSONObject c;

    public nf9(JSONObject jSONObject, String str, boolean z) {
        this.a = str;
        this.b = z;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf9)) {
            return false;
        }
        nf9 nf9Var = (nf9) obj;
        return Intrinsics.b(this.a, nf9Var.a) && this.b == nf9Var.b && Intrinsics.b(this.c, nf9Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + qub.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "RecoveredExit(reason=" + this.a + ", fatalDiagnostic=" + this.b + ", lagEvidence=" + this.c + ')';
    }

    public /* synthetic */ nf9(String str, boolean z) {
        this(new JSONObject(), str, z);
    }
}

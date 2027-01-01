package defpackage;

import coil.decode.DataSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qq9 extends ok3 {
    public final bu4 a;
    public final String b;
    public final DataSource c;

    public qq9(bu4 bu4Var, String str, DataSource dataSource) {
        this.a = bu4Var;
        this.b = str;
        this.c = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qq9)) {
            return false;
        }
        qq9 qq9Var = (qq9) obj;
        return this.a.equals(qq9Var.a) && Intrinsics.b(this.b, qq9Var.b) && this.c == qq9Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}

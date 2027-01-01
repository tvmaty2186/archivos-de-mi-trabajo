package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qd6 implements ku0 {
    public static final qd6 c = new qd6(new i93(18));
    public static final ed6 d = new ed6(2);
    public final Uri a;
    public final String b;

    public qd6(i93 i93Var) {
        this.a = (Uri) i93Var.b;
        this.b = (String) i93Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qd6)) {
            return false;
        }
        qd6 qd6Var = (qd6) obj;
        return iya.a(this.a, qd6Var.a) && iya.a(this.b, qd6Var.b);
    }

    public final int hashCode() {
        Uri uri = this.a;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}

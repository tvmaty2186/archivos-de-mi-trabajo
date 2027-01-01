package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nd6 {
    public final Uri a;
    public final String b;
    public final List c;
    public final String d;
    public final ImmutableList e;
    public final long f;

    static {
        js1.p(0, 1, 2, 3, 4);
        jya.J(5);
        jya.J(6);
        jya.J(7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nd6(Uri uri, String str, bh7 bh7Var, List list, String str2, ImmutableList immutableList, long j) {
        this.a = uri;
        this.b = rk6.p(str);
        this.c = list;
        this.d = str2;
        this.e = immutableList;
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            ((rd6) immutableList.get(i2)).getClass();
            ev4VarBuilder.d(new rd6());
        }
        ev4VarBuilder.b();
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd6)) {
            return false;
        }
        nd6 nd6Var = (nd6) obj;
        return this.a.equals(nd6Var.a) && Objects.equals(this.b, nd6Var.b) && Objects.equals(null, null) && this.c.equals(nd6Var.c) && Objects.equals(this.d, nd6Var.d) && this.e.equals(nd6Var.e) && this.f == nd6Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 29791)) * 31;
        String str2 = this.d;
        return (int) ((((long) ((this.e.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31) + this.f);
    }
}

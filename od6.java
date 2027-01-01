package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class od6 {
    public final Uri a;
    public final String b;
    public final List c;
    public final String d;
    public final ImmutableList e;
    public final Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public od6(Uri uri, String str, yk7 yk7Var, List list, String str2, ImmutableList immutableList, Object obj) {
        this.a = uri;
        this.b = str;
        this.c = list;
        this.d = str2;
        this.e = immutableList;
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            ((sd6) immutableList.get(i2)).getClass();
            ev4VarBuilder.d(new sd6());
        }
        ev4VarBuilder.b();
        this.f = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od6)) {
            return false;
        }
        od6 od6Var = (od6) obj;
        return this.a.equals(od6Var.a) && iya.a(this.b, od6Var.b) && iya.a(null, null) && this.c.equals(od6Var.c) && iya.a(this.d, od6Var.d) && this.e.equals(od6Var.e) && iya.a(this.f, od6Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 29791)) * 31;
        String str2 = this.d;
        int iHashCode3 = (this.e.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Object obj = this.f;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }
}

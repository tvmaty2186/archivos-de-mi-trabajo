package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class td6 implements ku0 {
    public static final my5 g;
    public final String a;
    public final od6 b;
    public final md6 c;
    public final be6 d;
    public final jd6 e;
    public final qd6 f;

    static {
        fd6 fd6Var = new fd6();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList.of();
        qd6 qd6Var = qd6.c;
        new jd6(fd6Var);
        new md6(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, -3.4028235E38f, -3.4028235E38f);
        be6 be6Var = be6.G;
        g = new my5(29);
    }

    public td6(String str, jd6 jd6Var, od6 od6Var, md6 md6Var, be6 be6Var, qd6 qd6Var) {
        this.a = str;
        this.b = od6Var;
        this.c = md6Var;
        this.d = be6Var;
        this.e = jd6Var;
        this.f = qd6Var;
    }

    public static td6 a(String str) {
        fd6 fd6Var = new fd6();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListOf = ImmutableList.of();
        qd6 qd6Var = qd6.c;
        Uri uri = str == null ? null : Uri.parse(str);
        return new td6("", new jd6(fd6Var), uri != null ? new od6(uri, null, null, list, null, immutableListOf, null) : null, new md6(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, -3.4028235E38f, -3.4028235E38f), be6.G, qd6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td6)) {
            return false;
        }
        td6 td6Var = (td6) obj;
        return iya.a(this.a, td6Var.a) && this.e.equals(td6Var.e) && iya.a(this.b, td6Var.b) && this.c.equals(td6Var.c) && iya.a(this.d, td6Var.d) && iya.a(this.f, td6Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        od6 od6Var = this.b;
        return this.f.hashCode() + ((this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (od6Var != null ? od6Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}

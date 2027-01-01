package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class w70 {
    public String a;
    public String b;
    public List c;
    public nu1 d;
    public int e;
    public byte f;

    public final x70 a() {
        String str;
        List list;
        if (this.f == 1 && (str = this.a) != null && (list = this.c) != null) {
            return new x70(str, this.b, list, this.d, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" frames");
        }
        if ((this.f & 1) == 0) {
            sb.append(" overflowCount");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(nu1 nu1Var) {
        this.d = nu1Var;
    }

    public final void c(List list) {
        if (list != null) {
            this.c = list;
        } else {
            j2b.o("Null frames");
        }
    }

    public final void d(int i2) {
        this.e = i2;
        this.f = (byte) (this.f | 1);
    }

    public final void e(String str) {
        this.b = str;
    }

    public final void f(String str) {
        if (str != null) {
            this.a = str;
        } else {
            j2b.o("Null type");
        }
    }
}

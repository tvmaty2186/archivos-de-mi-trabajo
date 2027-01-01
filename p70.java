package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class p70 {
    public long a;
    public String b;
    public tu1 c;
    public uu1 d;
    public vu1 e;
    public yu1 f;
    public byte g;

    public final q70 a() {
        String str;
        tu1 tu1Var;
        uu1 uu1Var;
        if (this.g == 1 && (str = this.b) != null && (tu1Var = this.c) != null && (uu1Var = this.d) != null) {
            return new q70(this.a, str, tu1Var, uu1Var, this.e, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((1 & this.g) == 0) {
            sb.append(" timestamp");
        }
        if (this.b == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" app");
        }
        if (this.d == null) {
            sb.append(" device");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(s70 s70Var) {
        this.c = s70Var;
    }

    public final void c(h80 h80Var) {
        this.d = h80Var;
    }

    public final void d(i80 i80Var) {
        this.e = i80Var;
    }

    public final void e(n80 n80Var) {
        this.f = n80Var;
    }

    public final void f(long j) {
        this.a = j;
        this.g = (byte) (this.g | 1);
    }

    public final void g(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j2b.o("Null type");
        }
    }
}

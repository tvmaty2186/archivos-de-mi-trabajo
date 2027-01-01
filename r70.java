package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r70 {
    public ru1 a;
    public List b;
    public List c;
    public Boolean d;
    public su1 e;
    public List f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f4018h;

    public final s70 a() {
        ru1 ru1Var;
        if (this.f4018h == 1 && (ru1Var = this.a) != null) {
            return new s70(ru1Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.f4018h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(List list) {
        this.f = list;
    }

    public final void c(Boolean bool) {
        this.d = bool;
    }

    public final void d(su1 su1Var) {
        this.e = su1Var;
    }

    public final void e(List list) {
        this.b = list;
    }

    public final void f(t70 t70Var) {
        this.a = t70Var;
    }

    public final void g(List list) {
        this.c = list;
    }

    public final void h(int i2) {
        this.g = i2;
        this.f4018h = (byte) (this.f4018h | 1);
    }
}

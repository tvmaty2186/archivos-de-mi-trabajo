package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class s60 {
    public Object a = new x09();
    public Object b = new x09();
    public Object c = new x09();
    public Object d = new x09();
    public Object e = new h0(0.0f);
    public Object f = new h0(0.0f);
    public Object g = new h0(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4094h = new h0(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f4095i;
    public Object j;
    public Object k;
    public Object l;

    public s60() {
        int i2 = 0;
        this.f4095i = new k53(i2);
        this.j = new k53(i2);
        this.k = new k53(i2);
        this.l = new k53(i2);
    }

    public t60 a() {
        return new t60((Integer) this.a, (String) this.b, (String) this.c, (String) this.d, (String) this.e, (String) this.f, (String) this.g, (String) this.f4094h, (String) this.f4095i, (String) this.j, (String) this.k, (String) this.l);
    }

    public bh9 b() {
        bh9 bh9Var = new bh9();
        bh9Var.a = (f94) this.a;
        bh9Var.b = (f94) this.b;
        bh9Var.c = (f94) this.c;
        bh9Var.d = (f94) this.d;
        bh9Var.e = (hs1) this.e;
        bh9Var.f = (hs1) this.f;
        bh9Var.g = (hs1) this.g;
        bh9Var.f353h = (hs1) this.f4094h;
        bh9Var.f354i = (k53) this.f4095i;
        bh9Var.j = (k53) this.j;
        bh9Var.k = (k53) this.k;
        bh9Var.l = (k53) this.l;
        return bh9Var;
    }

    public void c(float f) {
        this.e = new h0(f);
        this.f = new h0(f);
        this.g = new h0(f);
        this.f4094h = new h0(f);
    }

    public void d(String str) {
        this.l = str;
    }

    public void e(String str) {
        this.j = str;
    }

    public void f(String str) {
        this.d = str;
    }

    public void g(String str) {
        this.f4094h = str;
    }

    public void h(String str) {
        this.c = str;
    }

    public void i(String str) {
        this.f4095i = str;
    }

    public void j(String str) {
        this.g = str;
    }

    public void k(String str) {
        this.k = str;
    }

    public void l(String str) {
        this.b = str;
    }

    public void m(String str) {
        this.f = str;
    }

    public void n(String str) {
        this.e = str;
    }

    public void o(Integer num) {
        this.a = num;
    }
}

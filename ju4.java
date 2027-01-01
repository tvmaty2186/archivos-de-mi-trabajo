package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ju4 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final z0b f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3427i;

    public ju4(String str, float f, float f2, float f3, float f4, z0b z0bVar, long j, int i2, boolean z) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = z0bVar;
        this.g = j;
        this.f3426h = i2;
        this.f3427i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju4)) {
            return false;
        }
        ju4 ju4Var = (ju4) obj;
        return this.a.equals(ju4Var.a) && yz2.a(this.b, ju4Var.b) && yz2.a(this.c, ju4Var.c) && this.d == ju4Var.d && this.e == ju4Var.e && this.f.equals(ju4Var.f) && kd1.b(this.g, ju4Var.g) && this.f3426h == ju4Var.f3426h && this.f3427i == ju4Var.f3427i;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + js1.a(this.e, js1.a(this.d, js1.a(this.c, js1.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i2 = kd1.j;
        ipa ipaVar = jpa.b;
        return Boolean.hashCode(this.f3427i) + ij6.d(this.f3426h, y02.c(iHashCode, 31, this.g), 31);
    }
}

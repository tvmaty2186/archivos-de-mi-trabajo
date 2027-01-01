package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v8a {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public v8a(int i2, String str, String str2, String str3, String str4) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v8a)) {
            return false;
        }
        v8a v8aVar = (v8a) obj;
        return this.a == v8aVar.a && this.b.equals(v8aVar.b) && this.c.equals(v8aVar.c) && this.d.equals(v8aVar.d) && this.e.equals(v8aVar.e);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + y02.d(y02.d(y02.d(y02.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbN = dv9.n(this.a, "DialogItem(index=", ", name=", this.b, ", description=");
        dv9.x(sbN, this.c, ", baseClass=", this.d, ", category=");
        return dv9.l(sbN, this.e, ", isAdapted=true)");
    }
}

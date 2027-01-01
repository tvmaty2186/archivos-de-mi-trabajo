package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oba {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;

    public oba(String str, String str2, String str3, int i2, int i3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oba)) {
            return false;
        }
        oba obaVar = (oba) obj;
        return this.a.equals(obaVar.a) && this.b.equals(obaVar.b) && this.c.equals(obaVar.c) && this.d == obaVar.d && this.e == obaVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ij6.d(this.d, y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("ThemeTagBean(tagName=", this.a, ", bookId=", this.b, ", tagId=");
        yz0.l(this.d, this.c, ", position=", ", bookType=", sbO);
        return js1.k(sbO, ")", this.e);
    }
}

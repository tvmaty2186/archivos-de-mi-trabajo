package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class t90 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final py5 f;

    public t90(String str, String str2, String str3, String str4, int i2, py5 py5Var) {
        if (str == null) {
            j2b.o("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            j2b.o("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            j2b.o("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            j2b.o("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i2;
        this.f = py5Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t90) {
            t90 t90Var = (t90) obj;
            return this.a.equals(t90Var.a) && this.b.equals(t90Var.b) && this.c.equals(t90Var.c) && this.d.equals(t90Var.d) && this.e == t90Var.e && this.f == t90Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() ^ ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003);
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + this.e + ", developmentPlatformProvider=" + this.f + "}";
    }
}

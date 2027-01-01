package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e70 extends eu1 {
    public final String a;
    public final String b;
    public final String c;

    public e70(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // defpackage.eu1
    public final String b() {
        return this.a;
    }

    @Override // defpackage.eu1
    public final String c() {
        return this.c;
    }

    @Override // defpackage.eu1
    public final String d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eu1) {
            e70 e70Var = (e70) ((eu1) obj);
            if (this.a.equals(e70Var.a) && this.b.equals(e70Var.b) && this.c.equals(e70Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BuildIdMappingForArch{arch=");
        sb.append(this.a);
        sb.append(", libraryName=");
        sb.append(this.b);
        sb.append(", buildId=");
        return dv9.l(sb, this.c, "}");
    }
}

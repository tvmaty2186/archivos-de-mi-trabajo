package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g70 extends gu1 {
    public final String a;
    public final String b;

    public g70(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.gu1
    public final String b() {
        return this.a;
    }

    @Override // defpackage.gu1
    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gu1) {
            g70 g70Var = (g70) ((gu1) obj);
            if (this.a.equals(g70Var.a) && this.b.equals(g70Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomAttribute{key=");
        sb.append(this.a);
        sb.append(", value=");
        return dv9.l(sb, this.b, "}");
    }
}

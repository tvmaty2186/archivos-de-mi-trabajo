package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l80 extends wu1 {
    public final String a;
    public final String b;

    public l80(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.wu1
    public final String a() {
        return this.a;
    }

    @Override // defpackage.wu1
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wu1) {
            l80 l80Var = (l80) ((wu1) obj);
            if (this.a.equals(l80Var.a) && this.b.equals(l80Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutVariant{rolloutId=");
        sb.append(this.a);
        sb.append(", variantId=");
        return dv9.l(sb, this.b, "}");
    }
}

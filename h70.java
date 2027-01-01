package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h70 extends iu1 {
    public final List a;
    public final String b;

    public h70(List list, String str) {
        this.a = list;
        this.b = str;
    }

    @Override // defpackage.iu1
    public final List b() {
        return this.a;
    }

    @Override // defpackage.iu1
    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iu1) {
            h70 h70Var = (h70) ((iu1) obj);
            if (this.a.equals(h70Var.a)) {
                String str = h70Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilesPayload{files=");
        sb.append(this.a);
        sb.append(", orgId=");
        return dv9.l(sb, this.b, "}");
    }
}

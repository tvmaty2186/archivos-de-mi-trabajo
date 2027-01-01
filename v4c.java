package defpackage;

import com.google.android.play.integrity.internal.as;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class v4c extends du9 {
    public final String a;
    public final as b;

    public v4c(String str, as asVar) {
        this.a = str;
        this.b = asVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof du9)) {
            return false;
        }
        du9 du9Var = (du9) obj;
        String str = this.a;
        if (str == null) {
            if (((v4c) du9Var).a != null) {
                return false;
            }
        } else if (!str.equals(((v4c) du9Var).a)) {
            return false;
        }
        return this.b.equals(((v4c) du9Var).b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() ^ (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return v10.j(new StringBuilder("StandardIntegrityTokenRequest{requestHash="), this.a, ", verdictOptOut=", this.b.toString(), "}");
    }
}

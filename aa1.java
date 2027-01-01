package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class aa1 implements km4, bm4 {
    public final /* synthetic */ int a;
    public String b;
    public String c;

    public aa1(String str, String str2, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = str;
                this.c = str2;
                break;
            default:
                str.getClass();
                this.b = str;
                this.c = str2;
                break;
        }
    }

    public boolean equals(Object obj) {
        switch (this.a) {
            case 2:
                if (!(obj instanceof xj7)) {
                    return false;
                }
                xj7 xj7Var = (xj7) obj;
                Object obj2 = xj7Var.a;
                String str = this.b;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                Object obj3 = xj7Var.b;
                String str2 = this.c;
                return obj3 == str2 || (obj3 != null && obj3.equals(str2));
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.a) {
            case 2:
                String str = this.b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = this.c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // defpackage.km4
    public void initialize(jm4 jm4Var) {
        jm4Var.a = this;
    }

    @Override // defpackage.bm4
    public void intercept(jm4 jm4Var) {
        swa swaVar = jm4Var.f3410h;
        if (swaVar == null) {
            swaVar = new swa(new HashMap());
            jm4Var.f3410h = swaVar;
        }
        Map mapE = m02.e(swaVar.c);
        mapE.put("client_id", this.b);
        String str = this.c;
        if (str != null) {
            mapE.put("client_secret", str);
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append(this.b);
                sb.append("(");
                return dv9.l(sb, this.c, ")");
            case 2:
                return "Pair{" + ((Object) this.b) + " " + ((Object) this.c) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ aa1() {
        this.a = 2;
    }
}

package defpackage;

import com.google.android.datatransport.cct.internal.QosTier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class i90 extends qy5 {
    public final long a;
    public final long b;
    public final w91 c;
    public final Integer d;
    public final String e;
    public final List f;
    public final QosTier g;

    public i90(long j, long j2, x60 x60Var, Integer num, String str, ArrayList arrayList, QosTier qosTier) {
        this.a = j;
        this.b = j2;
        this.c = x60Var;
        this.d = num;
        this.e = str;
        this.f = arrayList;
        this.g = qosTier;
    }

    @Override // defpackage.qy5
    public final w91 b() {
        return this.c;
    }

    @Override // defpackage.qy5
    public final List c() {
        return this.f;
    }

    @Override // defpackage.qy5
    public final Integer d() {
        return this.d;
    }

    @Override // defpackage.qy5
    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qy5) {
            i90 i90Var = (i90) ((qy5) obj);
            if (this.a == i90Var.a && this.b == i90Var.b) {
                w91 w91Var = i90Var.c;
                w91 w91Var2 = this.c;
                if (w91Var2 != null ? w91Var2.equals(w91Var) : w91Var == null) {
                    Integer num = i90Var.d;
                    Integer num2 = this.d;
                    if (num2 != null ? num2.equals(num) : num == null) {
                        String str = i90Var.e;
                        String str2 = this.e;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            List list = i90Var.f;
                            List list2 = this.f;
                            if (list2 != null ? list2.equals(list) : list == null) {
                                QosTier qosTier = i90Var.g;
                                QosTier qosTier2 = this.g;
                                if (qosTier2 != null ? qosTier2.equals(qosTier) : qosTier == null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.qy5
    public final QosTier f() {
        return this.g;
    }

    @Override // defpackage.qy5
    public final long g() {
        return this.a;
    }

    @Override // defpackage.qy5
    public final long h() {
        return this.b;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i2 = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        w91 w91Var = this.c;
        int iHashCode = (i2 ^ (w91Var == null ? 0 : w91Var.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }
}

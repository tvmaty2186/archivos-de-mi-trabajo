package defpackage;

import com.google.android.datatransport.cct.internal.ComplianceData$ProductIdOrigin;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y60 extends yj1 {
    public final zh3 a;
    public final ComplianceData$ProductIdOrigin b;

    public y60(a90 a90Var, ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin) {
        this.a = a90Var;
        this.b = complianceData$ProductIdOrigin;
    }

    @Override // defpackage.yj1
    public final zh3 b() {
        return this.a;
    }

    @Override // defpackage.yj1
    public final ComplianceData$ProductIdOrigin c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yj1) {
            yj1 yj1Var = (yj1) obj;
            zh3 zh3Var = this.a;
            if (zh3Var != null ? zh3Var.equals(((y60) yj1Var).a) : ((y60) yj1Var).a == null) {
                ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin = this.b;
                if (complianceData$ProductIdOrigin != null ? complianceData$ProductIdOrigin.equals(((y60) yj1Var).b) : ((y60) yj1Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        zh3 zh3Var = this.a;
        int iHashCode = ((zh3Var == null ? 0 : zh3Var.hashCode()) ^ 1000003) * 1000003;
        ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin = this.b;
        return iHashCode ^ (complianceData$ProductIdOrigin != null ? complianceData$ProductIdOrigin.hashCode() : 0);
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + this.b + "}";
    }
}

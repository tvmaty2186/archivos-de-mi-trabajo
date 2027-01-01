package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a70 extends dv1 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f35i;
    public final String j;
    public final cv1 k;
    public final iu1 l;
    public final fu1 m;

    public a70(String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7, String str8, cv1 cv1Var, iu1 iu1Var, fu1 fu1Var) {
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.f34h = str6;
        this.f35i = str7;
        this.j = str8;
        this.k = cv1Var;
        this.l = iu1Var;
        this.m = fu1Var;
    }

    @Override // defpackage.dv1
    public final z60 a() {
        z60 z60Var = new z60();
        z60Var.a = this.b;
        z60Var.b = this.c;
        z60Var.c = this.d;
        z60Var.d = this.e;
        z60Var.e = this.f;
        z60Var.f = this.g;
        z60Var.g = this.f34h;
        z60Var.f4697h = this.f35i;
        z60Var.f4698i = this.j;
        z60Var.j = this.k;
        z60Var.k = this.l;
        z60Var.l = this.m;
        z60Var.m = (byte) 1;
        return z60Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dv1) {
            a70 a70Var = (a70) ((dv1) obj);
            if (this.b.equals(a70Var.b) && this.c.equals(a70Var.c) && this.d == a70Var.d && this.e.equals(a70Var.e)) {
                String str = a70Var.f;
                String str2 = this.f;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = a70Var.g;
                    String str4 = this.g;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        String str5 = a70Var.f34h;
                        String str6 = this.f34h;
                        if (str6 != null ? str6.equals(str5) : str5 == null) {
                            if (this.f35i.equals(a70Var.f35i) && this.j.equals(a70Var.j)) {
                                cv1 cv1Var = a70Var.k;
                                cv1 cv1Var2 = this.k;
                                if (cv1Var2 != null ? cv1Var2.equals(cv1Var) : cv1Var == null) {
                                    iu1 iu1Var = a70Var.l;
                                    iu1 iu1Var2 = this.l;
                                    if (iu1Var2 != null ? iu1Var2.equals(iu1Var) : iu1Var == null) {
                                        fu1 fu1Var = a70Var.m;
                                        fu1 fu1Var2 = this.m;
                                        if (fu1Var2 != null ? fu1Var2.equals(fu1Var) : fu1Var == null) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f34h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f35i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        cv1 cv1Var = this.k;
        int iHashCode5 = (iHashCode4 ^ (cv1Var == null ? 0 : cv1Var.hashCode())) * 1000003;
        iu1 iu1Var = this.l;
        int iHashCode6 = (iHashCode5 ^ (iu1Var == null ? 0 : iu1Var.hashCode())) * 1000003;
        fu1 fu1Var = this.m;
        return iHashCode6 ^ (fu1Var != null ? fu1Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.f34h + ", buildVersion=" + this.f35i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}

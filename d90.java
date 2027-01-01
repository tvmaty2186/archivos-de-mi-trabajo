package defpackage;

import com.google.firebase.installations.remote.InstallationResponse$ResponseCode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d90 {
    public final String a;
    public final String b;
    public final String c;
    public final w90 d;
    public final InstallationResponse$ResponseCode e;

    public d90(String str, String str2, String str3, w90 w90Var, InstallationResponse$ResponseCode installationResponse$ResponseCode) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = w90Var;
        this.e = installationResponse$ResponseCode;
    }

    public static oc2 a() {
        return new oc2(2, false);
    }

    public final w90 b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final InstallationResponse$ResponseCode e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d90) {
            d90 d90Var = (d90) obj;
            String str = d90Var.a;
            String str2 = this.a;
            if (str2 != null ? str2.equals(str) : str == null) {
                String str3 = d90Var.b;
                String str4 = this.b;
                if (str4 != null ? str4.equals(str3) : str3 == null) {
                    String str5 = d90Var.c;
                    String str6 = this.c;
                    if (str6 != null ? str6.equals(str5) : str5 == null) {
                        w90 w90Var = d90Var.d;
                        w90 w90Var2 = this.d;
                        if (w90Var2 != null ? w90Var2.equals(w90Var) : w90Var == null) {
                            InstallationResponse$ResponseCode installationResponse$ResponseCode = d90Var.e;
                            InstallationResponse$ResponseCode installationResponse$ResponseCode2 = this.e;
                            if (installationResponse$ResponseCode2 != null ? installationResponse$ResponseCode2.equals(installationResponse$ResponseCode) : installationResponse$ResponseCode == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        w90 w90Var = this.d;
        int iHashCode4 = (iHashCode3 ^ (w90Var == null ? 0 : w90Var.hashCode())) * 1000003;
        InstallationResponse$ResponseCode installationResponse$ResponseCode = this.e;
        return iHashCode4 ^ (installationResponse$ResponseCode != null ? installationResponse$ResponseCode.hashCode() : 0);
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.a + ", fid=" + this.b + ", refreshToken=" + this.c + ", authToken=" + this.d + ", responseCode=" + this.e + "}";
    }
}

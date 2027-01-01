package com.applovin.impl;

import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class t2 {
    private String a;
    private String b;
    private int c;
    private int d;

    public t2(String str, String str2, int i2, int i3) {
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = i3;
    }

    public static a a() {
        return new a();
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t2)) {
            return false;
        }
        t2 t2Var = (t2) obj;
        if (!t2Var.a(this) || c() != t2Var.c() || b() != t2Var.b()) {
            return false;
        }
        String strE = e();
        String strE2 = t2Var.e();
        if (strE != null ? !strE.equals(strE2) : strE2 != null) {
            return false;
        }
        String strD = d();
        String strD2 = t2Var.d();
        return strD != null ? strD.equals(strD2) : strD2 == null;
    }

    public int hashCode() {
        int iB = b() + ((c() + 59) * 59);
        String strE = e();
        int i2 = iB * 59;
        int iHashCode = strE == null ? 43 : strE.hashCode();
        String strD = d();
        return ((i2 + iHashCode) * 59) + (strD != null ? strD.hashCode() : 43);
    }

    public String toString() {
        return "LicenseVerificationObject(signedData=" + e() + ", signature=" + d() + ", responseCode=" + c() + ", nonce=" + b() + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class a {
        private String a;
        private String b;
        private int c;
        private int d;

        public t2 a() {
            return new t2(this.a, this.b, this.c, this.d);
        }

        public a b(int i2) {
            this.c = i2;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("LicenseVerificationObject.LicenseVerificationObjectBuilder(signedData=");
            sb.append(this.a);
            sb.append(", signature=");
            sb.append(this.b);
            sb.append(", responseCode=");
            sb.append(this.c);
            sb.append(", nonce=");
            return js1.k(sb, ")", this.d);
        }

        public a b(String str) {
            this.a = str;
            return this;
        }

        public a a(int i2) {
            this.d = i2;
            return this;
        }

        public a a(String str) {
            this.b = str;
            return this;
        }
    }

    public boolean a(Object obj) {
        return obj instanceof t2;
    }
}

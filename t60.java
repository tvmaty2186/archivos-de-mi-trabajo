package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t60 extends tk {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4180i;
    public final String j;
    public final String k;
    public final String l;

    public t60(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.f4179h = str7;
        this.f4180i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
    }

    @Override // defpackage.tk
    public final String b() {
        return this.l;
    }

    @Override // defpackage.tk
    public final String c() {
        return this.j;
    }

    @Override // defpackage.tk
    public final String d() {
        return this.d;
    }

    @Override // defpackage.tk
    public final String e() {
        return this.f4179h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tk) {
            tk tkVar = (tk) obj;
            Integer num = this.a;
            if (num != null ? num.equals(((t60) tkVar).a) : ((t60) tkVar).a == null) {
                String str = this.b;
                if (str != null ? str.equals(((t60) tkVar).b) : ((t60) tkVar).b == null) {
                    String str2 = this.c;
                    if (str2 != null ? str2.equals(((t60) tkVar).c) : ((t60) tkVar).c == null) {
                        String str3 = this.d;
                        if (str3 != null ? str3.equals(((t60) tkVar).d) : ((t60) tkVar).d == null) {
                            String str4 = this.e;
                            if (str4 != null ? str4.equals(((t60) tkVar).e) : ((t60) tkVar).e == null) {
                                String str5 = this.f;
                                if (str5 != null ? str5.equals(((t60) tkVar).f) : ((t60) tkVar).f == null) {
                                    String str6 = this.g;
                                    if (str6 != null ? str6.equals(((t60) tkVar).g) : ((t60) tkVar).g == null) {
                                        String str7 = this.f4179h;
                                        if (str7 != null ? str7.equals(((t60) tkVar).f4179h) : ((t60) tkVar).f4179h == null) {
                                            String str8 = this.f4180i;
                                            if (str8 != null ? str8.equals(((t60) tkVar).f4180i) : ((t60) tkVar).f4180i == null) {
                                                String str9 = this.j;
                                                if (str9 != null ? str9.equals(((t60) tkVar).j) : ((t60) tkVar).j == null) {
                                                    String str10 = this.k;
                                                    if (str10 != null ? str10.equals(((t60) tkVar).k) : ((t60) tkVar).k == null) {
                                                        String str11 = this.l;
                                                        if (str11 != null ? str11.equals(((t60) tkVar).l) : ((t60) tkVar).l == null) {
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
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.tk
    public final String f() {
        return this.c;
    }

    @Override // defpackage.tk
    public final String g() {
        return this.f4180i;
    }

    @Override // defpackage.tk
    public final String h() {
        return this.g;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f4179h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f4180i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    @Override // defpackage.tk
    public final String i() {
        return this.k;
    }

    @Override // defpackage.tk
    public final String j() {
        return this.b;
    }

    @Override // defpackage.tk
    public final String k() {
        return this.f;
    }

    @Override // defpackage.tk
    public final String l() {
        return this.e;
    }

    @Override // defpackage.tk
    public final Integer m() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.a);
        sb.append(", model=");
        sb.append(this.b);
        sb.append(", hardware=");
        sb.append(this.c);
        sb.append(", device=");
        sb.append(this.d);
        sb.append(", product=");
        sb.append(this.e);
        sb.append(", osBuild=");
        sb.append(this.f);
        sb.append(", manufacturer=");
        sb.append(this.g);
        sb.append(", fingerprint=");
        sb.append(this.f4179h);
        sb.append(", locale=");
        sb.append(this.f4180i);
        sb.append(", country=");
        sb.append(this.j);
        sb.append(", mccMnc=");
        sb.append(this.k);
        sb.append(", applicationBuild=");
        return dv9.l(sb, this.l, "}");
    }
}

package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class s70 extends tu1 {
    public final ru1 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final su1 e;
    public final List f;
    public final int g;

    public s70(ru1 ru1Var, List list, List list2, Boolean bool, su1 su1Var, List list3, int i2) {
        this.a = ru1Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = su1Var;
        this.f = list3;
        this.g = i2;
    }

    @Override // defpackage.tu1
    public final List b() {
        return this.f;
    }

    @Override // defpackage.tu1
    public final Boolean c() {
        return this.d;
    }

    @Override // defpackage.tu1
    public final su1 d() {
        return this.e;
    }

    @Override // defpackage.tu1
    public final List e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tu1) {
            s70 s70Var = (s70) ((tu1) obj);
            if (this.a.equals(s70Var.a)) {
                List list = s70Var.b;
                List list2 = this.b;
                if (list2 != null ? list2.equals(list) : list == null) {
                    List list3 = s70Var.c;
                    List list4 = this.c;
                    if (list4 != null ? list4.equals(list3) : list3 == null) {
                        Boolean bool = s70Var.d;
                        Boolean bool2 = this.d;
                        if (bool2 != null ? bool2.equals(bool) : bool == null) {
                            su1 su1Var = s70Var.e;
                            su1 su1Var2 = this.e;
                            if (su1Var2 != null ? su1Var2.equals(su1Var) : su1Var == null) {
                                List list5 = s70Var.f;
                                List list6 = this.f;
                                if (list6 != null ? list6.equals(list5) : list5 == null) {
                                    if (this.g == s70Var.g) {
                                        return true;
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

    @Override // defpackage.tu1
    public final ru1 f() {
        return this.a;
    }

    @Override // defpackage.tu1
    public final List g() {
        return this.c;
    }

    @Override // defpackage.tu1
    public final int h() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        su1 su1Var = this.e;
        int iHashCode5 = (iHashCode4 ^ (su1Var == null ? 0 : su1Var.hashCode())) * 1000003;
        List list3 = this.f;
        return this.g ^ ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003);
    }

    @Override // defpackage.tu1
    public final r70 i() {
        r70 r70Var = new r70();
        r70Var.a = this.a;
        r70Var.b = this.b;
        r70Var.c = this.c;
        r70Var.d = this.d;
        r70Var.e = this.e;
        r70Var.f = this.f;
        r70Var.g = this.g;
        r70Var.f4018h = (byte) 1;
        return r70Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{execution=");
        sb.append(this.a);
        sb.append(", customAttributes=");
        sb.append(this.b);
        sb.append(", internalKeys=");
        sb.append(this.c);
        sb.append(", background=");
        sb.append(this.d);
        sb.append(", currentProcessDetails=");
        sb.append(this.e);
        sb.append(", appProcessDetails=");
        sb.append(this.f);
        sb.append(", uiOrientation=");
        return js1.k(sb, "}", this.g);
    }
}

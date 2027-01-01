package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class k70 extends cv1 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final ku1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bv1 f3460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final av1 f3461i;
    public final lu1 j;
    public final List k;
    public final int l;

    public k70(String str, String str2, String str3, long j, Long l, boolean z, ku1 ku1Var, bv1 bv1Var, av1 av1Var, lu1 lu1Var, List list, int i2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = ku1Var;
        this.f3460h = bv1Var;
        this.f3461i = av1Var;
        this.j = lu1Var;
        this.k = list;
        this.l = i2;
    }

    @Override // defpackage.cv1
    public final j70 a() {
        j70 j70Var = new j70();
        j70Var.a = this.a;
        j70Var.b = this.b;
        j70Var.c = this.c;
        j70Var.d = this.d;
        j70Var.e = this.e;
        j70Var.f = this.f;
        j70Var.g = this.g;
        j70Var.f3374h = this.f3460h;
        j70Var.f3375i = this.f3461i;
        j70Var.j = this.j;
        j70Var.k = this.k;
        j70Var.l = this.l;
        j70Var.m = (byte) 7;
        return j70Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cv1) {
            k70 k70Var = (k70) ((cv1) obj);
            if (this.a.equals(k70Var.a) && this.b.equals(k70Var.b)) {
                String str = k70Var.c;
                String str2 = this.c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.d == k70Var.d) {
                        Long l = k70Var.e;
                        Long l2 = this.e;
                        if (l2 != null ? l2.equals(l) : l == null) {
                            if (this.f == k70Var.f && this.g.equals(k70Var.g)) {
                                bv1 bv1Var = k70Var.f3460h;
                                bv1 bv1Var2 = this.f3460h;
                                if (bv1Var2 != null ? bv1Var2.equals(bv1Var) : bv1Var == null) {
                                    av1 av1Var = k70Var.f3461i;
                                    av1 av1Var2 = this.f3461i;
                                    if (av1Var2 != null ? av1Var2.equals(av1Var) : av1Var == null) {
                                        lu1 lu1Var = k70Var.j;
                                        lu1 lu1Var2 = this.j;
                                        if (lu1Var2 != null ? lu1Var2.equals(lu1Var) : lu1Var == null) {
                                            List list = k70Var.k;
                                            List list2 = this.k;
                                            if (list2 != null ? list2.equals(list) : list == null) {
                                                if (this.l == k70Var.l) {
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
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i2 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int iHashCode3 = (((((i2 ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        bv1 bv1Var = this.f3460h;
        int iHashCode4 = (iHashCode3 ^ (bv1Var == null ? 0 : bv1Var.hashCode())) * 1000003;
        av1 av1Var = this.f3461i;
        int iHashCode5 = (iHashCode4 ^ (av1Var == null ? 0 : av1Var.hashCode())) * 1000003;
        lu1 lu1Var = this.j;
        int iHashCode6 = (iHashCode5 ^ (lu1Var == null ? 0 : lu1Var.hashCode())) * 1000003;
        List list = this.k;
        return this.l ^ ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.f3460h);
        sb.append(", os=");
        sb.append(this.f3461i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return js1.k(sb, "}", this.l);
    }
}

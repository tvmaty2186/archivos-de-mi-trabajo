package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d70 extends fu1 {
    public final int a;
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f2594i;

    public d70(int i2, String str, int i3, int i4, long j, long j2, long j3, String str2, List list) {
        this.a = i2;
        this.b = str;
        this.c = i3;
        this.d = i4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.f2593h = str2;
        this.f2594i = list;
    }

    @Override // defpackage.fu1
    public final List b() {
        return this.f2594i;
    }

    @Override // defpackage.fu1
    public final int c() {
        return this.d;
    }

    @Override // defpackage.fu1
    public final int d() {
        return this.a;
    }

    @Override // defpackage.fu1
    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fu1) {
            d70 d70Var = (d70) ((fu1) obj);
            if (this.a == d70Var.a && this.b.equals(d70Var.b) && this.c == d70Var.c && this.d == d70Var.d && this.e == d70Var.e && this.f == d70Var.f && this.g == d70Var.g) {
                String str = d70Var.f2593h;
                String str2 = this.f2593h;
                if (str2 != null ? str2.equals(str) : str == null) {
                    List list = d70Var.f2594i;
                    List list2 = this.f2594i;
                    if (list2 != null ? list2.equals(list) : list == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.fu1
    public final long f() {
        return this.e;
    }

    @Override // defpackage.fu1
    public final int g() {
        return this.c;
    }

    @Override // defpackage.fu1
    public final long h() {
        return this.f;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j = this.e;
        int i2 = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f;
        int i3 = (i2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.g;
        int i4 = (i3 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str = this.f2593h;
        int iHashCode2 = (i4 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f2594i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // defpackage.fu1
    public final long i() {
        return this.g;
    }

    @Override // defpackage.fu1
    public final String j() {
        return this.f2593h;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApplicationExitInfo{pid=");
        sb.append(this.a);
        sb.append(", processName=");
        sb.append(this.b);
        sb.append(", reasonCode=");
        sb.append(this.c);
        sb.append(", importance=");
        sb.append(this.d);
        sb.append(", pss=");
        sb.append(this.e);
        sb.append(", rss=");
        sb.append(this.f);
        sb.append(", timestamp=");
        sb.append(this.g);
        sb.append(", traceFile=");
        sb.append(this.f2593h);
        sb.append(", buildIdMappingForArch=");
        return dv9.m(sb, this.f2594i, "}");
    }
}

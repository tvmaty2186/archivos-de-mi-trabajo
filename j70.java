package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class j70 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public ku1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bv1 f3374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public av1 f3375i;
    public lu1 j;
    public List k;
    public int l;
    public byte m;

    public final k70 a() {
        String str;
        String str2;
        ku1 ku1Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (ku1Var = this.g) != null) {
            return new k70(str, str2, this.c, this.d, this.e, this.f, ku1Var, this.f3374h, this.f3375i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" generator");
        }
        if (this.b == null) {
            sb.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.g == null) {
            sb.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb.append(" generatorType");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }
}

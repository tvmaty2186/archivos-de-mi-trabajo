package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class z60 {
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4698i;
    public cv1 j;
    public iu1 k;
    public fu1 l;
    public byte m;

    public final a70 a() {
        if (this.m == 1 && this.a != null && this.b != null && this.d != null && this.f4697h != null && this.f4698i != null) {
            return new a70(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f4697h, this.f4698i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" sdkVersion");
        }
        if (this.b == null) {
            sb.append(" gmpAppId");
        }
        if ((1 & this.m) == 0) {
            sb.append(" platform");
        }
        if (this.d == null) {
            sb.append(" installationUuid");
        }
        if (this.f4697h == null) {
            sb.append(" buildVersion");
        }
        if (this.f4698i == null) {
            sb.append(" displayVersion");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }
}

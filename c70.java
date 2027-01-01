package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c70 {
    public int a;
    public String b;
    public int c;
    public int d;
    public long e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f413i;
    public byte j;

    public final d70 a() {
        String str;
        if (this.j == 63 && (str = this.b) != null) {
            return new d70(this.a, str, this.c, this.d, this.e, this.f, this.g, this.f412h, this.f413i);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.j & 1) == 0) {
            sb.append(" pid");
        }
        if (this.b == null) {
            sb.append(" processName");
        }
        if ((this.j & 2) == 0) {
            sb.append(" reasonCode");
        }
        if ((this.j & 4) == 0) {
            sb.append(" importance");
        }
        if ((this.j & 8) == 0) {
            sb.append(" pss");
        }
        if ((this.j & 16) == 0) {
            sb.append(" rss");
        }
        if ((this.j & 32) == 0) {
            sb.append(" timestamp");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(List list) {
        this.f413i = list;
    }

    public final void c(int i2) {
        this.d = i2;
        this.j = (byte) (this.j | 4);
    }

    public final void d(int i2) {
        this.a = i2;
        this.j = (byte) (this.j | 1);
    }

    public final void e(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j2b.o("Null processName");
        }
    }

    public final void f(long j) {
        this.e = j;
        this.j = (byte) (this.j | 8);
    }

    public final void g(int i2) {
        this.c = i2;
        this.j = (byte) (this.j | 2);
    }

    public final void h(long j) {
        this.f = j;
        this.j = (byte) (this.j | 16);
    }

    public final void i(long j) {
        this.g = j;
        this.j = (byte) (this.j | 32);
    }

    public final void j(String str) {
        this.f412h = str;
    }
}

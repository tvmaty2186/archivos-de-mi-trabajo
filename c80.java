package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c80 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final d80 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new d80(this.e, this.a, this.d, str, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f & 1) == 0) {
            sb.append(" pc");
        }
        if (this.b == null) {
            sb.append(" symbol");
        }
        if ((this.f & 2) == 0) {
            sb.append(" offset");
        }
        if ((this.f & 4) == 0) {
            sb.append(" importance");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final void c(int i2) {
        this.e = i2;
        this.f = (byte) (this.f | 4);
    }

    public final void d(long j) {
        this.d = j;
        this.f = (byte) (this.f | 2);
    }

    public final void e(long j) {
        this.a = j;
        this.f = (byte) (this.f | 1);
    }

    public final void f(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j2b.o("Null symbol");
        }
    }
}

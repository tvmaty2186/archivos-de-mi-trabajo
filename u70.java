package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class u70 {
    public long a;
    public long b;
    public String c;
    public String d;
    public byte e;

    public final v70 a() {
        String str;
        if (this.e == 3 && (str = this.c) != null) {
            return new v70(this.a, this.b, str, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.e & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((this.e & 2) == 0) {
            sb.append(" size");
        }
        if (this.c == null) {
            sb.append(" name");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(long j) {
        this.a = j;
        this.e = (byte) (this.e | 1);
    }

    public final void c(String str) {
        if (str != null) {
            this.c = str;
        } else {
            j2b.o("Null name");
        }
    }

    public final void d(long j) {
        this.b = j;
        this.e = (byte) (this.e | 2);
    }

    public final void e(String str) {
        this.d = str;
    }
}

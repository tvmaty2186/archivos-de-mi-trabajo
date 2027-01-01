package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y70 {
    public String a;
    public String b;
    public long c;
    public byte d;

    public final z70 a() {
        String str;
        String str2;
        if (this.d == 1 && (str = this.a) != null && (str2 = this.b) != null) {
            return new z70(str, str2, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" name");
        }
        if (this.b == null) {
            sb.append(" code");
        }
        if ((this.d & 1) == 0) {
            sb.append(" address");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(long j) {
        this.c = j;
        this.d = (byte) (this.d | 1);
    }

    public final void c(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j2b.o("Null code");
        }
    }

    public final void d(String str) {
        if (str != null) {
            this.a = str;
        } else {
            j2b.o("Null name");
        }
    }
}

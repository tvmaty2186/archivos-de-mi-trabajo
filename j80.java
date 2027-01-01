package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class j80 {
    public l80 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final k80 a() {
        l80 l80Var;
        String str;
        String str2;
        if (this.e == 1 && (l80Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new k80(l80Var, str, str2, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.b == null) {
            sb.append(" parameterKey");
        }
        if (this.c == null) {
            sb.append(" parameterValue");
        }
        if ((this.e & 1) == 0) {
            sb.append(" templateVersion");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j2b.o("Null parameterKey");
        }
    }

    public final void c(long j) {
        this.d = j;
        this.e = (byte) (this.e | 1);
    }
}

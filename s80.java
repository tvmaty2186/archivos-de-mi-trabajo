package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class s80 extends aw1 {
    public final Context a;
    public final ra1 b;
    public final ra1 c;
    public final String d;

    public s80(Context context, ra1 ra1Var, ra1 ra1Var2, String str) {
        if (context == null) {
            j2b.o("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (ra1Var == null) {
            j2b.o("Null wallClock");
            throw null;
        }
        this.b = ra1Var;
        if (ra1Var2 == null) {
            j2b.o("Null monotonicClock");
            throw null;
        }
        this.c = ra1Var2;
        if (str != null) {
            this.d = str;
        } else {
            j2b.o("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aw1) {
            s80 s80Var = (s80) ((aw1) obj);
            if (this.a.equals(s80Var.a) && this.b.equals(s80Var.b) && this.c.equals(s80Var.c) && this.d.equals(s80Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return dv9.l(sb, this.d, "}");
    }
}

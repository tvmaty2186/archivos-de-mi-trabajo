package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b70 {
    public final a70 a;
    public final String b;
    public final File c;

    public b70(a70 a70Var, String str, File file) {
        this.a = a70Var;
        if (str == null) {
            j2b.o("Null sessionId");
            throw null;
        }
        this.b = str;
        if (file != null) {
            this.c = file;
        } else {
            j2b.o("Null reportFile");
            throw null;
        }
    }

    public static b70 a(a70 a70Var, String str, File file) {
        return new b70(a70Var, str, file);
    }

    public final dv1 b() {
        return this.a;
    }

    public final File c() {
        return this.c;
    }

    public final String d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b70)) {
            return false;
        }
        b70 b70Var = (b70) obj;
        return this.a.equals(b70Var.a) && this.b.equals(b70Var.b) && this.c.equals(b70Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + "}";
    }
}

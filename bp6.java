package defpackage;

import java.util.Date;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bp6 {
    public final String a;
    public final Date b;
    public String c;
    public String d;
    public Date e;
    public String f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f375h;

    public bp6(String str, Date date) {
        this.a = str;
        this.b = date;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp6)) {
            return false;
        }
        bp6 bp6Var = (bp6) obj;
        return this.a.equals(bp6Var.a) && this.b.equals(bp6Var.b) && Objects.equals(this.c, bp6Var.c) && Objects.equals(this.d, bp6Var.d) && Objects.equals(this.e, bp6Var.e) && Objects.equals(this.f, bp6Var.f) && Objects.equals(this.g, bp6Var.g) && Objects.equals(this.f375h, bp6Var.f375h);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f375h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MraidCalendarEvent{description='");
        sb.append(this.a);
        sb.append("', start=");
        sb.append(this.b);
        sb.append(", location='");
        sb.append(this.c);
        sb.append("', summary='");
        sb.append(this.d);
        sb.append("', end=");
        sb.append(this.e);
        sb.append(", status='");
        sb.append(this.f);
        sb.append("', transparency='");
        sb.append(this.g);
        sb.append("', recurrence='");
        return dv9.l(sb, this.f375h, "'}");
    }
}

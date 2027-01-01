package defpackage;

import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class tx0 {
    public final long a;
    public final DateTimeZone b;
    public tx0 c;
    public String d;
    public int e = Integer.MIN_VALUE;
    public int f = Integer.MIN_VALUE;

    public tx0(DateTimeZone dateTimeZone, long j) {
        this.a = j;
        this.b = dateTimeZone;
    }

    public final String a(long j) {
        tx0 tx0Var = this.c;
        if (tx0Var != null && j >= tx0Var.a) {
            return tx0Var.a(j);
        }
        if (this.d == null) {
            this.d = this.b.getNameKey(this.a);
        }
        return this.d;
    }

    public final int b(long j) {
        tx0 tx0Var = this.c;
        if (tx0Var != null && j >= tx0Var.a) {
            return tx0Var.b(j);
        }
        if (this.e == Integer.MIN_VALUE) {
            this.e = this.b.getOffset(this.a);
        }
        return this.e;
    }

    public final int c(long j) {
        tx0 tx0Var = this.c;
        if (tx0Var != null && j >= tx0Var.a) {
            return tx0Var.c(j);
        }
        if (this.f == Integer.MIN_VALUE) {
            this.f = this.b.getStandardOffset(this.a);
        }
        return this.f;
    }
}

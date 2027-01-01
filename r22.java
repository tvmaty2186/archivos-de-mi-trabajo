package defpackage;

import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDateTime;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class r22 {
    public final t45 a;
    public final r45 b;
    public final Locale c;
    public final boolean d;
    public final r61 e;
    public final DateTimeZone f;

    public r22(t45 t45Var, r45 r45Var) {
        this.a = t45Var;
        this.b = r45Var;
        this.c = null;
        this.d = false;
        this.e = null;
        this.f = null;
    }

    public final DateTime a(String str) {
        Integer num;
        r45 r45Var = this.b;
        if (r45Var == null) {
            zg0.v("Parsing not supported");
            return null;
        }
        r61 r61VarG = g(null);
        h32 h32Var = new h32(r61VarG, this.c);
        int into = r45Var.parseInto(h32Var, str, 0);
        if (into < 0) {
            into = ~into;
        } else if (into >= str.length()) {
            long jB = h32Var.b(str);
            if (!this.d || (num = h32Var.e) == null) {
                DateTimeZone dateTimeZone = h32Var.d;
                if (dateTimeZone != null) {
                    r61VarG = r61VarG.withZone(dateTimeZone);
                }
            } else {
                r61VarG = r61VarG.withZone(DateTimeZone.forOffsetMillis(num.intValue()));
            }
            DateTime dateTime = new DateTime(jB, r61VarG);
            DateTimeZone dateTimeZone2 = this.f;
            return dateTimeZone2 != null ? dateTime.withZone(dateTimeZone2) : dateTime;
        }
        zg0.p(px3.d(into, str));
        return null;
    }

    public final LocalDateTime b(String str) {
        r45 r45Var = this.b;
        if (r45Var == null) {
            zg0.v("Parsing not supported");
            return null;
        }
        r61 r61VarWithUTC = g(null).withUTC();
        h32 h32Var = new h32(r61VarWithUTC, this.c);
        int into = r45Var.parseInto(h32Var, str, 0);
        if (into < 0) {
            into = ~into;
        } else if (into >= str.length()) {
            long jB = h32Var.b(str);
            Integer num = h32Var.e;
            if (num != null) {
                r61VarWithUTC = r61VarWithUTC.withZone(DateTimeZone.forOffsetMillis(num.intValue()));
            } else {
                DateTimeZone dateTimeZone = h32Var.d;
                if (dateTimeZone != null) {
                    r61VarWithUTC = r61VarWithUTC.withZone(dateTimeZone);
                }
            }
            return new LocalDateTime(jB, r61VarWithUTC);
        }
        zg0.p(px3.d(into, str));
        return null;
    }

    public final long c(String str) {
        r45 r45Var = this.b;
        if (r45Var == null) {
            zg0.v("Parsing not supported");
            return 0L;
        }
        h32 h32Var = new h32(g(this.e), this.c);
        int into = r45Var.parseInto(h32Var, str, 0);
        if (into < 0) {
            into = ~into;
        } else if (into >= str.length()) {
            return h32Var.b(str);
        }
        zg0.p(px3.d(into, str.toString()));
        return 0L;
    }

    public final String d(y0 y0Var) {
        t45 t45Var = this.a;
        if (t45Var == null) {
            zg0.v("Printing not supported");
            return null;
        }
        StringBuilder sb = new StringBuilder(t45Var.estimatePrintedLength());
        try {
            AtomicReference atomicReference = j32.a;
            f(sb, y0Var.getMillis(), j32.c(y0Var));
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    public final String e(xm8 xm8Var) {
        t45 t45Var = this.a;
        if (t45Var == null) {
            zg0.v("Printing not supported");
            return null;
        }
        StringBuilder sb = new StringBuilder(t45Var.estimatePrintedLength());
        try {
            if (t45Var == null) {
                throw new UnsupportedOperationException("Printing not supported");
            }
            if (xm8Var == null) {
                throw new IllegalArgumentException("The partial must not be null");
            }
            t45Var.printTo(sb, xm8Var, this.c);
            return sb.toString();
        } catch (IOException unused) {
        }
    }

    public final void f(Appendable appendable, long j, r61 r61Var) {
        DateTimeZone dateTimeZone;
        int i2;
        long j2 = j;
        t45 t45Var = this.a;
        if (t45Var == null) {
            zg0.v("Printing not supported");
            return;
        }
        r61 r61VarG = g(r61Var);
        DateTimeZone zone = r61VarG.getZone();
        int offset = zone.getOffset(j2);
        long j3 = offset;
        long j4 = j2 + j3;
        if ((j2 ^ j4) >= 0 || (j3 ^ j2) < 0) {
            dateTimeZone = zone;
            i2 = offset;
            j2 = j4;
        } else {
            dateTimeZone = DateTimeZone.UTC;
            i2 = 0;
        }
        t45Var.printTo(appendable, j2, r61VarG.withUTC(), i2, dateTimeZone, this.c);
    }

    public final r61 g(r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        r61 r61Var2 = this.e;
        if (r61Var2 != null) {
            r61Var = r61Var2;
        }
        DateTimeZone dateTimeZone = this.f;
        return dateTimeZone != null ? r61Var.withZone(dateTimeZone) : r61Var;
    }

    public final r22 h(r61 r61Var) {
        if (this.e == r61Var) {
            return this;
        }
        return new r22(this.a, this.b, this.c, this.d, r61Var, this.f);
    }

    public final r22 i(Locale locale) {
        Locale locale2 = this.c;
        if (locale == locale2 || (locale != null && locale.equals(locale2))) {
            return this;
        }
        return new r22(this.a, this.b, locale, this.d, this.e, this.f);
    }

    public final r22 j() {
        if (this.d) {
            return this;
        }
        return new r22(this.a, this.b, this.c, true, this.e, null);
    }

    public final r22 k() {
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        if (this.f == dateTimeZone) {
            return this;
        }
        return new r22(this.a, this.b, this.c, false, this.e, dateTimeZone);
    }

    public r22(t45 t45Var, r45 r45Var, Locale locale, boolean z, r61 r61Var, DateTimeZone dateTimeZone) {
        this.a = t45Var;
        this.b = r45Var;
        this.c = locale;
        this.d = z;
        this.e = r61Var;
        this.f = dateTimeZone;
    }
}

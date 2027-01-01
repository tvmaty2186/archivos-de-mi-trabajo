package j$.time.format;

import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends i {
    public final char g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3341h;

    public r(char c, int i2, int i3, int i4, int i5) {
        super(null, i3, i4, f0.NOT_NEGATIVE, i5);
        this.g = c;
        this.f3341h = i2;
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final int D(v vVar, CharSequence charSequence, int i2) {
        return f(vVar.a.b).D(vVar, charSequence, i2);
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.e == -1) {
            return this;
        }
        return new r(this.g, this.f3341h, this.b, this.c, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i2) {
        return new r(this.g, this.f3341h, this.b, this.c, this.e + i2);
    }

    public final i f(Locale locale) {
        j$.time.temporal.t tVar;
        ConcurrentMap concurrentMap = j$.time.temporal.u.g;
        Objects.requireNonNull(locale, "locale");
        Calendar calendar = Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry()));
        j$.time.temporal.u uVarA = j$.time.temporal.u.a(j$.time.e.a[((((int) (((long) (calendar.getFirstDayOfWeek() - 1)) % 7)) + 7) + j$.time.e.SUNDAY.ordinal()) % 7], calendar.getMinimalDaysInFirstWeek());
        char c = this.g;
        if (c == 'W') {
            tVar = uVarA.d;
        } else {
            if (c == 'Y') {
                j$.time.temporal.t tVar2 = uVarA.f;
                int i2 = this.f3341h;
                if (i2 == 2) {
                    return new o(tVar2, 2, 2, o.f3340h, this.e);
                }
                return new i(tVar2, i2, 19, i2 < 4 ? f0.NORMAL : f0.EXCEEDS_PAD, this.e);
            }
            if (c == 'c' || c == 'e') {
                tVar = uVarA.c;
            } else {
                if (c != 'w') {
                    throw new IllegalStateException("unreachable");
                }
                tVar = uVarA.e;
            }
        }
        return new i(tVar, this.b, this.c, f0.NOT_NEGATIVE, this.e);
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final boolean t(y yVar, StringBuilder sb) {
        return f(yVar.b.b).t(yVar, sb);
    }

    @Override // j$.time.format.i
    public final String toString() {
        StringBuilder sb = new StringBuilder(30);
        sb.append("Localized(");
        int i2 = this.f3341h;
        char c = this.g;
        if (c != 'Y') {
            if (c == 'W') {
                sb.append("WeekOfMonth");
            } else if (c == 'c' || c == 'e') {
                sb.append("DayOfWeek");
            } else if (c == 'w') {
                sb.append("WeekOfWeekBasedYear");
            }
            sb.append(",");
            sb.append(i2);
        } else if (i2 == 1) {
            sb.append("WeekBasedYear");
        } else if (i2 == 2) {
            sb.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
        } else {
            sb.append("WeekBasedYear,");
            sb.append(i2);
            sb.append(",19,");
            sb.append(i2 < 4 ? f0.NORMAL : f0.EXCEEDS_PAD);
        }
        sb.append(")");
        return sb.toString();
    }
}

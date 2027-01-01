package org.joda.time.chrono;

import defpackage.f33;
import defpackage.j32;
import defpackage.xm8;
import defpackage.y02;
import defpackage.yk7;
import defpackage.zg0;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class c extends org.joda.time.field.a {
    public final BasicChronology d;
    public final int e;
    public final int f;

    public c(BasicChronology basicChronology, int i2) {
        super(DateTimeFieldType.monthOfYear(), basicChronology.getAverageMillisPerMonth());
        this.d = basicChronology;
        this.e = basicChronology.getMaxMonth();
        this.f = i2;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, long j2) {
        long j3;
        long j4;
        long j5;
        int i2 = (int) j2;
        if (i2 == j2) {
            return add(j, i2);
        }
        BasicChronology basicChronology = this.d;
        long millisOfDay = basicChronology.getMillisOfDay(j);
        int year = basicChronology.getYear(j);
        int monthOfYear = basicChronology.getMonthOfYear(j, year);
        long j6 = ((long) (monthOfYear - 1)) + j2;
        int i3 = this.e;
        if (j6 >= 0) {
            j3 = millisOfDay;
            j5 = (j6 / ((long) i3)) + ((long) year);
            j4 = (j6 % ((long) i3)) + 1;
        } else {
            j3 = millisOfDay;
            long j7 = ((long) year) + (j6 / ((long) i3));
            long j8 = j7 - 1;
            int iAbs = (int) (Math.abs(j6) % ((long) i3));
            if (iAbs == 0) {
                iAbs = i3;
            }
            j4 = (i3 - iAbs) + 1;
            j5 = j4 == 1 ? j7 : j8;
        }
        if (j5 < basicChronology.getMinYear() || j5 > basicChronology.getMaxYear()) {
            zg0.p(y02.i(j2, "Magnitude of add amount is too large: "));
            return 0L;
        }
        int i4 = (int) j5;
        int i5 = (int) j4;
        int dayOfMonth = basicChronology.getDayOfMonth(j, year, monthOfYear);
        int daysInYearMonth = basicChronology.getDaysInYearMonth(i4, i5);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return basicChronology.getYearMonthDayMillis(i4, i5, dayOfMonth) + j3;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long addWrapField(long j, int i2) {
        return set(j, yk7.y(this.d.getMonthOfYear(j), i2, 1, this.e));
    }

    @Override // defpackage.q22
    public final int get(long j) {
        return this.d.getMonthOfYear(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long getDifferenceAsLong(long j, long j2) {
        if (j < j2) {
            return -getDifference(j2, j);
        }
        BasicChronology basicChronology = this.d;
        int year = basicChronology.getYear(j);
        int monthOfYear = basicChronology.getMonthOfYear(j, year);
        int year2 = basicChronology.getYear(j2);
        int monthOfYear2 = basicChronology.getMonthOfYear(j2, year2);
        long j3 = ((((long) (year - year2)) * ((long) this.e)) + ((long) monthOfYear)) - ((long) monthOfYear2);
        int dayOfMonth = basicChronology.getDayOfMonth(j, year, monthOfYear);
        if (dayOfMonth == basicChronology.getDaysInYearMonth(year, monthOfYear) && basicChronology.getDayOfMonth(j2, year2, monthOfYear2) > dayOfMonth) {
            j2 = basicChronology.dayOfMonth().set(j2, dayOfMonth);
        }
        return j - basicChronology.getYearMonthMillis(year, monthOfYear) < j2 - basicChronology.getYearMonthMillis(year2, monthOfYear2) ? j3 - 1 : j3;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getLeapAmount(long j) {
        return isLeap(j) ? 1 : 0;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final f33 getLeapDurationField() {
        return this.d.days();
    }

    @Override // defpackage.q22
    public final int getMaximumValue() {
        return this.e;
    }

    @Override // defpackage.q22
    public final int getMinimumValue() {
        return 1;
    }

    @Override // defpackage.q22
    public final f33 getRangeDurationField() {
        return this.d.years();
    }

    @Override // defpackage.nd0, defpackage.q22
    public final boolean isLeap(long j) {
        BasicChronology basicChronology = this.d;
        int year = basicChronology.getYear(j);
        return basicChronology.isLeapYear(year) && basicChronology.getMonthOfYear(j, year) == this.f;
    }

    @Override // defpackage.q22
    public final boolean isLenient() {
        return false;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long remainder(long j) {
        return j - roundFloor(j);
    }

    @Override // defpackage.q22
    public final long roundFloor(long j) {
        BasicChronology basicChronology = this.d;
        int year = basicChronology.getYear(j);
        return basicChronology.getYearMonthMillis(year, basicChronology.getMonthOfYear(j, year));
    }

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        yk7.i0(this, i2, 1, this.e);
        BasicChronology basicChronology = this.d;
        int year = basicChronology.getYear(j);
        int dayOfMonth = basicChronology.getDayOfMonth(j, year);
        int daysInYearMonth = basicChronology.getDaysInYearMonth(year, i2);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return basicChronology.getYearMonthDayMillis(year, i2, dayOfMonth) + ((long) basicChronology.getMillisOfDay(j));
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (i2 == 0) {
            return j;
        }
        BasicChronology basicChronology = this.d;
        long millisOfDay = basicChronology.getMillisOfDay(j);
        int year = basicChronology.getYear(j);
        int monthOfYear = basicChronology.getMonthOfYear(j, year);
        int i8 = monthOfYear - 1;
        int i9 = i8 + i2;
        int i10 = this.e;
        if (monthOfYear <= 0 || i9 >= 0) {
            i3 = year;
        } else {
            if (Math.signum(i2 + i10) == Math.signum(i2)) {
                i6 = year - 1;
                i7 = i2 + i10;
            } else {
                i6 = year + 1;
                i7 = i2 - i10;
            }
            int i11 = i6;
            i9 = i7 + i8;
            i3 = i11;
        }
        if (i9 >= 0) {
            i4 = (i9 / i10) + i3;
            i5 = (i9 % i10) + 1;
        } else {
            i4 = (i9 / i10) + i3;
            int i12 = i4 - 1;
            int iAbs = Math.abs(i9) % i10;
            if (iAbs == 0) {
                iAbs = i10;
            }
            i5 = (i10 - iAbs) + 1;
            if (i5 != 1) {
                i4 = i12;
            }
        }
        int dayOfMonth = basicChronology.getDayOfMonth(j, year, monthOfYear);
        int daysInYearMonth = basicChronology.getDaysInYearMonth(i4, i5);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return basicChronology.getYearMonthDayMillis(i4, i5, dayOfMonth) + millisOfDay;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int[] add(xm8 xm8Var, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            return iArr;
        }
        int i4 = 0;
        if (xm8Var.size() > 0 && xm8Var.getFieldType(0).equals(DateTimeFieldType.monthOfYear()) && i2 == 0) {
            set(xm8Var, 0, iArr, ((((i3 % 12) + (iArr[0] - 1)) + 12) % 12) + 1);
            return iArr;
        }
        if (j32.e(xm8Var)) {
            int size = xm8Var.size();
            long j = 0;
            while (true) {
                BasicChronology basicChronology = this.d;
                if (i4 < size) {
                    j = xm8Var.getFieldType(i4).getField(basicChronology).set(j, iArr[i4]);
                    i4++;
                } else {
                    return basicChronology.get(xm8Var, add(j, i3));
                }
            }
        } else {
            return super.add(xm8Var, i2, iArr, i3);
        }
    }
}

package org.joda.time.chrono;

import defpackage.f33;
import defpackage.yk7;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d extends org.joda.time.field.a {
    public final /* synthetic */ int d;
    public final BasicChronology e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BasicChronology basicChronology, int i2) {
        super(DateTimeFieldType.weekyear(), basicChronology.getAverageMillisPerYear());
        this.d = i2;
        switch (i2) {
            case 1:
                super(DateTimeFieldType.year(), basicChronology.getAverageMillisPerYear());
                this.e = basicChronology;
                break;
            default:
                this.e = basicChronology;
                break;
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, int i2) {
        switch (this.d) {
            case 0:
                return i2 == 0 ? j : set(j, this.e.getWeekyear(j) + i2);
            default:
                return i2 == 0 ? j : set(j, yk7.T(this.e.getYear(j), i2));
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long addWrapField(long j, int i2) {
        switch (this.d) {
            case 0:
                return add(j, i2);
            default:
                if (i2 == 0) {
                    return j;
                }
                BasicChronology basicChronology = this.e;
                return set(j, yk7.y(basicChronology.getYear(j), i2, basicChronology.getMinYear(), basicChronology.getMaxYear()));
        }
    }

    @Override // defpackage.q22
    public final int get(long j) {
        switch (this.d) {
            case 0:
                return this.e.getWeekyear(j);
            default:
                return this.e.getYear(j);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long getDifferenceAsLong(long j, long j2) {
        int i2 = this.d;
        BasicChronology basicChronology = this.e;
        switch (i2) {
            case 0:
                if (j < j2) {
                    return -getDifference(j2, j);
                }
                int weekyear = basicChronology.getWeekyear(j);
                int weekyear2 = basicChronology.getWeekyear(j2);
                long jRoundFloor = j - roundFloor(j);
                long jRoundFloor2 = j2 - roundFloor(j2);
                if (jRoundFloor2 >= 31449600000L && basicChronology.getWeeksInYear(weekyear) <= 52) {
                    jRoundFloor2 -= 604800000;
                }
                int i3 = weekyear - weekyear2;
                if (jRoundFloor < jRoundFloor2) {
                    i3--;
                }
                return i3;
            default:
                return j < j2 ? -basicChronology.getYearDifference(j2, j) : basicChronology.getYearDifference(j, j2);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getLeapAmount(long j) {
        int i2 = this.d;
        BasicChronology basicChronology = this.e;
        switch (i2) {
            case 0:
                return basicChronology.getWeeksInYear(basicChronology.getWeekyear(j)) - 52;
            default:
                return basicChronology.isLeapYear(basicChronology.getYear(j)) ? 1 : 0;
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public final f33 getLeapDurationField() {
        switch (this.d) {
            case 0:
                return this.e.weeks();
            default:
                return this.e.days();
        }
    }

    @Override // defpackage.q22
    public final int getMaximumValue() {
        switch (this.d) {
            case 0:
                break;
        }
        return this.e.getMaxYear();
    }

    @Override // defpackage.q22
    public final int getMinimumValue() {
        switch (this.d) {
            case 0:
                break;
        }
        return this.e.getMinYear();
    }

    @Override // defpackage.q22
    public final f33 getRangeDurationField() {
        switch (this.d) {
        }
        return null;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final boolean isLeap(long j) {
        int i2 = this.d;
        BasicChronology basicChronology = this.e;
        switch (i2) {
            case 0:
                return basicChronology.getWeeksInYear(basicChronology.getWeekyear(j)) > 52;
            default:
                return basicChronology.isLeapYear(basicChronology.getYear(j));
        }
    }

    @Override // defpackage.q22
    public final boolean isLenient() {
        switch (this.d) {
        }
        return false;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long remainder(long j) {
        long jRoundFloor;
        switch (this.d) {
            case 0:
                jRoundFloor = roundFloor(j);
                break;
            default:
                jRoundFloor = roundFloor(j);
                break;
        }
        return j - jRoundFloor;
    }

    @Override // defpackage.nd0, defpackage.q22
    public long roundCeiling(long j) {
        switch (this.d) {
            case 1:
                BasicChronology basicChronology = this.e;
                int year = basicChronology.getYear(j);
                return j != basicChronology.getYearMillis(year) ? basicChronology.getYearMillis(year + 1) : j;
            default:
                return super.roundCeiling(j);
        }
    }

    @Override // defpackage.q22
    public final long roundFloor(long j) {
        int i2 = this.d;
        BasicChronology basicChronology = this.e;
        switch (i2) {
            case 0:
                long jRoundFloor = basicChronology.weekOfWeekyear().roundFloor(j);
                int weekOfWeekyear = basicChronology.getWeekOfWeekyear(jRoundFloor);
                return weekOfWeekyear > 1 ? jRoundFloor - (((long) (weekOfWeekyear - 1)) * 604800000) : jRoundFloor;
            default:
                return basicChronology.getYearMillis(basicChronology.getYear(j));
        }
    }

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        int i3 = this.d;
        BasicChronology basicChronology = this.e;
        switch (i3) {
            case 0:
                yk7.i0(this, Math.abs(i2), basicChronology.getMinYear(), basicChronology.getMaxYear());
                int weekyear = basicChronology.getWeekyear(j);
                if (weekyear == i2) {
                    return j;
                }
                int dayOfWeek = basicChronology.getDayOfWeek(j);
                int weeksInYear = basicChronology.getWeeksInYear(weekyear);
                int weeksInYear2 = basicChronology.getWeeksInYear(i2);
                if (weeksInYear2 < weeksInYear) {
                    weeksInYear = weeksInYear2;
                }
                int weekOfWeekyear = basicChronology.getWeekOfWeekyear(j);
                if (weekOfWeekyear <= weeksInYear) {
                    weeksInYear = weekOfWeekyear;
                }
                long year = basicChronology.setYear(j, i2);
                int weekyear2 = basicChronology.getWeekyear(year);
                if (weekyear2 < i2) {
                    year += 604800000;
                } else if (weekyear2 > i2) {
                    year -= 604800000;
                }
                return basicChronology.dayOfWeek().set((((long) (weeksInYear - basicChronology.getWeekOfWeekyear(year))) * 604800000) + year, dayOfWeek);
            default:
                yk7.i0(this, i2, basicChronology.getMinYear(), basicChronology.getMaxYear());
                return basicChronology.setYear(j, i2);
        }
    }

    @Override // defpackage.q22
    public long setExtended(long j, int i2) {
        switch (this.d) {
            case 1:
                BasicChronology basicChronology = this.e;
                yk7.i0(this, i2, basicChronology.getMinYear() - 1, basicChronology.getMaxYear() + 1);
                return basicChronology.setYear(j, i2);
            default:
                return super.setExtended(j, i2);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, long j2) {
        switch (this.d) {
            case 0:
                break;
        }
        return add(j, yk7.a0(j2));
    }
}

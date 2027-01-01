package org.joda.time.chrono;

import defpackage.f33;
import defpackage.h48;
import defpackage.h64;
import defpackage.xm8;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b extends h48 {
    public final /* synthetic */ int d;
    public final BasicChronology e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(BasicChronology basicChronology, f33 f33Var, int i2) {
        super(DateTimeFieldType.dayOfMonth(), f33Var);
        this.d = i2;
        switch (i2) {
            case 1:
                super(DateTimeFieldType.dayOfYear(), f33Var);
                this.e = basicChronology;
                break;
            case 2:
                super(DateTimeFieldType.weekOfWeekyear(), f33Var);
                this.e = basicChronology;
                break;
            case 3:
                super(DateTimeFieldType.dayOfWeek(), f33Var);
                this.e = basicChronology;
                break;
            default:
                this.e = basicChronology;
                break;
        }
    }

    @Override // defpackage.q22
    public int a(long j, int i2) {
        switch (this.d) {
            case 0:
                return this.e.getDaysInMonthMaxForSet(j, i2);
            case 1:
                int daysInYearMax = this.e.getDaysInYearMax() - 1;
                return (i2 > daysInYearMax || i2 < 1) ? getMaximumValue(j) : daysInYearMax;
            case 2:
                if (i2 > 52) {
                    return getMaximumValue(j);
                }
                return 52;
            default:
                return super.a(j, i2);
        }
    }

    @Override // defpackage.nd0
    public int b(String str, Locale locale) {
        switch (this.d) {
            case 3:
                Integer num = (Integer) h64.b(locale).f2911h.get(str);
                if (num != null) {
                    return num.intValue();
                }
                throw new IllegalFieldValueException(DateTimeFieldType.dayOfWeek(), str);
            default:
                return super.b(str, locale);
        }
    }

    @Override // defpackage.q22
    public final int get(long j) {
        switch (this.d) {
            case 0:
                return this.e.getDayOfMonth(j);
            case 1:
                return this.e.getDayOfYear(j);
            case 2:
                return this.e.getWeekOfWeekyear(j);
            default:
                return this.e.getDayOfWeek(j);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public String getAsShortText(int i2, Locale locale) {
        switch (this.d) {
            case 3:
                return h64.b(locale).c[i2];
            default:
                return super.getAsShortText(i2, locale);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public String getAsText(int i2, Locale locale) {
        switch (this.d) {
            case 3:
                return h64.b(locale).b[i2];
            default:
                return super.getAsText(i2, locale);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public int getMaximumShortTextLength(Locale locale) {
        switch (this.d) {
            case 3:
                return h64.b(locale).l;
            default:
                return super.getMaximumShortTextLength(locale);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public int getMaximumTextLength(Locale locale) {
        switch (this.d) {
            case 3:
                return h64.b(locale).k;
            default:
                return super.getMaximumTextLength(locale);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public int getMaximumValue(xm8 xm8Var, int[] iArr) {
        int i2 = this.d;
        BasicChronology basicChronology = this.e;
        int i3 = 0;
        switch (i2) {
            case 0:
                int size = xm8Var.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        return basicChronology.getDaysInMonthMax();
                    }
                    if (xm8Var.getFieldType(i4) == DateTimeFieldType.monthOfYear()) {
                        int i5 = iArr[i4];
                        while (true) {
                            if (i3 >= size) {
                                return basicChronology.getDaysInMonthMax(i5);
                            }
                            if (xm8Var.getFieldType(i3) == DateTimeFieldType.year()) {
                                return basicChronology.getDaysInYearMonth(iArr[i3], i5);
                            }
                            i3++;
                        }
                    } else {
                        i4++;
                    }
                }
                break;
            case 1:
                int size2 = xm8Var.size();
                while (true) {
                    if (i3 >= size2) {
                        return basicChronology.getDaysInYearMax();
                    }
                    if (xm8Var.getFieldType(i3) == DateTimeFieldType.year()) {
                        return basicChronology.getDaysInYear(iArr[i3]);
                    }
                    i3++;
                }
                break;
            case 2:
                int size3 = xm8Var.size();
                while (true) {
                    if (i3 >= size3) {
                        return 53;
                    }
                    if (xm8Var.getFieldType(i3) == DateTimeFieldType.weekyear()) {
                        return basicChronology.getWeeksInYear(iArr[i3]);
                    }
                    i3++;
                }
                break;
            default:
                return super.getMaximumValue(xm8Var, iArr);
        }
    }

    @Override // defpackage.h48, defpackage.q22
    public final int getMinimumValue() {
        switch (this.d) {
        }
        return 1;
    }

    @Override // defpackage.q22
    public final f33 getRangeDurationField() {
        switch (this.d) {
            case 0:
                return this.e.months();
            case 1:
                return this.e.years();
            case 2:
                return this.e.weekyears();
            default:
                return this.e.weeks();
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public boolean isLeap(long j) {
        switch (this.d) {
            case 0:
                return this.e.isLeapDay(j);
            case 1:
                return this.e.isLeapDay(j);
            default:
                return super.isLeap(j);
        }
    }

    @Override // defpackage.h48, defpackage.nd0, defpackage.q22
    public long remainder(long j) {
        switch (this.d) {
            case 2:
                return super.remainder(j + 259200000);
            default:
                return super.remainder(j);
        }
    }

    @Override // defpackage.h48, defpackage.nd0, defpackage.q22
    public long roundCeiling(long j) {
        switch (this.d) {
            case 2:
                return super.roundCeiling(j + 259200000) - 259200000;
            default:
                return super.roundCeiling(j);
        }
    }

    @Override // defpackage.h48, defpackage.q22
    public long roundFloor(long j) {
        switch (this.d) {
            case 2:
                return super.roundFloor(j + 259200000) - 259200000;
            default:
                return super.roundFloor(j);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public int getMaximumValue(long j) {
        int i2 = this.d;
        BasicChronology basicChronology = this.e;
        switch (i2) {
            case 0:
                return basicChronology.getDaysInMonthMax(j);
            case 1:
                return basicChronology.getDaysInYear(basicChronology.getYear(j));
            case 2:
                return basicChronology.getWeeksInYear(basicChronology.getWeekyear(j));
            default:
                return super.getMaximumValue(j);
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public int getMaximumValue(xm8 xm8Var) {
        int i2 = this.d;
        BasicChronology basicChronology = this.e;
        switch (i2) {
            case 0:
                if (xm8Var.isSupported(DateTimeFieldType.monthOfYear())) {
                    int i3 = xm8Var.get(DateTimeFieldType.monthOfYear());
                    if (xm8Var.isSupported(DateTimeFieldType.year())) {
                        return basicChronology.getDaysInYearMonth(xm8Var.get(DateTimeFieldType.year()), i3);
                    }
                    return basicChronology.getDaysInMonthMax(i3);
                }
                return basicChronology.getDaysInMonthMax();
            case 1:
                if (xm8Var.isSupported(DateTimeFieldType.year())) {
                    return basicChronology.getDaysInYear(xm8Var.get(DateTimeFieldType.year()));
                }
                return basicChronology.getDaysInYearMax();
            case 2:
                if (xm8Var.isSupported(DateTimeFieldType.weekyear())) {
                    return basicChronology.getWeeksInYear(xm8Var.get(DateTimeFieldType.weekyear()));
                }
                return 53;
            default:
                return super.getMaximumValue(xm8Var);
        }
    }

    @Override // defpackage.q22
    public final int getMaximumValue() {
        switch (this.d) {
            case 0:
                return this.e.getDaysInMonthMax();
            case 1:
                return this.e.getDaysInYearMax();
            case 2:
                return 53;
            default:
                return 7;
        }
    }
}

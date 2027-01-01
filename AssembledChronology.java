package org.joda.time.chrono;

import defpackage.f33;
import defpackage.q22;
import defpackage.r61;
import defpackage.wz;
import java.io.IOException;
import java.io.ObjectInputStream;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AssembledChronology extends BaseChronology {
    private static final long serialVersionUID = -6728465968995518215L;
    private final r61 iBase;
    private transient int iBaseFlags;
    private transient f33 iCenturies;
    private transient q22 iCenturyOfEra;
    private transient q22 iClockhourOfDay;
    private transient q22 iClockhourOfHalfday;
    private transient q22 iDayOfMonth;
    private transient q22 iDayOfWeek;
    private transient q22 iDayOfYear;
    private transient f33 iDays;
    private transient q22 iEra;
    private transient f33 iEras;
    private transient q22 iHalfdayOfDay;
    private transient f33 iHalfdays;
    private transient q22 iHourOfDay;
    private transient q22 iHourOfHalfday;
    private transient f33 iHours;
    private transient f33 iMillis;
    private transient q22 iMillisOfDay;
    private transient q22 iMillisOfSecond;
    private transient q22 iMinuteOfDay;
    private transient q22 iMinuteOfHour;
    private transient f33 iMinutes;
    private transient q22 iMonthOfYear;
    private transient f33 iMonths;
    private final Object iParam;
    private transient q22 iSecondOfDay;
    private transient q22 iSecondOfMinute;
    private transient f33 iSeconds;
    private transient q22 iWeekOfWeekyear;
    private transient f33 iWeeks;
    private transient q22 iWeekyear;
    private transient q22 iWeekyearOfCentury;
    private transient f33 iWeekyears;
    private transient q22 iYear;
    private transient q22 iYearOfCentury;
    private transient q22 iYearOfEra;
    private transient f33 iYears;

    public AssembledChronology(r61 r61Var, Object obj) {
        this.iBase = r61Var;
        this.iParam = obj;
        setFields();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        setFields();
    }

    private void setFields() {
        wz wzVar = new wz();
        r61 r61Var = this.iBase;
        if (r61Var != null) {
            wzVar.a(r61Var);
        }
        assemble(wzVar);
        f33 f33VarMillis = wzVar.a;
        if (f33VarMillis == null) {
            f33VarMillis = super.millis();
        }
        this.iMillis = f33VarMillis;
        f33 f33VarSeconds = wzVar.b;
        if (f33VarSeconds == null) {
            f33VarSeconds = super.seconds();
        }
        this.iSeconds = f33VarSeconds;
        f33 f33VarMinutes = wzVar.c;
        if (f33VarMinutes == null) {
            f33VarMinutes = super.minutes();
        }
        this.iMinutes = f33VarMinutes;
        f33 f33VarHours = wzVar.d;
        if (f33VarHours == null) {
            f33VarHours = super.hours();
        }
        this.iHours = f33VarHours;
        f33 f33VarHalfdays = wzVar.e;
        if (f33VarHalfdays == null) {
            f33VarHalfdays = super.halfdays();
        }
        this.iHalfdays = f33VarHalfdays;
        f33 f33VarDays = wzVar.f;
        if (f33VarDays == null) {
            f33VarDays = super.days();
        }
        this.iDays = f33VarDays;
        f33 f33VarWeeks = wzVar.g;
        if (f33VarWeeks == null) {
            f33VarWeeks = super.weeks();
        }
        this.iWeeks = f33VarWeeks;
        f33 f33VarWeekyears = wzVar.f4527h;
        if (f33VarWeekyears == null) {
            f33VarWeekyears = super.weekyears();
        }
        this.iWeekyears = f33VarWeekyears;
        f33 f33VarMonths = wzVar.f4528i;
        if (f33VarMonths == null) {
            f33VarMonths = super.months();
        }
        this.iMonths = f33VarMonths;
        f33 f33VarYears = wzVar.j;
        if (f33VarYears == null) {
            f33VarYears = super.years();
        }
        this.iYears = f33VarYears;
        f33 f33VarCenturies = wzVar.k;
        if (f33VarCenturies == null) {
            f33VarCenturies = super.centuries();
        }
        this.iCenturies = f33VarCenturies;
        f33 f33VarEras = wzVar.l;
        if (f33VarEras == null) {
            f33VarEras = super.eras();
        }
        this.iEras = f33VarEras;
        q22 q22VarMillisOfSecond = wzVar.m;
        if (q22VarMillisOfSecond == null) {
            q22VarMillisOfSecond = super.millisOfSecond();
        }
        this.iMillisOfSecond = q22VarMillisOfSecond;
        q22 q22VarMillisOfDay = wzVar.n;
        if (q22VarMillisOfDay == null) {
            q22VarMillisOfDay = super.millisOfDay();
        }
        this.iMillisOfDay = q22VarMillisOfDay;
        q22 q22VarSecondOfMinute = wzVar.o;
        if (q22VarSecondOfMinute == null) {
            q22VarSecondOfMinute = super.secondOfMinute();
        }
        this.iSecondOfMinute = q22VarSecondOfMinute;
        q22 q22VarSecondOfDay = wzVar.p;
        if (q22VarSecondOfDay == null) {
            q22VarSecondOfDay = super.secondOfDay();
        }
        this.iSecondOfDay = q22VarSecondOfDay;
        q22 q22VarMinuteOfHour = wzVar.q;
        if (q22VarMinuteOfHour == null) {
            q22VarMinuteOfHour = super.minuteOfHour();
        }
        this.iMinuteOfHour = q22VarMinuteOfHour;
        q22 q22VarMinuteOfDay = wzVar.r;
        if (q22VarMinuteOfDay == null) {
            q22VarMinuteOfDay = super.minuteOfDay();
        }
        this.iMinuteOfDay = q22VarMinuteOfDay;
        q22 q22VarHourOfDay = wzVar.s;
        if (q22VarHourOfDay == null) {
            q22VarHourOfDay = super.hourOfDay();
        }
        this.iHourOfDay = q22VarHourOfDay;
        q22 q22VarClockhourOfDay = wzVar.t;
        if (q22VarClockhourOfDay == null) {
            q22VarClockhourOfDay = super.clockhourOfDay();
        }
        this.iClockhourOfDay = q22VarClockhourOfDay;
        q22 q22VarHourOfHalfday = wzVar.u;
        if (q22VarHourOfHalfday == null) {
            q22VarHourOfHalfday = super.hourOfHalfday();
        }
        this.iHourOfHalfday = q22VarHourOfHalfday;
        q22 q22VarClockhourOfHalfday = wzVar.v;
        if (q22VarClockhourOfHalfday == null) {
            q22VarClockhourOfHalfday = super.clockhourOfHalfday();
        }
        this.iClockhourOfHalfday = q22VarClockhourOfHalfday;
        q22 q22VarHalfdayOfDay = wzVar.w;
        if (q22VarHalfdayOfDay == null) {
            q22VarHalfdayOfDay = super.halfdayOfDay();
        }
        this.iHalfdayOfDay = q22VarHalfdayOfDay;
        q22 q22VarDayOfWeek = wzVar.x;
        if (q22VarDayOfWeek == null) {
            q22VarDayOfWeek = super.dayOfWeek();
        }
        this.iDayOfWeek = q22VarDayOfWeek;
        q22 q22VarDayOfMonth = wzVar.y;
        if (q22VarDayOfMonth == null) {
            q22VarDayOfMonth = super.dayOfMonth();
        }
        this.iDayOfMonth = q22VarDayOfMonth;
        q22 q22VarDayOfYear = wzVar.z;
        if (q22VarDayOfYear == null) {
            q22VarDayOfYear = super.dayOfYear();
        }
        this.iDayOfYear = q22VarDayOfYear;
        q22 q22VarWeekOfWeekyear = wzVar.A;
        if (q22VarWeekOfWeekyear == null) {
            q22VarWeekOfWeekyear = super.weekOfWeekyear();
        }
        this.iWeekOfWeekyear = q22VarWeekOfWeekyear;
        q22 q22VarWeekyear = wzVar.B;
        if (q22VarWeekyear == null) {
            q22VarWeekyear = super.weekyear();
        }
        this.iWeekyear = q22VarWeekyear;
        q22 q22VarWeekyearOfCentury = wzVar.C;
        if (q22VarWeekyearOfCentury == null) {
            q22VarWeekyearOfCentury = super.weekyearOfCentury();
        }
        this.iWeekyearOfCentury = q22VarWeekyearOfCentury;
        q22 q22VarMonthOfYear = wzVar.D;
        if (q22VarMonthOfYear == null) {
            q22VarMonthOfYear = super.monthOfYear();
        }
        this.iMonthOfYear = q22VarMonthOfYear;
        q22 q22VarYear = wzVar.E;
        if (q22VarYear == null) {
            q22VarYear = super.year();
        }
        this.iYear = q22VarYear;
        q22 q22VarYearOfEra = wzVar.F;
        if (q22VarYearOfEra == null) {
            q22VarYearOfEra = super.yearOfEra();
        }
        this.iYearOfEra = q22VarYearOfEra;
        q22 q22VarYearOfCentury = wzVar.G;
        if (q22VarYearOfCentury == null) {
            q22VarYearOfCentury = super.yearOfCentury();
        }
        this.iYearOfCentury = q22VarYearOfCentury;
        q22 q22VarCenturyOfEra = wzVar.H;
        if (q22VarCenturyOfEra == null) {
            q22VarCenturyOfEra = super.centuryOfEra();
        }
        this.iCenturyOfEra = q22VarCenturyOfEra;
        q22 q22VarEra = wzVar.I;
        if (q22VarEra == null) {
            q22VarEra = super.era();
        }
        this.iEra = q22VarEra;
        r61 r61Var2 = this.iBase;
        int i2 = 0;
        if (r61Var2 != null) {
            int i3 = ((this.iHourOfDay == r61Var2.hourOfDay() && this.iMinuteOfHour == this.iBase.minuteOfHour() && this.iSecondOfMinute == this.iBase.secondOfMinute() && this.iMillisOfSecond == this.iBase.millisOfSecond()) ? 1 : 0) | (this.iMillisOfDay == this.iBase.millisOfDay() ? 2 : 0);
            if (this.iYear == this.iBase.year() && this.iMonthOfYear == this.iBase.monthOfYear() && this.iDayOfMonth == this.iBase.dayOfMonth()) {
                i2 = 4;
            }
            i2 |= i3;
        }
        this.iBaseFlags = i2;
    }

    public abstract void assemble(wz wzVar);

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 centuries() {
        return this.iCenturies;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 centuryOfEra() {
        return this.iCenturyOfEra;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 clockhourOfDay() {
        return this.iClockhourOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 clockhourOfHalfday() {
        return this.iClockhourOfHalfday;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 dayOfMonth() {
        return this.iDayOfMonth;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 dayOfWeek() {
        return this.iDayOfWeek;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 dayOfYear() {
        return this.iDayOfYear;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 days() {
        return this.iDays;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 era() {
        return this.iEra;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 eras() {
        return this.iEras;
    }

    public final r61 getBase() {
        return this.iBase;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        r61 r61Var = this.iBase;
        return (r61Var == null || (this.iBaseFlags & 5) != 5) ? super.getDateTimeMillis(i2, i3, i4, i5, i6, i7, i8) : r61Var.getDateTimeMillis(i2, i3, i4, i5, i6, i7, i8);
    }

    public final Object getParam() {
        return this.iParam;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public DateTimeZone getZone() {
        r61 r61Var = this.iBase;
        if (r61Var != null) {
            return r61Var.getZone();
        }
        return null;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 halfdayOfDay() {
        return this.iHalfdayOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 halfdays() {
        return this.iHalfdays;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 hourOfDay() {
        return this.iHourOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 hourOfHalfday() {
        return this.iHourOfHalfday;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 hours() {
        return this.iHours;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 millis() {
        return this.iMillis;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 millisOfDay() {
        return this.iMillisOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 millisOfSecond() {
        return this.iMillisOfSecond;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 minuteOfDay() {
        return this.iMinuteOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 minuteOfHour() {
        return this.iMinuteOfHour;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 minutes() {
        return this.iMinutes;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 monthOfYear() {
        return this.iMonthOfYear;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 months() {
        return this.iMonths;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 secondOfDay() {
        return this.iSecondOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 secondOfMinute() {
        return this.iSecondOfMinute;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 seconds() {
        return this.iSeconds;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 weekOfWeekyear() {
        return this.iWeekOfWeekyear;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 weeks() {
        return this.iWeeks;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 weekyear() {
        return this.iWeekyear;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 weekyearOfCentury() {
        return this.iWeekyearOfCentury;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 weekyears() {
        return this.iWeekyears;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 year() {
        return this.iYear;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 yearOfCentury() {
        return this.iYearOfCentury;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final q22 yearOfEra() {
        return this.iYearOfEra;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public final f33 years() {
        return this.iYears;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        r61 r61Var = this.iBase;
        if (r61Var != null && (this.iBaseFlags & 6) == 6) {
            return r61Var.getDateTimeMillis(i2, i3, i4, i5);
        }
        return super.getDateTimeMillis(i2, i3, i4, i5);
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(long j, int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        r61 r61Var = this.iBase;
        if (r61Var != null && (this.iBaseFlags & 1) == 1) {
            return r61Var.getDateTimeMillis(j, i2, i3, i4, i5);
        }
        return super.getDateTimeMillis(j, i2, i3, i4, i5);
    }
}

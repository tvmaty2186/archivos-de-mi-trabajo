package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class wz {
    public q22 A;
    public q22 B;
    public q22 C;
    public q22 D;
    public q22 E;
    public q22 F;
    public q22 G;
    public q22 H;
    public q22 I;
    public f33 a;
    public f33 b;
    public f33 c;
    public f33 d;
    public f33 e;
    public f33 f;
    public f33 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f33 f4527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f33 f4528i;
    public f33 j;
    public f33 k;
    public f33 l;
    public q22 m;
    public q22 n;
    public q22 o;
    public q22 p;
    public q22 q;
    public q22 r;
    public q22 s;
    public q22 t;
    public q22 u;
    public q22 v;
    public q22 w;
    public q22 x;
    public q22 y;
    public q22 z;

    public static boolean b(q22 q22Var) {
        if (q22Var == null) {
            return false;
        }
        return q22Var.isSupported();
    }

    public static boolean c(f33 f33Var) {
        if (f33Var == null) {
            return false;
        }
        return f33Var.isSupported();
    }

    public final void a(r61 r61Var) {
        f33 f33VarMillis = r61Var.millis();
        if (c(f33VarMillis)) {
            this.a = f33VarMillis;
        }
        f33 f33VarSeconds = r61Var.seconds();
        if (c(f33VarSeconds)) {
            this.b = f33VarSeconds;
        }
        f33 f33VarMinutes = r61Var.minutes();
        if (c(f33VarMinutes)) {
            this.c = f33VarMinutes;
        }
        f33 f33VarHours = r61Var.hours();
        if (c(f33VarHours)) {
            this.d = f33VarHours;
        }
        f33 f33VarHalfdays = r61Var.halfdays();
        if (c(f33VarHalfdays)) {
            this.e = f33VarHalfdays;
        }
        f33 f33VarDays = r61Var.days();
        if (c(f33VarDays)) {
            this.f = f33VarDays;
        }
        f33 f33VarWeeks = r61Var.weeks();
        if (c(f33VarWeeks)) {
            this.g = f33VarWeeks;
        }
        f33 f33VarWeekyears = r61Var.weekyears();
        if (c(f33VarWeekyears)) {
            this.f4527h = f33VarWeekyears;
        }
        f33 f33VarMonths = r61Var.months();
        if (c(f33VarMonths)) {
            this.f4528i = f33VarMonths;
        }
        f33 f33VarYears = r61Var.years();
        if (c(f33VarYears)) {
            this.j = f33VarYears;
        }
        f33 f33VarCenturies = r61Var.centuries();
        if (c(f33VarCenturies)) {
            this.k = f33VarCenturies;
        }
        f33 f33VarEras = r61Var.eras();
        if (c(f33VarEras)) {
            this.l = f33VarEras;
        }
        q22 q22VarMillisOfSecond = r61Var.millisOfSecond();
        if (b(q22VarMillisOfSecond)) {
            this.m = q22VarMillisOfSecond;
        }
        q22 q22VarMillisOfDay = r61Var.millisOfDay();
        if (b(q22VarMillisOfDay)) {
            this.n = q22VarMillisOfDay;
        }
        q22 q22VarSecondOfMinute = r61Var.secondOfMinute();
        if (b(q22VarSecondOfMinute)) {
            this.o = q22VarSecondOfMinute;
        }
        q22 q22VarSecondOfDay = r61Var.secondOfDay();
        if (b(q22VarSecondOfDay)) {
            this.p = q22VarSecondOfDay;
        }
        q22 q22VarMinuteOfHour = r61Var.minuteOfHour();
        if (b(q22VarMinuteOfHour)) {
            this.q = q22VarMinuteOfHour;
        }
        q22 q22VarMinuteOfDay = r61Var.minuteOfDay();
        if (b(q22VarMinuteOfDay)) {
            this.r = q22VarMinuteOfDay;
        }
        q22 q22VarHourOfDay = r61Var.hourOfDay();
        if (b(q22VarHourOfDay)) {
            this.s = q22VarHourOfDay;
        }
        q22 q22VarClockhourOfDay = r61Var.clockhourOfDay();
        if (b(q22VarClockhourOfDay)) {
            this.t = q22VarClockhourOfDay;
        }
        q22 q22VarHourOfHalfday = r61Var.hourOfHalfday();
        if (b(q22VarHourOfHalfday)) {
            this.u = q22VarHourOfHalfday;
        }
        q22 q22VarClockhourOfHalfday = r61Var.clockhourOfHalfday();
        if (b(q22VarClockhourOfHalfday)) {
            this.v = q22VarClockhourOfHalfday;
        }
        q22 q22VarHalfdayOfDay = r61Var.halfdayOfDay();
        if (b(q22VarHalfdayOfDay)) {
            this.w = q22VarHalfdayOfDay;
        }
        q22 q22VarDayOfWeek = r61Var.dayOfWeek();
        if (b(q22VarDayOfWeek)) {
            this.x = q22VarDayOfWeek;
        }
        q22 q22VarDayOfMonth = r61Var.dayOfMonth();
        if (b(q22VarDayOfMonth)) {
            this.y = q22VarDayOfMonth;
        }
        q22 q22VarDayOfYear = r61Var.dayOfYear();
        if (b(q22VarDayOfYear)) {
            this.z = q22VarDayOfYear;
        }
        q22 q22VarWeekOfWeekyear = r61Var.weekOfWeekyear();
        if (b(q22VarWeekOfWeekyear)) {
            this.A = q22VarWeekOfWeekyear;
        }
        q22 q22VarWeekyear = r61Var.weekyear();
        if (b(q22VarWeekyear)) {
            this.B = q22VarWeekyear;
        }
        q22 q22VarWeekyearOfCentury = r61Var.weekyearOfCentury();
        if (b(q22VarWeekyearOfCentury)) {
            this.C = q22VarWeekyearOfCentury;
        }
        q22 q22VarMonthOfYear = r61Var.monthOfYear();
        if (b(q22VarMonthOfYear)) {
            this.D = q22VarMonthOfYear;
        }
        q22 q22VarYear = r61Var.year();
        if (b(q22VarYear)) {
            this.E = q22VarYear;
        }
        q22 q22VarYearOfEra = r61Var.yearOfEra();
        if (b(q22VarYearOfEra)) {
            this.F = q22VarYearOfEra;
        }
        q22 q22VarYearOfCentury = r61Var.yearOfCentury();
        if (b(q22VarYearOfCentury)) {
            this.G = q22VarYearOfCentury;
        }
        q22 q22VarCenturyOfEra = r61Var.centuryOfEra();
        if (b(q22VarCenturyOfEra)) {
            this.H = q22VarCenturyOfEra;
        }
        q22 q22VarEra = r61Var.era();
        if (b(q22VarEra)) {
            this.I = q22VarEra;
        }
    }
}

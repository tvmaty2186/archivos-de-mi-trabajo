package defpackage;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.BuddhistChronology;
import org.joda.time.chrono.GJChronology;
import org.joda.time.chrono.GregorianChronology;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.chrono.JulianChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class by0 extends l55 implements mz4, nl7 {
    public static final by0 j = new by0(0);
    public static final by0 k = new by0(1);
    public static final by0 l = new by0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f390i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ by0(int i2) {
        super(4);
        this.f390i = i2;
    }

    @Override // defpackage.l55, defpackage.mz4, defpackage.nl7
    public r61 a(Object obj, DateTimeZone dateTimeZone) {
        switch (this.f390i) {
            case 0:
                if (obj.getClass().getName().endsWith(".BuddhistCalendar")) {
                    return BuddhistChronology.getInstance(dateTimeZone);
                }
                if (!(obj instanceof GregorianCalendar)) {
                    return ISOChronology.getInstance(dateTimeZone);
                }
                long time = ((GregorianCalendar) obj).getGregorianChange().getTime();
                if (time == Long.MIN_VALUE) {
                    return GregorianChronology.getInstance(dateTimeZone);
                }
                return time == Long.MAX_VALUE ? JulianChronology.getInstance(dateTimeZone) : GJChronology.getInstance(dateTimeZone, time, 4);
            case 1:
            default:
                return super.a(obj, dateTimeZone);
            case 2:
                r61 chronology = ((rm8) obj).getChronology();
                if (chronology == null) {
                    return ISOChronology.getInstance(dateTimeZone);
                }
                if (chronology.getZone() == dateTimeZone) {
                    return chronology;
                }
                r61 r61VarWithZone = chronology.withZone(dateTimeZone);
                return r61VarWithZone == null ? ISOChronology.getInstance(dateTimeZone) : r61VarWithZone;
        }
    }

    @Override // defpackage.l55, defpackage.mz4, defpackage.nl7
    public r61 b(Object obj, r61 r61Var) {
        DateTimeZone dateTimeZoneForTimeZone;
        switch (this.f390i) {
            case 0:
                if (r61Var != null) {
                    return r61Var;
                }
                Calendar calendar = (Calendar) obj;
                try {
                    dateTimeZoneForTimeZone = DateTimeZone.forTimeZone(calendar.getTimeZone());
                    break;
                } catch (IllegalArgumentException unused) {
                    dateTimeZoneForTimeZone = DateTimeZone.getDefault();
                }
                return a(calendar, dateTimeZoneForTimeZone);
            case 1:
            default:
                return super.b(obj, r61Var);
            case 2:
                if (r61Var != null) {
                    return r61Var;
                }
                r61 chronology = ((rm8) obj).getChronology();
                AtomicReference atomicReference = j32.a;
                return chronology == null ? ISOChronology.getInstance() : chronology;
        }
    }

    @Override // defpackage.sr1
    public final Class f() {
        switch (this.f390i) {
            case 0:
                return Calendar.class;
            case 1:
                return Date.class;
            default:
                return rm8.class;
        }
    }

    @Override // defpackage.l55, defpackage.mz4
    public final long j(Object obj, r61 r61Var) {
        switch (this.f390i) {
            case 0:
                return ((Calendar) obj).getTime().getTime();
            case 1:
                return ((Date) obj).getTime();
            default:
                return ((rm8) obj).getMillis();
        }
    }
}

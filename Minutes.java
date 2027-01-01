package org.joda.time;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.do7;
import defpackage.j32;
import defpackage.r61;
import defpackage.rm8;
import defpackage.sm8;
import defpackage.w34;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.zm8;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.base.BaseSingleFieldPeriod;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Minutes extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380863L;
    public static final Minutes ZERO = new Minutes(0);
    public static final Minutes ONE = new Minutes(1);
    public static final Minutes TWO = new Minutes(2);
    public static final Minutes THREE = new Minutes(3);
    public static final Minutes MAX_VALUE = new Minutes(Integer.MAX_VALUE);
    public static final Minutes MIN_VALUE = new Minutes(Integer.MIN_VALUE);
    private static final do7 PARSER = w34.R().d(PeriodType.minutes());

    private Minutes(int i2) {
        super(i2);
    }

    public static Minutes minutes(int i2) {
        if (i2 == Integer.MIN_VALUE) {
            return MIN_VALUE;
        }
        if (i2 == Integer.MAX_VALUE) {
            return MAX_VALUE;
        }
        if (i2 == 0) {
            return ZERO;
        }
        if (i2 == 1) {
            return ONE;
        }
        if (i2 != 2) {
            return i2 != 3 ? new Minutes(i2) : THREE;
        }
        return TWO;
    }

    public static Minutes minutesBetween(xm8 xm8Var, xm8 xm8Var2) {
        if (!(xm8Var instanceof LocalTime) || !(xm8Var2 instanceof LocalTime)) {
            return minutes(BaseSingleFieldPeriod.between(xm8Var, xm8Var2, ZERO));
        }
        r61 chronology = xm8Var.getChronology();
        AtomicReference atomicReference = j32.a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return minutes(chronology.minutes().getDifference(((LocalTime) xm8Var2).getLocalMillis(), ((LocalTime) xm8Var).getLocalMillis()));
    }

    public static Minutes minutesIn(sm8 sm8Var) {
        return sm8Var == null ? ZERO : minutes(BaseSingleFieldPeriod.between(sm8Var.getStart(), sm8Var.getEnd(), DurationFieldType.minutes()));
    }

    @FromString
    public static Minutes parseMinutes(String str) {
        return str == null ? ZERO : minutes(PARSER.b(str).getMinutes());
    }

    private Object readResolve() {
        return minutes(getValue());
    }

    public static Minutes standardMinutesIn(zm8 zm8Var) {
        return minutes(BaseSingleFieldPeriod.standardPeriodIn(zm8Var, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS));
    }

    public Minutes dividedBy(int i2) {
        return i2 == 1 ? this : minutes(getValue() / i2);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.minutes();
    }

    public int getMinutes() {
        return getValue();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, defpackage.zm8
    public PeriodType getPeriodType() {
        return PeriodType.minutes();
    }

    public boolean isGreaterThan(Minutes minutes) {
        if (minutes == null) {
            return getValue() > 0;
        }
        return getValue() > minutes.getValue();
    }

    public boolean isLessThan(Minutes minutes) {
        if (minutes == null) {
            return getValue() < 0;
        }
        return getValue() < minutes.getValue();
    }

    public Minutes minus(Minutes minutes) {
        return minutes == null ? this : minus(minutes.getValue());
    }

    public Minutes multipliedBy(int i2) {
        return minutes(yk7.V(getValue(), i2));
    }

    public Minutes negated() {
        return minutes(yk7.Y(getValue()));
    }

    public Minutes plus(int i2) {
        return i2 == 0 ? this : minutes(yk7.T(getValue(), i2));
    }

    public Days toStandardDays() {
        return Days.days(getValue() / 1440);
    }

    public Duration toStandardDuration() {
        return new Duration(((long) getValue()) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    public Hours toStandardHours() {
        return Hours.hours(getValue() / 60);
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(yk7.V(getValue(), 60));
    }

    public Weeks toStandardWeeks() {
        return Weeks.weeks(getValue() / 10080);
    }

    @ToString
    public String toString() {
        return "PT" + String.valueOf(getValue()) + "M";
    }

    public Minutes minus(int i2) {
        return plus(yk7.Y(i2));
    }

    public Minutes plus(Minutes minutes) {
        return minutes == null ? this : plus(minutes.getValue());
    }

    public static Minutes minutesBetween(rm8 rm8Var, rm8 rm8Var2) {
        return minutes(BaseSingleFieldPeriod.between(rm8Var, rm8Var2, DurationFieldType.minutes()));
    }
}

package org.joda.time;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.ij6;
import defpackage.pm8;
import defpackage.rm8;
import defpackage.yk7;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.joda.convert.FromString;
import org.joda.time.base.BaseDuration;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Duration extends BaseDuration implements Serializable {
    public static final Duration ZERO = new Duration(0);
    private static final long serialVersionUID = 2471658376918L;

    public Duration(long j) {
        super(j);
    }

    public static Duration millis(long j) {
        return j == 0 ? ZERO : new Duration(j);
    }

    @FromString
    public static Duration parse(String str) {
        return new Duration(str);
    }

    public static Duration standardDays(long j) {
        return j == 0 ? ZERO : new Duration(yk7.W(86400000, j));
    }

    public static Duration standardHours(long j) {
        return j == 0 ? ZERO : new Duration(yk7.W(3600000, j));
    }

    public static Duration standardMinutes(long j) {
        return j == 0 ? ZERO : new Duration(yk7.W(60000, j));
    }

    public static Duration standardSeconds(long j) {
        return j == 0 ? ZERO : new Duration(yk7.W(1000, j));
    }

    public Duration abs() {
        return getMillis() < 0 ? negated() : this;
    }

    public Duration dividedBy(long j, RoundingMode roundingMode) {
        if (j == 1) {
            return this;
        }
        long millis = getMillis();
        if (millis != Long.MIN_VALUE || j != -1) {
            return new Duration(new BigDecimal(millis).divide(new BigDecimal(j), roundingMode).longValue());
        }
        StringBuilder sbR = ij6.r(millis, "Multiplication overflows a long: ", " / ");
        sbR.append(j);
        throw new ArithmeticException(sbR.toString());
    }

    public long getStandardDays() {
        return getMillis() / 86400000;
    }

    public long getStandardHours() {
        return getMillis() / 3600000;
    }

    public long getStandardMinutes() {
        return getMillis() / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
    }

    public long getStandardSeconds() {
        return getMillis() / 1000;
    }

    public Duration minus(pm8 pm8Var) {
        return pm8Var == null ? this : withDurationAdded(pm8Var.getMillis(), -1);
    }

    public Duration multipliedBy(long j) {
        return j == 1 ? this : new Duration(yk7.X(getMillis(), j));
    }

    public Duration negated() {
        if (getMillis() != Long.MIN_VALUE) {
            return new Duration(-getMillis());
        }
        throw new ArithmeticException("Negation of this duration would overflow");
    }

    public Duration plus(pm8 pm8Var) {
        return pm8Var == null ? this : withDurationAdded(pm8Var.getMillis(), 1);
    }

    public Days toStandardDays() {
        return Days.days(yk7.a0(getStandardDays()));
    }

    public Hours toStandardHours() {
        return Hours.hours(yk7.a0(getStandardHours()));
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(yk7.a0(getStandardMinutes()));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(yk7.a0(getStandardSeconds()));
    }

    public Duration withDurationAdded(long j, int i2) {
        if (j == 0 || i2 == 0) {
            return this;
        }
        return new Duration(yk7.U(getMillis(), yk7.W(i2, j)));
    }

    public Duration withMillis(long j) {
        return j == getMillis() ? this : new Duration(j);
    }

    public Duration(long j, long j2) {
        super(j, j2);
    }

    public Duration(rm8 rm8Var, rm8 rm8Var2) {
        super(rm8Var, rm8Var2);
    }

    public Duration(Object obj) {
        super(obj);
    }

    public Duration minus(long j) {
        return withDurationAdded(j, -1);
    }

    public Duration plus(long j) {
        return withDurationAdded(j, 1);
    }

    @Override // defpackage.u0
    public Duration toDuration() {
        return this;
    }

    public Duration withDurationAdded(pm8 pm8Var, int i2) {
        return (pm8Var == null || i2 == 0) ? this : withDurationAdded(pm8Var.getMillis(), i2);
    }

    public Duration dividedBy(long j) {
        if (j == 1) {
            return this;
        }
        long millis = getMillis();
        if (millis == Long.MIN_VALUE && j == -1) {
            StringBuilder sbR = ij6.r(millis, "Multiplication overflows a long: ", " / ");
            sbR.append(j);
            throw new ArithmeticException(sbR.toString());
        }
        return new Duration(millis / j);
    }
}

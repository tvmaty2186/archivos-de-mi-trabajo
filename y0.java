package defpackage;

import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.ToString;
import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.Instant;
import org.joda.time.MutableDateTime;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class y0 implements rm8 {
    @Override // java.lang.Comparable
    public int compareTo(rm8 rm8Var) {
        if (this == rm8Var) {
            return 0;
        }
        long millis = rm8Var.getMillis();
        long millis2 = getMillis();
        if (millis2 == millis) {
            return 0;
        }
        return millis2 < millis ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rm8)) {
            return false;
        }
        rm8 rm8Var = (rm8) obj;
        return getMillis() == rm8Var.getMillis() && yk7.r(getChronology(), rm8Var.getChronology());
    }

    @Override // defpackage.rm8
    public int get(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return dateTimeFieldType.getField(getChronology()).get(getMillis());
        }
        zg0.p("The DateTimeFieldType must not be null");
        return 0;
    }

    public DateTimeZone getZone() {
        return getChronology().getZone();
    }

    public int hashCode() {
        return getChronology().hashCode() + ((int) (getMillis() ^ (getMillis() >>> 32)));
    }

    public boolean isAfter(long j) {
        return getMillis() > j;
    }

    public boolean isAfterNow() {
        AtomicReference atomicReference = j32.a;
        return isAfter(System.currentTimeMillis());
    }

    public boolean isBefore(long j) {
        return getMillis() < j;
    }

    public boolean isBeforeNow() {
        AtomicReference atomicReference = j32.a;
        return isBefore(System.currentTimeMillis());
    }

    public boolean isEqual(long j) {
        return getMillis() == j;
    }

    public boolean isEqualNow() {
        AtomicReference atomicReference = j32.a;
        return isEqual(System.currentTimeMillis());
    }

    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            return false;
        }
        return dateTimeFieldType.getField(getChronology()).isSupported();
    }

    public Date toDate() {
        return new Date(getMillis());
    }

    public DateTime toDateTime(DateTimeZone dateTimeZone) {
        r61 chronology = getChronology();
        AtomicReference atomicReference = j32.a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return new DateTime(getMillis(), chronology.withZone(dateTimeZone));
    }

    public DateTime toDateTimeISO() {
        return new DateTime(getMillis(), ISOChronology.getInstance(getZone()));
    }

    @Override // defpackage.rm8
    public Instant toInstant() {
        return new Instant(getMillis());
    }

    public MutableDateTime toMutableDateTime(DateTimeZone dateTimeZone) {
        r61 chronology = getChronology();
        AtomicReference atomicReference = j32.a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return new MutableDateTime(getMillis(), chronology.withZone(dateTimeZone));
    }

    public MutableDateTime toMutableDateTimeISO() {
        return new MutableDateTime(getMillis(), ISOChronology.getInstance(getZone()));
    }

    public String toString(r22 r22Var) {
        return r22Var == null ? toString() : r22Var.d(this);
    }

    public boolean isAfter(rm8 rm8Var) {
        return isAfter(j32.d(rm8Var));
    }

    @Override // defpackage.rm8
    public boolean isBefore(rm8 rm8Var) {
        return isBefore(j32.d(rm8Var));
    }

    public boolean isEqual(rm8 rm8Var) {
        return isEqual(j32.d(rm8Var));
    }

    @ToString
    public String toString() {
        return fq4.E.d(this);
    }

    public int get(q22 q22Var) {
        if (q22Var != null) {
            return q22Var.get(getMillis());
        }
        zg0.p("The DateTimeField must not be null");
        return 0;
    }

    public DateTime toDateTime() {
        return new DateTime(getMillis(), getZone());
    }

    public MutableDateTime toMutableDateTime() {
        return new MutableDateTime(getMillis(), getZone());
    }

    public DateTime toDateTime(r61 r61Var) {
        return new DateTime(getMillis(), r61Var);
    }

    public MutableDateTime toMutableDateTime(r61 r61Var) {
        return new MutableDateTime(getMillis(), r61Var);
    }
}

package org.joda.time.chrono;

import defpackage.f33;
import defpackage.fq4;
import defpackage.ij6;
import defpackage.ls5;
import defpackage.om8;
import defpackage.q22;
import defpackage.r22;
import defpackage.r61;
import defpackage.wz;
import defpackage.yk7;
import defpackage.zg0;
import java.io.IOException;
import java.util.HashMap;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableDateTime;
import org.joda.time.field.DecoratedDurationField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class LimitChronology extends AssembledChronology {
    private static final long serialVersionUID = 7670866536893052522L;
    final DateTime iLowerLimit;
    final DateTime iUpperLimit;
    private transient LimitChronology iWithUTC;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class LimitException extends IllegalArgumentException {
        private static final long serialVersionUID = -5924689995607498581L;
        private final boolean iIsLow;

        public LimitException(String str, boolean z) {
            super(str);
            this.iIsLow = z;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            StringBuffer stringBuffer = new StringBuffer(85);
            stringBuffer.append("The");
            String message = super.getMessage();
            if (message != null) {
                stringBuffer.append(' ');
                stringBuffer.append(message);
            }
            stringBuffer.append(" instant is ");
            r22 r22VarH = fq4.E.h(LimitChronology.this.getBase());
            try {
                if (this.iIsLow) {
                    stringBuffer.append("below the supported minimum of ");
                    r22VarH.f(stringBuffer, LimitChronology.this.getLowerLimit().getMillis(), null);
                } else {
                    stringBuffer.append("above the supported maximum of ");
                    r22VarH.f(stringBuffer, LimitChronology.this.getUpperLimit().getMillis(), null);
                }
            } catch (IOException unused) {
            }
            stringBuffer.append(" (");
            stringBuffer.append(LimitChronology.this.getBase());
            stringBuffer.append(')');
            return stringBuffer.toString();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IllegalArgumentException: " + getMessage();
        }
    }

    private LimitChronology(r61 r61Var, DateTime dateTime, DateTime dateTime2) {
        super(r61Var, null);
        this.iLowerLimit = dateTime;
        this.iUpperLimit = dateTime2;
    }

    private q22 convertField(q22 q22Var, HashMap<Object, Object> map) {
        if (q22Var == null || !q22Var.isSupported()) {
            return q22Var;
        }
        if (map.containsKey(q22Var)) {
            return (q22) map.get(q22Var);
        }
        ls5 ls5Var = new ls5(this, q22Var, convertField(q22Var.getDurationField(), map), convertField(q22Var.getRangeDurationField(), map), convertField(q22Var.getLeapDurationField(), map));
        map.put(q22Var, ls5Var);
        return ls5Var;
    }

    public static LimitChronology getInstance(r61 r61Var, om8 om8Var, om8 om8Var2) {
        if (r61Var == null) {
            zg0.p("Must supply a chronology");
            return null;
        }
        DateTime dateTime = om8Var == null ? null : om8Var.toDateTime();
        DateTime dateTime2 = om8Var2 == null ? null : om8Var2.toDateTime();
        if (dateTime == null || dateTime2 == null || dateTime.isBefore(dateTime2)) {
            return new LimitChronology(r61Var, dateTime, dateTime2);
        }
        zg0.p("The lower limit must be come before than the upper limit");
        return null;
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(wz wzVar) {
        HashMap<Object, Object> map = new HashMap<>();
        wzVar.l = convertField(wzVar.l, map);
        wzVar.k = convertField(wzVar.k, map);
        wzVar.j = convertField(wzVar.j, map);
        wzVar.f4528i = convertField(wzVar.f4528i, map);
        wzVar.f4527h = convertField(wzVar.f4527h, map);
        wzVar.g = convertField(wzVar.g, map);
        wzVar.f = convertField(wzVar.f, map);
        wzVar.e = convertField(wzVar.e, map);
        wzVar.d = convertField(wzVar.d, map);
        wzVar.c = convertField(wzVar.c, map);
        wzVar.b = convertField(wzVar.b, map);
        wzVar.a = convertField(wzVar.a, map);
        wzVar.E = convertField(wzVar.E, map);
        wzVar.F = convertField(wzVar.F, map);
        wzVar.G = convertField(wzVar.G, map);
        wzVar.H = convertField(wzVar.H, map);
        wzVar.I = convertField(wzVar.I, map);
        wzVar.x = convertField(wzVar.x, map);
        wzVar.y = convertField(wzVar.y, map);
        wzVar.z = convertField(wzVar.z, map);
        wzVar.D = convertField(wzVar.D, map);
        wzVar.A = convertField(wzVar.A, map);
        wzVar.B = convertField(wzVar.B, map);
        wzVar.C = convertField(wzVar.C, map);
        wzVar.m = convertField(wzVar.m, map);
        wzVar.n = convertField(wzVar.n, map);
        wzVar.o = convertField(wzVar.o, map);
        wzVar.p = convertField(wzVar.p, map);
        wzVar.q = convertField(wzVar.q, map);
        wzVar.r = convertField(wzVar.r, map);
        wzVar.s = convertField(wzVar.s, map);
        wzVar.u = convertField(wzVar.u, map);
        wzVar.t = convertField(wzVar.t, map);
        wzVar.v = convertField(wzVar.v, map);
        wzVar.w = convertField(wzVar.w, map);
    }

    public void checkLimits(long j, String str) {
        DateTime dateTime = this.iLowerLimit;
        if (dateTime != null && j < dateTime.getMillis()) {
            throw new LimitException(str, true);
        }
        DateTime dateTime2 = this.iUpperLimit;
        if (dateTime2 != null && j >= dateTime2.getMillis()) {
            throw new LimitException(str, false);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LimitChronology)) {
            return false;
        }
        LimitChronology limitChronology = (LimitChronology) obj;
        return getBase().equals(limitChronology.getBase()) && yk7.r(getLowerLimit(), limitChronology.getLowerLimit()) && yk7.r(getUpperLimit(), limitChronology.getUpperLimit());
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(long j, int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        checkLimits(j, null);
        long dateTimeMillis = getBase().getDateTimeMillis(j, i2, i3, i4, i5);
        checkLimits(dateTimeMillis, "resulting");
        return dateTimeMillis;
    }

    public DateTime getLowerLimit() {
        return this.iLowerLimit;
    }

    public DateTime getUpperLimit() {
        return this.iUpperLimit;
    }

    public int hashCode() {
        return (getBase().hashCode() * 7) + (getLowerLimit() != null ? getLowerLimit().hashCode() : 0) + 317351877 + (getUpperLimit() != null ? getUpperLimit().hashCode() : 0);
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public String toString() {
        StringBuilder sb = new StringBuilder("LimitChronology[");
        sb.append(getBase().toString());
        sb.append(", ");
        sb.append(getLowerLimit() == null ? "NoLimit" : getLowerLimit().toString());
        sb.append(", ");
        return ij6.i(']', getUpperLimit() != null ? getUpperLimit().toString() : "NoLimit", sb);
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public r61 withUTC() {
        return withZone(DateTimeZone.UTC);
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public r61 withZone(DateTimeZone dateTimeZone) {
        LimitChronology limitChronology;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        if (dateTimeZone == getZone()) {
            return this;
        }
        DateTimeZone dateTimeZone2 = DateTimeZone.UTC;
        if (dateTimeZone == dateTimeZone2 && (limitChronology = this.iWithUTC) != null) {
            return limitChronology;
        }
        DateTime dateTime = this.iLowerLimit;
        if (dateTime != null) {
            MutableDateTime mutableDateTime = dateTime.toMutableDateTime();
            mutableDateTime.setZoneRetainFields(dateTimeZone);
            dateTime = mutableDateTime.toDateTime();
        }
        DateTime dateTime2 = this.iUpperLimit;
        if (dateTime2 != null) {
            MutableDateTime mutableDateTime2 = dateTime2.toMutableDateTime();
            mutableDateTime2.setZoneRetainFields(dateTimeZone);
            dateTime2 = mutableDateTime2.toDateTime();
        }
        LimitChronology limitChronology2 = getInstance(getBase().withZone(dateTimeZone), dateTime, dateTime2);
        if (dateTimeZone == dateTimeZone2) {
            this.iWithUTC = limitChronology2;
        }
        return limitChronology2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class LimitDurationField extends DecoratedDurationField {
        private static final long serialVersionUID = 8049297699408782284L;

        public LimitDurationField(f33 f33Var) {
            super(f33Var, f33Var.getType());
        }

        @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
        public long add(long j, int i2) {
            LimitChronology.this.checkLimits(j, null);
            long jAdd = getWrappedField().add(j, i2);
            LimitChronology.this.checkLimits(jAdd, "resulting");
            return jAdd;
        }

        @Override // org.joda.time.field.BaseDurationField, defpackage.f33
        public int getDifference(long j, long j2) {
            LimitChronology.this.checkLimits(j, "minuend");
            LimitChronology.this.checkLimits(j2, "subtrahend");
            return getWrappedField().getDifference(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
        public long getDifferenceAsLong(long j, long j2) {
            LimitChronology.this.checkLimits(j, "minuend");
            LimitChronology.this.checkLimits(j2, "subtrahend");
            return getWrappedField().getDifferenceAsLong(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
        public long getMillis(int i2, long j) {
            LimitChronology.this.checkLimits(j, null);
            return getWrappedField().getMillis(i2, j);
        }

        @Override // org.joda.time.field.BaseDurationField, defpackage.f33
        public int getValue(long j, long j2) {
            LimitChronology.this.checkLimits(j2, null);
            return getWrappedField().getValue(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
        public long getValueAsLong(long j, long j2) {
            LimitChronology.this.checkLimits(j2, null);
            return getWrappedField().getValueAsLong(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
        public long getMillis(long j, long j2) {
            LimitChronology.this.checkLimits(j2, null);
            return getWrappedField().getMillis(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
        public long add(long j, long j2) {
            LimitChronology.this.checkLimits(j, null);
            long jAdd = getWrappedField().add(j, j2);
            LimitChronology.this.checkLimits(jAdd, "resulting");
            return jAdd;
        }
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        long dateTimeMillis = getBase().getDateTimeMillis(i2, i3, i4, i5, i6, i7, i8);
        checkLimits(dateTimeMillis, "resulting");
        return dateTimeMillis;
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        long dateTimeMillis = getBase().getDateTimeMillis(i2, i3, i4, i5);
        checkLimits(dateTimeMillis, "resulting");
        return dateTimeMillis;
    }

    private f33 convertField(f33 f33Var, HashMap<Object, Object> map) {
        if (f33Var == null || !f33Var.isSupported()) {
            return f33Var;
        }
        if (map.containsKey(f33Var)) {
            return (f33) map.get(f33Var);
        }
        LimitDurationField limitDurationField = new LimitDurationField(f33Var);
        map.put(f33Var, limitDurationField);
        return limitDurationField;
    }
}

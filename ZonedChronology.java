package org.joda.time.chrono;

import defpackage.f33;
import defpackage.gx8;
import defpackage.q22;
import defpackage.r61;
import defpackage.wz;
import defpackage.ywb;
import defpackage.zg0;
import java.util.HashMap;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalInstantException;
import org.joda.time.field.BaseDurationField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ZonedChronology extends AssembledChronology {
    private static final long NEAR_ZERO = 604800000;
    private static final long serialVersionUID = -1079258847191166848L;

    private ZonedChronology(r61 r61Var, DateTimeZone dateTimeZone) {
        super(r61Var, dateTimeZone);
    }

    private q22 convertField(q22 q22Var, HashMap<Object, Object> map) {
        if (q22Var == null || !q22Var.isSupported()) {
            return q22Var;
        }
        if (map.containsKey(q22Var)) {
            return (q22) map.get(q22Var);
        }
        ywb ywbVar = new ywb(q22Var, getZone(), convertField(q22Var.getDurationField(), map), convertField(q22Var.getRangeDurationField(), map), convertField(q22Var.getLeapDurationField(), map));
        map.put(q22Var, ywbVar);
        return ywbVar;
    }

    public static ZonedChronology getInstance(r61 r61Var, DateTimeZone dateTimeZone) {
        if (r61Var == null) {
            zg0.p("Must supply a chronology");
            return null;
        }
        r61 r61VarWithUTC = r61Var.withUTC();
        if (r61VarWithUTC == null) {
            zg0.p("UTC chronology must not be null");
            return null;
        }
        if (dateTimeZone != null) {
            return new ZonedChronology(r61VarWithUTC, dateTimeZone);
        }
        zg0.p("DateTimeZone must not be null");
        return null;
    }

    private long localToUTC(long j) {
        if (j == Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        if (j == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        DateTimeZone zone = getZone();
        int offsetFromLocal = zone.getOffsetFromLocal(j);
        long j2 = j - ((long) offsetFromLocal);
        if (j > NEAR_ZERO && j2 < 0) {
            return Long.MAX_VALUE;
        }
        if (j < -604800000 && j2 > 0) {
            return Long.MIN_VALUE;
        }
        if (offsetFromLocal == zone.getOffset(j2)) {
            return j2;
        }
        throw new IllegalInstantException(j, zone.getID());
    }

    public static boolean useTimeArithmetic(f33 f33Var) {
        return f33Var != null && f33Var.getUnitMillis() < 43200000;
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

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZonedChronology)) {
            return false;
        }
        ZonedChronology zonedChronology = (ZonedChronology) obj;
        return getBase().equals(zonedChronology.getBase()) && getZone().equals(zonedChronology.getZone());
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(long j, int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        return localToUTC(getBase().getDateTimeMillis(((long) getZone().getOffset(j)) + j, i2, i3, i4, i5));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public DateTimeZone getZone() {
        return (DateTimeZone) getParam();
    }

    public int hashCode() {
        return (getBase().hashCode() * 7) + (getZone().hashCode() * 11) + 326565;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public String toString() {
        return "ZonedChronology[" + getBase() + ", " + getZone().getID() + ']';
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public r61 withUTC() {
        return getBase();
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public r61 withZone(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        if (dateTimeZone == getParam()) {
            return this;
        }
        return dateTimeZone == DateTimeZone.UTC ? getBase() : new ZonedChronology(getBase(), dateTimeZone);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ZonedDurationField extends BaseDurationField {
        private static final long serialVersionUID = -485345310999208286L;
        final f33 iField;
        final boolean iTimeField;
        final DateTimeZone iZone;

        public ZonedDurationField(f33 f33Var, DateTimeZone dateTimeZone) {
            super(f33Var.getType());
            if (!f33Var.isSupported()) {
                gx8.c();
                throw null;
            }
            this.iField = f33Var;
            this.iTimeField = ZonedChronology.useTimeArithmetic(f33Var);
            this.iZone = dateTimeZone;
        }

        public final int a(long j) {
            int offsetFromLocal = this.iZone.getOffsetFromLocal(j);
            long j2 = offsetFromLocal;
            if (((j - j2) ^ j) >= 0 || (j ^ j2) >= 0) {
                return offsetFromLocal;
            }
            throw new ArithmeticException("Subtracting time zone offset caused overflow");
        }

        @Override // defpackage.f33
        public long add(long j, int i2) {
            int iB = b(j);
            long jAdd = this.iField.add(j + ((long) iB), i2);
            if (!this.iTimeField) {
                iB = a(jAdd);
            }
            return jAdd - ((long) iB);
        }

        public final int b(long j) {
            int offset = this.iZone.getOffset(j);
            long j2 = offset;
            if (((j + j2) ^ j) >= 0 || (j ^ j2) < 0) {
                return offset;
            }
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ZonedDurationField) {
                ZonedDurationField zonedDurationField = (ZonedDurationField) obj;
                if (this.iField.equals(zonedDurationField.iField) && this.iZone.equals(zonedDurationField.iZone)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.joda.time.field.BaseDurationField, defpackage.f33
        public int getDifference(long j, long j2) {
            int iB = b(j2);
            return this.iField.getDifference(j + ((long) (this.iTimeField ? iB : b(j))), j2 + ((long) iB));
        }

        @Override // defpackage.f33
        public long getDifferenceAsLong(long j, long j2) {
            int iB = b(j2);
            return this.iField.getDifferenceAsLong(j + ((long) (this.iTimeField ? iB : b(j))), j2 + ((long) iB));
        }

        @Override // defpackage.f33
        public long getMillis(int i2, long j) {
            return this.iField.getMillis(i2, this.iZone.convertUTCToLocal(j));
        }

        @Override // defpackage.f33
        public long getUnitMillis() {
            return this.iField.getUnitMillis();
        }

        @Override // org.joda.time.field.BaseDurationField, defpackage.f33
        public int getValue(long j, long j2) {
            return this.iField.getValue(j, this.iZone.convertUTCToLocal(j2));
        }

        @Override // defpackage.f33
        public long getValueAsLong(long j, long j2) {
            return this.iField.getValueAsLong(j, this.iZone.convertUTCToLocal(j2));
        }

        public int hashCode() {
            return this.iZone.hashCode() ^ this.iField.hashCode();
        }

        @Override // defpackage.f33
        public boolean isPrecise() {
            boolean z = this.iTimeField;
            f33 f33Var = this.iField;
            if (z) {
                return f33Var.isPrecise();
            }
            return f33Var.isPrecise() && this.iZone.isFixed();
        }

        @Override // defpackage.f33
        public long getMillis(long j, long j2) {
            return this.iField.getMillis(j, this.iZone.convertUTCToLocal(j2));
        }

        @Override // defpackage.f33
        public long add(long j, long j2) {
            int iB = b(j);
            long jAdd = this.iField.add(j + ((long) iB), j2);
            if (!this.iTimeField) {
                iB = a(jAdd);
            }
            return jAdd - ((long) iB);
        }
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        return localToUTC(getBase().getDateTimeMillis(i2, i3, i4, i5, i6, i7, i8));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        return localToUTC(getBase().getDateTimeMillis(i2, i3, i4, i5));
    }

    private f33 convertField(f33 f33Var, HashMap<Object, Object> map) {
        if (f33Var == null || !f33Var.isSupported()) {
            return f33Var;
        }
        if (map.containsKey(f33Var)) {
            return (f33) map.get(f33Var);
        }
        ZonedDurationField zonedDurationField = new ZonedDurationField(f33Var, getZone());
        map.put(f33Var, zonedDurationField);
        return zonedDurationField;
    }
}

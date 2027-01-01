package defpackage;

import java.util.Locale;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.IllegalInstantException;
import org.joda.time.chrono.ZonedChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ywb extends nd0 {
    public final q22 b;
    public final DateTimeZone c;
    public final f33 d;
    public final boolean e;
    public final f33 f;
    public final f33 g;

    public ywb(q22 q22Var, DateTimeZone dateTimeZone, f33 f33Var, f33 f33Var2, f33 f33Var3) {
        super(q22Var.getType());
        if (!q22Var.isSupported()) {
            gx8.c();
            throw null;
        }
        this.b = q22Var;
        this.c = dateTimeZone;
        this.d = f33Var;
        this.e = ZonedChronology.useTimeArithmetic(f33Var);
        this.f = f33Var2;
        this.g = f33Var3;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, int i2) {
        boolean z = this.e;
        q22 q22Var = this.b;
        if (z) {
            long jC = c(j);
            return q22Var.add(j + jC, i2) - jC;
        }
        return this.c.convertLocalToUTC(q22Var.add(this.c.convertUTCToLocal(j), i2), false, j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long addWrapField(long j, int i2) {
        boolean z = this.e;
        q22 q22Var = this.b;
        if (z) {
            long jC = c(j);
            return q22Var.addWrapField(j + jC, i2) - jC;
        }
        return this.c.convertLocalToUTC(q22Var.addWrapField(this.c.convertUTCToLocal(j), i2), false, j);
    }

    public final int c(long j) {
        int offset = this.c.getOffset(j);
        long j2 = offset;
        if (((j + j2) ^ j) >= 0 || (j ^ j2) < 0) {
            return offset;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ywb) {
            ywb ywbVar = (ywb) obj;
            if (this.b.equals(ywbVar.b) && this.c.equals(ywbVar.c) && this.d.equals(ywbVar.d) && this.f.equals(ywbVar.f)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.q22
    public final int get(long j) {
        return this.b.get(this.c.convertUTCToLocal(j));
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsShortText(long j, Locale locale) {
        return this.b.getAsShortText(this.c.convertUTCToLocal(j), locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsText(long j, Locale locale) {
        return this.b.getAsText(this.c.convertUTCToLocal(j), locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getDifference(long j, long j2) {
        int iC = c(j2);
        return this.b.getDifference(j + ((long) (this.e ? iC : c(j))), j2 + ((long) iC));
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long getDifferenceAsLong(long j, long j2) {
        int iC = c(j2);
        return this.b.getDifferenceAsLong(j + ((long) (this.e ? iC : c(j))), j2 + ((long) iC));
    }

    @Override // defpackage.q22
    public final f33 getDurationField() {
        return this.d;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getLeapAmount(long j) {
        return this.b.getLeapAmount(this.c.convertUTCToLocal(j));
    }

    @Override // defpackage.nd0, defpackage.q22
    public final f33 getLeapDurationField() {
        return this.g;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumShortTextLength(Locale locale) {
        return this.b.getMaximumShortTextLength(locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumTextLength(Locale locale) {
        return this.b.getMaximumTextLength(locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumValue(long j) {
        return this.b.getMaximumValue(this.c.convertUTCToLocal(j));
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMinimumValue(long j) {
        return this.b.getMinimumValue(this.c.convertUTCToLocal(j));
    }

    @Override // defpackage.q22
    public final f33 getRangeDurationField() {
        return this.f;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ this.b.hashCode();
    }

    @Override // defpackage.nd0, defpackage.q22
    public final boolean isLeap(long j) {
        return this.b.isLeap(this.c.convertUTCToLocal(j));
    }

    @Override // defpackage.q22
    public final boolean isLenient() {
        return this.b.isLenient();
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long remainder(long j) {
        return this.b.remainder(this.c.convertUTCToLocal(j));
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundCeiling(long j) {
        boolean z = this.e;
        q22 q22Var = this.b;
        if (z) {
            long jC = c(j);
            return q22Var.roundCeiling(j + jC) - jC;
        }
        return this.c.convertLocalToUTC(q22Var.roundCeiling(this.c.convertUTCToLocal(j)), false, j);
    }

    @Override // defpackage.q22
    public final long roundFloor(long j) {
        boolean z = this.e;
        q22 q22Var = this.b;
        if (z) {
            long jC = c(j);
            return q22Var.roundFloor(j + jC) - jC;
        }
        return this.c.convertLocalToUTC(q22Var.roundFloor(this.c.convertUTCToLocal(j)), false, j);
    }

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        DateTimeZone dateTimeZone = this.c;
        long jConvertUTCToLocal = dateTimeZone.convertUTCToLocal(j);
        q22 q22Var = this.b;
        long j2 = q22Var.set(jConvertUTCToLocal, i2);
        long jConvertLocalToUTC = this.c.convertLocalToUTC(j2, false, j);
        if (get(jConvertLocalToUTC) == i2) {
            return jConvertLocalToUTC;
        }
        IllegalInstantException illegalInstantException = new IllegalInstantException(j2, dateTimeZone.getID());
        IllegalFieldValueException illegalFieldValueException = new IllegalFieldValueException(q22Var.getType(), Integer.valueOf(i2), illegalInstantException.getMessage());
        illegalFieldValueException.initCause(illegalInstantException);
        throw illegalFieldValueException;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsShortText(int i2, Locale locale) {
        return this.b.getAsShortText(i2, locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsText(int i2, Locale locale) {
        return this.b.getAsText(i2, locale);
    }

    @Override // defpackage.q22
    public final int getMaximumValue() {
        return this.b.getMaximumValue();
    }

    @Override // defpackage.q22
    public final int getMinimumValue() {
        return this.b.getMinimumValue();
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumValue(xm8 xm8Var) {
        return this.b.getMaximumValue(xm8Var);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMinimumValue(xm8 xm8Var) {
        return this.b.getMinimumValue(xm8Var);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumValue(xm8 xm8Var, int[] iArr) {
        return this.b.getMaximumValue(xm8Var, iArr);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMinimumValue(xm8 xm8Var, int[] iArr) {
        return this.b.getMinimumValue(xm8Var, iArr);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, long j2) {
        boolean z = this.e;
        q22 q22Var = this.b;
        if (z) {
            long jC = c(j);
            return q22Var.add(j + jC, j2) - jC;
        }
        return this.c.convertLocalToUTC(q22Var.add(this.c.convertUTCToLocal(j), j2), false, j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long set(long j, String str, Locale locale) {
        return this.c.convertLocalToUTC(this.b.set(this.c.convertUTCToLocal(j), str, locale), false, j);
    }
}

package defpackage;

import java.util.Locale;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.chrono.GJChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class g64 extends nd0 {
    public final q22 b;
    public final q22 c;
    public final long d;
    public final boolean e;
    public f33 f;
    public f33 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ GJChronology f2831h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g64(GJChronology gJChronology, q22 q22Var, q22 q22Var2, f33 f33Var, long j, boolean z) {
        super(q22Var2.getType());
        this.f2831h = gJChronology;
        this.b = q22Var;
        this.c = q22Var2;
        this.d = j;
        this.e = z;
        this.f = q22Var2.getDurationField();
        if (f33Var == null && (f33Var = q22Var2.getRangeDurationField()) == null) {
            f33Var = q22Var.getRangeDurationField();
        }
        this.g = f33Var;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int[] add(xm8 xm8Var, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            return iArr;
        }
        if (!j32.e(xm8Var)) {
            return super.add(xm8Var, i2, iArr, i3);
        }
        int size = xm8Var.size();
        long j = 0;
        int i4 = 0;
        while (true) {
            GJChronology gJChronology = this.f2831h;
            if (i4 >= size) {
                return gJChronology.get(xm8Var, add(j, i3));
            }
            j = xm8Var.getFieldType(i4).getField(gJChronology).set(j, iArr[i4]);
            i4++;
        }
    }

    public final long c(long j) {
        boolean z = this.e;
        GJChronology gJChronology = this.f2831h;
        return z ? gJChronology.gregorianToJulianByWeekyear(j) : gJChronology.gregorianToJulianByYear(j);
    }

    public final long d(long j) {
        boolean z = this.e;
        GJChronology gJChronology = this.f2831h;
        return z ? gJChronology.julianToGregorianByWeekyear(j) : gJChronology.julianToGregorianByYear(j);
    }

    @Override // defpackage.q22
    public final int get(long j) {
        return j >= this.d ? this.c.get(j) : this.b.get(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsShortText(long j, Locale locale) {
        return j >= this.d ? this.c.getAsShortText(j, locale) : this.b.getAsShortText(j, locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsText(long j, Locale locale) {
        return j >= this.d ? this.c.getAsText(j, locale) : this.b.getAsText(j, locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public int getDifference(long j, long j2) {
        return this.c.getDifference(j, j2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public long getDifferenceAsLong(long j, long j2) {
        return this.c.getDifferenceAsLong(j, j2);
    }

    @Override // defpackage.q22
    public final f33 getDurationField() {
        return this.f;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getLeapAmount(long j) {
        return j >= this.d ? this.c.getLeapAmount(j) : this.b.getLeapAmount(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final f33 getLeapDurationField() {
        return this.c.getLeapDurationField();
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumShortTextLength(Locale locale) {
        return Math.max(this.b.getMaximumShortTextLength(locale), this.c.getMaximumShortTextLength(locale));
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumTextLength(Locale locale) {
        return Math.max(this.b.getMaximumTextLength(locale), this.c.getMaximumTextLength(locale));
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumValue(xm8 xm8Var, int[] iArr) {
        GJChronology instanceUTC = GJChronology.getInstanceUTC();
        int size = xm8Var.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            q22 field = xm8Var.getFieldType(i2).getField(instanceUTC);
            if (iArr[i2] <= field.getMaximumValue(j)) {
                j = field.set(j, iArr[i2]);
            }
        }
        return getMaximumValue(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public int getMinimumValue(long j) {
        long j2 = this.d;
        if (j < j2) {
            return this.b.getMinimumValue(j);
        }
        q22 q22Var = this.c;
        int minimumValue = q22Var.getMinimumValue(j);
        return q22Var.set(j, minimumValue) < j2 ? q22Var.get(j2) : minimumValue;
    }

    @Override // defpackage.q22
    public final f33 getRangeDurationField() {
        return this.g;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final boolean isLeap(long j) {
        return j >= this.d ? this.c.isLeap(j) : this.b.isLeap(j);
    }

    @Override // defpackage.q22
    public final boolean isLenient() {
        return false;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundCeiling(long j) {
        long j2 = this.d;
        if (j >= j2) {
            return this.c.roundCeiling(j);
        }
        long jRoundCeiling = this.b.roundCeiling(j);
        return (jRoundCeiling < j2 || jRoundCeiling - this.f2831h.iGapDuration < j2) ? jRoundCeiling : d(jRoundCeiling);
    }

    @Override // defpackage.q22
    public final long roundFloor(long j) {
        long j2 = this.d;
        if (j < j2) {
            return this.b.roundFloor(j);
        }
        long jRoundFloor = this.c.roundFloor(j);
        return (jRoundFloor >= j2 || this.f2831h.iGapDuration + jRoundFloor >= j2) ? jRoundFloor : c(jRoundFloor);
    }

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        long j2 = this.d;
        GJChronology gJChronology = this.f2831h;
        if (j >= j2) {
            q22 q22Var = this.c;
            long jC = q22Var.set(j, i2);
            if (jC >= j2) {
                return jC;
            }
            if (gJChronology.iGapDuration + jC < j2) {
                jC = c(jC);
            }
            if (get(jC) == i2) {
                return jC;
            }
            throw new IllegalFieldValueException(q22Var.getType(), Integer.valueOf(i2), (Number) null, (Number) null);
        }
        q22 q22Var2 = this.b;
        long jD = q22Var2.set(j, i2);
        if (jD < j2) {
            return jD;
        }
        if (jD - gJChronology.iGapDuration >= j2) {
            jD = d(jD);
        }
        if (get(jD) == i2) {
            return jD;
        }
        throw new IllegalFieldValueException(q22Var2.getType(), Integer.valueOf(i2), (Number) null, (Number) null);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsShortText(int i2, Locale locale) {
        return this.c.getAsShortText(i2, locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsText(int i2, Locale locale) {
        return this.c.getAsText(i2, locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMinimumValue(xm8 xm8Var) {
        return this.b.getMinimumValue(xm8Var);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMinimumValue(xm8 xm8Var, int[] iArr) {
        return this.b.getMinimumValue(xm8Var, iArr);
    }

    @Override // defpackage.q22
    public final int getMinimumValue() {
        return this.b.getMinimumValue();
    }

    public g64(GJChronology gJChronology, q22 q22Var, q22 q22Var2, long j) {
        this(gJChronology, q22Var, q22Var2, null, j, false);
    }

    @Override // defpackage.nd0, defpackage.q22
    public int getMaximumValue(long j) {
        long j2 = this.d;
        if (j >= j2) {
            return this.c.getMaximumValue(j);
        }
        q22 q22Var = this.b;
        int maximumValue = q22Var.getMaximumValue(j);
        return q22Var.set(j, maximumValue) >= j2 ? q22Var.get(q22Var.add(j2, -1)) : maximumValue;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumValue(xm8 xm8Var) {
        return getMaximumValue(GJChronology.getInstanceUTC().set(xm8Var, 0L));
    }

    @Override // defpackage.q22
    public final int getMaximumValue() {
        return this.c.getMaximumValue();
    }

    @Override // defpackage.nd0, defpackage.q22
    public long add(long j, long j2) {
        return this.c.add(j, j2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public long add(long j, int i2) {
        return this.c.add(j, i2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long set(long j, String str, Locale locale) {
        long j2 = this.d;
        GJChronology gJChronology = this.f2831h;
        if (j >= j2) {
            long j3 = this.c.set(j, str, locale);
            return (j3 >= j2 || gJChronology.iGapDuration + j3 >= j2) ? j3 : c(j3);
        }
        long j4 = this.b.set(j, str, locale);
        return (j4 < j2 || j4 - gJChronology.iGapDuration < j2) ? j4 : d(j4);
    }
}

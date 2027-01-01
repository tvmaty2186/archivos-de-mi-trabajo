package org.joda.time.tz;

import defpackage.l32;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class DateTimeZoneBuilder$DSTZone extends DateTimeZone {
    private static final long serialVersionUID = 6941492635554961361L;
    final l32 iEndRecurrence;
    final int iStandardOffset;
    final l32 iStartRecurrence;

    public DateTimeZoneBuilder$DSTZone(String str, int i2, l32 l32Var, l32 l32Var2) {
        super(str);
        this.iStandardOffset = i2;
        this.iStartRecurrence = l32Var;
        this.iEndRecurrence = l32Var2;
    }

    public static DateTimeZoneBuilder$DSTZone readFrom(DataInput dataInput, String str) throws IOException {
        return new DateTimeZoneBuilder$DSTZone(str, (int) a.b(dataInput), l32.c(dataInput), l32.c(dataInput));
    }

    public final l32 a(long j) {
        long jA;
        int i2 = this.iStandardOffset;
        l32 l32Var = this.iStartRecurrence;
        l32 l32Var2 = this.iEndRecurrence;
        try {
            jA = l32Var.a(i2, l32Var2.c, j);
        } catch (ArithmeticException | IllegalArgumentException unused) {
            jA = j;
        }
        try {
            j = l32Var2.a(i2, l32Var.c, j);
        } catch (ArithmeticException | IllegalArgumentException unused2) {
        }
        return jA > j ? l32Var : l32Var2;
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DateTimeZoneBuilder$DSTZone) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = (DateTimeZoneBuilder$DSTZone) obj;
            if (getID().equals(dateTimeZoneBuilder$DSTZone.getID()) && this.iStandardOffset == dateTimeZoneBuilder$DSTZone.iStandardOffset && this.iStartRecurrence.equals(dateTimeZoneBuilder$DSTZone.iStartRecurrence) && this.iEndRecurrence.equals(dateTimeZoneBuilder$DSTZone.iEndRecurrence)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j) {
        return a(j).b;
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j) {
        return this.iStandardOffset + a(j).c;
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j) {
        return this.iStandardOffset;
    }

    @Override // org.joda.time.DateTimeZone
    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.iStandardOffset), this.iStartRecurrence, this.iEndRecurrence});
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j) {
        long jA;
        int i2 = this.iStandardOffset;
        l32 l32Var = this.iStartRecurrence;
        l32 l32Var2 = this.iEndRecurrence;
        try {
            jA = l32Var.a(i2, l32Var2.c, j);
            if (j > 0 && jA < 0) {
                jA = j;
            }
        } catch (ArithmeticException | IllegalArgumentException unused) {
        }
        try {
            long jA2 = l32Var2.a(i2, l32Var.c, j);
            if (j <= 0 || jA2 >= 0) {
                j = jA2;
            }
        } catch (ArithmeticException | IllegalArgumentException unused2) {
        }
        return jA > j ? j : jA;
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j) {
        long jB;
        long j2 = j + 1;
        int i2 = this.iStandardOffset;
        l32 l32Var = this.iStartRecurrence;
        l32 l32Var2 = this.iEndRecurrence;
        try {
            jB = l32Var.b(i2, l32Var2.c, j2);
            if (j2 < 0 && jB > 0) {
                jB = j2;
            }
        } catch (ArithmeticException | IllegalArgumentException unused) {
        }
        try {
            long jB2 = l32Var2.b(i2, l32Var.c, j2);
            if (j2 >= 0 || jB2 <= 0) {
                j2 = jB2;
            }
        } catch (ArithmeticException | IllegalArgumentException unused2) {
        }
        if (jB <= j2) {
            jB = j2;
        }
        return jB - 1;
    }

    public void writeTo(DataOutput dataOutput) throws IOException {
        a.c(dataOutput, this.iStandardOffset);
        this.iStartRecurrence.e(dataOutput);
        this.iEndRecurrence.e(dataOutput);
    }
}

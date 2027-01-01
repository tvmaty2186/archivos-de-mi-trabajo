package defpackage;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.tz.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class l32 {
    public final k32 a;
    public final String b;
    public final int c;

    public l32(k32 k32Var, String str, int i2) {
        this.a = k32Var;
        this.b = str;
        this.c = i2;
    }

    public static l32 c(DataInput dataInput) {
        return new l32(new k32((char) dataInput.readUnsignedByte(), dataInput.readUnsignedByte(), dataInput.readByte(), dataInput.readUnsignedByte(), dataInput.readBoolean(), (int) a.b(dataInput)), dataInput.readUTF(), (int) a.b(dataInput));
    }

    public final long a(int i2, int i3, long j) {
        k32 k32Var = this.a;
        int i4 = k32Var.f;
        int i5 = k32Var.b;
        char c = k32Var.a;
        if (c == 'w') {
            i2 += i3;
        } else if (c != 's') {
            i2 = 0;
        }
        long j2 = i2;
        long j3 = j + j2;
        ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
        long jB = k32Var.b(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j3, i5), 0), Math.min(i4, 86399999)));
        if (k32Var.d != 0) {
            jB = k32Var.d(instanceUTC, jB);
            if (jB <= j3) {
                jB = k32Var.d(instanceUTC, k32Var.b(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(jB, 1), i5)));
            }
        } else if (jB <= j3) {
            jB = k32Var.b(instanceUTC, instanceUTC.year().add(jB, 1));
        }
        return instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(jB, 0), i4) - j2;
    }

    public final long b(int i2, int i3, long j) {
        k32 k32Var = this.a;
        int i4 = k32Var.f;
        int i5 = k32Var.b;
        char c = k32Var.a;
        if (c == 'w') {
            i2 += i3;
        } else if (c != 's') {
            i2 = 0;
        }
        long j2 = i2;
        long j3 = j + j2;
        ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
        long jC = k32Var.c(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j3, i5), 0), i4));
        if (k32Var.d != 0) {
            jC = k32Var.d(instanceUTC, jC);
            if (jC >= j3) {
                jC = k32Var.d(instanceUTC, k32Var.c(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(jC, -1), i5)));
            }
        } else if (jC >= j3) {
            jC = k32Var.c(instanceUTC, instanceUTC.year().add(jC, -1));
        }
        return instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(jC, 0), i4) - j2;
    }

    public final l32 d() {
        return new l32(this.a, (this.b + "-Summer").intern(), this.c);
    }

    public final void e(DataOutput dataOutput) throws IOException {
        k32 k32Var = this.a;
        dataOutput.writeByte(k32Var.a);
        dataOutput.writeByte(k32Var.b);
        dataOutput.writeByte(k32Var.c);
        dataOutput.writeByte(k32Var.d);
        dataOutput.writeBoolean(k32Var.e);
        a.c(dataOutput, k32Var.f);
        dataOutput.writeUTF(this.b);
        a.c(dataOutput, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l32)) {
            return false;
        }
        l32 l32Var = (l32) obj;
        return this.c == l32Var.c && this.b.equals(l32Var.b) && this.a.equals(l32Var.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.c), this.b, this.a});
    }

    public final String toString() {
        return this.a + " named " + this.b + " at " + this.c;
    }
}

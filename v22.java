package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.field.MillisDurationField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class v22 implements t45, r45 {
    public final DateTimeFieldType a;
    public final int b;
    public final int c;

    public v22(DateTimeFieldType dateTimeFieldType, int i2, int i3) {
        this.a = dateTimeFieldType;
        i3 = i3 > 18 ? 18 : i3;
        this.b = i2;
        this.c = i3;
    }

    public final void a(Appendable appendable, long j, r61 r61Var) throws IOException {
        long j2;
        q22 field = this.a.getField(r61Var);
        int i2 = this.b;
        try {
            long jRemainder = field.remainder(j);
            if (jRemainder == 0) {
                while (true) {
                    i2--;
                    if (i2 < 0) {
                        return;
                    } else {
                        appendable.append('0');
                    }
                }
            } else {
                long unitMillis = field.getDurationField().getUnitMillis();
                int i3 = this.c;
                while (true) {
                    switch (i3) {
                        case 1:
                            j2 = 10;
                            break;
                        case 2:
                            j2 = 100;
                            break;
                        case 3:
                            j2 = 1000;
                            break;
                        case 4:
                            j2 = 10000;
                            break;
                        case 5:
                            j2 = 100000;
                            break;
                        case 6:
                            j2 = 1000000;
                            break;
                        case 7:
                            j2 = 10000000;
                            break;
                        case 8:
                            j2 = 100000000;
                            break;
                        case 9:
                            j2 = C.NANOS_PER_SECOND;
                            break;
                        case 10:
                            j2 = 10000000000L;
                            break;
                        case 11:
                            j2 = 100000000000L;
                            break;
                        case 12:
                            j2 = 1000000000000L;
                            break;
                        case 13:
                            j2 = 10000000000000L;
                            break;
                        case 14:
                            j2 = 100000000000000L;
                            break;
                        case 15:
                            j2 = 1000000000000000L;
                            break;
                        case 16:
                            j2 = 10000000000000000L;
                            break;
                        case 17:
                            j2 = 100000000000000000L;
                            break;
                        case 18:
                            j2 = 1000000000000000000L;
                            break;
                        default:
                            j2 = 1;
                            break;
                    }
                    if ((unitMillis * j2) / j2 == unitMillis) {
                        long[] jArr = {(jRemainder * j2) / unitMillis, i3};
                        long j3 = jArr[0];
                        int i4 = (int) jArr[1];
                        String string = (2147483647L & j3) == j3 ? Integer.toString((int) j3) : Long.toString(j3);
                        int length = string.length();
                        while (length < i4) {
                            appendable.append('0');
                            i2--;
                            i4--;
                        }
                        if (i2 < i4) {
                            while (i2 < i4 && length > 1 && string.charAt(length - 1) == '0') {
                                i4--;
                                length--;
                            }
                            if (length < string.length()) {
                                for (int i5 = 0; i5 < length; i5++) {
                                    appendable.append(string.charAt(i5));
                                }
                                return;
                            }
                        }
                        appendable.append(string);
                        return;
                    }
                    i3--;
                }
            }
        } catch (RuntimeException unused) {
            pz.L(appendable, i2);
        }
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return this.c;
    }

    @Override // defpackage.t45
    public final int estimatePrintedLength() {
        return this.c;
    }

    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        q22 field = this.a.getField(h32Var.a);
        int iMin = Math.min(this.c, charSequence.length() - i2);
        long unitMillis = field.getDurationField().getUnitMillis() * 10;
        long j = 0;
        int i3 = 0;
        while (i3 < iMin) {
            char cCharAt = charSequence.charAt(i2 + i3);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i3++;
            unitMillis /= 10;
            j += ((long) (cCharAt - '0')) * unitMillis;
        }
        long j2 = j / 10;
        if (i3 == 0) {
            return ~i2;
        }
        if (j2 > 2147483647L) {
            return ~i2;
        }
        g48 g48Var = new g48(DateTimeFieldType.millisOfSecond(), MillisDurationField.INSTANCE, field.getDurationField());
        f32 f32VarC = h32Var.c();
        f32VarC.a = g48Var;
        f32VarC.b = (int) j2;
        f32VarC.c = null;
        f32VarC.d = null;
        return i2 + i3;
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, xm8 xm8Var, Locale locale) throws IOException {
        a(appendable, xm8Var.getChronology().set(xm8Var, 0L), xm8Var.getChronology());
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        a(appendable, j, r61Var);
    }
}

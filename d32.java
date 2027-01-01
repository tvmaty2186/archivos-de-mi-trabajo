package defpackage;

import com.applovin.shadow.okio.Utf8;
import java.io.IOException;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d32 implements t45, r45 {
    public final DateTimeFieldType a;
    public final int b;
    public final boolean c;

    public d32(DateTimeFieldType dateTimeFieldType, int i2, boolean z) {
        this.a = dateTimeFieldType;
        this.b = i2;
        this.c = z;
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return this.c ? 4 : 2;
    }

    @Override // defpackage.t45
    public final int estimatePrintedLength() {
        return 2;
    }

    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        int iCharAt;
        int i3;
        int i4 = i2;
        r61 r61Var = h32Var.a;
        int length = charSequence.length() - i4;
        boolean z = this.c;
        DateTimeFieldType dateTimeFieldType = this.a;
        if (z) {
            int i5 = 0;
            boolean z2 = false;
            boolean z3 = false;
            while (i5 < length) {
                char cCharAt = charSequence.charAt(i4 + i5);
                if (i5 == 0 && (cCharAt == '-' || cCharAt == '+')) {
                    z3 = cCharAt == '-';
                    if (z3) {
                        i5++;
                    } else {
                        i4++;
                        length--;
                    }
                    z2 = true;
                } else {
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    i5++;
                }
            }
            if (i5 == 0) {
                return ~i4;
            }
            if (z2 || i5 != 2) {
                if (i5 >= 9) {
                    i3 = i5 + i4;
                    iCharAt = Integer.parseInt(charSequence.subSequence(i4, i3).toString());
                } else {
                    int i6 = z3 ? i4 + 1 : i4;
                    int i7 = i6 + 1;
                    try {
                        iCharAt = charSequence.charAt(i6) - '0';
                        i3 = i5 + i4;
                        while (i7 < i3) {
                            int iCharAt2 = (charSequence.charAt(i7) + ((iCharAt << 3) + (iCharAt << 1))) - 48;
                            i7++;
                            iCharAt = iCharAt2;
                        }
                        if (z3) {
                            iCharAt = -iCharAt;
                        }
                    } catch (StringIndexOutOfBoundsException unused) {
                        return ~i4;
                    }
                }
                f32 f32VarC = h32Var.c();
                f32VarC.a = dateTimeFieldType.getField(r61Var);
                f32VarC.b = iCharAt;
                f32VarC.c = null;
                f32VarC.d = null;
                return i3;
            }
        } else if (Math.min(2, length) < 2) {
            return ~i4;
        }
        char cCharAt2 = charSequence.charAt(i4);
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            return ~i4;
        }
        int i8 = cCharAt2 - '0';
        char cCharAt3 = charSequence.charAt(i4 + 1);
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            return ~i4;
        }
        int i9 = (((i8 << 3) + (i8 << 1)) + cCharAt3) - 48;
        int i10 = this.b;
        int i11 = i10 - 50;
        int i12 = i11 >= 0 ? i11 % 100 : ((i10 - 49) % 100) + 99;
        int iB = k5c.B(i11, i9 < i12 ? 100 : 0, i12, i9);
        f32 f32VarC2 = h32Var.c();
        f32VarC2.a = dateTimeFieldType.getField(r61Var);
        f32VarC2.b = iB;
        f32VarC2.c = null;
        f32VarC2.d = null;
        return i4 + 2;
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, xm8 xm8Var, Locale locale) {
        int i2;
        DateTimeFieldType dateTimeFieldType = this.a;
        if (xm8Var.isSupported(dateTimeFieldType)) {
            try {
                int i3 = xm8Var.get(dateTimeFieldType);
                if (i3 < 0) {
                    i3 = -i3;
                }
                i2 = i3 % 100;
            } catch (RuntimeException unused) {
                i2 = -1;
            }
        } else {
            i2 = -1;
        }
        if (i2 >= 0) {
            px3.a(appendable, i2, 2);
            return;
        }
        StringBuilder sb = (StringBuilder) appendable;
        sb.append(Utf8.REPLACEMENT_CHARACTER);
        sb.append(Utf8.REPLACEMENT_CHARACTER);
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        int i3;
        try {
            int i4 = this.a.getField(r61Var).get(j);
            if (i4 < 0) {
                i4 = -i4;
            }
            i3 = i4 % 100;
        } catch (RuntimeException unused) {
            i3 = -1;
        }
        if (i3 < 0) {
            appendable.append(Utf8.REPLACEMENT_CHARACTER);
            appendable.append(Utf8.REPLACEMENT_CHARACTER);
        } else {
            px3.a(appendable, i3, 2);
        }
    }
}

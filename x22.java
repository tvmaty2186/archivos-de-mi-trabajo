package defpackage;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class x22 implements t45, r45 {
    public final DateTimeFieldType a;
    public final int b;
    public final boolean c;

    public x22(DateTimeFieldType dateTimeFieldType, int i2, boolean z) {
        this.a = dateTimeFieldType;
        this.b = i2;
        this.c = z;
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return this.b;
    }

    public int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        int i3;
        int i4;
        char cCharAt;
        int iMin = Math.min(this.b, charSequence.length() - i2);
        int i5 = 0;
        boolean z = false;
        boolean z2 = false;
        while (i5 < iMin) {
            int i6 = i2 + i5;
            char cCharAt2 = charSequence.charAt(i6);
            if (i5 == 0 && ((cCharAt2 == '-' || cCharAt2 == '+') && this.c)) {
                boolean z3 = cCharAt2 == '-';
                boolean z4 = cCharAt2 == '+';
                int i7 = i5 + 1;
                if (i7 >= iMin || (cCharAt = charSequence.charAt(i6 + 1)) < '0' || cCharAt > '9') {
                    boolean z5 = z3;
                    z2 = z4;
                    z = z5;
                    break;
                }
                iMin = Math.min(iMin + 1, charSequence.length() - i2);
                boolean z6 = z3;
                z2 = z4;
                z = z6;
                i5 = i7;
            } else {
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                i5++;
            }
        }
        if (i5 == 0) {
            return ~i2;
        }
        if (i5 < 9) {
            int i8 = (z || z2) ? i2 + 1 : i2;
            int i9 = i8 + 1;
            try {
                int iCharAt = charSequence.charAt(i8) - '0';
                i3 = i2 + i5;
                while (i9 < i3) {
                    int i10 = (iCharAt << 3) + (iCharAt << 1);
                    int i11 = i9 + 1;
                    int iCharAt2 = (charSequence.charAt(i9) + i10) - 48;
                    i9 = i11;
                    iCharAt = iCharAt2;
                }
                i4 = z ? -iCharAt : iCharAt;
            } catch (StringIndexOutOfBoundsException unused) {
                return ~i2;
            }
        } else if (z2) {
            i3 = i2 + i5;
            i4 = Integer.parseInt(charSequence.subSequence(i2 + 1, i3).toString());
        } else {
            int i12 = i2 + i5;
            i4 = Integer.parseInt(charSequence.subSequence(i2, i12).toString());
            i3 = i12;
        }
        f32 f32VarC = h32Var.c();
        f32VarC.a = this.a.getField(h32Var.a);
        f32VarC.b = i4;
        f32VarC.c = null;
        f32VarC.d = null;
        return i3;
    }
}

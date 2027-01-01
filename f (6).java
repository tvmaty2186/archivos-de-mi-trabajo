package j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends i {
    public final boolean g;

    public f(j$.time.temporal.o oVar, int i2, int i3, boolean z) {
        this(oVar, i2, i3, z, 0);
        Objects.requireNonNull(oVar, "field");
        j$.time.temporal.s sVarK = oVar.K();
        if (sVarK.a != sVarK.b || sVarK.c != sVarK.d) {
            throw new IllegalArgumentException(j$.time.d.a("Field must have a fixed set of values: ", oVar));
        }
        if (i2 < 0 || i2 > 9) {
            j$.time.i.h("Minimum width must be from 0 to 9 inclusive but was ", i2);
            throw null;
        }
        if (i3 < 1 || i3 > 9) {
            j$.time.i.h("Maximum width must be from 1 to 9 inclusive but was ", i3);
            throw null;
        }
        if (i3 >= i2) {
            return;
        }
        throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i3 + " < " + i2);
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final int D(v vVar, CharSequence charSequence, int i2) {
        boolean z = vVar.c;
        DateTimeFormatter dateTimeFormatter = vVar.a;
        int i3 = (z || b(vVar)) ? this.b : 0;
        int i4 = (vVar.c || b(vVar)) ? this.c : 9;
        int length = charSequence.length();
        if (i2 != length) {
            if (this.g) {
                char cCharAt = charSequence.charAt(i2);
                dateTimeFormatter.c.getClass();
                if (cCharAt == '.') {
                    i2++;
                } else if (i3 > 0) {
                    return ~i2;
                }
            }
            int i5 = i2;
            int i6 = i3 + i5;
            if (i6 > length) {
                return ~i5;
            }
            int iMin = Math.min(i4 + i5, length);
            int i7 = 0;
            int i8 = i5;
            while (i8 < iMin) {
                int i9 = i8 + 1;
                char cCharAt2 = charSequence.charAt(i8);
                dateTimeFormatter.c.getClass();
                int i10 = cCharAt2 - '0';
                if (i10 < 0 || i10 > 9) {
                    i10 = -1;
                }
                if (i10 < 0) {
                    if (i9 >= i6) {
                        break;
                    }
                    return ~i5;
                }
                i7 = (i7 * 10) + i10;
                i8 = i9;
            }
            BigDecimal bigDecimalMovePointLeft = new BigDecimal(i7).movePointLeft(i8 - i5);
            j$.time.temporal.s sVarK = this.a.K();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(sVarK.a);
            return vVar.f(this.a, bigDecimalMovePointLeft.multiply(BigDecimal.valueOf(sVarK.d).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact(), i5, i8);
        }
        if (i3 > 0) {
            return ~i2;
        }
        return i2;
    }

    @Override // j$.time.format.i
    public final boolean b(v vVar) {
        return vVar.c && this.b == this.c && !this.g;
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.e == -1) {
            return this;
        }
        return new f(this.a, this.b, this.c, this.g, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i2) {
        return new f(this.a, this.b, this.c, this.g, this.e + i2);
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final boolean t(y yVar, StringBuilder sb) {
        j$.time.temporal.o oVar = this.a;
        Long lA = yVar.a(oVar);
        if (lA == null) {
            return false;
        }
        c0 c0Var = yVar.b.c;
        long jLongValue = lA.longValue();
        j$.time.temporal.s sVarK = oVar.K();
        sVarK.b(jLongValue, oVar);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(sVarK.a);
        BigDecimal bigDecimalAdd = BigDecimal.valueOf(sVarK.d).subtract(bigDecimalValueOf).add(BigDecimal.ONE);
        BigDecimal bigDecimalSubtract = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(bigDecimalAdd, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (bigDecimalDivide.compareTo(bigDecimal) != 0) {
            bigDecimal = bigDecimalDivide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalDivide.stripTrailingZeros();
        }
        int iScale = bigDecimal.scale();
        boolean z = this.g;
        int i2 = this.b;
        if (iScale != 0) {
            String strSubstring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i2), this.c), roundingMode).toPlainString().substring(2);
            c0Var.getClass();
            if (z) {
                sb.append('.');
            }
            sb.append(strSubstring);
            return true;
        }
        if (i2 > 0) {
            if (z) {
                c0Var.getClass();
                sb.append('.');
            }
            for (int i3 = 0; i3 < i2; i3++) {
                c0Var.getClass();
                sb.append('0');
            }
        }
        return true;
    }

    @Override // j$.time.format.i
    public final String toString() {
        return "Fraction(" + this.a + "," + this.b + "," + this.c + (this.g ? ",DecimalPoint" : "") + ")";
    }

    public f(j$.time.temporal.o oVar, int i2, int i3, boolean z, int i4) {
        super(oVar, i2, i3, f0.NOT_NEGATIVE, i4);
        this.g = z;
    }
}

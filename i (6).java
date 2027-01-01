package j$.time.format;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public class i implements e {
    public static final long[] f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, C.NANOS_PER_SECOND, 10000000000L};
    public final j$.time.temporal.o a;
    public final int b;
    public final int c;
    public final f0 d;
    public final int e;

    public i(j$.time.temporal.o oVar, int i2, int i3, f0 f0Var) {
        this.a = oVar;
        this.b = i2;
        this.c = i3;
        this.d = f0Var;
        this.e = 0;
    }

    @Override // j$.time.format.e
    public int D(v vVar, CharSequence charSequence, int i2) {
        int i3;
        boolean z;
        boolean z2;
        BigInteger bigIntegerAdd;
        boolean z3;
        boolean z4;
        int i4;
        long j;
        int length = charSequence.length();
        if (i2 == length) {
            return ~i2;
        }
        char cCharAt = charSequence.charAt(i2);
        DateTimeFormatter dateTimeFormatter = vVar.a;
        dateTimeFormatter.c.getClass();
        int i5 = this.c;
        f0 f0Var = this.d;
        int i6 = this.b;
        int i7 = 0;
        boolean z5 = true;
        if (cCharAt == '+') {
            boolean z6 = vVar.c;
            boolean z7 = i6 == i5;
            int iOrdinal = f0Var.ordinal();
            if (iOrdinal == 0 ? z6 : !(iOrdinal == 1 || iOrdinal == 4 || (!z6 && !z7))) {
                return ~i2;
            }
            i3 = i2 + 1;
            z = false;
            z2 = true;
        } else {
            dateTimeFormatter.c.getClass();
            if (cCharAt == '-') {
                boolean z8 = vVar.c;
                boolean z9 = i6 == i5;
                int iOrdinal2 = f0Var.ordinal();
                if (iOrdinal2 != 0 && iOrdinal2 != 1 && iOrdinal2 != 4 && (z8 || z9)) {
                    return ~i2;
                }
                i3 = i2 + 1;
                z2 = false;
                z = true;
            } else {
                if (f0Var == f0.ALWAYS && vVar.c) {
                    return ~i2;
                }
                i3 = i2;
                z = false;
                z2 = false;
            }
        }
        int i8 = (vVar.c || b(vVar)) ? i6 : 1;
        int i9 = i3 + i8;
        if (i9 > length) {
            return ~i3;
        }
        if (!vVar.c && !b(vVar)) {
            i5 = 9;
        }
        int i10 = this.e;
        int iMax = Math.max(i10, 0) + i5;
        while (true) {
            bigIntegerAdd = null;
            if (i7 >= 2) {
                z3 = z;
                z4 = z2;
                i4 = i3;
                j = 0;
                break;
            }
            int iMin = Math.min(i3 + iMax, length);
            boolean z10 = z5;
            long j2 = 0;
            int i11 = i3;
            while (true) {
                if (i11 >= iMin) {
                    z3 = z;
                    break;
                }
                int i12 = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                dateTimeFormatter.c.getClass();
                int i13 = cCharAt2 - '0';
                z3 = z;
                if (i13 < 0 || i13 > 9) {
                    i13 = -1;
                }
                if (i13 < 0) {
                    if (i11 >= i9) {
                        break;
                    }
                    return ~i3;
                }
                if (i12 - i3 > 18) {
                    if (bigIntegerAdd == null) {
                        bigIntegerAdd = BigInteger.valueOf(j2);
                    }
                    bigIntegerAdd = bigIntegerAdd.multiply(BigInteger.TEN).add(BigInteger.valueOf(i13));
                } else {
                    j2 = (j2 * 10) + ((long) i13);
                }
                i11 = i12;
                z = z3;
                dateTimeFormatter = dateTimeFormatter;
                z2 = z2;
            }
            DateTimeFormatter dateTimeFormatter2 = dateTimeFormatter;
            z4 = z2;
            if (i10 <= 0 || i7 != 0) {
                i4 = i11;
                j = j2;
                break;
            }
            int iMax2 = Math.max(i8, (i11 - i3) - i10);
            i7++;
            z5 = z10;
            z = z3;
            dateTimeFormatter = dateTimeFormatter2;
            z2 = z4;
            iMax = iMax2;
        }
        BigInteger bigIntegerDivide = bigIntegerAdd;
        if (z3) {
            if (bigIntegerDivide != null) {
                if (bigIntegerDivide.equals(BigInteger.ZERO) && vVar.c) {
                    return ~(i3 - 1);
                }
                bigIntegerDivide = bigIntegerDivide.negate();
            } else {
                if (j == 0 && vVar.c) {
                    return ~(i3 - 1);
                }
                j = -j;
            }
        } else if (f0Var == f0.EXCEEDS_PAD && vVar.c) {
            int i14 = i4 - i3;
            if (z4) {
                if (i14 <= i6) {
                    return ~(i3 - 1);
                }
            } else if (i14 > i6) {
                return ~i3;
            }
        }
        if (bigIntegerDivide == null) {
            return c(vVar, j, i3, i4);
        }
        if (bigIntegerDivide.bitLength() > 63) {
            bigIntegerDivide = bigIntegerDivide.divide(BigInteger.TEN);
            i4--;
        }
        return c(vVar, bigIntegerDivide.longValue(), i3, i4);
    }

    public boolean b(v vVar) {
        int i2 = this.e;
        if (i2 != -1) {
            return i2 > 0 && this.b == this.c && this.d == f0.NOT_NEGATIVE;
        }
        return true;
    }

    public int c(v vVar, long j, int i2, int i3) {
        return vVar.f(this.a, j, i2, i3);
    }

    public i d() {
        if (this.e == -1) {
            return this;
        }
        return new i(this.a, this.b, this.c, this.d, -1);
    }

    public i e(int i2) {
        return new i(this.a, this.b, this.c, this.d, this.e + i2);
    }

    @Override // j$.time.format.e
    public boolean t(y yVar, StringBuilder sb) {
        j$.time.temporal.o oVar = this.a;
        Long lA = yVar.a(oVar);
        if (lA == null) {
            return false;
        }
        long jA = a(yVar, lA.longValue());
        c0 c0Var = yVar.b.c;
        String string = jA == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jA));
        int length = string.length();
        int i2 = this.c;
        if (length > i2) {
            throw new j$.time.c("Field " + oVar + " cannot be printed as the value " + jA + " exceeds the maximum print width of " + i2);
        }
        c0Var.getClass();
        int i3 = this.b;
        f0 f0Var = this.d;
        if (jA >= 0) {
            int i4 = b.a[f0Var.ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    sb.append('+');
                }
            } else if (i3 < 19 && jA >= f[i3]) {
                sb.append('+');
            }
        } else {
            int i5 = b.a[f0Var.ordinal()];
            if (i5 == 1 || i5 == 2 || i5 == 3) {
                sb.append('-');
            } else if (i5 == 4) {
                throw new j$.time.c("Field " + oVar + " cannot be printed as the value " + jA + " cannot be negative according to the SignStyle");
            }
        }
        for (int i6 = 0; i6 < i3 - string.length(); i6++) {
            sb.append('0');
        }
        sb.append(string);
        return true;
    }

    public String toString() {
        int i2 = this.c;
        j$.time.temporal.o oVar = this.a;
        f0 f0Var = this.d;
        int i3 = this.b;
        if (i3 == 1 && i2 == 19 && f0Var == f0.NORMAL) {
            return "Value(" + oVar + ")";
        }
        if (i3 == i2 && f0Var == f0.NOT_NEGATIVE) {
            return "Value(" + oVar + "," + i3 + ")";
        }
        return "Value(" + oVar + "," + i3 + "," + i2 + "," + f0Var + ")";
    }

    public i(j$.time.temporal.o oVar, int i2, int i3, f0 f0Var, int i4) {
        this.a = oVar;
        this.b = i2;
        this.c = i3;
        this.d = f0Var;
        this.e = i4;
    }

    public long a(y yVar, long j) {
        return j;
    }
}

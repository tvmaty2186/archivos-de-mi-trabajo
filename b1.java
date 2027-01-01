package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class b1 {
    public final /* synthetic */ int a = 0;
    public int b;
    public final Object c;
    public Object d;
    public Object e;

    public b1() {
        wj1 wj1Var = new wj1(5);
        wj1Var.c = new Object[8];
        int[] iArr = new int[8];
        for (int i2 = 0; i2 < 8; i2++) {
            iArr[i2] = -1;
        }
        wj1Var.d = iArr;
        wj1Var.b = -1;
        this.c = wj1Var;
        this.e = new StringBuilder();
    }

    public static int A(di3 di3Var, long j, sp3 sp3Var) {
        if (j == di3Var.getPosition()) {
            return 0;
        }
        sp3Var.b = j;
        return 1;
    }

    public static int B(ei3 ei3Var, long j, sp3 sp3Var) {
        if (j == ei3Var.getPosition()) {
            return 0;
        }
        sp3Var.b = j;
        return 1;
    }

    public static /* synthetic */ void q(b1 b1Var, String str, int i2, String str2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = b1Var.b;
        }
        if ((i3 & 4) != 0) {
            str2 = "";
        }
        b1Var.p(i2, str, str2);
        throw null;
    }

    public static boolean v(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    public void C(long j) {
        int i2 = this.a;
        Object obj = this.c;
        switch (i2) {
            case 1:
                jl0 jl0Var = (jl0) this.e;
                if (jl0Var == null || jl0Var.a != j) {
                    hl0 hl0Var = (hl0) obj;
                    this.e = new jl0(j, hl0Var.a.b(j), hl0Var.c, hl0Var.d, hl0Var.e, hl0Var.f, 0);
                }
                break;
            default:
                jl0 jl0Var2 = (jl0) this.e;
                if (jl0Var2 == null || jl0Var2.a != j) {
                    il0 il0Var = (il0) obj;
                    this.e = new jl0(j, il0Var.a.b(j), il0Var.c, il0Var.d, il0Var.e, il0Var.f, 1);
                }
                break;
        }
    }

    public abstract int D();

    public String E(int i2, int i3) {
        return s().subSequence(i2, i3).toString();
    }

    public boolean F() {
        int iD = D();
        CharSequence charSequenceS = s();
        if (iD >= charSequenceS.length() || iD == -1 || charSequenceS.charAt(iD) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public void G(char c) {
        int i2 = this.b;
        if (i2 > 0 && c == '\"') {
            try {
                this.b = i2 - 1;
                String strL = l();
                this.b = i2;
                if (Intrinsics.b(strL, "null")) {
                    p(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i2;
                throw th;
            }
        }
        String strZ = iw6.Z(iw6.m(c));
        int i3 = this.b;
        int i4 = i3 - 1;
        q(this, jl5.i("Expected ", strZ, ", but had '", (i3 == s().length() || i4 < 0) ? "EOF" : String.valueOf(s().charAt(i4)), "' instead"), i4, null, 4);
        throw null;
    }

    public int a(CharSequence charSequence, int i2) {
        int i3 = i2 + 4;
        if (i3 < charSequence.length()) {
            ((StringBuilder) this.e).append((char) (r(charSequence, i2 + 3) + (r(charSequence, i2) << 12) + (r(charSequence, i2 + 1) << 8) + (r(charSequence, i2 + 2) << 4)));
            return i3;
        }
        this.b = i2;
        n();
        if (this.b + 4 < charSequence.length()) {
            return a(charSequence, this.b);
        }
        q(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void b(int i2, int i3) {
        ((StringBuilder) this.e).append(s(), i2, i3);
    }

    public abstract boolean c();

    public void d(int i2, String str) {
        if (s().length() - i2 < str.length()) {
            q(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (str.charAt(i3) != (s().charAt(i2 + i3) | ' ')) {
                q(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.b = str.length() + i2;
    }

    public abstract String e();

    public abstract byte f();

    public byte g(byte b) {
        byte bF = f();
        if (bF == b) {
            return bF;
        }
        String strZ = iw6.Z(b);
        int i2 = this.b;
        int i3 = i2 - 1;
        q(this, jl5.i("Expected ", strZ, ", but had '", (i2 == s().length() || i3 < 0) ? "EOF" : String.valueOf(s().charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public abstract void h(char c);

    public long i() {
        boolean z;
        boolean z2;
        double dPow;
        int iZ = z(D());
        int i2 = 0;
        if (iZ >= s().length() || iZ == -1) {
            q(this, "EOF", 0, null, 6);
            throw null;
        }
        if (s().charAt(iZ) == '\"') {
            iZ++;
            if (iZ == s().length()) {
                q(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i3 = iZ;
        int i4 = 0;
        boolean z3 = false;
        boolean z4 = false;
        long j = 0;
        long j2 = 0;
        while (true) {
            if (i3 == s().length()) {
                z = z;
                z2 = z3;
                break;
            }
            char cCharAt = s().charAt(i3);
            if ((cCharAt != 'e' && cCharAt != 'E') || z3) {
                z = z;
                if (cCharAt == '-' && z3) {
                    if (i3 == iZ) {
                        q(this, "Unexpected symbol '-' in numeric literal", i2, null, 6);
                        throw null;
                    }
                    i3++;
                    i4 = i2;
                } else if (cCharAt != '+' || !z3) {
                    z2 = z3;
                    if (cCharAt != '-') {
                        if (iw6.m(cCharAt) != 0) {
                            break;
                        }
                        i3++;
                        int i5 = cCharAt - '0';
                        if (i5 < 0 || i5 >= 10) {
                            q(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i2, null, 6);
                            throw null;
                        }
                        if (z2) {
                            j = (j * 10) + ((long) i5);
                            z3 = z2;
                        } else {
                            j2 = (j2 * 10) - ((long) i5);
                            if (j2 > 0) {
                                q(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                            z = z;
                            z3 = z2;
                            i2 = 0;
                        }
                    } else {
                        if (i3 != iZ) {
                            q(this, "Unexpected symbol '-' in numeric literal", i2, null, 6);
                            throw null;
                        }
                        i3++;
                        z = z;
                        z3 = z2;
                        z4 = true;
                    }
                } else {
                    if (i3 == iZ) {
                        q(this, "Unexpected symbol '+' in numeric literal", i2, null, 6);
                        throw null;
                    }
                    i3++;
                    z = z;
                    i4 = 1;
                }
            } else {
                if (i3 == iZ) {
                    q(this, "Unexpected symbol " + cCharAt + " in numeric literal", i2, null, 6);
                    throw null;
                }
                i3++;
                i4 = 1;
                z3 = true;
            }
        }
        boolean z5 = i3 != iZ;
        if (iZ == i3 || (z4 && iZ == i3 - 1)) {
            q(this, "Expected numeric literal", 0, null, 6);
            throw null;
        }
        if (z) {
            if (!z5) {
                q(this, "EOF", 0, null, 6);
                throw null;
            }
            if (s().charAt(i3) != '\"') {
                q(this, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            i3++;
        }
        this.b = i3;
        if (z2) {
            double d = j2;
            if (i4 == 0) {
                dPow = Math.pow(10.0d, -j);
            } else {
                if (i4 != 1) {
                    l2c.g();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                q(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                q(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j2 = (long) d2;
        }
        if (z4) {
            return j2;
        }
        if (j2 != Long.MIN_VALUE) {
            return -j2;
        }
        q(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public String j() {
        String str = (String) this.d;
        if (str == null) {
            return e();
        }
        str.getClass();
        this.d = null;
        return str;
    }

    public String k(CharSequence charSequence, int i2, int i3) {
        String string;
        StringBuilder sb = (StringBuilder) this.e;
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i3);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                b(i2, i3);
                int iZ = z(i3 + 1);
                if (iZ == -1) {
                    q(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iA = iZ + 1;
                char cCharAt2 = s().charAt(iZ);
                if (cCharAt2 == 'u') {
                    iA = a(s(), iA);
                } else {
                    char c = cCharAt2 < 'u' ? h51.a[cCharAt2] : (char) 0;
                    if (c == 0) {
                        q(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    sb.append(c);
                }
                i2 = z(iA);
                if (i2 == -1) {
                    q(this, "Unexpected EOF", i2, null, 4);
                    throw null;
                }
            } else {
                i3++;
                if (i3 >= charSequence.length()) {
                    b(i2, i3);
                    i2 = z(i3);
                    if (i2 == -1) {
                        q(this, "Unexpected EOF", i2, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i3);
            }
            i3 = i2;
            z = true;
            cCharAt = charSequence.charAt(i3);
        }
        if (z) {
            b(i2, i3);
            string = sb.toString();
            sb.setLength(0);
        } else {
            string = E(i2, i3);
        }
        this.b = i3 + 1;
        return string;
    }

    public String l() {
        String strE;
        StringBuilder sb = (StringBuilder) this.e;
        String str = (String) this.d;
        if (str != null) {
            str.getClass();
            this.d = null;
            return str;
        }
        int iD = D();
        if (iD >= s().length() || iD == -1) {
            q(this, "EOF", iD, null, 4);
            throw null;
        }
        byte bM = iw6.m(s().charAt(iD));
        if (bM == 1) {
            return j();
        }
        if (bM != 0) {
            q(this, "Expected beginning of the string, but got " + s().charAt(iD), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (iw6.m(s().charAt(iD)) == 0) {
            iD++;
            if (iD >= s().length()) {
                b(this.b, iD);
                int iZ = z(iD);
                if (iZ == -1) {
                    this.b = iD;
                    b(0, 0);
                    String string = sb.toString();
                    sb.setLength(0);
                    return string;
                }
                iD = iZ;
                z = true;
            }
        }
        int i2 = this.b;
        if (z) {
            b(i2, iD);
            String string2 = sb.toString();
            sb.setLength(0);
            strE = string2;
        } else {
            strE = E(i2, iD);
        }
        this.b = iD;
        return strE;
    }

    public String m() {
        String strL = l();
        if (!Intrinsics.b(strL, "null") || s().charAt(this.b - 1) == '\"') {
            return strL;
        }
        q(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public void o() {
        if (f() == 10) {
            return;
        }
        q(this, "Expected EOF after parsing, but had " + s().charAt(this.b - 1) + " instead", 0, null, 6);
        throw null;
    }

    public void p(int i2, String str, String str2) {
        str2.getClass();
        String strConcat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder sbS = ij6.s(str, " at path: ");
        sbS.append(((wj1) this.c).i());
        sbS.append(strConcat);
        throw in7.g(sbS.toString(), s(), i2);
    }

    public int r(CharSequence charSequence, int i2) {
        char cCharAt = charSequence.charAt(i2);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        q(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public abstract CharSequence s();

    public int t(di3 di3Var, sp3 sp3Var) {
        nl0 nl0Var = (nl0) this.d;
        while (true) {
            jl0 jl0Var = (jl0) this.e;
            bxb.n(jl0Var);
            long j = jl0Var.f;
            long j2 = jl0Var.g;
            long j3 = jl0Var.f3407h;
            if (j2 - j <= this.b) {
                this.e = null;
                nl0Var.c();
                return A(di3Var, j, sp3Var);
            }
            long position = j3 - di3Var.getPosition();
            if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                return A(di3Var, j3, sp3Var);
            }
            di3Var.skipFully((int) position);
            di3Var.resetPeekPosition();
            ml0 ml0VarD = nl0Var.d(di3Var, jl0Var.b);
            int i2 = ml0VarD.a;
            long j4 = ml0VarD.b;
            long j5 = ml0VarD.c;
            if (i2 == -3) {
                this.e = null;
                nl0Var.c();
                return A(di3Var, j3, sp3Var);
            }
            if (i2 == -2) {
                jl0Var.d = j4;
                jl0Var.f = j5;
                jl0Var.f3407h = jl0.a(jl0Var.b, j4, jl0Var.e, j5, jl0Var.g, jl0Var.c);
            } else {
                if (i2 != -1) {
                    if (i2 != 0) {
                        j2b.h("Invalid case");
                        return 0;
                    }
                    long position2 = j5 - di3Var.getPosition();
                    if (position2 >= 0 && position2 <= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        di3Var.skipFully((int) position2);
                    }
                    this.e = null;
                    nl0Var.c();
                    return A(di3Var, j5, sp3Var);
                }
                jl0Var.e = j4;
                jl0Var.g = j5;
                jl0Var.f3407h = jl0.a(jl0Var.b, jl0Var.d, j4, jl0Var.f, j5, jl0Var.c);
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append((Object) s());
                sb.append("', currentPosition=");
                return v10.g(sb, this.b, ')');
            default:
                return super.toString();
        }
    }

    public int u(ei3 ei3Var, sp3 sp3Var) {
        ol0 ol0Var = (ol0) this.d;
        while (true) {
            jl0 jl0Var = (jl0) this.e;
            jna.i(jl0Var);
            long j = jl0Var.f;
            long j2 = jl0Var.g;
            long j3 = jl0Var.f3407h;
            if (j2 - j <= this.b) {
                this.e = null;
                ol0Var.c();
                return B(ei3Var, j, sp3Var);
            }
            long position = j3 - ei3Var.getPosition();
            if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                return B(ei3Var, j3, sp3Var);
            }
            ei3Var.skipFully((int) position);
            ei3Var.resetPeekPosition();
            ml0 ml0VarB = ol0Var.b(ei3Var, jl0Var.b);
            int i2 = ml0VarB.a;
            long j4 = ml0VarB.b;
            long j5 = ml0VarB.c;
            if (i2 == -3) {
                this.e = null;
                ol0Var.c();
                return B(ei3Var, j3, sp3Var);
            }
            if (i2 == -2) {
                jl0Var.d = j4;
                jl0Var.f = j5;
                jl0Var.f3407h = jl0.b(jl0Var.b, j4, jl0Var.e, j5, jl0Var.g, jl0Var.c);
            } else {
                if (i2 != -1) {
                    if (i2 != 0) {
                        j2b.h("Invalid case");
                        return 0;
                    }
                    long position2 = j5 - ei3Var.getPosition();
                    if (position2 >= 0 && position2 <= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        ei3Var.skipFully((int) position2);
                    }
                    this.e = null;
                    ol0Var.c();
                    return B(ei3Var, j5, sp3Var);
                }
                jl0Var.e = j4;
                jl0Var.g = j5;
                jl0Var.f3407h = jl0.b(jl0Var.b, jl0Var.d, j4, jl0Var.f, j5, jl0Var.c);
            }
        }
    }

    public abstract String w(String str, boolean z);

    public byte x() {
        CharSequence charSequenceS = s();
        int i2 = this.b;
        while (true) {
            int iZ = z(i2);
            if (iZ == -1) {
                this.b = iZ;
                return (byte) 10;
            }
            char cCharAt = charSequenceS.charAt(iZ);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.b = iZ;
                return iw6.m(cCharAt);
            }
            i2 = iZ + 1;
        }
    }

    public String y(boolean z) {
        String strJ;
        byte bX = x();
        if (z) {
            if (bX != 1 && bX != 0) {
                return null;
            }
            strJ = l();
        } else {
            if (bX != 1) {
                return null;
            }
            strJ = j();
        }
        this.d = strJ;
        return strJ;
    }

    public abstract int z(int i2);

    public void n() {
    }

    public b1(kl0 kl0Var, nl0 nl0Var, long j, long j2, long j3, long j4, long j5, int i2) {
        this.d = nl0Var;
        this.b = i2;
        this.c = new hl0(kl0Var, j, j2, j3, j4, j5);
    }

    public b1(ll0 ll0Var, ol0 ol0Var, long j, long j2, long j3, long j4, long j5, int i2) {
        this.d = ol0Var;
        this.b = i2;
        this.c = new il0(ll0Var, j, j2, j3, j4, j5);
    }
}

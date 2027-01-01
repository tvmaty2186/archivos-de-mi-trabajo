package defpackage;

import java.nio.charset.CharacterCodingException;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class dn8 extends b1 {
    public final iy4 f;
    public final char[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2634h = 128;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dy f2635i;

    public dn8(iy4 iy4Var, char[] cArr) throws CharacterCodingException {
        this.f = iy4Var;
        this.g = cArr;
        this.f2635i = new dy(cArr);
        H(0);
    }

    @Override // defpackage.b1
    public int D() throws CharacterCodingException {
        int iZ;
        char c;
        int i2 = this.b;
        while (true) {
            iZ = z(i2);
            if (iZ == -1 || !((c = this.f2635i.a[iZ]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i2 = iZ + 1;
        }
        this.b = iZ;
        return iZ;
    }

    @Override // defpackage.b1
    public final String E(int i2, int i3) {
        dy dyVar = this.f2635i;
        return d.k(dyVar.a, i2, Math.min(i3, dyVar.b));
    }

    public final void H(int i2) throws CharacterCodingException {
        dy dyVar = this.f2635i;
        char[] cArr = dyVar.a;
        if (i2 != 0) {
            int i3 = this.b;
            System.arraycopy(cArr, i3, cArr, 0, (i3 + i2) - i3);
        }
        int i4 = dyVar.b;
        while (i2 != i4) {
            iy4 iy4Var = this.f;
            iy4Var.getClass();
            int iA = ((u51) iy4Var.a).a(cArr, i2, i4 - i2);
            if (iA == -1) {
                dyVar.b = Math.min(dyVar.a.length, i2);
                this.f2634h = -1;
                break;
            }
            i2 += iA;
        }
        this.b = 0;
    }

    public final void I() {
        a51 a51Var = a51.c;
        a51Var.getClass();
        char[] cArr = this.g;
        cArr.getClass();
        if (cArr.length == 16384) {
            a51Var.f(cArr);
            return;
        }
        throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + cArr.length).toString());
    }

    @Override // defpackage.b1
    public final void b(int i2, int i3) {
        ((StringBuilder) this.e).append(this.f2635i.a, i2, i3 - i2);
    }

    @Override // defpackage.b1
    public boolean c() throws CharacterCodingException {
        n();
        int i2 = this.b;
        while (true) {
            int iZ = z(i2);
            if (iZ == -1) {
                this.b = iZ;
                return false;
            }
            char c = this.f2635i.a[iZ];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.b = iZ;
                return b1.v(c);
            }
            i2 = iZ + 1;
        }
    }

    @Override // defpackage.b1
    public final String e() throws CharacterCodingException {
        h('\"');
        int i2 = this.b;
        dy dyVar = this.f2635i;
        int i3 = dyVar.b;
        char[] cArr = dyVar.a;
        int i4 = i2;
        while (true) {
            if (i4 >= i3) {
                i4 = -1;
                break;
            }
            if (cArr[i4] == '\"') {
                break;
            }
            i4++;
        }
        if (i4 == -1) {
            int iZ = z(i2);
            int i5 = this.b;
            if (iZ != -1) {
                return k(dyVar, i5, iZ);
            }
            int i6 = i5 - 1;
            b1.q(this, yz0.h("Expected quotation mark '\"', but had '", (i5 == dyVar.b || i6 < 0) ? "EOF" : String.valueOf(dyVar.a[i6]), "' instead"), i6, null, 4);
            throw null;
        }
        for (int i7 = i2; i7 < i4; i7++) {
            if (cArr[i7] == '\\') {
                return k(dyVar, this.b, i7);
            }
        }
        this.b = i4 + 1;
        return d.k(cArr, i2, Math.min(i4, dyVar.b));
    }

    @Override // defpackage.b1
    public byte f() throws CharacterCodingException {
        n();
        int i2 = this.b;
        while (true) {
            int iZ = z(i2);
            if (iZ == -1) {
                this.b = iZ;
                return (byte) 10;
            }
            int i3 = iZ + 1;
            byte bM = iw6.m(this.f2635i.a[iZ]);
            if (bM != 3) {
                this.b = i3;
                return bM;
            }
            i2 = i3;
        }
    }

    @Override // defpackage.b1
    public void h(char c) throws CharacterCodingException {
        n();
        int i2 = this.b;
        while (true) {
            int iZ = z(i2);
            if (iZ == -1) {
                this.b = iZ;
                G(c);
                throw null;
            }
            int i3 = iZ + 1;
            char c2 = this.f2635i.a[iZ];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.b = i3;
                if (c2 == c) {
                    return;
                }
                G(c);
                throw null;
            }
            i2 = i3;
        }
    }

    @Override // defpackage.b1
    public final void n() throws CharacterCodingException {
        int i2 = this.f2635i.b - this.b;
        if (i2 > this.f2634h) {
            return;
        }
        H(i2);
    }

    @Override // defpackage.b1
    public final CharSequence s() {
        return this.f2635i;
    }

    @Override // defpackage.b1
    public final String w(String str, boolean z) {
        str.getClass();
        return null;
    }

    @Override // defpackage.b1
    public final int z(int i2) throws CharacterCodingException {
        dy dyVar = this.f2635i;
        if (i2 < dyVar.b) {
            return i2;
        }
        this.b = i2;
        n();
        return (this.b != 0 || dyVar.length() == 0) ? -1 : 0;
    }
}

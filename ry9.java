package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class ry9 extends b1 {
    public final String f;

    public ry9(String str) {
        str.getClass();
        this.f = str;
    }

    @Override // defpackage.b1
    public int D() {
        char cCharAt;
        int i2 = this.b;
        if (i2 == -1) {
            return i2;
        }
        while (true) {
            String str = this.f;
            if (i2 >= str.length() || !((cCharAt = str.charAt(i2)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i2++;
        }
        this.b = i2;
        return i2;
    }

    @Override // defpackage.b1
    public boolean c() {
        int i2 = this.b;
        if (i2 == -1) {
            return false;
        }
        while (true) {
            String str = this.f;
            if (i2 >= str.length()) {
                this.b = i2;
                return false;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                return b1.v(cCharAt);
            }
            i2++;
        }
    }

    @Override // defpackage.b1
    public final String e() {
        h('\"');
        int i2 = this.b;
        String str = this.f;
        int iS = StringsKt.S(str, '\"', i2, 4);
        if (iS == -1) {
            l();
            int i3 = this.b;
            b1.q(this, yz0.h("Expected quotation mark '\"', but had '", (i3 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3)), "' instead"), i3, null, 4);
            throw null;
        }
        for (int i4 = i2; i4 < iS; i4++) {
            if (str.charAt(i4) == '\\') {
                return k(str, this.b, i4);
            }
        }
        this.b = iS + 1;
        return str.substring(i2, iS);
    }

    @Override // defpackage.b1
    public byte f() {
        String str;
        int i2 = this.b;
        while (true) {
            str = this.f;
            if (i2 == -1 || i2 >= str.length()) {
                break;
            }
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i3;
                return iw6.m(cCharAt);
            }
            i2 = i3;
        }
        this.b = str.length();
        return (byte) 10;
    }

    @Override // defpackage.b1
    public void h(char c) {
        int i2 = this.b;
        if (i2 == -1) {
            G(c);
            throw null;
        }
        while (true) {
            String str = this.f;
            if (i2 >= str.length()) {
                this.b = -1;
                G(c);
                throw null;
            }
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i3;
                if (cCharAt == c) {
                    return;
                }
                G(c);
                throw null;
            }
            i2 = i3;
        }
    }

    @Override // defpackage.b1
    public final CharSequence s() {
        return this.f;
    }

    @Override // defpackage.b1
    public final String w(String str, boolean z) {
        str.getClass();
        int i2 = this.b;
        try {
            if (f() == 6 && Intrinsics.b(y(z), str)) {
                this.d = null;
                if (f() == 5) {
                    return y(z);
                }
            }
            return null;
        } finally {
            this.b = i2;
            this.d = null;
        }
    }

    @Override // defpackage.b1
    public final int z(int i2) {
        if (i2 < this.f.length()) {
            return i2;
        }
        return -1;
    }
}

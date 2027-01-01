package j$.time.format;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements e {
    public final e a;
    public final int b;
    public final char c;

    public k(e eVar, int i2, char c) {
        this.a = eVar;
        this.b = i2;
        this.c = c;
    }

    @Override // j$.time.format.e
    public final int D(v vVar, CharSequence charSequence, int i2) {
        boolean z = vVar.c;
        if (i2 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == charSequence.length()) {
            return ~i2;
        }
        int length = this.b + i2;
        if (length > charSequence.length()) {
            if (z) {
                return ~i2;
            }
            length = charSequence.length();
        }
        int i3 = i2;
        while (i3 < length && vVar.a(charSequence.charAt(i3), this.c)) {
            i3++;
        }
        int iD = this.a.D(vVar, charSequence.subSequence(0, length), i3);
        return (iD == length || !z) ? iD : ~(i2 + i3);
    }

    @Override // j$.time.format.e
    public final boolean t(y yVar, StringBuilder sb) {
        int length = sb.length();
        if (!this.a.t(yVar, sb)) {
            return false;
        }
        int length2 = sb.length() - length;
        int i2 = this.b;
        if (length2 <= i2) {
            for (int i3 = 0; i3 < i2 - length2; i3++) {
                sb.insert(length, this.c);
            }
            return true;
        }
        throw new j$.time.c("Cannot print as output of " + length2 + " characters exceeds pad width of " + i2);
    }

    public final String toString() {
        String str;
        char c = this.c;
        if (c == ' ') {
            str = ")";
        } else {
            str = ",'" + c + "')";
        }
        return "Pad(" + this.a + "," + this.b + str;
    }
}

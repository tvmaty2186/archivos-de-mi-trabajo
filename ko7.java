package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ko7 extends ho7 {
    public final String b;

    public ko7(String str) {
        this.b = str;
    }

    @Override // defpackage.ho7
    public final int a(int i2) {
        return this.b.length();
    }

    @Override // defpackage.ho7
    public final String[] b() {
        return new String[]{this.b};
    }

    @Override // defpackage.ho7
    public final int d(int i2, String str) {
        String str2 = this.b;
        int length = str2.length();
        return (!str.regionMatches(true, i2, str2, 0, length) || c(length, i2, str)) ? ~i2 : i2 + length;
    }

    @Override // defpackage.ho7
    public final void e(StringBuffer stringBuffer, int i2) {
        stringBuffer.append(this.b);
    }

    @Override // defpackage.ho7
    public final int f(int i2, String str) {
        String str2 = this.b;
        int length = str2.length();
        int length2 = str.length();
        int i3 = i2;
        while (i3 < length2) {
            String str3 = str;
            if (str3.regionMatches(true, i3, str2, 0, length) && !c(length, i3, str3)) {
                return i3;
            }
            switch (str3.charAt(i3)) {
                case '+':
                case ',':
                case '-':
                case '.':
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    i3++;
                    str = str3;
                    break;
            }
            return ~i2;
        }
        return ~i2;
    }
}

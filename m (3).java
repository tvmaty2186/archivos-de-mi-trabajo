package j$.time.format;

import java.text.ParsePosition;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public class m {
    public String a;
    public String b;
    public final char c;
    public m d;
    public m e;

    public m(String str, String str2, m mVar) {
        this.a = str;
        this.b = str2;
        this.d = mVar;
        if (str.isEmpty()) {
            this.c = (char) 65535;
        } else {
            this.c = this.a.charAt(0);
        }
    }

    public final boolean a(String str, String str2) {
        int i2 = 0;
        while (i2 < str.length() && i2 < this.a.length() && b(str.charAt(i2), this.a.charAt(i2))) {
            i2++;
        }
        if (i2 != this.a.length()) {
            m mVarD = d(this.a.substring(i2), this.b, this.d);
            this.a = str.substring(0, i2);
            this.d = mVarD;
            if (i2 >= str.length()) {
                this.b = str2;
                return true;
            }
            this.d.e = d(str.substring(i2), str2, null);
            this.b = null;
            return true;
        }
        if (i2 >= str.length()) {
            this.b = str2;
            return true;
        }
        String strSubstring = str.substring(i2);
        for (m mVar = this.d; mVar != null; mVar = mVar.e) {
            if (b(mVar.c, strSubstring.charAt(0))) {
                return mVar.a(strSubstring, str2);
            }
        }
        m mVarD2 = d(strSubstring, str2, null);
        mVarD2.e = this.d;
        this.d = mVarD2;
        return true;
    }

    public boolean b(char c, char c2) {
        return c == c2;
    }

    public final String c(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!e(charSequence, index, length)) {
            return null;
        }
        int length2 = this.a.length() + index;
        m mVar = this.d;
        if (mVar != null && length2 != length) {
            do {
                if (b(mVar.c, charSequence.charAt(length2))) {
                    parsePosition.setIndex(length2);
                    String strC = mVar.c(charSequence, parsePosition);
                    if (strC == null) {
                        break;
                    }
                    return strC;
                }
                mVar = mVar.e;
            } while (mVar != null);
        }
        parsePosition.setIndex(length2);
        return this.b;
    }

    public m d(String str, String str2, m mVar) {
        return new m(str, str2, mVar);
    }

    public boolean e(CharSequence charSequence, int i2, int i3) {
        boolean z = charSequence instanceof String;
        String str = this.a;
        if (z) {
            return ((String) charSequence).startsWith(str, i2);
        }
        int length = str.length();
        if (length > i3 - i2) {
            return false;
        }
        int i4 = 0;
        while (true) {
            int i5 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i6 = i4 + 1;
            int i7 = i2 + 1;
            if (!b(this.a.charAt(i4), charSequence.charAt(i2))) {
                return false;
            }
            i2 = i7;
            length = i5;
            i4 = i6;
        }
    }
}

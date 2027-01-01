package kotlin.text;

import defpackage.e1;
import defpackage.gha;
import defpackage.i1;
import defpackage.ij6;
import defpackage.kd4;
import defpackage.py9;
import defpackage.qub;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class d extends StringsKt__StringNumberConversionsKt {
    public static String k(char[] cArr, int i2, int i3) {
        e1 e1Var = i1.Companion;
        int length = cArr.length;
        e1Var.getClass();
        e1.a(i2, i3, length);
        return new String(cArr, i2, i3 - i2);
    }

    public static String l(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, Charsets.UTF_8);
    }

    public static String m(int i2, byte[] bArr) {
        bArr.getClass();
        e1 e1Var = i1.Companion;
        int length = bArr.length;
        e1Var.getClass();
        e1.a(0, i2, length);
        return new String(bArr, 0, i2, Charsets.UTF_8);
    }

    public static byte[] n(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return bytes;
    }

    public static boolean o(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    public static boolean q(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static void r(py9 py9Var) {
        py9Var.getClass();
        String.CASE_INSENSITIVE_ORDER.getClass();
    }

    public static boolean s(String str, int i2, String str2, int i3, int i4, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i2, str2, i3, i4) : str.regionMatches(z, i2, str2, i3, i4);
    }

    public static String t(int i2, String str) {
        if (i2 < 0) {
            gha.i(ij6.o("Count 'n' must be non-negative, but was ", i2, '.'));
            return null;
        }
        if (i2 == 0) {
            return "";
        }
        int i3 = 1;
        if (i2 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb = new StringBuilder(str.length() * i2);
            if (1 <= i2) {
                while (true) {
                    sb.append((CharSequence) str);
                    if (i3 == i2) {
                        break;
                    }
                    i3++;
                }
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = cCharAt;
        }
        return new String(cArr);
    }

    public static String u(String str, String str2, String str3, boolean z) {
        qub.D(str, str2, str3);
        int i2 = 0;
        int iZ = StringsKt__StringsKt.z(0, str, str2, z);
        if (iZ < 0) {
            return str;
        }
        int length = str2.length();
        int i3 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            kd4.p();
            return null;
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i2, iZ);
            sb.append(str3);
            i2 = iZ + length;
            if (iZ >= str.length()) {
                break;
            }
            iZ = StringsKt__StringsKt.z(iZ + i3, str, str2, z);
        } while (iZ > 0);
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    public static String v(String str, char c, char c2) {
        str.getClass();
        String strReplace = str.replace(c, c2);
        strReplace.getClass();
        return strReplace;
    }

    public static boolean x(int i2, String str, String str2, boolean z) {
        str.getClass();
        return !z ? str.startsWith(str2, i2) : s(str, i2, str2, 0, str2.length(), z);
    }

    public static boolean y(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : s(str, 0, str2, 0, str2.length(), z);
    }
}

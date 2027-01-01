package kotlin.text;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.tapjoy.TJAdUnitConstants;
import defpackage.cja;
import defpackage.dd1;
import defpackage.ez9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.lt5;
import defpackage.mz;
import defpackage.oz;
import defpackage.te2;
import defpackage.ue2;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"yy9", "zy9", "az9", "bz9", "cz9", "dz9", "kotlin/text/c", "kotlin/text/StringsKt__StringNumberConversionsKt", "kotlin/text/d", "kotlin/text/StringsKt__StringsKt", "kotlin/text/h", "ez9"}, d2 = {}, k = 4, mv = {2, 3, 0}, xi = 49)
public final class StringsKt extends ez9 {
    private StringsKt() {
    }

    public static String A0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i2 = length - 1;
            if (!oz.s(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i2 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i2;
        }
        return charSequenceSubSequence.toString();
    }

    public static boolean M(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (T(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (StringsKt__StringsKt.A(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean N(CharSequence charSequence, char c) {
        charSequence.getClass();
        return S(charSequence, c, 0, 2) >= 0;
    }

    public static boolean P(CharSequence charSequence, String str) {
        charSequence.getClass();
        return charSequence instanceof String ? d.o((String) charSequence, str, false) : StringsKt__StringsKt.D(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean Q(String str, char c) {
        str.getClass();
        return str.length() > 0 && a.a(str.charAt(str.length() - 1), c, false);
    }

    public static int R(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static int S(CharSequence charSequence, char c, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? StringsKt__StringsKt.B(charSequence, new char[]{c}, i2, false) : ((String) charSequence).indexOf(c, i2);
    }

    public static /* synthetic */ int T(CharSequence charSequence, String str, int i2, boolean z, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return StringsKt__StringsKt.z(i2, charSequence, str, z);
    }

    public static boolean V(CharSequence charSequence) {
        charSequence.getClass();
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (!CharsKt.b(charSequence.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static int W(int i2, String str, String str2) {
        int iR = (i2 & 2) != 0 ? R(str) : 0;
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, iR);
    }

    public static int X(CharSequence charSequence, char c, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = R(charSequence);
        }
        charSequence.getClass();
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i2);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(oz.I(cArr), i2);
        }
        int length = charSequence.length() - 1;
        if (i2 > length) {
            i2 = length;
        }
        while (-1 < i2) {
            if (a.a(cArr[0], charSequence.charAt(i2), false)) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static lt5 Y(CharSequence charSequence) {
        charSequence.getClass();
        return new lt5(charSequence, 1);
    }

    public static String Z(String str, int i2, char c) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i2 < 0) {
            zg0.p(ij6.k(i2, "Desired length ", " is less than zero."));
            return null;
        }
        if (i2 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i2);
            int length = i2 - str.length();
            int i3 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(c);
                    if (i3 == length) {
                        break;
                    }
                    i3++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static String a0(String str, String str2) {
        str.getClass();
        str2.getClass();
        return h0(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static String b0(String str, String str2) {
        str.getClass();
        return P(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static String c0(String str) {
        str.getClass();
        return (str.length() >= 2 && h0(str, "\"", false) && P(str, "\"")) ? jl5.d(1, 1, str) : str;
    }

    public static List d0(CharSequence charSequence, final char[] cArr, int i2) {
        int i3 = 2;
        int i4 = (i2 & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        if (cArr.length == 1) {
            return StringsKt__StringsKt.F(i4, charSequence, String.valueOf(cArr[0]), false);
        }
        StringsKt__StringsKt.E(i4);
        mz mzVar = new mz(new ue2(charSequence, i4, new Function2() { // from class: kotlin.text.e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence2.getClass();
                int iB = StringsKt__StringsKt.B(charSequence2, cArr, iIntValue, false);
                if (iB < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iB), 1);
            }
        }), i3);
        ArrayList arrayList = new ArrayList(dd1.o(mzVar, 10));
        Iterator it = mzVar.iterator();
        while (true) {
            te2 te2Var = (te2) it;
            if (!te2Var.hasNext()) {
                return arrayList;
            }
            arrayList.add(StringsKt__StringsKt.G(charSequence, (IntRange) te2Var.next()));
        }
    }

    public static cja f0(final String str, String[] strArr) {
        str.getClass();
        return kotlin.sequences.a.j(StringsKt__StringsKt.C(str, strArr, false, 0), new Function1() { // from class: kotlin.text.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                IntRange intRange = (IntRange) obj;
                intRange.getClass();
                return StringsKt__StringsKt.G(str, intRange);
            }
        });
    }

    public static boolean g0(int i2, String str) {
        return StringsKt__StringsKt.D(str, i2, "boundary=", 0, 9, true);
    }

    public static boolean h0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? d.y((String) charSequence, (String) charSequence2, false) : StringsKt__StringsKt.D(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static boolean i0(String str, char c) {
        str.getClass();
        return str.length() > 0 && a.a(str.charAt(0), c, false);
    }

    public static String j0(char c, String str, String str2) {
        int iS = S(str, c, 0, 6);
        return iS == -1 ? str2 : str.substring(iS + 1, str.length());
    }

    public static String k0(String str, String str2, String str3) {
        str.getClass();
        int iT = T(str, str2, 0, false, 6);
        return iT == -1 ? str3 : str.substring(str2.length() + iT, str.length());
    }

    public static String n0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iX = X(str, c, 0, 6);
        return iX == -1 ? str2 : str.substring(iX + 1, str.length());
    }

    public static String p0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iW = W(6, str, str2);
        return iW == -1 ? str : str.substring(str2.length() + iW, str.length());
    }

    public static String q0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iS = S(str, c, 0, 6);
        return iS == -1 ? str2 : str.substring(0, iS);
    }

    public static String s0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iT = T(str, str2, 0, false, 6);
        return iT == -1 ? str : str.substring(0, iT);
    }

    public static String t0(String str, char c) {
        str.getClass();
        str.getClass();
        int iX = X(str, c, 0, 6);
        return iX == -1 ? str : str.substring(0, iX);
    }

    public static String u0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iW = W(6, str, str2);
        return iW == -1 ? str : str.substring(0, iW);
    }

    public static Boolean v0(String str) {
        str.getClass();
        if (Intrinsics.b(str, "true")) {
            return Boolean.TRUE;
        }
        if (Intrinsics.b(str, TJAdUnitConstants.String.FALSE)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static Long w0(String str) {
        boolean z;
        str.getClass();
        CharsKt.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        int iC = Intrinsics.c(cCharAt, 48);
        long j = C.TIME_UNSET;
        if (iC < 0) {
            z = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
                i2 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i2 = 1;
            }
        } else {
            z = false;
        }
        long j2 = 0;
        long j3 = -256204778801521550L;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j2 < j3) {
                if (j3 != -256204778801521550L) {
                    return null;
                }
                j3 = j / 10;
                if (j2 < j3) {
                    return null;
                }
            }
            long j4 = j2 * 10;
            long j5 = iDigit;
            if (j4 < j + j5) {
                return null;
            }
            j2 = j4 - j5;
            i2++;
        }
        return z ? Long.valueOf(j2) : Long.valueOf(-j2);
    }

    public static CharSequence x0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean zB = CharsKt.b(charSequence.charAt(!z ? i2 : length));
            if (z) {
                if (!zB) {
                    break;
                }
                length--;
            } else if (zB) {
                i2++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i2, length + 1);
    }

    public static String y0(String str, char... cArr) {
        str.getClass();
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean zS = oz.s(cArr, str.charAt(!z ? i2 : length));
            if (z) {
                if (!zS) {
                    break;
                }
                length--;
            } else if (zS) {
                i2++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i2, length + 1).toString();
    }

    public static CharSequence z0(String str) {
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i2 = length - 1;
            if (!CharsKt.b(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i2 < 0) {
                return "";
            }
            length = i2;
        }
    }
}

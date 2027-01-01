package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class tr1 {
    public static int a(String str, int i2, int i3, boolean z) {
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static vr1 b(long j, vm4 vm4Var, String str) {
        long j2;
        String str2;
        vm4Var.getClass();
        str.getClass();
        int iDelimiterOffset$default = Util.delimiterOffset$default(str, ';', 0, 0, 6, (Object) null);
        int iDelimiterOffset$default2 = Util.delimiterOffset$default(str, '=', 0, iDelimiterOffset$default, 2, (Object) null);
        String strSubstring = null;
        if (iDelimiterOffset$default2 != iDelimiterOffset$default) {
            String strTrimSubstring$default = Util.trimSubstring$default(str, 0, iDelimiterOffset$default2, 1, null);
            if (strTrimSubstring$default.length() != 0 && Util.indexOfControlOrNonAscii(strTrimSubstring$default) == -1) {
                String strTrimSubstring = Util.trimSubstring(str, iDelimiterOffset$default2 + 1, iDelimiterOffset$default);
                if (Util.indexOfControlOrNonAscii(strTrimSubstring) == -1) {
                    int i2 = iDelimiterOffset$default + 1;
                    int length = str.length();
                    String str3 = null;
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = true;
                    long j3 = -1;
                    long jC = 253402300799999L;
                    while (true) {
                        if (i2 >= length) {
                            if (j3 == Long.MIN_VALUE) {
                                j2 = Long.MIN_VALUE;
                            } else if (j3 != -1) {
                                long j4 = j + (j3 <= 9223372036854775L ? j3 * 1000 : Long.MAX_VALUE);
                                j2 = (j4 < j || j4 > 253402300799999L) ? 253402300799999L : j4;
                            } else {
                                j2 = jC;
                            }
                            String str4 = vm4Var.d;
                            if (str3 == null) {
                                str2 = str4;
                            } else {
                                if (!Intrinsics.b(str4, str3) && (!d.o(str4, str3, false) || str4.charAt((str4.length() - str3.length()) - 1) != '.' || Util.canParseAsIpAddress(str4))) {
                                    return null;
                                }
                                str2 = str3;
                            }
                            if (str4.length() != str2.length() && PublicSuffixDatabase.INSTANCE.get().getEffectiveTldPlusOne(str2) == null) {
                                return null;
                            }
                            if (strSubstring == null || !d.y(strSubstring, "/", false)) {
                                String strB = vm4Var.b();
                                int iX = StringsKt.X(strB, '/', 0, 6);
                                strSubstring = iX != 0 ? strB.substring(0, iX) : "/";
                            }
                            return new vr1(strTrimSubstring$default, strTrimSubstring, j2, str2, strSubstring, z3, z, z2, z4);
                        }
                        int iDelimiterOffset = Util.delimiterOffset(str, ';', i2, length);
                        int iDelimiterOffset2 = Util.delimiterOffset(str, '=', i2, iDelimiterOffset);
                        String strTrimSubstring2 = Util.trimSubstring(str, i2, iDelimiterOffset2);
                        String strTrimSubstring3 = iDelimiterOffset2 < iDelimiterOffset ? Util.trimSubstring(str, iDelimiterOffset2 + 1, iDelimiterOffset) : "";
                        if (d.q(strTrimSubstring2, "expires", true)) {
                            try {
                                jC = c(strTrimSubstring3.length(), strTrimSubstring3);
                                z2 = true;
                            } catch (NumberFormatException | IllegalArgumentException unused) {
                            }
                        } else if (d.q(strTrimSubstring2, "max-age", true)) {
                            try {
                                j3 = Long.parseLong(strTrimSubstring3);
                                if (j3 <= 0) {
                                    j3 = Long.MIN_VALUE;
                                }
                            } catch (NumberFormatException e) {
                                try {
                                    if (!new Regex("-?\\d+").matches(strTrimSubstring3)) {
                                        throw e;
                                    }
                                    j3 = d.y(strTrimSubstring3, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                } catch (NumberFormatException | IllegalArgumentException unused2) {
                                    continue;
                                }
                            }
                            z2 = true;
                        } else if (d.q(strTrimSubstring2, "domain", true)) {
                            if (d.o(strTrimSubstring3, ".", false)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            String canonicalHost = HostnamesKt.toCanonicalHost(StringsKt.a0(strTrimSubstring3, "."));
                            if (canonicalHost == null) {
                                throw new IllegalArgumentException();
                            }
                            str3 = canonicalHost;
                            z4 = false;
                        } else if (d.q(strTrimSubstring2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH, true)) {
                            strSubstring = strTrimSubstring3;
                        } else if (d.q(strTrimSubstring2, "secure", true)) {
                            z3 = true;
                        } else if (d.q(strTrimSubstring2, "httponly", true)) {
                            z = true;
                        }
                        i2 = iDelimiterOffset + 1;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0094  */
    public static long c(int i2, String str) {
        int iA = a(str, 0, i2, false);
        Matcher matcher = vr1.m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iT = -1;
        int i6 = -1;
        int i7 = -1;
        while (iA < i2) {
            int iA2 = a(str, iA + 1, i2, true);
            matcher.region(iA, iA2);
            if (i4 == -1 && matcher.usePattern(vr1.m).matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                i4 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                i6 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                i7 = Integer.parseInt(strGroup3);
            } else if (i5 == -1 && matcher.usePattern(vr1.l).matches()) {
                String strGroup4 = matcher.group(1);
                strGroup4.getClass();
                i5 = Integer.parseInt(strGroup4);
            } else if (iT == -1) {
                Pattern pattern = vr1.k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    strGroup5.getClass();
                    Locale locale = Locale.US;
                    String strJ = yz0.j(locale, strGroup5, locale);
                    String strPattern = pattern.pattern();
                    strPattern.getClass();
                    iT = StringsKt.T(strPattern, strJ, 0, false, 6) / 4;
                } else if (i3 != -1 && matcher.usePattern(vr1.j).matches()) {
                    String strGroup6 = matcher.group(1);
                    strGroup6.getClass();
                    i3 = Integer.parseInt(strGroup6);
                }
            } else if (i3 != -1) {
            }
            iA = a(str, iA2 + 1, i2, false);
        }
        if (70 <= i3 && i3 < 100) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 < 70) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            zg0.p("Failed requirement.");
            return 0L;
        }
        if (iT == -1) {
            zg0.p("Failed requirement.");
            return 0L;
        }
        if (1 > i5 || i5 >= 32) {
            zg0.p("Failed requirement.");
            return 0L;
        }
        if (i4 < 0 || i4 >= 24) {
            zg0.p("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || i6 >= 60) {
            zg0.p("Failed requirement.");
            return 0L;
        }
        if (i7 < 0 || i7 >= 60) {
            zg0.p("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.UTC);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, iT - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }
}

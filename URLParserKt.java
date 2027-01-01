package io.ktor.http;

import defpackage.dv9;
import defpackage.qpa;
import defpackage.yz0;
import defpackage.zg0;
import io.ktor.util.CharsetKt;
import io.ktor.util.TextKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class URLParserKt {
    public static final List a = a.b("");

    public static final int a(int i2, int i3, String str) {
        boolean z = false;
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z = true;
                } else if (cCharAt == ']') {
                    z = false;
                }
            } else if (!z) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static final URLBuilder b(URLBuilder uRLBuilder, String str) {
        uRLBuilder.getClass();
        str.getClass();
        if (StringsKt.V(str)) {
            return uRLBuilder;
        }
        try {
            c(uRLBuilder, str);
            return uRLBuilder;
        } catch (Throwable th) {
            throw new URLParserException(str, th);
        }
    }

    public static final void c(URLBuilder uRLBuilder, String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        int iIntValue;
        char c;
        uRLBuilder.getClass();
        str.getClass();
        int length = str.length();
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                i6 = -1;
                break;
            } else if (!CharsKt.b(str.charAt(i6))) {
                break;
            } else {
                i6++;
            }
        }
        int length2 = str.length() - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i7 = length2 - 1;
            if (!CharsKt.b(str.charAt(length2))) {
                break;
            }
            if (i7 < 0) {
                length2 = -1;
                break;
            }
            length2 = i7;
        }
        int i8 = length2 + 1;
        char cCharAt = str.charAt(i6);
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i2 = i6;
            i3 = i2;
        } else {
            i2 = i6;
            i3 = -1;
        }
        while (true) {
            if (i2 < i8) {
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 == ':') {
                    if (i3 == -1) {
                        i4 = i2 - i6;
                        break;
                    } else {
                        zg0.p(dv9.h("Illegal character in scheme at position ", i3));
                        return;
                    }
                }
                if (cCharAt2 != '#' && cCharAt2 != '/' && cCharAt2 != '?') {
                    if (i3 != -1 || ('a' <= cCharAt2 && cCharAt2 < '{')) {
                        c = '[';
                    } else {
                        c = '[';
                        if (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')) {
                            i3 = i2;
                        }
                    }
                    i2++;
                }
            }
            i4 = -1;
            break;
        }
        if (i4 > 0) {
            String strSubstring = str.substring(i6, i6 + i4);
            URLProtocol.INSTANCE.getClass();
            String strA = TextKt.a(strSubstring);
            URLProtocol uRLProtocol = (URLProtocol) URLProtocol.byName.get(strA);
            if (uRLProtocol == null) {
                uRLProtocol = new URLProtocol(strA, 0);
            }
            uRLBuilder.d = uRLProtocol;
            i6 += i4 + 1;
        }
        if (Intrinsics.b(uRLBuilder.c().getName(), "data")) {
            uRLBuilder.a = str.substring(i6, i8);
            return;
        }
        int i9 = 0;
        while (true) {
            i5 = i6 + i9;
            if (i5 >= i8 || str.charAt(i5) != '/') {
                break;
            } else {
                i9++;
            }
        }
        if (Intrinsics.b(uRLBuilder.c().getName(), "file")) {
            if (i9 == 1) {
                uRLBuilder.a = "";
                URLBuilderKt.d(uRLBuilder, str.substring(i5, i8));
                return;
            }
            if (i9 != 2) {
                if (i9 != 3) {
                    zg0.p("Invalid file url: ".concat(str));
                    return;
                } else {
                    uRLBuilder.a = "";
                    URLBuilderKt.d(uRLBuilder, "/".concat(str.substring(i5, i8)));
                    return;
                }
            }
            int iS = StringsKt.S(str, '/', i5, 4);
            if (iS == -1 || iS == i8) {
                uRLBuilder.a = str.substring(i5, i8);
                return;
            } else {
                uRLBuilder.a = str.substring(i5, iS);
                URLBuilderKt.d(uRLBuilder, str.substring(iS, i8));
                return;
            }
        }
        if (Intrinsics.b(uRLBuilder.c().getName(), "mailto")) {
            if (i9 != 0) {
                zg0.p("Failed requirement.");
                return;
            }
            int iT = StringsKt.T(str, "@", i5, false, 4);
            if (iT == -1) {
                zg0.p(yz0.h("Invalid mailto url: ", str, ", it should contain '@'."));
                return;
            }
            String strC = CodecsKt.c(str.substring(i5, iT));
            uRLBuilder.e = strC != null ? CodecsKt.e(strC, false) : null;
            uRLBuilder.a = str.substring(iT + 1, i8);
            return;
        }
        if (Intrinsics.b(uRLBuilder.c().getName(), "about")) {
            if (i9 == 0) {
                uRLBuilder.a = str.substring(i5, i8);
                return;
            } else {
                zg0.p("Failed requirement.");
                return;
            }
        }
        if (Intrinsics.b(uRLBuilder.c().getName(), "tel")) {
            if (i9 == 0) {
                uRLBuilder.a = str.substring(i5, i8);
                return;
            } else {
                zg0.p("Failed requirement.");
                return;
            }
        }
        if (i9 >= 2) {
            while (true) {
                int iB = StringsKt__StringsKt.B(str, CharsetKt.a("@/\\?#"), i5, false);
                Integer numValueOf = Integer.valueOf(iB);
                if (iB <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i8;
                if (iIntValue >= i8 || str.charAt(iIntValue) != '@') {
                    break;
                }
                int iA = a(i5, iIntValue, str);
                if (iA != -1) {
                    uRLBuilder.e = str.substring(i5, iA);
                    uRLBuilder.f = str.substring(iA + 1, iIntValue);
                } else {
                    uRLBuilder.e = str.substring(i5, iIntValue);
                }
                i5 = iIntValue + 1;
            }
            int iA2 = a(i5, iIntValue, str);
            Integer numValueOf2 = Integer.valueOf(iA2);
            if (iA2 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : iIntValue;
            uRLBuilder.a = str.substring(i5, iIntValue2);
            int i10 = iIntValue2 + 1;
            uRLBuilder.e(i10 < iIntValue ? Integer.parseInt(str.substring(i10, iIntValue)) : 0);
            i5 = iIntValue;
        }
        List list = a;
        if (i5 >= i8) {
            if (str.charAt(length2) != '/') {
                list = EmptyList.INSTANCE;
            }
            uRLBuilder.d(list);
            return;
        }
        uRLBuilder.d(i9 == 0 ? CollectionsKt.K(1, uRLBuilder.f3303h) : EmptyList.INSTANCE);
        int iB2 = StringsKt__StringsKt.B(str, CharsetKt.a("?#"), i5, false);
        Integer numValueOf3 = Integer.valueOf(iB2);
        if (iB2 <= 0) {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : i8;
        if (iIntValue3 > i5) {
            String strSubstring2 = str.substring(i5, iIntValue3);
            Collection collection = (uRLBuilder.f3303h.size() == 1 && ((CharSequence) CollectionsKt.P(uRLBuilder.f3303h)).length() == 0) ? EmptyList.INSTANCE : uRLBuilder.f3303h;
            List listD0 = strSubstring2.equals("/") ? list : StringsKt.d0(strSubstring2, new char[]{'/'}, 6);
            if (i9 != 1) {
                list = EmptyList.INSTANCE;
            }
            uRLBuilder.f3303h = CollectionsKt.b0(CollectionsKt.b0(listD0, list), collection);
            i5 = iIntValue3;
        }
        if (i5 < i8 && str.charAt(i5) == '?') {
            int i11 = i5 + 1;
            if (i11 == i8) {
                uRLBuilder.b = true;
                i5 = i8;
            } else {
                int iS2 = StringsKt.S(str, '#', i11, 4);
                Integer numValueOf4 = iS2 > 0 ? Integer.valueOf(iS2) : null;
                int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : i8;
                QueryKt.b(str.substring(i11, iIntValue4)).c(new qpa(uRLBuilder, 0));
                i5 = iIntValue4;
            }
        }
        if (i5 >= i8 || str.charAt(i5) != '#') {
            return;
        }
        uRLBuilder.g = str.substring(i5 + 1, i8);
    }
}

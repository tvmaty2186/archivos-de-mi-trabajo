package defpackage;

import com.applovin.shadow.okhttp3.HttpUrl;
import com.explorestack.protobuf.openrtb.LossReason;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class um4 {
    public String a;
    public String d;
    public final ArrayList f;
    public ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4303h;
    public String b = "";
    public String c = "";
    public int e = -1;

    public um4() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    public final void a(String str) {
        str.getClass();
        int i2 = 0;
        while (true) {
            int iDelimiterOffset = Util.delimiterOffset(str, "/\\", i2, str.length());
            um4 um4Var = this;
            String str2 = str;
            um4Var.f(str2, i2, iDelimiterOffset, iDelimiterOffset < str.length(), false);
            i2 = iDelimiterOffset + 1;
            if (i2 > str2.length()) {
                return;
            }
            this = um4Var;
            str = str2;
        }
    }

    public final vm4 b() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            j2b.h("scheme == null");
            return null;
        }
        String strP = xj6.p(0, 0, 7, this.b);
        String strP2 = xj6.p(0, 0, 7, this.c);
        String str2 = this.d;
        if (str2 == null) {
            j2b.h("host == null");
            return null;
        }
        int iC = c();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList3.add(xj6.p(0, 0, 7, (String) obj));
        }
        ArrayList arrayList4 = this.g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(dd1.o(arrayList4, 10));
            int size2 = arrayList4.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList4.get(i3);
                i3++;
                String str3 = (String) obj2;
                arrayList.add(str3 != null ? xj6.p(0, 0, 3, str3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.f4303h;
        return new vm4(str, strP, strP2, str2, iC, arrayList3, arrayList, str4 != null ? xj6.p(0, 0, 7, str4) : null, toString());
    }

    public final int c() {
        int i2 = this.e;
        if (i2 != -1) {
            return i2;
        }
        String str = this.a;
        str.getClass();
        if (Intrinsics.b(str, HttpHost.DEFAULT_SCHEME_NAME)) {
            return 80;
        }
        return Intrinsics.b(str, "https") ? 443 : -1;
    }

    public final void d(String str) {
        str.getClass();
        String canonicalHost = HostnamesKt.toCanonicalHost(xj6.p(0, 0, 7, str));
        if (canonicalHost != null) {
            this.d = canonicalHost;
        } else {
            zg0.p("unexpected host: ".concat(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    public final void e(vm4 vm4Var, String str) {
        int i2;
        int i3;
        char c;
        int iDelimiterOffset;
        String str2;
        ArrayList arrayList;
        int i4;
        int i5;
        ArrayList arrayList2;
        int i6;
        String str3;
        String str4;
        char cCharAt;
        um4 um4Var = this;
        String str5 = str;
        str5.getClass();
        int iIndexOfFirstNonAsciiWhitespace$default = Util.indexOfFirstNonAsciiWhitespace$default(str5, 0, 0, 3, null);
        int iIndexOfLastNonAsciiWhitespace$default = Util.indexOfLastNonAsciiWhitespace$default(str5, iIndexOfFirstNonAsciiWhitespace$default, 0, 2, null);
        int i7 = -1;
        if (iIndexOfLastNonAsciiWhitespace$default - iIndexOfFirstNonAsciiWhitespace$default >= 2) {
            char cCharAt2 = str5.charAt(iIndexOfFirstNonAsciiWhitespace$default);
            if ((Intrinsics.c(cCharAt2, 97) >= 0 && Intrinsics.c(cCharAt2, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE) <= 0) || (Intrinsics.c(cCharAt2, 65) >= 0 && Intrinsics.c(cCharAt2, 90) <= 0)) {
                i2 = iIndexOfFirstNonAsciiWhitespace$default + 1;
                while (true) {
                    if (i2 < iIndexOfLastNonAsciiWhitespace$default) {
                        char cCharAt3 = str5.charAt(i2);
                        if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                            if (cCharAt3 == ':') {
                                break;
                            } else {
                                break;
                            }
                        }
                        i2++;
                    }
                    i2 = -1;
                    break;
                }
            } else {
                i2 = -1;
                break;
            }
        } else {
            i2 = -1;
            break;
        }
        int i8 = 1;
        if (i2 != -1) {
            if (d.x(iIndexOfFirstNonAsciiWhitespace$default, str5, "https:", true)) {
                um4Var.a = "https";
                iIndexOfFirstNonAsciiWhitespace$default += 6;
            } else if (!d.x(iIndexOfFirstNonAsciiWhitespace$default, str5, "http:", true)) {
                kd4.d(39, str5.substring(0, i2), "Expected URL scheme 'http' or 'https' but was '");
                return;
            } else {
                um4Var.a = HttpHost.DEFAULT_SCHEME_NAME;
                iIndexOfFirstNonAsciiWhitespace$default += 5;
            }
        } else {
            if (vm4Var == null) {
                zg0.p("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str5.length() > 6 ? ez9.K(6, str5).concat("...") : str5));
                return;
            }
            um4Var.a = vm4Var.a;
        }
        int i9 = iIndexOfFirstNonAsciiWhitespace$default;
        int i10 = 0;
        while (true) {
            i3 = i8;
            c = '\\';
            if (i9 >= iIndexOfLastNonAsciiWhitespace$default || !((cCharAt = str5.charAt(i9)) == '\\' || cCharAt == '/')) {
                break;
            }
            i10++;
            i9++;
            i8 = i3;
        }
        char c2 = '?';
        ArrayList arrayList3 = um4Var.f;
        char c3 = '#';
        if (i10 >= 2 || vm4Var == null || !Intrinsics.b(vm4Var.a, um4Var.a)) {
            int i11 = iIndexOfFirstNonAsciiWhitespace$default + i10;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                iDelimiterOffset = Util.delimiterOffset(str5, "@/\\?#", i11, iIndexOfLastNonAsciiWhitespace$default);
                byte bCharAt = iDelimiterOffset != iIndexOfLastNonAsciiWhitespace$default ? str5.charAt(iDelimiterOffset) : (byte) -1;
                if (bCharAt == -1 || bCharAt == c3 || bCharAt == 47 || bCharAt == c || bCharAt == c2) {
                    break;
                }
                if (bCharAt != 64) {
                    c2 = '?';
                } else {
                    if (i12 == 0) {
                        int iDelimiterOffset2 = Util.delimiterOffset(str5, ':', i11, iDelimiterOffset);
                        arrayList2 = arrayList3;
                        String strE = xj6.e(str, i11, " \"':;<=>@[]^`{}|/\\?#", iDelimiterOffset2, PsExtractor.VIDEO_STREAM_MASK, true);
                        if (i13 != 0) {
                            strE = ij6.q(new StringBuilder(), um4Var.b, "%40", strE);
                        }
                        um4Var.b = strE;
                        if (iDelimiterOffset2 != iDelimiterOffset) {
                            int i14 = iDelimiterOffset2 + 1;
                            i6 = iDelimiterOffset;
                            um4Var.c = xj6.e(str, i14, " \"':;<=>@[]^`{}|/\\?#", i6, PsExtractor.VIDEO_STREAM_MASK, true);
                            i12 = i3;
                        } else {
                            i6 = iDelimiterOffset;
                        }
                        str3 = str;
                        i13 = i3;
                    } else {
                        arrayList2 = arrayList3;
                        i6 = iDelimiterOffset;
                        StringBuilder sb = new StringBuilder();
                        sb.append(um4Var.c);
                        sb.append("%40");
                        str3 = str;
                        sb.append(xj6.e(str3, i11, " \"':;<=>@[]^`{}|/\\?#", i6, PsExtractor.VIDEO_STREAM_MASK, true));
                        um4Var.c = sb.toString();
                    }
                    i11 = i6 + 1;
                    str5 = str3;
                    arrayList3 = arrayList2;
                    c2 = '?';
                    c3 = '#';
                    c = '\\';
                }
            }
            str2 = str5;
            int i15 = i11;
            arrayList = arrayList3;
            int i16 = i15;
            while (true) {
                if (i16 >= iDelimiterOffset) {
                    i4 = iDelimiterOffset;
                    break;
                }
                char cCharAt4 = str2.charAt(i16);
                if (cCharAt4 == '[') {
                    do {
                        i16++;
                        if (i16 >= iDelimiterOffset) {
                            break;
                        }
                    } while (str2.charAt(i16) != ']');
                } else if (cCharAt4 == ':') {
                    i4 = i16;
                    break;
                }
                i16++;
            }
            int i17 = i4 + 1;
            if (i17 < iDelimiterOffset) {
                um4Var.d = HostnamesKt.toCanonicalHost(xj6.p(i15, i4, 4, str2));
                try {
                    i5 = Integer.parseInt(xj6.e(str2, i17, "", iDelimiterOffset, 248, false));
                    if (i3 > i5 || i5 >= 65536) {
                        i5 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                um4Var.e = i5;
                if (i5 == -1) {
                    kd4.m(34, str2.substring(i17, iDelimiterOffset), "Invalid URL port: \"");
                    return;
                }
            } else {
                um4Var.d = HostnamesKt.toCanonicalHost(xj6.p(i15, i4, 4, str2));
                String str6 = um4Var.a;
                str6.getClass();
                if (str6.equals(HttpHost.DEFAULT_SCHEME_NAME)) {
                    i7 = 80;
                } else if (str6.equals("https")) {
                    i7 = 443;
                }
                um4Var.e = i7;
            }
            if (um4Var.d == null) {
                kd4.m(34, str2.substring(i15, i4), "Invalid URL host: \"");
                return;
            }
            iIndexOfFirstNonAsciiWhitespace$default = iDelimiterOffset;
        } else {
            um4Var.b = vm4Var.e();
            um4Var.c = vm4Var.a();
            um4Var.d = vm4Var.d;
            um4Var.e = vm4Var.e;
            arrayList3.clear();
            arrayList3.addAll(vm4Var.c());
            if (iIndexOfFirstNonAsciiWhitespace$default == iIndexOfLastNonAsciiWhitespace$default || str5.charAt(iIndexOfFirstNonAsciiWhitespace$default) == '#') {
                String strD = vm4Var.d();
                um4Var.g = strD != null ? xj6.t(xj6.e(strD, 0, HttpUrl.QUERY_ENCODE_SET, 0, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, true)) : null;
            }
            str2 = str5;
            arrayList = arrayList3;
        }
        int iDelimiterOffset3 = Util.delimiterOffset(str2, "?#", iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
        if (iIndexOfFirstNonAsciiWhitespace$default != iDelimiterOffset3) {
            char cCharAt5 = str2.charAt(iIndexOfFirstNonAsciiWhitespace$default);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                ArrayList arrayList4 = arrayList;
                arrayList4.clear();
                arrayList4.add("");
                iIndexOfFirstNonAsciiWhitespace$default++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            int i18 = iIndexOfFirstNonAsciiWhitespace$default;
            while (i18 < iDelimiterOffset3) {
                int iDelimiterOffset4 = Util.delimiterOffset(str2, "/\\", i18, iDelimiterOffset3);
                boolean z = iDelimiterOffset4 < iDelimiterOffset3;
                um4Var.f(str2, i18, iDelimiterOffset4, z, true);
                um4 um4Var2 = um4Var;
                i18 = z ? iDelimiterOffset4 + 1 : iDelimiterOffset4;
                um4Var = um4Var2;
            }
        }
        um4 um4Var3 = um4Var;
        if (iDelimiterOffset3 >= iIndexOfLastNonAsciiWhitespace$default || str2.charAt(iDelimiterOffset3) != '?') {
            str4 = str2;
        } else {
            int iDelimiterOffset5 = Util.delimiterOffset(str2, '#', iDelimiterOffset3, iIndexOfLastNonAsciiWhitespace$default);
            str4 = str2;
            um4Var3.g = xj6.t(xj6.e(str4, iDelimiterOffset3 + 1, HttpUrl.QUERY_ENCODE_SET, iDelimiterOffset5, 208, true));
            iDelimiterOffset3 = iDelimiterOffset5;
        }
        if (iDelimiterOffset3 >= iIndexOfLastNonAsciiWhitespace$default || str4.charAt(iDelimiterOffset3) != '#') {
            return;
        }
        um4Var3.f4303h = xj6.e(str4, iDelimiterOffset3 + 1, "", iIndexOfLastNonAsciiWhitespace$default, 176, true);
    }

    public final void f(String str, int i2, int i3, boolean z, boolean z2) {
        String strE = xj6.e(str, i2, HttpUrl.PATH_SEGMENT_ENCODE_SET, i3, PsExtractor.VIDEO_STREAM_MASK, z2);
        if (strE.equals(".") || strE.equalsIgnoreCase("%2e")) {
            return;
        }
        boolean zEquals = strE.equals("..");
        ArrayList arrayList = this.f;
        if (zEquals || strE.equalsIgnoreCase("%2e.") || strE.equalsIgnoreCase(".%2e") || strE.equalsIgnoreCase("%2e%2e")) {
            if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                arrayList.add("");
                return;
            } else {
                arrayList.set(arrayList.size() - 1, "");
                return;
            }
        }
        if (((CharSequence) yz0.e(1, arrayList)).length() == 0) {
            arrayList.set(arrayList.size() - 1, strE);
        } else {
            arrayList.add(strE);
        }
        if (z) {
            arrayList.add("");
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (StringsKt.N(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i2 = -1;
        if (this.e != -1 || this.a != null) {
            int iC = c();
            String str3 = this.a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iC);
            } else {
                if (str3.equals(HttpHost.DEFAULT_SCHEME_NAME)) {
                    i2 = 80;
                } else if (str3.equals("https")) {
                    i2 = 443;
                }
                if (iC != i2) {
                    sb.append(':');
                    sb.append(iC);
                }
            }
        }
        ArrayList arrayList = this.f;
        arrayList.getClass();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append('/');
            sb.append((String) arrayList.get(i3));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            arrayList2.getClass();
            xj6.u(arrayList2, sb);
        }
        if (this.f4303h != null) {
            sb.append('#');
            sb.append(this.f4303h);
        }
        return sb.toString();
    }
}

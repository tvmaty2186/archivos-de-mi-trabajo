package io.ktor.http;

import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.at0;
import defpackage.ij6;
import defpackage.jg8;
import defpackage.l2c;
import defpackage.oz;
import defpackage.qh1;
import defpackage.qn3;
import defpackage.r34;
import defpackage.t76;
import defpackage.yo0;
import defpackage.yr1;
import defpackage.zg0;
import io.ktor.util.Base64Kt;
import io.ktor.util.TextKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.core.StringsKt;
import java.io.EOFException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.a;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CookieKt {
    public static final Set a = oz.Q(new String[]{"max-age", "expires", "domain", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "secure", "httponly", "$x-enc"});
    public static final Regex b = new Regex("(^|;)\\s*([^;=\\{\\}\\s]+)\\s*(=\\s*(\"[^\"]*\"|[^;]*))?");
    public static final Set c = oz.Q(new Character[]{';', ',', '\"'});

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CookieEncoding.values().length];
            try {
                iArr[CookieEncoding.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CookieEncoding.DQUOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CookieEncoding.BASE64_ENCODING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CookieEncoding.URI_ENCODING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void a(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (CharsKt.b(cCharAt) || Intrinsics.c(cCharAt, 32) < 0 || c.contains(Character.valueOf(cCharAt))) {
                zg0.p("Cookie name is not valid: ".concat(str));
                return;
            }
        }
    }

    public static final String b(String str, CookieEncoding cookieEncoding) {
        str.getClass();
        cookieEncoding.getClass();
        int i2 = WhenMappings.$EnumSwitchMapping$0[cookieEncoding.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        return CodecsKt.e(str, true);
                    }
                    l2c.g();
                    return null;
                }
                int[] iArr = Base64Kt.a;
                at0 at0Var = new at0();
                StringsKt.c(at0Var, str);
                return Base64Kt.a(r34.C(at0Var, -1));
            }
            if (kotlin.text.StringsKt.N(str, '\"')) {
                zg0.p("The cookie value contains characters that cannot be encoded in DQUOTES format. Consider URL_ENCODING mode");
                return null;
            }
            for (int i3 = 0; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (CharsKt.b(cCharAt) || Intrinsics.c(cCharAt, 32) < 0 || c.contains(Character.valueOf(cCharAt))) {
                    return ij6.h('\"', "\"", str);
                }
            }
        }
        return str;
    }

    public static final Map c(String str, boolean z) {
        str.getClass();
        return b.q(a.j(new qn3(a.j(Regex.findAll$default(b, str, 0, 2, null), new yo0(28)), true, new yr1(z, 0)), new yo0(29)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Cookie d(String str) throws EOFException {
        Integer num;
        Map.Entry entry;
        CookieEncoding cookieEncodingValueOf;
        Integer num2;
        GMTDate gMTDate;
        GMTDate gMTDateA;
        int i2;
        str.getClass();
        Map mapC = c(str, false);
        Iterator it = mapC.entrySet().iterator();
        do {
            num = null;
            if (!it.hasNext()) {
                qh1.d("Collection contains no element matching the predicate.");
                return null;
            }
            entry = (Map.Entry) it.next();
        } while (d.y((String) entry.getKey(), "$", false));
        String str2 = (String) mapC.get("$x-enc");
        if (str2 == null || (cookieEncodingValueOf = CookieEncoding.valueOf(str2)) == null) {
            cookieEncodingValueOf = CookieEncoding.RAW;
        }
        CookieEncoding cookieEncoding = cookieEncodingValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap(t76.b(mapC.size()));
        for (Map.Entry entry2 : mapC.entrySet()) {
            linkedHashMap.put(TextKt.a((String) entry2.getKey()), entry2.getValue());
        }
        String str3 = (String) entry.getKey();
        String strC0 = (String) entry.getValue();
        strC0.getClass();
        cookieEncoding.getClass();
        int i3 = WhenMappings.$EnumSwitchMapping$0[cookieEncoding.ordinal()];
        boolean z = true;
        CharSequence charSequenceSubSequence = "";
        if (i3 == 1 || i3 == 2) {
            num2 = null;
            int length = strC0.length();
            for (int i4 = 0; i4 < length; i4++) {
                if (!CharsKt.b(strC0.charAt(i4))) {
                    charSequenceSubSequence = strC0.subSequence(i4, strC0.length());
                    break;
                }
            }
            if (d.y(charSequenceSubSequence.toString(), "\"", false) && d.o(kotlin.text.StringsKt.z0(strC0).toString(), "\"", false)) {
                strC0 = kotlin.text.StringsKt.c0(kotlin.text.StringsKt.x0(strC0).toString());
            }
        } else {
            int i5 = 4;
            if (i3 == 3) {
                int[] iArr = Base64Kt.a;
                at0 at0Var = new at0();
                int length2 = strC0.length() - 1;
                while (true) {
                    if (-1 >= length2) {
                        num2 = num;
                        break;
                    }
                    num2 = num;
                    boolean z2 = z;
                    if (strC0.charAt(length2) != '=') {
                        charSequenceSubSequence = strC0.substring(0, length2 + 1);
                        break;
                    }
                    length2--;
                    num = num2;
                    z = z2;
                }
                StringsKt.c(at0Var, charSequenceSubSequence);
                at0 at0Var2 = new at0();
                byte[] bArr = new byte[4];
                while (!at0Var.exhausted()) {
                    int iP = at0Var.P(0, i5, bArr);
                    if (iP == -1) {
                        iP = 0;
                    }
                    int i6 = 0;
                    int i7 = 0;
                    int i8 = 0;
                    while (i6 < i5) {
                        i7 |= ((byte) (((byte) Base64Kt.a[bArr[i6] & 255]) & Utf8.REPLACEMENT_BYTE)) << ((3 - i8) * 6);
                        i6++;
                        i5 = i5;
                        i8++;
                    }
                    int i9 = i5;
                    int i10 = 4 - iP;
                    if (i10 <= 2) {
                        while (true) {
                            at0Var2.p((byte) ((i7 >> (i2 * 8)) & 255));
                            i2 = i2 != i10 ? i2 - 1 : 2;
                        }
                    }
                    i5 = i9;
                }
                byte[] bArrC = r34.C(at0Var2, -1);
                strC0 = d.m(bArrC.length, bArrC);
            } else {
                if (i3 != 4) {
                    l2c.g();
                    return null;
                }
                strC0 = CodecsKt.d(0, 0, 11, strC0);
                num2 = null;
            }
        }
        String str4 = strC0;
        String str5 = (String) linkedHashMap.get("max-age");
        Integer numValueOf = str5 != null ? Integer.valueOf((int) jg8.e(Long.parseLong(str5), 0L, 2147483647L)) : num2;
        String str6 = (String) linkedHashMap.get("expires");
        if (str6 != null) {
            List list = DateUtilsKt.a;
            String string = kotlin.text.StringsKt.x0(str6).toString();
            try {
                new CookieDateParser();
                gMTDateA = CookieDateParser.b(string);
            } catch (InvalidCookieDateException unused) {
                gMTDateA = DateUtilsKt.a(string);
            }
            gMTDate = gMTDateA;
        } else {
            gMTDate = num2;
        }
        String str7 = (String) linkedHashMap.get("domain");
        String str8 = (String) linkedHashMap.get(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        boolean zContainsKey = linkedHashMap.containsKey("secure");
        boolean zContainsKey2 = linkedHashMap.containsKey("httponly");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry3 : mapC.entrySet()) {
            String str9 = (String) entry3.getKey();
            if (!a.contains(TextKt.a(str9)) && !str9.equals(entry.getKey())) {
                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
            }
        }
        return new Cookie(str3, str4, cookieEncoding, numValueOf, gMTDate, str7, str8, zContainsKey, zContainsKey2, linkedHashMap2);
    }
}

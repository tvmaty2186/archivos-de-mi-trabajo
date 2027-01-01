package io.ktor.client.plugins.cookies;

import defpackage.j2b;
import defpackage.oz;
import io.ktor.http.Cookie;
import io.ktor.http.IpParserKt;
import io.ktor.http.URLProtocolKt;
import io.ktor.http.Url;
import io.ktor.http.parsing.regex.RegexParser;
import io.ktor.util.TextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CookiesStorageKt {
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    public static final boolean a(Cookie cookie, Url url) {
        CharSequence charSequenceSubSequence;
        cookie.getClass();
        url.getClass();
        String domain = cookie.getDomain();
        if (domain != null) {
            String strA = TextKt.a(domain);
            char[] cArr = {'.'};
            int length = strA.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    charSequenceSubSequence = "";
                    break;
                }
                if (!oz.s(cArr, strA.charAt(i2))) {
                    charSequenceSubSequence = strA.subSequence(i2, strA.length());
                    break;
                }
                i2++;
            }
            String string = charSequenceSubSequence.toString();
            if (string != null) {
                cookie.getPath();
                String path = cookie.getPath();
                if (path == null) {
                    j2b.h("Path field should have the default value");
                    return false;
                }
                if (!StringsKt.Q(path, '/')) {
                    path = cookie.getPath() + '/';
                }
                String strA2 = TextKt.a(url.getHost());
                String encodedPath = url.getEncodedPath();
                if (!StringsKt.Q(encodedPath, '/')) {
                    encodedPath = encodedPath + '/';
                }
                if (strA2.equals(string)) {
                    return !path.equals("/") ? true : true;
                }
                RegexParser regexParser = IpParserKt.a;
                regexParser.getClass();
                if (!regexParser.a.matches(strA2) && d.o(strA2, ".".concat(string), false)) {
                    if ((!path.equals("/") || Intrinsics.b(encodedPath, path) || d.y(encodedPath, path, false)) && (!cookie.getSecure() || URLProtocolKt.a(url.getProtocol()))) {
                    }
                }
                return false;
            }
        }
        j2b.h("Domain field should have the default value");
        return false;
    }
}

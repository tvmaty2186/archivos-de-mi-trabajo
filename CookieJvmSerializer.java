package io.ktor.http;

import defpackage.cd1;
import defpackage.do3;
import defpackage.dv9;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.JvmSerializer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/http/CookieJvmSerializer;", "Lio/ktor/utils/io/JvmSerializer;", "Lio/ktor/http/Cookie;", "<init>", "()V", "value", "", "jvmSerialize", "(Lio/ktor/http/Cookie;)[B", "jvmDeserialize", "([B)Lio/ktor/http/Cookie;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CookieJvmSerializer implements JvmSerializer<Cookie> {

    @NotNull
    public static final CookieJvmSerializer INSTANCE = new CookieJvmSerializer();

    private CookieJvmSerializer() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.ktor.utils.io.JvmSerializer
    @NotNull
    public Cookie jvmDeserialize(@NotNull byte[] value) {
        value.getClass();
        return CookieKt.d(d.l(value));
    }

    @Override // io.ktor.utils.io.JvmSerializer
    @NotNull
    public byte[] jvmSerialize(@NotNull Cookie value) {
        String strL;
        value.getClass();
        Set set = CookieKt.a;
        String name = value.getName();
        String value2 = value.getValue();
        CookieEncoding encoding = value.getEncoding();
        Integer maxAgeInt = value.getMaxAgeInt();
        GMTDate expires = value.getExpires();
        String domain = value.getDomain();
        String path = value.getPath();
        boolean secure = value.getSecure();
        boolean httpOnly = value.getHttpOnly();
        Map<String, String> extensions = value.getExtensions();
        name.getClass();
        value2.getClass();
        encoding.getClass();
        extensions.getClass();
        CookieKt.a(name);
        StringBuilder sbM = do3.m(name, '=');
        sbM.append(CookieKt.b(value2.toString(), encoding));
        String string = sbM.toString();
        String str = maxAgeInt != null ? "Max-Age=" + maxAgeInt : "";
        if (expires != null) {
            List list = DateUtilsKt.a;
            StringBuilder sb = new StringBuilder();
            sb.append(expires.d.getValue() + ", ");
            sb.append(StringsKt.Z(String.valueOf(expires.e), 2, '0') + ' ');
            sb.append(expires.g.getValue() + ' ');
            sb.append(StringsKt.Z(String.valueOf(expires.f3306h), 4, '0'));
            strL = dv9.l(sb, " " + StringsKt.Z(String.valueOf(expires.c), 2, '0') + ':' + StringsKt.Z(String.valueOf(expires.b), 2, '0') + ':' + StringsKt.Z(String.valueOf(expires.a), 2, '0') + ' ', "GMT");
        } else {
            strL = null;
        }
        String str2 = strL != null ? "Expires=" + ((Object) strL) : "";
        CookieEncoding cookieEncoding = CookieEncoding.RAW;
        List listI = cd1.i(string, str, str2, domain != null ? "Domain=".concat(CookieKt.b(domain.toString(), cookieEncoding)) : "", path != null ? "Path=".concat(CookieKt.b(path.toString(), cookieEncoding)) : "", secure ? "Secure" : "", httpOnly ? "HttpOnly" : "");
        ArrayList arrayList = new ArrayList(extensions.size());
        for (Map.Entry<String, String> entry : extensions.entrySet()) {
            String key = entry.getKey();
            CookieKt.a(key);
            String value3 = entry.getValue();
            if (value3 != null) {
                CookieEncoding cookieEncoding2 = CookieEncoding.RAW;
                StringBuilder sbM2 = do3.m(key, '=');
                sbM2.append(CookieKt.b(value3.toString(), cookieEncoding2));
                key = sbM2.toString();
            }
            arrayList.add(key);
        }
        ArrayList arrayListB0 = CollectionsKt.b0(arrayList, listI);
        String strName = encoding.name();
        ArrayList arrayListC0 = CollectionsKt.c0(arrayListB0, strName == null ? "$x-enc" : "$x-enc=".concat(CookieKt.b(strName.toString(), CookieEncoding.RAW)));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListC0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListC0.get(i2);
            i2++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return d.n(CollectionsKt.U(arrayList2, "; ", null, null, null, 62));
    }
}

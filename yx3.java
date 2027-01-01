package defpackage;

import android.webkit.CookieManager;
import java.net.CookieHandler;
import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a;
import kotlin.collections.b;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yx3 extends CookieHandler {
    public static boolean b = true;
    public CookieManager a;

    public final CookieManager a() {
        if (!b) {
            return null;
        }
        if (this.a == null) {
            try {
                this.a = CookieManager.getInstance();
            } catch (IllegalArgumentException | Exception unused) {
                return null;
            }
        }
        return this.a;
    }

    @Override // java.net.CookieHandler
    public final Map get(URI uri, Map map) {
        uri.getClass();
        map.getClass();
        CookieManager cookieManagerA = a();
        String cookie = cookieManagerA != null ? cookieManagerA.getCookie(uri.toString()) : null;
        return (cookie == null || cookie.length() == 0) ? b.d() : t76.c(new Pair("Cookie", a.b(cookie)));
    }

    @Override // java.net.CookieHandler
    public final void put(URI uri, Map map) {
        uri.getClass();
        map.getClass();
        String string = uri.toString();
        string.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<String> list = (List) entry.getValue();
            if (d.q(str, "Set-cookie", true) || d.q(str, "Set-cookie2", true)) {
                string.getClass();
                list.getClass();
                for (String str2 : list) {
                    CookieManager cookieManagerA = a();
                    if (cookieManagerA != null) {
                        cookieManagerA.setCookie(string, str2, null);
                    }
                }
                CookieManager cookieManagerA2 = a();
                if (cookieManagerA2 != null) {
                    cookieManagerA2.flush();
                }
            }
        }
    }
}

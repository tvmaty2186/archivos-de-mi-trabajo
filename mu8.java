package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.LinkedHashMap;
import kotlin.text.d;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class mu8 {
    public vm4 a;
    public tu8 d;
    public LinkedHashMap e = new LinkedHashMap();
    public String b = "GET";
    public yh4 c = new yh4();

    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.c.a(str, str2);
    }

    public final ou8 b() {
        vm4 vm4Var = this.a;
        if (vm4Var != null) {
            return new ou8(vm4Var, this.b, this.c.e(), this.d, Util.toImmutableMap(this.e));
        }
        j2b.h("url == null");
        return null;
    }

    public final void c(lx0 lx0Var) {
        lx0Var.getClass();
        String string = lx0Var.toString();
        if (string.length() == 0) {
            this.c.g(HttpHeaders.CACHE_CONTROL);
        } else {
            e(HttpHeaders.CACHE_CONTROL, string);
        }
    }

    public final void d() {
        f(null, "GET");
    }

    public final void e(String str, String str2) {
        str.getClass();
        str2.getClass();
        yh4 yh4Var = this.c;
        yh4Var.getClass();
        abc.p(str);
        abc.s(str2, str);
        yh4Var.g(str);
        yh4Var.c(str, str2);
    }

    public final void f(tu8 tu8Var, String str) {
        str.getClass();
        if (str.length() <= 0) {
            zg0.p("method.isEmpty() == true");
            return;
        }
        if (tu8Var == null) {
            if (HttpMethod.requiresRequestBody(str)) {
                gha.i(yz0.h("method ", str, " must have a request body."));
                return;
            }
        } else if (!HttpMethod.permitsRequestBody(str)) {
            gha.i(yz0.h("method ", str, " must not have a request body."));
            return;
        }
        this.b = str;
        this.d = tu8Var;
    }

    public final void g(Class cls, Object obj) {
        cls.getClass();
        LinkedHashMap linkedHashMap = this.e;
        if (obj == null) {
            linkedHashMap.remove(cls);
            return;
        }
        if (linkedHashMap.isEmpty()) {
            this.e = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap2 = this.e;
        Object objCast = cls.cast(obj);
        objCast.getClass();
        linkedHashMap2.put(cls, objCast);
    }

    public final void h(String str) {
        str.getClass();
        if (d.y(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (d.y(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        um4 um4Var = new um4();
        um4Var.e(null, str);
        this.a = um4Var.b();
    }
}

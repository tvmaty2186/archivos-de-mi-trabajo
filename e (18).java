package io.adjoe.protection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import defpackage.jl5;
import io.adjoe.protection.core.r;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class e {
    private static String a;
    private static e b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements io.adjoe.protection.core.g {
        final /* synthetic */ c a;

        public b(c cVar) {
            this.a = cVar;
        }

        @Override // io.adjoe.protection.core.g
        public final void a(r rVar) {
            if (this.a == null) {
                return;
            }
            String strB = rVar.b();
            if (rVar.a() != null) {
                this.a.a(rVar.a());
                return;
            }
            if (strB == null) {
                this.a.a(new Exception("Empty body"));
                return;
            }
            boolean zC = rVar.c();
            c cVar = this.a;
            if (!zC) {
                cVar.a(rVar.a());
                return;
            }
            if (!(cVar instanceof d)) {
                cVar.a();
                return;
            }
            try {
                ((d) cVar).a(new JSONObject(strB));
            } catch (Exception e) {
                this.a.a(e);
            }
        }

        @Override // io.adjoe.protection.core.g
        public final void onError(Exception exc) {
            c cVar = this.a;
            if (cVar == null) {
                return;
            }
            cVar.a(exc);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class c {
        public void a(Exception exc) {
        }

        public void a() {
        }
    }

    private e(String str) {
        a = str;
    }

    private void a(String str, String str2, String str3, @Nullable c cVar) {
        io.adjoe.protection.core.k kVar = new io.adjoe.protection.core.k(str, jl5.h("https://prod.fraud.adjoe.zone", str3), str2);
        kVar.a("X-API-KEY", a);
        kVar.a(HttpHeaders.DATE, i.a(new Date()));
        kVar.a();
        kVar.b();
        io.adjoe.protection.core.d.a(kVar, new b(cVar));
    }

    public final void b(String str, m mVar) {
        try {
            a("POST", n.b(str, mVar.a()).toString(), "/v0/log/warning", null);
        } catch (Exception unused) {
        }
    }

    public final void c(@NonNull String str, c cVar) {
        a("POST", str, "/v0/integrity", cVar);
    }

    public final void d(@NonNull String str, c cVar) {
        a("POST", str, "/v0/user/create", cVar);
    }

    public final void e(String str, c cVar) {
        a("POST", str, "/v0/user/device/update", cVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a extends d {
        final io.adjoe.protection.core.w.a a = new io.adjoe.protection.core.w.a();

        @Override // io.adjoe.protection.e.d
        public final void a(JSONObject jSONObject) {
            this.a.a(jSONObject);
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            this.a.a(exc);
        }
    }

    public final void b(@NonNull String str, @NonNull d dVar) {
        a("POST", str, "/v0/passport-verification/session", dVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class d extends c {
        public void a(JSONObject jSONObject) {
        }
    }

    public final void b(@NonNull String str, c cVar) {
        a("POST", str, "/v0/passport-verification/verify", cVar);
    }

    public final void a(@NonNull d dVar) {
        a("GET", null, "/v0/register-challenge", dVar);
    }

    public final void a() {
        a("GET", null, "/v0/vpn/detection", new a());
    }

    public final void a(String str, m mVar) {
        try {
            a("POST", n.a(str, mVar.a()).toString(), "/v0/log/info", null);
        } catch (Exception unused) {
        }
    }

    public final void a(String str, m mVar, Throwable th) {
        try {
            a("POST", n.a(str, mVar.a(), th).toString(), "/v0/log/error", null);
        } catch (Exception unused) {
        }
    }

    public final void a(@NonNull String str, @NonNull d dVar) {
        a("POST", str, "/v0/passport-verification/init", dVar);
    }

    public final void a(@NonNull String str, c cVar) {
        a("POST", str, "/v0/passport-verification/status", cVar);
    }

    public static e a(String str) {
        if (b == null || !str.equals(a)) {
            b = new e(str);
        }
        return b;
    }
}

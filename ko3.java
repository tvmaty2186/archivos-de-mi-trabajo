package defpackage;

import android.util.Log;
import defpackage.em3;
import defpackage.k5c;
import defpackage.lv1;
import defpackage.s90;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ko3 implements bu1 {
    public final lv1 a;
    public final boolean b;
    public String c;

    public ko3(lv1 lv1Var, boolean z) {
        this.a = lv1Var;
        this.b = z;
    }

    @Override // defpackage.bu1
    public final fx6 a(String str) {
        return new gb6(this.a.b(str));
    }

    @Override // defpackage.bu1
    public final boolean b() {
        String str = this.c;
        return str != null && d(str);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.firebase.crashlytics.ndk.b] */
    @Override // defpackage.bu1
    public final synchronized void c(final String str, final long j, final s90 s90Var) throws Throwable {
        try {
            try {
                this.c = str;
                ?? r0 = new Object() { // from class: com.google.firebase.crashlytics.ndk.b
                    public final void a() throws Throwable {
                        long j2 = j;
                        s90 s90Var2 = s90Var;
                        lv1 lv1Var = this.a.a;
                        em3 em3Var = lv1Var.c;
                        String str2 = str;
                        try {
                            String canonicalPath = em3Var.e(str2).getCanonicalPath();
                            if (((JniNativeApi) lv1Var.b).b(lv1Var.a.getAssets(), canonicalPath)) {
                                HashMap mapM = k5c.m("session_id", str2, "generator", "Crashlytics Android SDK/19.4.0");
                                mapM.put("started_at_seconds", Long.valueOf(j2));
                                lv1.f(lv1Var.c, str2, new JSONObject(mapM).toString(), "session.json");
                                lv1Var.d(str2, s90Var2.a);
                                lv1Var.g(str2, s90Var2.b);
                                lv1Var.e(str2, s90Var2.c);
                            }
                        } catch (IOException e) {
                            Log.e("FirebaseCrashlytics", "Error initializing Crashlytics NDK", e);
                        }
                    }
                };
                if (this.b) {
                    r0.a();
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // defpackage.bu1
    public final boolean d(String str) {
        ee6 ee6Var = this.a.b(str).a;
        return ee6Var != null && ee6Var.t();
    }
}

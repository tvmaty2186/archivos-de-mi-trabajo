package defpackage;

import android.content.Context;
import com.crazymaple.common.base.AppConfig;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kl3 {
    public kl3() {
        try {
            Context applicationContext = l8c.f3547i;
            if (applicationContext == null) {
                applicationContext = AppConfig.INSTANCE.getApplication().getApplicationContext();
                applicationContext.getClass();
            }
            fd7 fd7Var = new fd7(applicationContext);
            fd7Var.d = new zy2();
            fd7.b(fd7Var.a());
        } catch (Exception unused) {
        }
    }

    public static void a(pz2 pz2Var) {
        pz2Var.getClass();
        if (l8c.f3547i == null) {
            AppConfig.INSTANCE.getApplication().getApplicationContext().getClass();
        }
        fd7.c().a.a(pz2Var);
    }

    public static pz2 b(kl3 kl3Var, String str, String str2, String str3) {
        kl3Var.getClass();
        str.getClass();
        str2.getClass();
        try {
            nz2 nz2Var = new nz2(str, str2, str3);
            nz2Var.f3771i = 1500;
            nz2Var.c = 0;
            nz2Var.k = true;
            nz2Var.f3770h = true;
            nz2Var.m = 1;
            return nz2Var.a();
        } catch (Exception e) {
            FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
            if (firebaseCrashlyticsC == null) {
                return null;
            }
            firebaseCrashlyticsC.recordException(e);
            return null;
        }
    }
}

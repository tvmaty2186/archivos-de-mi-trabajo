package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.concurrency.a;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ur4 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f4314h = Pattern.quote("/");
    public final ra2 a;
    public final Context b;
    public final String c;
    public final po3 d;
    public final ir e;
    public c90 f;

    public ur4(Context context, String str, po3 po3Var, ir irVar) {
        if (context == null) {
            zg0.p("appContext must not be null");
            throw null;
        }
        if (str == null) {
            zg0.p("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = po3Var;
        this.e = irVar;
        this.a = new ra2();
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final lo3 b(boolean z) {
        String str;
        a.c();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        po3 po3Var = this.d;
        String str2 = null;
        if (z) {
            try {
                str = ((e90) Tasks.await(((com.google.firebase.installations.a) po3Var).d(), 10000L, timeUnit)).a;
            } catch (Exception unused) {
                str = null;
            }
        } else {
            str = null;
        }
        try {
            str2 = (String) Tasks.await(((com.google.firebase.installations.a) po3Var).c(), 10000L, timeUnit);
        } catch (Exception unused2) {
        }
        return new lo3(str2, str);
    }

    public final synchronized c90 c() {
        String str;
        c90 c90Var = this.f;
        if (c90Var != null && (c90Var.b != null || !this.e.h())) {
            return this.f;
        }
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        if (this.e.h()) {
            lo3 lo3VarB = b(false);
            if (lo3VarB.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                lo3VarB = new lo3(str, null);
            }
            if (Objects.equals(lo3VarB.a, string)) {
                this.f = new c90(sharedPreferences.getString("crashlytics.installation.id", null), lo3VarB.a, lo3VarB.b);
            } else {
                this.f = new c90(a(sharedPreferences, lo3VarB.a), lo3VarB.a, lo3VarB.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new c90(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f = new c90(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        Objects.toString(this.f);
        return this.f;
    }

    public final String d() {
        String str;
        ra2 ra2Var = this.a;
        Context context = this.b;
        synchronized (ra2Var) {
            try {
                if (ra2Var.b == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    ra2Var.b = installerPackageName;
                }
                str = "".equals(ra2Var.b) ? null : ra2Var.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}

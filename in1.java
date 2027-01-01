package defpackage;

import android.os.Build;
import com.newleaf.app.android.victor.VictorApplication;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import okhttp3.TlsVersion;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class in1 {
    public boolean a = true;
    public boolean b;
    public Object c;
    public Object d;

    public jn1 a() {
        return new jn1(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(z61... z61VarArr) {
        if (!this.a) {
            zg0.p("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(z61VarArr.length);
        for (z61 z61Var : z61VarArr) {
            arrayList.add(z61Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        if (!this.a) {
            zg0.p("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            this.c = (String[]) strArr.clone();
        } else {
            zg0.p("At least one cipher suite is required");
        }
    }

    public synchronized void d() {
        if (this.b) {
            return;
        }
        this.b = true;
        if (this.a) {
            try {
                px8 px8Var = Result.Companion;
                synchronized (xj6.l) {
                    xj6.m++;
                    kr.b().execute(new i98(0));
                }
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th));
            }
        }
    }

    public synchronized void e() {
        boolean z;
        if (this.a || this.b) {
            return;
        }
        try {
            xj6 xj6Var = xj6.l;
            VictorApplication victorApplication = (VictorApplication) this.c;
            g98 g98Var = new g98();
            aa4 aa4Var = new aa4(this, 21);
            synchronized (xj6Var) {
                if (Build.VERSION.SDK_INT < 36) {
                    z = false;
                } else {
                    xj6.m++;
                    kr.b().execute(new mv(xj6.m, victorApplication, g98Var, aa4Var));
                    z = true;
                }
            }
            this.a = z;
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    public void f(String... strArr) {
        if (!this.a) {
            zg0.p("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            this.d = (String[]) strArr.clone();
        } else {
            zg0.p("At least one TLS version is required");
        }
    }

    public void g(TlsVersion... tlsVersionArr) {
        if (!this.a) {
            zg0.p("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(tlsVersionArr.length);
        for (TlsVersion tlsVersion : tlsVersionArr) {
            arrayList.add(tlsVersion.javaName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        f((String[]) Arrays.copyOf(strArr, strArr.length));
    }
}

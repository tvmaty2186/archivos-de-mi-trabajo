package defpackage;

import android.os.Handler;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class eb0 {
    public static final eb0 e = new eb0(100, "Can't connect to server");
    public static final eb0 f = new eb0(102, "Timeout reached");
    public static final eb0 g = new eb0(110, "Request contains bad syntax or cannot be fulfilled");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final eb0 f2670h = new eb0(109, "Server failed to fulfil an apparently valid request");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final eb0 f2671i = new eb0(107, "AdRequest expired, load new one please");
    public static final eb0 j = new eb0(106, "AdRequest destroyed, create new one please");
    public static final eb0 k = new eb0(107, "AdResponse expired, load new one please");
    public static final eb0 l = new eb0(111, "AdResponse already was shown");
    public static final eb0 m;
    public static final eb0 n;
    public static final eb0 o;
    public static final eb0 p;
    public static final eb0 q;
    public static final eb0 r;
    public final int a;
    public final String b;
    public final boolean c;
    public final eb0 d;

    static {
        new eb0(111, "Ads was already shown, load new one please");
        m = new eb0(107, "Ads was expired, load new one please");
        n = new eb0(106, "Ads destroyed, load new one please");
        o = new eb0(201, "Placeholder timeout error");
        p = new eb0(103, "No ads fill");
        q = c("Unknown error");
        r = new eb0(103, "No bid", false, null);
    }

    public eb0(int i2, String str, boolean z, eb0 eb0Var) {
        this.a = i2;
        Handler handler = rya.a;
        this.b = TextUtils.isEmpty(str) ? "Unknown error" : str;
        this.c = z;
        this.d = eb0Var;
    }

    public static eb0 a(String str) {
        return new eb0(200, str);
    }

    public static eb0 b(String str) {
        return new eb0(101, str);
    }

    public static eb0 c(String str) {
        return new eb0(108, str);
    }

    public static eb0 d(String str) {
        return new eb0(103, str.concat(" not found"));
    }

    public static eb0 e(String str, Throwable th) {
        eb0 eb0Var;
        if (th != null) {
            try {
                StringBuilder sb = new StringBuilder(th.getClass().getName());
                String message = th.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    sb.append(": ");
                    sb.append(message);
                }
                eb0Var = new eb0(-1, sb.toString());
            } catch (Throwable unused) {
                eb0Var = null;
            }
        } else {
            eb0Var = null;
        }
        return new eb0(108, str, true, eb0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eb0.class != obj.getClass()) {
            return false;
        }
        eb0 eb0Var = (eb0) obj;
        if (this.a != eb0Var.a) {
            return false;
        }
        return this.b.equals(eb0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        String str = this.b;
        eb0 eb0Var = this.d;
        int i2 = this.a;
        if (eb0Var == null) {
            return jl5.f(i2, "(", ") ", str);
        }
        StringBuilder sbN = dv9.n(i2, "(", ") ", str, " - (");
        sbN.append(eb0Var.a);
        sbN.append(" - ");
        return dv9.l(sbN, eb0Var.b, ")");
    }

    public eb0(int i2, String str) {
        this(i2, str, true, null);
    }

    public eb0(eb0 eb0Var, int i2, String str) {
        this(eb0Var.a, eb0Var.b, eb0Var.c, new eb0(i2, str));
    }
}

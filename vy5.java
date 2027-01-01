package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vy5 {
    public static final Object b = new Object();
    public static volatile vy5 c;
    public final int a;

    public /* synthetic */ vy5(int i2) {
        this.a = i2;
    }

    public static vy5 c() {
        vy5 vy5Var;
        synchronized (b) {
            try {
                if (c == null) {
                    c = new vy5(3);
                }
                vy5Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vy5Var;
    }

    public static String e(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public void a(String str, String str2) {
        if (this.a <= 6) {
            Log.e(str, str2);
        }
    }

    public void b(String str, String str2, Throwable th) {
        if (this.a <= 6) {
            Log.e(str, str2, th);
        }
    }

    public void d(String str, String str2) {
        if (this.a <= 4) {
            Log.i(str, str2);
        }
    }
}

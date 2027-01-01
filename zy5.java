package defpackage;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zy5 implements zn4 {
    public static volatile gz5 b;
    public static final zy5 a = new zy5();
    public static final iy c = new iy(0);
    public static final SimpleDateFormat d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
    public static volatile boolean e = true;
    public static final Object f = new Object();

    public static void d(String str, String str2, String str3) {
        if (!e || str3 == null) {
            return;
        }
        String str4 = d.format(new Date());
        synchronized (f) {
            iy iyVar = c;
            if (iyVar.size() >= 20000) {
                e05 it = jg8.j(0, iyVar.size() / 2).iterator();
                while (it.c) {
                    it.nextInt();
                    iyVar.removeFirst();
                }
            }
            iy iyVar2 = c;
            str4.getClass();
            StringBuilder sb = new StringBuilder(str3.length() + str2.length() + 25);
            sb.append(str4);
            sb.append('|');
            sb.append(str);
            sb.append('|');
            sb.append(str2);
            sb.append('|');
            sb.append(str3);
            iyVar2.addLast(sb.toString());
        }
    }

    public final void e(String str, String str2) {
        str.getClass();
        gz5 gz5Var = b;
        if (gz5Var != null) {
            gz5Var.d(str, str2);
        } else {
            d("E", str, str2);
        }
    }

    public final void f(String str, String str2) {
        str.getClass();
        gz5 gz5Var = b;
        if (gz5Var != null) {
            gz5Var.f(str, str2);
        } else {
            d("I", str, str2);
        }
    }

    public final void g(String str, Throwable th) {
        gz5 gz5Var = b;
        if (gz5Var != null) {
            gz5Var.g(str, th);
        } else {
            d("E", str, Log.getStackTraceString(th));
        }
    }

    public final void h(String str, String str2) {
        gz5 gz5Var = b;
        if (gz5Var != null) {
            gz5Var.h(str, str2);
        } else {
            d("E", str, str2);
        }
    }
}

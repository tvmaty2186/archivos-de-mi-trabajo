package defpackage;

import io.bidmachine.iab.utils.Logger$LogLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class uza {
    public static final bz5 a = new bz5("VastLog");

    public static void a(String str, String str2, Object... objArr) {
        bz5 bz5Var = a;
        bz5Var.getClass();
        bz5Var.a(Logger$LogLevel.debug, str, str2, objArr);
    }

    public static void b(String str, String str2, Object... objArr) {
        bz5 bz5Var = a;
        bz5Var.getClass();
        bz5Var.a(Logger$LogLevel.error, str, str2, objArr);
    }

    public static void c(String str, Throwable th) {
        bz5 bz5Var = a;
        bz5Var.getClass();
        bz5Var.a(Logger$LogLevel.error, str, th.toString(), new Object[0]);
    }
}

package defpackage;

import io.bidmachine.iab.utils.Logger$LogLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class bi1 {
    public static final bz5 a = new bz5("CommonLog");

    public static void a(String str, Object... objArr) {
        bz5 bz5Var = a;
        bz5Var.getClass();
        bz5Var.a(Logger$LogLevel.debug, "Utils", str, objArr);
    }
}

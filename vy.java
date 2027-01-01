package defpackage;

import kotlin.Result;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class vy {
    public static final int a;

    static {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objH = Result.m806constructorimpl(property != null ? StringsKt.toIntOrNull(property) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Integer num = (Integer) (Result.m812isFailureimpl(objH) ? null : objH);
        a = num != null ? num.intValue() : 2097152;
    }
}

package defpackage;

import android.content.Context;
import com.crazymaple.common.base.AppConfig;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qh2 {
    public static final Lazy a = a.b(new b52(5));
    public static final Lazy b = a.b(new b52(6));
    public static final Lazy c = a.b(new b52(7));
    public static final Lazy d = a.b(new b52(8));
    public static final Lazy e = a.b(new b52(9));
    public static final Lazy f = a.b(new b52(10));
    public static final Lazy g = a.b(new b52(11));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f3965h = a.b(new b52(12));

    public static Context a() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(AppConfig.INSTANCE.getApplication());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        return (Context) objH;
    }
}

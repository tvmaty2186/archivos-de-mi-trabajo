package androidx.work.impl.utils;

import android.content.Context;
import android.os.Build;
import defpackage.evb;
import defpackage.ex3;
import defpackage.f49;
import defpackage.gv5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.vub;
import defpackage.vy5;
import defpackage.xz8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final /* synthetic */ int a = 0;

    static {
        vy5.e("WorkForegroundRunnable");
    }

    public static final Object a(Context context, evb evbVar, gv5 gv5Var, ex3 ex3Var, vub vubVar, Continuation continuation) throws Throwable {
        if (!evbVar.q || Build.VERSION.SDK_INT >= 31) {
            return Unit.a;
        }
        f49 f49Var = vubVar.d;
        f49Var.getClass();
        Object objS = ki1.S(xz8.B(f49Var), new WorkForegroundKt$workForeground$2(gv5Var, evbVar, ex3Var, context, null), continuation);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }
}

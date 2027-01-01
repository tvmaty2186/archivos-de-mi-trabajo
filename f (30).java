package io.bidmachine.analytics.internal.t;

import defpackage.js1;
import defpackage.px8;
import defpackage.y02;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f {
    private Object a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;

    public f() {
        px8 px8Var = Result.Companion;
        this.a = Result.m806constructorimpl(new Result.Failure(new NullPointerException()));
        this.b = "amF2YS5sYW5nLlByb2Nlc3NCdWlsZGVy";
        this.c = "c3RhcnQ=";
        this.d = "Z2V0SW5wdXRTdHJlYW0=";
        this.e = "ZGVzdHJveQ==";
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005e  */
    public final InputStream a(List list) {
        Object objH;
        Object objM806constructorimpl;
        Object objInvoke;
        try {
            px8 px8Var = Result.Companion;
            Class<?> cls = Class.forName(io.bidmachine.analytics.internal.I.g.a(this.b));
            objH = Result.m806constructorimpl(cls.getMethod(io.bidmachine.analytics.internal.I.g.a(this.c), null).invoke(cls.getConstructor(List.class).newInstance(CollectionsKt.q0(list)), null));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        this.a = objH;
        if (!Result.m813isSuccessimpl(objH)) {
            objM806constructorimpl = Result.m806constructorimpl(objH);
        } else if (objH != null) {
            try {
                Method method = objH.getClass().getMethod(io.bidmachine.analytics.internal.I.g.a(this.d), null);
                if (method != null) {
                    objInvoke = method.invoke(objH, null);
                } else {
                    objInvoke = null;
                }
                objM806constructorimpl = Result.m806constructorimpl((InputStream) objInvoke);
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                objM806constructorimpl = y02.h(th2);
            }
        } else {
            objInvoke = null;
            objM806constructorimpl = Result.m806constructorimpl((InputStream) objInvoke);
        }
        return (InputStream) (Result.m812isFailureimpl(objM806constructorimpl) ? null : objM806constructorimpl);
    }

    public final void a() {
        Object obj = this.a;
        if (Result.m813isSuccessimpl(obj)) {
            Object objInvoke = null;
            if (obj != null) {
                try {
                    Method method = obj.getClass().getMethod(io.bidmachine.analytics.internal.I.g.a(this.e), null);
                    if (method != null) {
                        objInvoke = method.invoke(obj, null);
                    }
                } catch (Throwable th) {
                    px8 px8Var = Result.Companion;
                    js1.u(th);
                    return;
                }
            }
            Result.m806constructorimpl(objInvoke);
            return;
        }
        Result.m806constructorimpl(obj);
    }
}

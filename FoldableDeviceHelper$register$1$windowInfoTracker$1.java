package com.newleaf.app.android.victor.util;

import android.app.Activity;
import android.content.Context;
import defpackage.dsb;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nsb;
import defpackage.wk9;
import defpackage.ws1;
import defpackage.wtb;
import defpackage.xk9;
import defpackage.zk9;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lnsb;", "<anonymous>", "(Lws1;)Lnsb;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.FoldableDeviceHelper$register$1$windowInfoTracker$1", f = "ScreenConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class FoldableDeviceHelper$register$1$windowInfoTracker$1 extends SuspendLambda implements Function2<ws1, Continuation<? super nsb>, Object> {
    final /* synthetic */ Activity $activity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableDeviceHelper$register$1$windowInfoTracker$1(Activity activity, Continuation<? super FoldableDeviceHelper$register$1$windowInfoTracker$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FoldableDeviceHelper$register$1$windowInfoTracker$1(this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super nsb> continuation) {
        return ((FoldableDeviceHelper$register$1$windowInfoTracker$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        xk9 xk9Var = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        androidx.window.layout.b bVar = nsb.a;
        Context applicationContext = this.$activity.getApplicationContext();
        applicationContext.getClass();
        bVar.getClass();
        dsb dsbVar = (dsb) androidx.window.layout.b.b.getValue();
        if (dsbVar == null) {
            zk9 zk9Var = zk9.c;
            if (zk9.c == null) {
                ReentrantLock reentrantLock = zk9.d;
                reentrantLock.lock();
                try {
                    if (zk9.c == null) {
                        try {
                            androidx.window.core.a aVarB = wk9.b();
                            if (aVarB != null) {
                                androidx.window.core.a aVar = androidx.window.core.a.f;
                                aVar.getClass();
                                Object value = aVarB.e.getValue();
                                value.getClass();
                                Object value2 = aVar.e.getValue();
                                value2.getClass();
                                if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                    xk9 xk9Var2 = new xk9(applicationContext);
                                    if (xk9Var2.e()) {
                                        xk9Var = xk9Var2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        zk9.c = new zk9(xk9Var);
                    }
                    Unit unit = Unit.a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            dsbVar = zk9.c;
            dsbVar.getClass();
        }
        int i2 = wtb.a;
        androidx.window.layout.c cVar = new androidx.window.layout.c(dsbVar);
        androidx.window.layout.b.c.getClass();
        return cVar;
    }
}

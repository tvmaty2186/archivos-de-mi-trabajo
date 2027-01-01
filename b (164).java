package com.moloco.sdk.acm.services;

import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.yg4;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public final qr5 a;
    public final a b;
    public final AtomicBoolean c;

    public b(qr5 qr5Var, a aVar) {
        qr5Var.getClass();
        this.a = qr5Var;
        this.b = aVar;
        this.c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        c.a aVar;
        if (continuationImpl instanceof c.a) {
            aVar = (c.a) continuationImpl;
            int i2 = aVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.c = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new c.a(this, continuationImpl);
            }
        } else {
            aVar = new c.a(this, continuationImpl);
        }
        Object obj = aVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.c;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a.e;
                c.b bVar = new c.b(this, null);
                aVar.c = 1;
                if (ki1.S(yg4Var, bVar, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
        } catch (IllegalStateException unused) {
            kotlinx.coroutines.c.e(aVar.getContext());
            Lazy lazy = c.a;
            c.g(8, "ApplicationLifecycleObserver", "Unable to register lifecycle observer [process=" + c.b + ']');
        } catch (LinkageError unused2) {
            kotlinx.coroutines.c.e(aVar.getContext());
            Lazy lazy2 = c.a;
            c.g(8, "ApplicationLifecycleObserver", "Unable to register lifecycle observer [process=" + c.b + ']');
        }
        return Unit.a;
    }
}

package com.moloco.sdk.acm;

import com.moloco.sdk.acm.eventprocessing.i$b;
import com.moloco.sdk.acm.eventprocessing.i$d;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.acm.AndroidClientMetrics$processQueuedEvents$1", f = "AndroidClientMetrics.kt", i = {}, l = {237, 238}, m = "invokeSuspend", n = {}, s = {})
public final class AndroidClientMetrics$b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public Object a;
    public int b;

    public AndroidClientMetrics$b(Continuation<? super AndroidClientMetrics$b> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AndroidClientMetrics$b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidClientMetrics$b(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:24:0x006a->B:44:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Iterator it;
        Iterator it2;
        d dVar;
        com.moloco.sdk.acm.eventprocessing.b bVar;
        Object objS;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                it = (Iterator) this.a;
                kotlin.b.b(obj);
            } else {
                if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it2 = (Iterator) this.a;
                kotlin.b.b(obj);
            }
            while (it2.hasNext()) {
                dVar = (d) it2.next();
                bVar = a.b;
                if (bVar != null) {
                    Intrinsics.h("eventProcessor");
                    throw null;
                }
                dVar.getClass();
                this.a = it2;
                this.b = 2;
                pa2 pa2Var = ow2.a;
                objS = ki1.S(u82.b, new i$b(bVar, dVar, null), this);
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    objS = Unit.a;
                }
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            a.f1618i.clear();
            a.j.clear();
            return Unit.a;
        }
        kotlin.b.b(obj);
        it = a.f1618i.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            com.moloco.sdk.acm.eventprocessing.b bVar2 = a.b;
            if (bVar2 == null) {
                Intrinsics.h("eventProcessor");
                throw null;
            }
            iVar.getClass();
            this.a = it;
            this.b = 1;
            pa2 pa2Var2 = ow2.a;
            Object objS2 = ki1.S(u82.b, new i$d(iVar, bVar2, null), this);
            if (objS2 != m55.getCOROUTINE_SUSPENDED()) {
                objS2 = Unit.a;
            }
            if (objS2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        it2 = a.j.iterator();
        while (it2.hasNext()) {
            dVar = (d) it2.next();
            bVar = a.b;
            if (bVar != null) {
                Intrinsics.h("eventProcessor");
                throw null;
            }
            dVar.getClass();
            this.a = it2;
            this.b = 2;
            pa2 pa2Var3 = ow2.a;
            objS = ki1.S(u82.b, new i$b(bVar, dVar, null), this);
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                objS = Unit.a;
            }
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        a.f1618i.clear();
        a.j.clear();
        return Unit.a;
    }
}

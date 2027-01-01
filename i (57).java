package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements ir3 {
    public final /* synthetic */ ir3 a;
    public final /* synthetic */ m b;

    public i(ir3 ir3Var, m mVar) {
        this.a = ir3Var;
        this.b = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        f$h$a$a f_h_a_a;
        if (continuation instanceof f$h$a$a) {
            f_h_a_a = (f$h$a$a) continuation;
            int i2 = f_h_a_a.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f_h_a_a.b = i2 - Integer.MIN_VALUE;
            } else {
                f_h_a_a = new f$h$a$a(this, continuation);
            }
        } else {
            f_h_a_a = new f$h$a$a(this, continuation);
        }
        Object obj2 = f_h_a_a.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = f_h_a_a.b;
        Object rVar = null;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            y yVar = (y) obj;
            boolean zB = Intrinsics.b(CollectionsKt.W(this.b.a), yVar);
            if (yVar instanceof u) {
                rVar = new o(((u) yVar).a, zB);
            } else if (yVar instanceof w) {
                rVar = new q(((w) yVar).a, zB);
            } else if (yVar instanceof v) {
                rVar = new p(((v) yVar).a, zB);
            } else if (yVar instanceof x) {
                rVar = new r(((x) yVar).a, zB);
            } else if (yVar != null) {
                l2c.g();
                return null;
            }
            f_h_a_a.b = 1;
            if (this.a.emit(rVar, f_h_a_a) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}

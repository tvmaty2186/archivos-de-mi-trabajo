package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k implements ir3 {
    public final /* synthetic */ ir3 a;

    public k(ir3 ir3Var) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        f$i$a$a f_i_a_a;
        boolean z;
        if (continuation instanceof f$i$a$a) {
            f_i_a_a = (f$i$a$a) continuation;
            int i2 = f_i_a_a.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f_i_a_a.b = i2 - Integer.MIN_VALUE;
            } else {
                f_i_a_a = new f$i$a$a(this, continuation);
            }
        } else {
            f_i_a_a = new f$i$a$a(this, continuation);
        }
        Object obj2 = f_i_a_a.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = f_i_a_a.b;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            y yVar = (y) obj;
            if (yVar instanceof u) {
                z = ((u) yVar).a.m;
            } else if (yVar instanceof w) {
                z = ((w) yVar).a.w;
            } else {
                if (!(yVar instanceof v) && !(yVar instanceof x) && yVar != null) {
                    l2c.g();
                    return null;
                }
                z = false;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
            f_i_a_a.b = 1;
            if (this.a.emit(boolBoxBoolean, f_i_a_a) == coroutine_suspended) {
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

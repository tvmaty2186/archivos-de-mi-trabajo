package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o implements ir3 {
    public final /* synthetic */ ir3 a;

    public o(ir3 ir3Var) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        e$b$b$a$a e_b_b_a_a;
        if (continuation instanceof e$b$b$a$a) {
            e_b_b_a_a = (e$b$b$a$a) continuation;
            int i2 = e_b_b_a_a.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e_b_b_a_a.b = i2 - Integer.MIN_VALUE;
            } else {
                e_b_b_a_a = new e$b$b$a$a(this, continuation);
            }
        } else {
            e_b_b_a_a = new e$b$b$a$a(this, continuation);
        }
        Object obj2 = e_b_b_a_a.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = e_b_b_a_a.b;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            if (((Number) obj).intValue() > 0) {
                e_b_b_a_a.b = 1;
                if (this.a.emit(obj, e_b_b_a_a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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

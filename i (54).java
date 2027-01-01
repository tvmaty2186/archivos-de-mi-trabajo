package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion;

import defpackage.dpa;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements ir3 {
    public final /* synthetic */ ir3 a;

    public i(ir3 ir3Var) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        e$a$a$a e_a_a_a;
        if (continuation instanceof e$a$a$a) {
            e_a_a_a = (e$a$a$a) continuation;
            int i2 = e_a_a_a.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e_a_a_a.b = i2 - Integer.MIN_VALUE;
            } else {
                e_a_a_a = new e$a$a$a(this, continuation);
            }
        } else {
            e_a_a_a = new e$a$a$a(this, continuation);
        }
        Object obj2 = e_a_a_a.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = e_a_a_a.b;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            int i4 = ((dpa) obj).a;
            Object dVar = i4 == 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c.a : new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d(i4);
            e_a_a_a.b = 1;
            if (this.a.emit(dVar, e_a_a_a) == coroutine_suspended) {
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

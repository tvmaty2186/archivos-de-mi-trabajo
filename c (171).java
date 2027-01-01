package com.google.firebase.sessions;

import defpackage.a58;
import defpackage.bf9;
import defpackage.cf9;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.xo3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ir3 {
    public final /* synthetic */ ir3 a;

    public c(ir3 ir3Var, d dVar) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        SessionDatastoreImpl$special$$inlined$map$1$2$1 sessionDatastoreImpl$special$$inlined$map$1$2$1;
        if (continuation instanceof SessionDatastoreImpl$special$$inlined$map$1$2$1) {
            sessionDatastoreImpl$special$$inlined$map$1$2$1 = (SessionDatastoreImpl$special$$inlined$map$1$2$1) continuation;
            int i2 = sessionDatastoreImpl$special$$inlined$map$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionDatastoreImpl$special$$inlined$map$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sessionDatastoreImpl$special$$inlined$map$1$2$1 = new SessionDatastoreImpl$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            sessionDatastoreImpl$special$$inlined$map$1$2$1 = new SessionDatastoreImpl$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = sessionDatastoreImpl$special$$inlined$map$1$2$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = sessionDatastoreImpl$special$$inlined$map$1$2$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            bf9 bf9Var = d.e;
            xo3 xo3Var = new xo3((String) ((a58) obj).b(cf9.a));
            sessionDatastoreImpl$special$$inlined$map$1$2$1.label = 1;
            if (this.a.emit(xo3Var, sessionDatastoreImpl$special$$inlined$map$1$2$1) == coroutine_suspended) {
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

package androidx.datastore.core;

import defpackage.hra;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.jm8;
import defpackage.l2c;
import defpackage.m55;
import defpackage.n02;
import defpackage.rn3;
import defpackage.wu9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ir3 {
    public final /* synthetic */ ir3 a;

    public e(ir3 ir3Var) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1 dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1;
        if (continuation instanceof DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1) {
            dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1 = (DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1) continuation;
            int i2 = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1 = new DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1 = new DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            wu9 wu9Var = (wu9) obj;
            if (wu9Var instanceof jm8) {
                throw ((jm8) wu9Var).a();
            }
            if (!(wu9Var instanceof n02)) {
                if (wu9Var instanceof rn3 ? true : wu9Var instanceof hra) {
                    j2b.h("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return null;
                }
                l2c.g();
                return null;
            }
            Object obj3 = ((n02) wu9Var).b;
            dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.label = 1;
            if (this.a.emit(obj3, dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1) == coroutine_suspended) {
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

package androidx.paging;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements ir3 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        AsyncPagingDataDiffer$special$$inlined$transform$1$1$1 asyncPagingDataDiffer$special$$inlined$transform$1$1$1;
        if (continuation instanceof AsyncPagingDataDiffer$special$$inlined$transform$1$1$1) {
            asyncPagingDataDiffer$special$$inlined$transform$1$1$1 = (AsyncPagingDataDiffer$special$$inlined$transform$1$1$1) continuation;
            int i2 = asyncPagingDataDiffer$special$$inlined$transform$1$1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                asyncPagingDataDiffer$special$$inlined$transform$1$1$1.label = i2 - Integer.MIN_VALUE;
            } else {
                asyncPagingDataDiffer$special$$inlined$transform$1$1$1 = new AsyncPagingDataDiffer$special$$inlined$transform$1$1$1(this, continuation);
            }
        } else {
            asyncPagingDataDiffer$special$$inlined$transform$1$1$1 = new AsyncPagingDataDiffer$special$$inlined$transform$1$1$1(this, continuation);
        }
        Object obj2 = asyncPagingDataDiffer$special$$inlined$transform$1$1$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = asyncPagingDataDiffer$special$$inlined$transform$1$1$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            obj.getClass();
            j2b.c();
            return null;
        }
        if (i3 == 1) {
            if (asyncPagingDataDiffer$special$$inlined$transform$1$1$1.L$1 != null) {
                j2b.c();
                return null;
            }
            a aVar = (a) asyncPagingDataDiffer$special$$inlined$transform$1$1$1.L$0;
            kotlin.b.b(obj2);
            aVar.getClass();
            throw null;
        }
        if (i3 == 2) {
            ir3 ir3Var = (ir3) asyncPagingDataDiffer$special$$inlined$transform$1$1$1.L$1;
            if (asyncPagingDataDiffer$special$$inlined$transform$1$1$1.L$0 != null) {
                j2b.c();
                return null;
            }
            kotlin.b.b(obj2);
            asyncPagingDataDiffer$special$$inlined$transform$1$1$1.L$0 = null;
            asyncPagingDataDiffer$special$$inlined$transform$1$1$1.L$1 = null;
            asyncPagingDataDiffer$special$$inlined$transform$1$1$1.label = 3;
            if (ir3Var.emit(null, asyncPagingDataDiffer$special$$inlined$transform$1$1$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}

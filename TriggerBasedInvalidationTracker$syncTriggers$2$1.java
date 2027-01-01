package androidx.room;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.gc7;
import defpackage.gia;
import defpackage.j2b;
import defpackage.m55;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgia;", "connection", "", "<anonymous>", "(Lgia;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", i = {0, 1, 1}, l = {307, Sdk.SDKError.Reason.LINK_COMMAND_OPEN_FAILED_VALUE}, m = "invokeSuspend", n = {"connection", "this_$iv", "$this$withLock$iv$iv"}, s = {"L$0", "L$0", "L$1"})
final class TriggerBasedInvalidationTracker$syncTriggers$2$1 extends SuspendLambda implements Function2<gia, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$syncTriggers$2$1(k kVar, Continuation<? super TriggerBasedInvalidationTracker$syncTriggers$2$1> continuation) {
        super(2, continuation);
        this.this$0 = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TriggerBasedInvalidationTracker$syncTriggers$2$1 triggerBasedInvalidationTracker$syncTriggers$2$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1(this.this$0, continuation);
        triggerBasedInvalidationTracker$syncTriggers$2$1.L$0 = obj;
        return triggerBasedInvalidationTracker$syncTriggers$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(gia giaVar, Continuation<? super Unit> continuation) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1) create(giaVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        gia giaVar;
        Object objD;
        gc7 gc7Var;
        ReentrantLock reentrantLock;
        ObservedTableStates$ObserveOp[] observedTableStates$ObserveOpArr;
        ObservedTableStates$ObserveOp observedTableStates$ObserveOp;
        gc7 gc7Var2;
        ReentrantLock reentrantLock2;
        boolean z;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z2 = false;
        boolean z3 = true;
        if (i2 == 0) {
            kotlin.b.b(obj);
            giaVar = (gia) this.L$0;
            this.L$0 = giaVar;
            this.label = 1;
            objD = giaVar.d(this);
            if (objD != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            reentrantLock2 = (ReentrantLock) this.L$1;
            gc7Var2 = (gc7) this.L$0;
            try {
                kotlin.b.b(obj);
                reentrantLock = reentrantLock2;
                gc7Var = gc7Var2;
                gc7Var.f = false;
                Unit unit = Unit.a;
                reentrantLock.unlock();
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                z = false;
                try {
                    gc7Var2.f = z;
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    reentrantLock = reentrantLock2;
                    reentrantLock.unlock();
                    throw th;
                }
            }
        }
        giaVar = (gia) this.L$0;
        kotlin.b.b(obj);
        objD = obj;
        if (((Boolean) objD).booleanValue()) {
            return Unit.a;
        }
        k kVar = this.this$0;
        gc7Var = kVar.f266h;
        reentrantLock = gc7Var.e;
        reentrantLock.lock();
        try {
            gc7Var.f = true;
            ReentrantLock reentrantLock3 = gc7Var.a;
            reentrantLock3.lock();
            try {
                if (gc7Var.d) {
                    gc7Var.d = false;
                    int length = gc7Var.b.length;
                    observedTableStates$ObserveOpArr = new ObservedTableStates$ObserveOp[length];
                    int i3 = 0;
                    boolean z4 = false;
                    while (i3 < length) {
                        boolean z5 = gc7Var.b[i3] > 0 ? z3 : z2;
                        boolean[] zArr = gc7Var.c;
                        if (z5 != zArr[i3]) {
                            zArr[i3] = z5;
                            observedTableStates$ObserveOp = z5 ? ObservedTableStates$ObserveOp.ADD : ObservedTableStates$ObserveOp.REMOVE;
                            z4 = true;
                        } else {
                            observedTableStates$ObserveOp = ObservedTableStates$ObserveOp.NO_OP;
                        }
                        observedTableStates$ObserveOpArr[i3] = observedTableStates$ObserveOp;
                        i3++;
                        z2 = false;
                        z3 = true;
                    }
                    if (!z4) {
                        observedTableStates$ObserveOpArr = null;
                    }
                } else {
                    observedTableStates$ObserveOpArr = null;
                }
                reentrantLock3.unlock();
                if (observedTableStates$ObserveOpArr != null) {
                    try {
                        if (observedTableStates$ObserveOpArr.length != 0) {
                            Transactor$SQLiteTransactionType transactor$SQLiteTransactionType = Transactor$SQLiteTransactionType.IMMEDIATE;
                            TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1 triggerBasedInvalidationTracker$syncTriggers$2$1$1$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(observedTableStates$ObserveOpArr, kVar, giaVar, null);
                            this.L$0 = gc7Var;
                            this.L$1 = reentrantLock;
                            this.label = 2;
                            if (giaVar.b(transactor$SQLiteTransactionType, triggerBasedInvalidationTracker$syncTriggers$2$1$1$1, this) != coroutine_suspended) {
                                gc7Var2 = gc7Var;
                                reentrantLock2 = reentrantLock;
                                reentrantLock = reentrantLock2;
                                gc7Var = gc7Var2;
                            }
                            return coroutine_suspended;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        gc7Var2 = gc7Var;
                        reentrantLock2 = reentrantLock;
                        z = false;
                        gc7Var2.f = z;
                        throw th;
                    }
                }
                gc7Var.f = false;
                Unit unit2 = Unit.a;
                reentrantLock.unlock();
                return Unit.a;
            } catch (Throwable th4) {
                reentrantLock3.unlock();
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
            reentrantLock.unlock();
            throw th;
        }
    }
}

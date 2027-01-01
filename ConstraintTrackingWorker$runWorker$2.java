package androidx.work.impl.workers;

import androidx.concurrent.futures.c;
import defpackage.evb;
import defpackage.fv5;
import defpackage.gv5;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.vy5;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yt9;
import defpackage.zu5;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lfv5;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lws1;)Lfv5;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.work.impl.workers.ConstraintTrackingWorker$runWorker$2", f = "ConstraintTrackingWorker.kt", i = {0, 0, 0}, l = {134}, m = "invokeSuspend", n = {"atomicReason", "future", "constraintTrackingJob"}, s = {"L$0", "L$1", "L$2"})
final class ConstraintTrackingWorker$runWorker$2 extends SuspendLambda implements Function2<ws1, Continuation<? super fv5>, Object> {
    final /* synthetic */ gv5 $delegate;
    final /* synthetic */ androidx.work.impl.constraints.b $workConstraintsTracker;
    final /* synthetic */ evb $workSpec;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker$runWorker$2(gv5 gv5Var, androidx.work.impl.constraints.b bVar, evb evbVar, Continuation<? super ConstraintTrackingWorker$runWorker$2> continuation) {
        super(2, continuation);
        this.$delegate = gv5Var;
        this.$workConstraintsTracker = bVar;
        this.$workSpec = evbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ConstraintTrackingWorker$runWorker$2 constraintTrackingWorker$runWorker$2 = new ConstraintTrackingWorker$runWorker$2(this.$delegate, this.$workConstraintsTracker, this.$workSpec, continuation);
        constraintTrackingWorker$runWorker$2.L$0 = obj;
        return constraintTrackingWorker$runWorker$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super fv5> continuation) {
        return ((ConstraintTrackingWorker$runWorker$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [xh5] */
    /* JADX WARN: Type inference failed for: r1v5, types: [xh5] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CancellationException cancellationException;
        AtomicInteger atomicInteger;
        zu5 zu5Var;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        boolean z = true;
        try {
            try {
                if (r1 == 0) {
                    kotlin.b.b(obj);
                    ws1 ws1Var = (ws1) this.L$0;
                    AtomicInteger atomicInteger2 = new AtomicInteger(-256);
                    zu5 zu5VarStartWork = this.$delegate.startWork();
                    zu5VarStartWork.getClass();
                    yt9 yt9VarC = ki1.C(ws1Var, null, null, new ConstraintTrackingWorker$runWorker$2$constraintTrackingJob$1(this.$workConstraintsTracker, this.$workSpec, atomicInteger2, zu5VarStartWork, null), 3);
                    try {
                        this.L$0 = atomicInteger2;
                        this.L$1 = zu5VarStartWork;
                        this.L$2 = yt9VarC;
                        this.label = 1;
                        obj = c.a(zu5VarStartWork, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atomicInteger = atomicInteger2;
                        zu5Var = zu5VarStartWork;
                        r1 = yt9VarC;
                    } catch (CancellationException e) {
                        cancellationException = e;
                        atomicInteger = atomicInteger2;
                        zu5Var = zu5VarStartWork;
                        String str = b.a;
                        gv5 gv5Var = this.$delegate;
                        vy5 vy5VarC = vy5.c();
                        gv5Var.getClass().toString();
                        vy5VarC.getClass();
                        if (atomicInteger.get() != -256) {
                            z = false;
                        }
                        if (zu5Var.isCancelled() || !z) {
                            throw cancellationException;
                        }
                        throw new ConstraintTrackingWorker.ConstraintUnsatisfiedException(atomicInteger.get());
                    }
                } else {
                    if (r1 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xh5 xh5Var = (xh5) this.L$2;
                    zu5Var = (zu5) this.L$1;
                    atomicInteger = (AtomicInteger) this.L$0;
                    try {
                        kotlin.b.b(obj);
                        r1 = xh5Var;
                    } catch (CancellationException e2) {
                        cancellationException = e2;
                        String str2 = b.a;
                        gv5 gv5Var2 = this.$delegate;
                        vy5 vy5VarC2 = vy5.c();
                        gv5Var2.getClass().toString();
                        vy5VarC2.getClass();
                        if (atomicInteger.get() != -256) {
                            z = false;
                        }
                        if (zu5Var.isCancelled()) {
                            throw cancellationException;
                        }
                        throw cancellationException;
                    }
                }
                fv5 fv5Var = (fv5) obj;
                r1.h(null);
                return fv5Var;
            } catch (Throwable th) {
                String str3 = b.a;
                gv5 gv5Var3 = this.$delegate;
                vy5 vy5VarC3 = vy5.c();
                gv5Var3.getClass().toString();
                vy5VarC3.getClass();
                throw th;
            }
        } catch (Throwable th2) {
            r1.h(null);
            throw th2;
        }
    }
}

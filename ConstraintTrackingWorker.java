package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.abc;
import defpackage.cv5;
import defpackage.dv5;
import defpackage.evb;
import defpackage.f49;
import defpackage.fv5;
import defpackage.fvb;
import defpackage.gv5;
import defpackage.j2b;
import defpackage.jvb;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.qvb;
import defpackage.sha;
import defpackage.vy5;
import defpackage.ws1;
import defpackage.xz8;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "ConstraintUnsatisfiedException", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ConstraintTrackingWorker extends CoroutineWorker {
    public final WorkerParameters a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker$ConstraintUnsatisfiedException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "stopReason", "", "(I)V", "getStopReason", "()I", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ConstraintUnsatisfiedException extends CancellationException {
        private final int stopReason;

        public ConstraintUnsatisfiedException(int i2) {
            this.stopReason = i2;
        }

        public final int getStopReason() {
            return this.stopReason;
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.workers.ConstraintTrackingWorker$doWork$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lfv5;", "<anonymous>", "(Lws1;)Lfv5;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.workers.ConstraintTrackingWorker$doWork$2", f = "ConstraintTrackingWorker.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super fv5>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConstraintTrackingWorker.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super fv5> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            this.label = 1;
            Object objB = ConstraintTrackingWorker.b(constraintTrackingWorker, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.a = workerParameters;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(ConstraintTrackingWorker constraintTrackingWorker, gv5 gv5Var, androidx.work.impl.constraints.b bVar, evb evbVar, ContinuationImpl continuationImpl) {
        ConstraintTrackingWorker$runWorker$1 constraintTrackingWorker$runWorker$1;
        constraintTrackingWorker.getClass();
        if (continuationImpl instanceof ConstraintTrackingWorker$runWorker$1) {
            constraintTrackingWorker$runWorker$1 = (ConstraintTrackingWorker$runWorker$1) continuationImpl;
            int i2 = constraintTrackingWorker$runWorker$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintTrackingWorker$runWorker$1.label = i2 - Integer.MIN_VALUE;
            } else {
                constraintTrackingWorker$runWorker$1 = new ConstraintTrackingWorker$runWorker$1(constraintTrackingWorker, continuationImpl);
            }
        } else {
            constraintTrackingWorker$runWorker$1 = new ConstraintTrackingWorker$runWorker$1(constraintTrackingWorker, continuationImpl);
        }
        Object objV = constraintTrackingWorker$runWorker$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = constraintTrackingWorker$runWorker$1.label;
        if (i3 == 0) {
            kotlin.b.b(objV);
            ConstraintTrackingWorker$runWorker$2 constraintTrackingWorker$runWorker$2 = new ConstraintTrackingWorker$runWorker$2(gv5Var, bVar, evbVar, null);
            constraintTrackingWorker$runWorker$1.label = 1;
            objV = abc.v(constraintTrackingWorker$runWorker$2, constraintTrackingWorker$runWorker$1);
            if (objV == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objV);
        }
        objV.getClass();
        return objV;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object b(ConstraintTrackingWorker constraintTrackingWorker, ContinuationImpl continuationImpl) throws Throwable {
        ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1 constraintTrackingWorker$setupAndRunConstraintTrackingWork$1;
        gv5 gv5VarA;
        CancellationException cancellationException;
        int stopReason;
        WorkerParameters workerParameters = constraintTrackingWorker.a;
        if (continuationImpl instanceof ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1) {
            constraintTrackingWorker$setupAndRunConstraintTrackingWork$1 = (ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1) continuationImpl;
            int i2 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.label = i2 - Integer.MIN_VALUE;
            } else {
                constraintTrackingWorker$setupAndRunConstraintTrackingWork$1 = new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1(constraintTrackingWorker, continuationImpl);
            }
        } else {
            constraintTrackingWorker$setupAndRunConstraintTrackingWork$1 = new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1(constraintTrackingWorker, continuationImpl);
        }
        Object objS = constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.label;
        if (i3 == 0) {
            kotlin.b.b(objS);
            String strB = constraintTrackingWorker.getInputData().b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            if (strB == null || strB.length() == 0) {
                vy5.c().a(b.a, "No worker to delegate to.");
                return new cv5();
            }
            androidx.work.impl.a aVarB = androidx.work.impl.a.b(constraintTrackingWorker.getApplicationContext());
            aVarB.getClass();
            fvb fvbVarWorkSpecDao = aVarB.c.workSpecDao();
            String string = constraintTrackingWorker.getId().toString();
            string.getClass();
            evb evbVarH = ((jvb) fvbVarWorkSpecDao).h(string);
            if (evbVarH == null) {
                return new cv5();
            }
            sha shaVar = aVarB.j;
            shaVar.getClass();
            androidx.work.impl.constraints.b bVar = new androidx.work.impl.constraints.b(shaVar);
            if (!bVar.a(evbVarH)) {
                String str = b.a;
                vy5.c().getClass();
                return new dv5();
            }
            String str2 = b.a;
            vy5.c().getClass();
            try {
                qvb workerFactory = constraintTrackingWorker.getWorkerFactory();
                Context applicationContext = constraintTrackingWorker.getApplicationContext();
                applicationContext.getClass();
                gv5VarA = workerFactory.a(applicationContext, strB, workerParameters);
                f49 f49Var = workerParameters.f279h.d;
                f49Var.getClass();
                try {
                    ns1 ns1VarB = xz8.B(f49Var);
                    try {
                        ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5 constraintTrackingWorker$setupAndRunConstraintTrackingWork$5 = new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5(constraintTrackingWorker, gv5VarA, bVar, evbVarH, null);
                        constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.L$0 = constraintTrackingWorker;
                        constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.L$1 = gv5VarA;
                        constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.label = 1;
                        objS = ki1.S(ns1VarB, constraintTrackingWorker$setupAndRunConstraintTrackingWork$5, constraintTrackingWorker$setupAndRunConstraintTrackingWork$1);
                        if (objS == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        constraintTrackingWorker = constraintTrackingWorker;
                        return (fv5) objS;
                    } catch (CancellationException e) {
                        cancellationException = e;
                        constraintTrackingWorker = constraintTrackingWorker;
                    }
                } catch (CancellationException e2) {
                    e = e2;
                }
            } catch (Throwable unused) {
                String str3 = b.a;
                vy5.c().getClass();
                aVarB.b.getClass();
                return new cv5();
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gv5 gv5Var = (gv5) constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.L$1;
            ConstraintTrackingWorker constraintTrackingWorker2 = (ConstraintTrackingWorker) constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.L$0;
            try {
                kotlin.b.b(objS);
                gv5VarA = gv5Var;
                constraintTrackingWorker = constraintTrackingWorker2;
                try {
                    return (fv5) objS;
                } catch (CancellationException e3) {
                    e = e3;
                }
            } catch (CancellationException e4) {
                cancellationException = e4;
                gv5VarA = gv5Var;
                constraintTrackingWorker = constraintTrackingWorker2;
            }
        }
        cancellationException = e;
        if (constraintTrackingWorker.isStopped() || (cancellationException instanceof ConstraintUnsatisfiedException)) {
            if (Build.VERSION.SDK_INT < 31) {
                stopReason = -512;
            } else if (constraintTrackingWorker.isStopped()) {
                stopReason = constraintTrackingWorker.getStopReason();
            } else {
                if (!(cancellationException instanceof ConstraintUnsatisfiedException)) {
                    j2b.h("Unreachable");
                    return null;
                }
                stopReason = ((ConstraintUnsatisfiedException) cancellationException).getStopReason();
            }
            gv5VarA.stop(stopReason);
        }
        if (cancellationException instanceof ConstraintUnsatisfiedException) {
            return new dv5();
        }
        throw cancellationException;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object doWork(Continuation continuation) {
        Executor backgroundExecutor = getBackgroundExecutor();
        backgroundExecutor.getClass();
        return ki1.S(xz8.B(backgroundExecutor), new AnonymousClass2(null), continuation);
    }
}

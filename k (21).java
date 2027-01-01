package androidx.datastore.core;

import defpackage.aj1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public final kotlinx.coroutines.sync.a a = rv.a();
    public final aj1 b = new aj1();

    public abstract Object a(ContinuationImpl continuationImpl);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        RunOnce$runIfNeeded$1 runOnce$runIfNeeded$1;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        k kVar;
        if (continuationImpl instanceof RunOnce$runIfNeeded$1) {
            runOnce$runIfNeeded$1 = (RunOnce$runIfNeeded$1) continuationImpl;
            int i2 = runOnce$runIfNeeded$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                runOnce$runIfNeeded$1.label = i2 - Integer.MIN_VALUE;
            } else {
                runOnce$runIfNeeded$1 = new RunOnce$runIfNeeded$1(this, continuationImpl);
            }
        } else {
            runOnce$runIfNeeded$1 = new RunOnce$runIfNeeded$1(this, continuationImpl);
        }
        Object obj = runOnce$runIfNeeded$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = runOnce$runIfNeeded$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                if (this.b.g0()) {
                    return Unit.a;
                }
                runOnce$runIfNeeded$1.L$0 = this;
                mutex = this.a;
                runOnce$runIfNeeded$1.L$1 = mutex;
                runOnce$runIfNeeded$1.label = 1;
                if (mutex.a(runOnce$runIfNeeded$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) runOnce$runIfNeeded$1.L$1;
                kVar = (k) runOnce$runIfNeeded$1.L$0;
                try {
                    kotlin.b.b(obj);
                    aj1 aj1Var = kVar.b;
                    Unit unit = Unit.a;
                    aj1Var.e0(unit);
                    mutex2.b(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.b(null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) runOnce$runIfNeeded$1.L$1;
            k kVar2 = (k) runOnce$runIfNeeded$1.L$0;
            kotlin.b.b(obj);
            mutex = mutex3;
            this = kVar2;
            if (this.b.g0()) {
                Unit unit2 = Unit.a;
                mutex.b(null);
                return unit2;
            }
            runOnce$runIfNeeded$1.L$0 = this;
            runOnce$runIfNeeded$1.L$1 = mutex;
            runOnce$runIfNeeded$1.label = 2;
            if (this.a(runOnce$runIfNeeded$1) != coroutine_suspended) {
                kVar = this;
                mutex2 = mutex;
                aj1 aj1Var2 = kVar.b;
                Unit unit3 = Unit.a;
                aj1Var2.e0(unit3);
                mutex2.b(null);
                return unit3;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.b(null);
            throw th;
        }
    }
}
